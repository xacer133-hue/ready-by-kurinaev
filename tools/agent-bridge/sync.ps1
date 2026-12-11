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
function Resolve-Git {
    $cmd = Get-Command git -ErrorAction SilentlyContinue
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

$gitExe = Resolve-Git
if (-not $gitExe) {
    Write-Host '  git not found.' -ForegroundColor Red
    exit 1
}
$env:PATH = (Split-Path -Parent $gitExe) + ';' + $env:PATH

function Git {
    param([string[]]$GitArgs)
    $out = & git @GitArgs 2>&1
    return @{ Code = $LASTEXITCODE; Text = ($out | Out-String).Trim() }
}

$statusDir = Join-Path $root '.bridge'
$statusFile = Join-Path $statusDir 'status.json'
New-Item -ItemType Directory -Force -Path $statusDir | Out-Null

Write-Host ''
Write-Host '  ready / sync' -ForegroundColor Cyan
Write-Host ('  ' + ('-' * 52))
Write-Host ("  root      {0}" -f $root)
Write-Host ("  branch    {0}" -f $Branch)
Write-Host ("  task      {0}" -f $Task)
Write-Host ("  interval  {0}s" -f $Interval)
Write-Host ''

$lastHead = ''
$cycle = 0

while ($true) {
    $cycle += 1
    $stamp = (Get-Date).ToString('HH:mm:ss')

    # --- 1. sync -----------------------------------------------------------
    $null = Git @('fetch', 'origin', '--quiet')
    $local = (Git @('rev-parse', 'HEAD')).Text
    $remote = (Git @('rev-parse', "origin/$Branch")).Text
    $pulled = $false

    if ($local -ne $remote -and $remote) {
        # the status file is ours to overwrite, so drop it before rebasing
        if (Test-Path $statusFile) { $null = Git @('checkout', '--', '.bridge/status.json') }
        $r = Git @('pull', '--rebase', '--autostash', 'origin', $Branch)
        if ($r.Code -eq 0) {
            $pulled = $true
            Write-Host ("[{0}] pulled  {1}" -f $stamp, (Git @('log', '-1', '--pretty=%h %s')).Text) -ForegroundColor Green
        } else {
            Write-Host ("[{0}] pull failed, leaving the tree alone:" -f $stamp) -ForegroundColor Red
            Write-Host ("         {0}" -f ($r.Text -split "`n" | Select-Object -First 4 -join ' | ')) -ForegroundColor DarkGray
            if ($Once) { break }
            Start-Sleep -Seconds $Interval
            continue
        }
    }

    $head = (Git @('rev-parse', 'HEAD')).Text
    $rebuild = Join-Path $statusDir 'rebuild'
    $forced = Test-Path $rebuild
    if ($forced) { Remove-Item $rebuild -Force }

    # --- 2. build ----------------------------------------------------------
    if ($head -ne $lastHead -or $forced) {
        $lastHead = $head
        $short = $head.Substring(0, [Math]::Min(7, $head.Length))
        Write-Host ("[{0}] build   {1} {2}..." -f $stamp, $short, $Task) -ForegroundColor DarkGray

        $started = Get-Date
        $out = & (Join-Path $root 'gradlew.bat') $Task '--console=plain' 2>&1
        $code = $LASTEXITCODE
        $duration = [int]((Get-Date) - $started).TotalSeconds

        $lines = @($out | ForEach-Object { "$_" })
        $tail = ($lines | Select-Object -Last 60) -join "`n"
        $errors = @($lines | Where-Object { $_ -match '^.*error: ' } | Select-Object -First 30)

        $status = [ordered]@{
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
        }
        $status | ConvertTo-Json -Depth 5 | Set-Content -Path $statusFile -Encoding utf8

        if ($code -eq 0) {
            Write-Host ("[{0}] ok      {1} in {2}s" -f $stamp, $short, $duration) -ForegroundColor Green
        } else {
            Write-Host ("[{0}] FAILED  {1} errors in {2}s" -f $stamp, $errors.Count, $duration) -ForegroundColor Red
            foreach ($e in ($errors | Select-Object -First 6)) { Write-Host ("         {0}" -f $e) -ForegroundColor DarkGray }
        }

        # --- 3. publish ----------------------------------------------------
        $null = Git @('add', '--', '.bridge/status.json')
        $null = Git @('commit', '-m', ("bridge: {0} {1} on {2}" -f $Task, $(if ($code -eq 0) { 'passed' } else { 'failed' }), $short), '--quiet')
        if ($LASTEXITCODE -eq 0) {
            $push = Git @('push', 'origin', "HEAD:$Branch")
            if ($push.Code -ne 0) {
                # somebody moved the branch under us; rebase once and retry
                $null = Git @('pull', '--rebase', '--autostash', 'origin', $Branch)
                $push = Git @('push', 'origin', "HEAD:$Branch")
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
