# Starts the local agent bridge.
#
#   powershell -ExecutionPolicy Bypass -File tools/agent-bridge/start.ps1
#
# Leave the window open. The bridge only lives while this process runs.

[CmdletBinding()]
param(
    [int]$Port = 8787
)

$ErrorActionPreference = 'Stop'
$here = Split-Path -Parent $MyInvocation.MyCommand.Path
$repo = (Resolve-Path (Join-Path $here '..\..')).Path

Write-Host ''
Write-Host '  ready / agent bridge' -ForegroundColor Cyan
Write-Host ('  ' + ('-' * 52))

# --- node -------------------------------------------------------------------
$node = Get-Command node -ErrorAction SilentlyContinue
if (-not $node) {
    Write-Host '  node is not on PATH. Install Node 18+ and try again.' -ForegroundColor Red
    exit 1
}
$version = (& node --version).TrimStart('v')
Write-Host ("  node      {0}" -f $version)

# --- port already taken? ----------------------------------------------------
$busy = Get-NetTCPConnection -LocalPort $Port -State Listen -ErrorAction SilentlyContinue
if ($busy) {
    $owner = (Get-Process -Id $busy[0].OwningProcess -ErrorAction SilentlyContinue).ProcessName
    Write-Host ("  port {0} is already in use by '{1}'." -f $Port, $owner) -ForegroundColor Yellow
    Write-Host '  Stop that process, or pass -Port <other>.' -ForegroundColor Yellow
    exit 1
}

# --- config -----------------------------------------------------------------
$configPath = Join-Path $here 'config.json'
if (-not (Test-Path $configPath)) {
    @{ port = $Port; allowExec = $false; autoCommit = $false } |
        ConvertTo-Json |
        Set-Content -Path $configPath -Encoding utf8
    Write-Host ("  config    created {0}" -f $configPath)
} else {
    Write-Host ("  config    {0}" -f $configPath)
}

$stateDir = Join-Path $here '.state'
New-Item -ItemType Directory -Force -Path $stateDir | Out-Null

Write-Host ("  root      {0}" -f $repo)
Write-Host ''
Write-Host '  Ctrl+C to stop.' -ForegroundColor DarkGray
Write-Host ''

Set-Location $repo
& node (Join-Path $here 'server.js')
