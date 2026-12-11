# Exposes the local bridge to the internet, so a cloud-hosted Retool app can
# reach it.
#
#   powershell -ExecutionPolicy Bypass -File tools/agent-bridge/tunnel.ps1
#
# Start the bridge first (start.ps1), then run this in a second window.
# The URL changes every time the tunnel restarts — update the Retool resource.
#
# Providers:
#   pinggy     ssh reverse tunnel over 443. Works on networks that block the
#              Cloudflare tunnel ports. Free tier expires after 60 minutes.
#   cloudflare cloudflared quick tunnel. Needs outbound TCP/UDP 7844, which many
#              home ISPs and most corporate networks block.

[CmdletBinding()]
param(
    [int]$Port = 8787,
    [ValidateSet('auto', 'pinggy', 'cloudflare')]
    [string]$Provider = 'auto'
)

$ErrorActionPreference = 'Continue'
$here = Split-Path -Parent $MyInvocation.MyCommand.Path
$stateDir = Join-Path $here '.state'
$binDir = Join-Path $here 'bin'
$log = Join-Path $stateDir 'tunnel.log'

New-Item -ItemType Directory -Force -Path $stateDir | Out-Null
New-Item -ItemType Directory -Force -Path $binDir | Out-Null

[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12

# --- is the bridge actually listening? --------------------------------------
$listening = Get-NetTCPConnection -LocalPort $Port -State Listen -ErrorAction SilentlyContinue
if (-not $listening) {
    Write-Host ("  nothing is listening on port {0}." -f $Port) -ForegroundColor Yellow
    Write-Host '  Start the bridge first:  powershell -File tools/agent-bridge/start.ps1' -ForegroundColor Yellow
    exit 1
}

$ssh = Get-Command ssh -ErrorAction SilentlyContinue
if ($Provider -eq 'auto') {
    if ($ssh) { $Provider = 'pinggy' } else { $Provider = 'cloudflare' }
}
if ($Provider -eq 'pinggy' -and -not $ssh) {
    Write-Host '  ssh not found; falling back to cloudflared.' -ForegroundColor Yellow
    $Provider = 'cloudflare'
}

Write-Host ''
Write-Host '  ready / tunnel' -ForegroundColor Cyan
Write-Host ('  ' + ('-' * 52))
Write-Host ("  provider    {0}" -f $Provider)
Write-Host ("  forwarding  http://127.0.0.1:{0}" -f $Port)
Write-Host ''

if (Test-Path $log) { Remove-Item $log -Force }

$pattern = 'https://[a-z0-9.-]+\.(pinggy-free\.link|pinggy\.link|pinggy\.net|trycloudflare\.com)'

if ($Provider -eq 'pinggy') {
    # -T: no pseudo-terminal. pinggy still prints the banner, and without a pty
    # ssh will not try to interpret keystrokes.
    $args = @(
        '-o', 'StrictHostKeyChecking=no',
        '-o', 'UserKnownHostsFile=NUL',
        '-o', 'ServerAliveInterval=30',
        '-o', 'ServerAliveCountMax=3',
        '-o', 'ExitOnForwardFailure=yes',
        '-T',
        '-p', '443',
        "-R0:127.0.0.1:$Port",
        'a.pinggy.io'
    )
    $proc = Start-Process -FilePath $ssh.Source -ArgumentList $args `
        -RedirectStandardOutput $log -RedirectStandardError (Join-Path $stateDir 'tunnel.err.log') `
        -PassThru -WindowStyle Hidden
} else {
    $exe = Join-Path $binDir 'cloudflared.exe'
    if (-not (Test-Path $exe)) {
        Write-Host '  downloading cloudflared (~54 MB, once)...' -ForegroundColor DarkGray
        try {
            Invoke-WebRequest -Uri 'https://github.com/cloudflare/cloudflared/releases/latest/download/cloudflared-windows-amd64.exe' -OutFile $exe -UseBasicParsing
        } catch {
            Write-Host ("  download failed: {0}" -f $_.Exception.Message) -ForegroundColor Red
            Write-Host ("  drop cloudflared.exe at {0}" -f $exe) -ForegroundColor Yellow
            exit 1
        }
    }
    $proc = Start-Process -FilePath $exe `
        -ArgumentList @('tunnel', '--url', "http://127.0.0.1:$Port", '--no-autoupdate') `
        -RedirectStandardOutput $log -RedirectStandardError (Join-Path $stateDir 'tunnel.err.log') `
        -PassThru -WindowStyle Hidden
}

$publicUrl = $null
$deadline = (Get-Date).AddSeconds(60)
while ((Get-Date) -lt $deadline) {
    Start-Sleep -Milliseconds 700
    foreach ($file in @($log, (Join-Path $stateDir 'tunnel.err.log'))) {
        if (-not (Test-Path $file)) { continue }
        $text = Get-Content $file -Raw -ErrorAction SilentlyContinue
        if ($text -and ($text -match $pattern)) {
            $publicUrl = $Matches[0]
            break
        }
    }
    if ($publicUrl) { break }
    if ($proc.HasExited) { break }
}

if (-not $publicUrl) {
    Write-Host '  could not read a tunnel URL.' -ForegroundColor Red
    foreach ($file in @($log, (Join-Path $stateDir 'tunnel.err.log'))) {
        if (Test-Path $file) {
            Write-Host ("  --- {0} ---" -f (Split-Path -Leaf $file)) -ForegroundColor DarkGray
            Get-Content $file -Tail 20 | ForEach-Object { Write-Host ("  {0}" -f $_) -ForegroundColor DarkGray }
        }
    }
    if (-not $proc.HasExited) { Stop-Process -Id $proc.Id -Force }
    if ($Provider -eq 'cloudflare') {
        Write-Host ''
        Write-Host '  Error 1033 / port 7844 usually means the network blocks the' -ForegroundColor Yellow
        Write-Host '  Cloudflare tunnel ports. Retry with:  tunnel.ps1 -Provider pinggy' -ForegroundColor Yellow
    }
    exit 1
}

# --- credentials ------------------------------------------------------------
$tokenPath = Join-Path $stateDir 'token'
$token = if (Test-Path $tokenPath) { (Get-Content $tokenPath -Raw).Trim() } else { '<bridge is not running>' }

Write-Host ''
Write-Host '  public URL' -ForegroundColor Green
Write-Host ("  {0}" -f $publicUrl) -ForegroundColor White
Write-Host ''
Write-Host '  Retool resource' -ForegroundColor Green
Write-Host ("  base url   {0}" -f $publicUrl)
Write-Host  '  header     Authorization: Bearer <token>'
Write-Host ("  token      {0}" -f $token)
Write-Host ''
Write-Host '  MCP endpoint for an AI agent' -ForegroundColor Green
Write-Host ("  {0}/mcp" -f $publicUrl)
Write-Host ''
if ($Provider -eq 'pinggy') {
    Write-Host '  free pinggy tunnel expires after 60 minutes. For a permanent' -ForegroundColor DarkGray
    Write-Host '  address use ngrok with a reserved domain, or a Cloudflare named' -ForegroundColor DarkGray
    Write-Host '  tunnel on a network that allows port 7844.' -ForegroundColor DarkGray
    Write-Host ''
}
Write-Host '  Ctrl+C to close the tunnel.' -ForegroundColor DarkGray

try {
    while (-not $proc.HasExited) { Start-Sleep -Seconds 1 }
} finally {
    if (-not $proc.HasExited) { Stop-Process -Id $proc.Id -Force }
    Write-Host ''
    Write-Host '  tunnel closed.' -ForegroundColor DarkGray
}
