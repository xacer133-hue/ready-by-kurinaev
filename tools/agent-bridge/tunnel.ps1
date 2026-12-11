# Exposes the local bridge to the internet with a Cloudflare quick tunnel,
# so a cloud-hosted Retool app can reach it.
#
#   powershell -ExecutionPolicy Bypass -File tools/agent-bridge/tunnel.ps1
#
# Start the bridge first (start.ps1), then run this in a second window.
# The URL changes every time you restart the tunnel — update the Retool
# resource when it does.

[CmdletBinding()]
param(
    [int]$Port = 8787
)

$ErrorActionPreference = 'Stop'
$here = Split-Path -Parent $MyInvocation.MyCommand.Path
$binDir = Join-Path $here 'bin'
$exe = Join-Path $binDir 'cloudflared.exe'
$logDir = Join-Path $here '.state'
$log = Join-Path $logDir 'tunnel.log'

New-Item -ItemType Directory -Force -Path $binDir | Out-Null
New-Item -ItemType Directory -Force -Path $logDir | Out-Null

[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12

# --- is the bridge actually listening? --------------------------------------
$listening = Get-NetTCPConnection -LocalPort $Port -State Listen -ErrorAction SilentlyContinue
if (-not $listening) {
    Write-Host ("  nothing is listening on port {0}." -f $Port) -ForegroundColor Yellow
    Write-Host '  Start the bridge first:  powershell -File tools/agent-bridge/start.ps1' -ForegroundColor Yellow
    exit 1
}

# --- cloudflared ------------------------------------------------------------
if (-not (Test-Path $exe)) {
    Write-Host '  downloading cloudflared (~40 MB, once)...' -ForegroundColor DarkGray
    $url = 'https://github.com/cloudflare/cloudflared/releases/latest/download/cloudflared-windows-amd64.exe'
    try {
        Invoke-WebRequest -Uri $url -OutFile $exe -UseBasicParsing
    } catch {
        Write-Host ("  download failed: {0}" -f $_.Exception.Message) -ForegroundColor Red
        Write-Host '  Grab cloudflared manually and drop it at:' -ForegroundColor Yellow
        Write-Host ("  {0}" -f $exe) -ForegroundColor Yellow
        exit 1
    }
    Write-Host ("  saved     {0}" -f $exe)
}

# --- run --------------------------------------------------------------------
if (Test-Path $log) { Remove-Item $log -Force }

Write-Host ''
Write-Host '  ready / tunnel' -ForegroundColor Cyan
Write-Host ('  ' + ('-' * 52))
Write-Host ("  forwarding  http://127.0.0.1:{0}" -f $Port)
Write-Host ''

$proc = Start-Process -FilePath $exe `
    -ArgumentList @('tunnel', '--url', "http://127.0.0.1:$Port", '--no-autoupdate') `
    -RedirectStandardError $log `
    -RedirectStandardOutput (Join-Path $logDir 'tunnel.out.log') `
    -PassThru -WindowStyle Hidden

$publicUrl = $null
$deadline = (Get-Date).AddSeconds(60)
while ((Get-Date) -lt $deadline) {
    Start-Sleep -Milliseconds 700
    if (-not (Test-Path $log)) { continue }
    $text = Get-Content $log -Raw -ErrorAction SilentlyContinue
    if ($text -and ($text -match 'https://[a-z0-9-]+\.trycloudflare\.com')) {
        $publicUrl = $Matches[0]
        break
    }
    if ($proc.HasExited) { break }
}

if (-not $publicUrl) {
    Write-Host '  could not read a tunnel URL.' -ForegroundColor Red
    if (Test-Path $log) {
        Write-Host '  --- cloudflared output ---' -ForegroundColor DarkGray
        Get-Content $log -Tail 25 | ForEach-Object { Write-Host ("  {0}" -f $_) -ForegroundColor DarkGray }
    }
    if (-not $proc.HasExited) { Stop-Process -Id $proc.Id -Force }
    exit 1
}

# --- credentials ------------------------------------------------------------
$tokenPath = Join-Path $logDir 'token'
$token = if (Test-Path $tokenPath) { (Get-Content $tokenPath -Raw).Trim() } else { '<bridge is not running>' }

Write-Host ''
Write-Host '  public URL' -ForegroundColor Green
Write-Host ("  {0}" -f $publicUrl) -ForegroundColor White
Write-Host ''
Write-Host '  Retool resource settings' -ForegroundColor Green
Write-Host ("  base url   {0}" -f $publicUrl)
Write-Host  '  header     Authorization: Bearer <token>'
Write-Host ("  token      {0}" -f $token)
Write-Host ''
Write-Host '  MCP endpoint for an AI agent:' -ForegroundColor Green
Write-Host ("  {0}/mcp" -f $publicUrl)
Write-Host ''
Write-Host '  The URL dies when this window closes, and a new one is issued' -ForegroundColor DarkGray
Write-Host '  next time. For a stable address, use a named tunnel:' -ForegroundColor DarkGray
Write-Host '  https://developers.cloudflare.com/cloudflare-one/connections/connect-networks/' -ForegroundColor DarkGray
Write-Host ''
Write-Host '  Ctrl+C to close the tunnel.' -ForegroundColor DarkGray

try {
    while (-not $proc.HasExited) { Start-Sleep -Seconds 1 }
} finally {
    if (-not $proc.HasExited) { Stop-Process -Id $proc.Id -Force }
    Write-Host ''
    Write-Host '  tunnel closed.' -ForegroundColor DarkGray
}
