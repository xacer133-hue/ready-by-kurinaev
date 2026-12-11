# Watches the GitHub repository and keeps the working copy in sync.
#
#   powershell -ExecutionPolicy Bypass -File tools/agent-bridge/sync.ps1
#
# Why this exists: free tunnel providers keep killing the SSH session this
# network gives them, so the bridge cannot be reached from the cloud. This
# script turns GitHub into the transport instead.
#
#   AI  -> GitHub API (read / write / commit)   -> this script pulls
#   AI  <- .bridge/status.json (build result)   <- this script compiles + pushes
#
# Loop, every -Interval seconds:
#   1. fetch, and if the remote moved, pull (rebase) and discard the local
#      status file first so it cannot conflict
#   2. if HEAD changed, or .bridge/rebuild was touched, run the Gradle task
#   3. write .bridge/status.json, commit it, push
#
# The AI never needs a reachable port. It needs a GitHub token, and Retool
# already speaks GitHub natively.

[CmdletBinding()]
param(
    [int]$Interval = 10,
    [string]$Task = 'compileJava',
    [string]$Branch = 'main',
    [switch]$Once
)

$ErrorActionPreference = 'Continue'
$here = Split-Path -Parent $MyInvocation.MyCommand.Path
$root = (Resolve-Path (Join-Path $here '..\..')).Path
Set-Location $root

# --- locate git -------------------------------------------------------------
function Resolve-GitExe {
    $cmd = Get-Command git.exe -ErrorAction SilentlyContinue
    if ($cmd) { return $cmd.Source }
    $candidates = @(
        'C:\Program Files\Git\cmd\git.exe',
        (Join-Path $env:LOCALAPPDATA 'Programs\Git\cmd\git.exe')
    )
    $portableRoot = Join-Path $env:USERPROFILE '.workbuddy-ai\binaries\PortableGit\versions'
    if (Test-Path $portableRoot) {
        Get-ChildItem $portableRoot -Directory -ErrorAction SilentlyContinue |
            Sort-Object Name -Descending |
            ForEach-Object { $candidates += (Join-Path $_.FullName 'cmd\git.exe') }
    }
    foreach ($c in $candidates) { if (Test-Path $c) { return $c } }
    return $null
}

$gitExe = Resolve-GitExe
if (-not $gitExe) {
    Write-Host '  git not found.' -ForegroundColor Red
    exit 1
}

# Named Invoke-Git, not Git: PowerShell resolves a function before an
# executable, so a function called Git would shadow git.exe and recurse.
function Invoke-Git {
    param([string[]]$GitArgs)
    $out = & $gitExe @GitArgs 2>&1
    $text = ($out | ForEach-Object {
        if ($_ -is [System.Management.Automation.ErrorRecord]) { $_.Exception.Message } else { "$_" }
    }) -join "`n"
    return @{ Code = $LASTEXITCODE; Text = $text.Trim() }
}

# --- locate a JDK new enough for Gradle -------------------------------------
# The machine default here is Java 11; Gradle 9 refuses to start on it. Test
# each candidate by asking it, rather than trusting the folder name — JAVA_HOME
# is already set to the wrong one.
function Get-JavaMajor($javaDir) {
    $exe = Join-Path $javaDir 'bin\java.exe'
    if (-not (Test-Path $exe)) { return 0 }
    $out = & $exe '-version' 2>&1
    $text = ($out | ForEach-Object { "$_" }) -join ' '
    $m = [regex]::Match($text, 'version "(\d+)')
    if ($m.Success) { return [int]$m.Groups[1].Value }
    return 0
}

function Resolve-JavaHome {
    $candidates = @()
    if ($env:JAVA_HOME) { $candidates += $env:JAVA_HOME }
    $bases = @(
        'C:\Program Files\Java',
        'C:\Program Files\Eclipse Adoptium',
        'C:\Program Files\Microsoft',
        'C:\Program Files\Amazon Corretto',
        (Join-Path $env:LOCALAPPDATA 'Programs\Eclipse Adoptium')
    )
    foreach ($base in $bases) {
        if (-not (Test-Path $base)) { continue }
        Get-ChildItem $base -Directory -ErrorAction SilentlyContinue |
            Sort-Object Name -Descending |
            ForEach-Object { $candidates += $_.FullName }
    }
    foreach ($c in $candidates) {
        if ((Get-JavaMajor $c) -ge 17) { return $c }
    }
    return $null
}

$javaHome = Resolve-JavaHome
if ($javaHome) {
    $env:JAVA_HOME = $javaHome
    $env:PATH = (Join-Path $javaHome 'bin') + ';' + $env:PATH
}

# --- state ------------------------------------------------------------------
$statusDir = Join-Path $root '.bridge'
$statusFile = Join-Path $statusDir 'status.json'
$gradleLog = Join-Path $statusDir 'gradle.log'
New-Item -ItemType Directory -Force -Path $statusDir | Out-Null

function Write-StatusFile($object) {
    $json = $object | ConvertTo-Json -Depth 6
    # WriteAllText with a BOM-less encoder: Set-Content -Encoding utf8 in this
    # shell prepends a BOM, and a BOM breaks every JSON parser downstream.
    [System.IO.File]::WriteAllText($statusFile, $json, (New-Object System.Text.UTF8Encoding($false)))
}

Write-Host ''
Write-Host '  ready / sync' -ForegroundColor Cyan
Write-Host ('  ' + ('-' * 52))
Write-Host ("  root      {0}" -f $root)
Write-Host ("  branch    {0}" -f $Branch)
Write-Host ("  task      {0}" -f $Task)
Write-Host ("  java      {0}" -f $(if ($javaHome) { $javaHome } else { 'JAVA_HOME not found, using PATH' }))
Write-Host ("  interval  {0}s" -f $Interval)
Write-Host ''

$lastHead = ''
$cycle = 0

while ($true) {
    $cycle += 1
    $stamp = (Get-Date).ToString('HH:mm:ss')

    # --- 1. sync -----------------------------------------------------------
    $null = Invoke-Git @('fetch', 'origin', '--quiet')
    $local = (Invoke-Git @('rev-parse', 'HEAD')).Text
    $remote = (Invoke-Git @('rev-parse', "origin/$Branch")).Text

    if ($local -ne $remote -and $remote -match '^[0-9a-f]{40}$') {
        # the status file is ours to overwrite, so drop it before rebasing
        if (Test-Path $statusFile) { $null = Invoke-Git @('checkout', '--', '.bridge/status.json') }
        $r = Invoke-Git @('pull', '--rebase', '--autostash', 'origin', $Branch)
        if ($r.Code -eq 0) {
            Write-Host ("[{0}] pulled  {1}" -f $stamp, (Invoke-Git @('log', '-1', '--pretty=%h %s')).Text) -ForegroundColor Green
        } else {
            Write-Host ("[{0}] pull failed, leaving the tree alone" -f $stamp) -ForegroundColor Red
            Write-Host ("         {0}" -f (($r.Text -split "`n" | Select-Object -First 3) -join ' | ')) -ForegroundColor DarkGray
            if ($Once) { break }
            Start-Sleep -Seconds $Interval
            continue
        }
    }

    $head = (Invoke-Git @('rev-parse', 'HEAD')).Text
    if ($head -notmatch '^[0-9a-f]{40}$') {
        Write-Host ("[{0}] cannot read HEAD, stopping" -f $stamp) -ForegroundColor Red
        break
    }

    $rebuildMarker = Join-Path $statusDir 'rebuild'
    $forced = Test-Path $rebuildMarker
    if ($forced) { Remove-Item $rebuildMarker -Force }

    # --- 2. build ----------------------------------------------------------
    if ($head -ne $lastHead -or $forced) {
        $lastHead = $head
        $short = $head.Substring(0, 7)
        Write-Host ("[{0}] build   {1} {2}" -f $stamp, $short, $Task) -ForegroundColor DarkGray

        $started = Get-Date
        # Straight to a file: 2>&1 in this shell turns every stderr line into an
        # ErrorRecord and the tail fills with "System.Management.Automation...".
        & (Join-Path $root 'gradlew.bat') $Task '--console=plain' > $gradleLog 2>&1
        $code = $LASTEXITCODE
        $duration = [int]((Get-Date) - $started).TotalSeconds

        $lines = @()
        if (Test-Path $gradleLog) { $lines = @(Get-Content $gradleLog) }
        $tail = ($lines | Select-Object -Last 60) -join "`n"
        $errors = @($lines | Where-Object { $_ -match 'error:' } | Select-Object -First 30)

        Write-StatusFile ([ordered]@{
            ts         = (Get-Date).ToString('o')
            head       = $head
            headShort  = $short
            task       = $Task
            ok         = ($code -eq 0)
            exitCode   = $code
            durationS  = $duration
            errorCount = $errors.Count
            errors     = $errors
            outputTail = $tail
        })

        if ($code -eq 0) {
            Write-Host ("[{0}] ok      {1} in {2}s" -f $stamp, $short, $duration) -ForegroundColor Green
        } else {
            Write-Host ("[{0}] FAILED  {1} error lines in {2}s" -f $stamp, $errors.Count, $duration) -ForegroundColor Red
            foreach ($e in ($errors | Select-Object -First 6)) { Write-Host ("         {0}" -f $e) -ForegroundColor DarkGray }
            if ($errors.Count -eq 0) {
                foreach ($e in ($lines | Select-Object -Last 4)) { Write-Host ("         {0}" -f $e) -ForegroundColor DarkGray }
            }
        }

        # --- 3. publish ----------------------------------------------------
        $null = Invoke-Git @('add', '--', '.bridge/status.json')
        $null = Invoke-Git @('commit', '-m', ("bridge: {0} {1} on {2}" -f $Task, $(if ($code -eq 0) { 'passed' } else { 'failed' }), $short), '--quiet')
        if ($LASTEXITCODE -eq 0) {
            $push = Invoke-Git @('push', 'origin', "HEAD:$Branch")
            if ($push.Code -ne 0) {
                $null = Invoke-Git @('pull', '--rebase', '--autostash', 'origin', $Branch)
                $push = Invoke-Git @('push', 'origin', "HEAD:$Branch")
            }
            if ($push.Code -eq 0) {
                Write-Host ("[{0}] pushed  status.json" -f $stamp) -ForegroundColor DarkGray
            } else {
                Write-Host ("[{0}] push failed: {1}" -f $stamp, ($push.Text -split "`n")[0]) -ForegroundColor Red
            }
        }
    } else {
        Write-Host ("[{0}] idle    {1}" -f $stamp, $head.Substring(0, 7)) -ForegroundColor DarkGray
    }

    if ($Once) { break }
    Start-Sleep -Seconds $Interval
}

Write-Host ''
Write-Host '  sync stopped.' -ForegroundColor DarkGray
