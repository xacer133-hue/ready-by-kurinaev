# Exposes the local bridge to the internet, so a cloud-hosted Retool app can
# reach it.
#
#   powershell -ExecutionPolicy Bypass -File tools/agent-bridge/tunnel.ps1
#
# Start the bridge first (start.ps1), then run this in a second window.
# The URL changes every time the tunnel restarts — update the Retool resource.
#
# Providers, in the order this network actually tolerates them:
#   lhr         ssh reverse tunnel to localhost.run. Default. Survives here.
#   pinggy      ssh reverse tunnel to pinggy.io. Resets on this network.
#   cloudflare  cloudflared quick tunnel. Needs outbound 7844, blocked here.

[CmdletBinding()]
param(
    [int]$Port = 8787,
    [ValidateSet('auto', 'lhr', 'pinggy', 'cloudflare')]
    [string]$Provider = 'auto'
)

$ErrorActionPreference = 'Continue'
$here = Split-Path -Parent $MyInvocation.MyCommand.Path
$stateDir = Join-Path $here '.state'
$binDir = Join-Path $here 'bin'
$log = Join-Path $stateDir 'tunnel.log'
$errLog = Join-Path $stateDir 'tunnel.err.log'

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
    if ($ssh) { $Provider = 'lhr' } else { $Provider = 'cloudflare' }
}
if ($Provider -in @('lhr', 'pinggy') -and -not $ssh) {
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
if (Test-Path $errLog) { Remove-Item $errLog -Force }

$pattern = 'https://[a-z0-9.-]+\.(app\.lhr\.life|lhr\.life|lhrtunnel\.link|pinggy-free\.link|pinggy\.link|pinggy\.net|trycloudflare\.com)'

switch ($Provider) {
    'lhr' {
        # RequestTTY is what makes localhost.run print the banner — without a
        # pty it just sits there silently. stdin is not a terminal, so ssh
        # warns about that and continues, which is fine.
        $args = @(
            '-o', 'StrictHostKeyChecking=no',
            '-o', 'UserKnownHostsFile=NUL',
            '-o', 'RequestTTY=yes',
            '-o', 'ServerAliveInterval=15',
            '-o', 'ServerAliveCountMax=4',
            '-o', 'ExitOnForwardFailure=yes',
            '-R', "80:127.0.0.1:$Port",
            'nokey@localhost.run'
        )
        $proc = Start-Process -FilePath $ssh.Source -ArgumentList $args `
            -RedirectStandardOutput $log -RedirectStandardError $errLog `
            -PassThru -WindowStyle Hidden
    }
    'pinggy' {
        $args = @(
            '-o', 'StrictHostKeyChecking=no',
            '-o', 'UserKnownHostsFile=NUL',
            '-o', 'ServerAliveInterval=20',
            '-o', 'ServerAliveCountMax=3',
            '-o', 'ExitOnForwardFailure=yes',
            '-T', '-p', '443',
            "-R0:127.0.0.1:$Port",
            'a.pinggy.io'
        )
        $proc = Start-Process -FilePath $ssh.Source -ArgumentList $args `
            -RedirectStandardOutput $log -RedirectStandardError $errLog `
            -PassThru -WindowStyle Hidden
    }
    default {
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
            -RedirectStandardOutput $log -RedirectStandardError $errLog `
            -PassThru -WindowStyle Hidden
    }
}

$publicUrl = $null
$deadline = (Get-Date).AddSeconds(60)
while ((Get-Date) -lt $deadline) {
    Start-Sleep -Milliseconds 700
    foreach ($file in @($log, $errLog)) {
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
    foreach ($file in @($log, $errLog)) {
        if (Test-Path $file) {
            Write-Host ("  --- {0} ---" -f (Split-Path -Leaf $file)) -ForegroundColor DarkGray
            Get-Content $file -Tail 20 | ForEach-Object { Write-Host ("  {0}" -f $_) -ForegroundColor DarkGray }
        }
    }
    if (-not $proc.HasExited) { Stop-Process -Id $proc.Id -Force }
    Write-Host ''
    Write-Host '  If the connection was reset immediately, this network is killing' -ForegroundColor Yellow
    Write-Host '  that provider. Try another:  tunnel.ps1 -Provider lhr|pinggy|cloudflare' -ForegroundColor Yellow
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
Write-Host '  Free tunnels rotate their address and drop the connection now and' -ForegroundColor DarkGray
Write-Host '  then. For a permanent one: ngrok with a reserved domain, or a' -ForegroundColor DarkGray
Write-Host '  Cloudflare named tunnel on a network that allows port 7844.' -ForegroundColor DarkGray
Write-Host ''
Write-Host '  Ctrl+C to close the tunnel.' -ForegroundColor DarkGray

try {
    while (-not $proc.HasExited) { Start-Sleep -Seconds 1 }
} finally {
    if (-not $proc.HasExited) { Stop-Process -Id $proc.Id -Force }
    Write-Host ''
    Write-Host '  tunnel closed.' -ForegroundColor DarkGray
}
