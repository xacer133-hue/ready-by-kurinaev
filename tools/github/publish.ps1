# Creates the GitHub repository and pushes the current branch to it.
#
#   $env:GITHUB_TOKEN = 'ghp_...'          # classic PAT with the 'repo' scope
#   powershell -ExecutionPolicy Bypass -File tools/github/publish.ps1
#
# Or pass it directly:
#   powershell -File tools/github/publish.ps1 -Token ghp_... -Private
#
# The token is used once for the push and then handed to the git credential
# helper (Windows Credential Manager), so it is never written into .git/config
# and never ends up in a commit.

[CmdletBinding()]
param(
    [string]$Token = $env:GITHUB_TOKEN,
    [string]$Owner,
    [string]$Repo = 'ready-by-kurinaev',
    [string]$Description = 'Fabric client for Minecraft 26.2 — recovered sources, with a local agent bridge for AI editing.',
    [switch]$Private,
    [switch]$Force
)

$ErrorActionPreference = 'Stop'
[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12

$here = Split-Path -Parent $MyInvocation.MyCommand.Path
$root = (Resolve-Path (Join-Path $here '..\..')).Path
Set-Location $root

function Fail($msg) {
    Write-Host ''
    Write-Host ("  {0}" -f $msg) -ForegroundColor Red
    Write-Host ''
    exit 1
}

function ApiHeaders {
    @{
        Authorization          = "Bearer $Token"
        Accept                 = 'application/vnd.github+json'
        'X-GitHub-Api-Version' = '2022-11-28'
        'User-Agent'           = 'ready-agent-bridge'
    }
}

Write-Host ''
Write-Host '  ready / publish to github' -ForegroundColor Cyan
Write-Host ('  ' + ('-' * 52))

# --- preflight --------------------------------------------------------------
if (-not (Test-Path (Join-Path $root '.git'))) { Fail 'this folder is not a git repository yet.' }

$branch = (& git rev-parse --abbrev-ref HEAD).Trim()
if ($LASTEXITCODE -ne 0) { Fail 'could not read the current branch.' }
$dirty = (& git status --porcelain)
if ($dirty) {
    Write-Host '  working tree is dirty — commit first, or these changes stay local.' -ForegroundColor Yellow
}

if (-not $Token) {
    Fail @'
no GitHub token. Create one at https://github.com/settings/tokens
  - classic token, scope: repo
  - then:  $env:GITHUB_TOKEN = 'ghp_...'  and run this script again
'@
}

# --- who am I ---------------------------------------------------------------
try {
    $me = Invoke-RestMethod -Uri 'https://api.github.com/user' -Headers (ApiHeaders) -Method Get
} catch {
    $code = $null
    if ($_.Exception.Response) { $code = [int]$_.Exception.Response.StatusCode }
    if ($code -eq 401) { Fail 'the token was rejected (401). Check that it is valid and not expired.' }
    Fail ("could not reach the GitHub API: {0}" -f $_.Exception.Message)
}
if (-not $Owner) { $Owner = $me.login }
Write-Host ("  account   {0}" -f $me.login)
Write-Host ("  repo      {0}/{1}" -f $Owner, $Repo)

# --- create the repository --------------------------------------------------
$exists = $false
try {
    $null = Invoke-RestMethod -Uri ("https://api.github.com/repos/{0}/{1}" -f $Owner, $Repo) -Headers (ApiHeaders) -Method Get
    $exists = $true
} catch {
    $code = $null
    if ($_.Exception.Response) { $code = [int]$_.Exception.Response.StatusCode }
    if ($code -ne 404) { Fail ("could not check whether the repository exists ({0}): {1}" -f $code, $_.Exception.Message) }
}

if ($exists) {
    Write-Host '  repo already exists, reusing it.' -ForegroundColor DarkGray
} else {
    $payload = @{
        name        = $Repo
        description = $Description
        private     = [bool]$Private
        has_issues  = $true
        has_wiki    = $false
        auto_init   = $false
    } | ConvertTo-Json

    try {
        $created = Invoke-RestMethod -Uri 'https://api.github.com/user/repos' -Headers (ApiHeaders) -Method Post -Body $payload -ContentType 'application/json'
        Write-Host ("  created   {0}" -f $created.html_url) -ForegroundColor Green
    } catch {
        Fail ("could not create the repository: {0}" -f $_.Exception.Message)
    }
}

$remoteUrl = "https://github.com/$Owner/$Repo.git"

# --- remote -----------------------------------------------------------------
& git remote remove origin 2>$null | Out-Null
& git remote add origin $remoteUrl
Write-Host ("  remote    {0}" -f $remoteUrl)

# --- push -------------------------------------------------------------------
Write-Host ''
Write-Host ("  pushing {0} ({1})..." -f $branch, $remoteUrl) -ForegroundColor DarkGray
Write-Host '  first push uploads the whole tree, it can take a few minutes.' -ForegroundColor DarkGray
Write-Host ''

$pushUrl = "https://x-access-token:$Token@github.com/$Owner/$Repo.git"
$pushArgs = @('push')
if ($Force) { $pushArgs += '--force' }
$pushArgs += @($pushUrl, "${branch}:refs/heads/$branch")

& git @pushArgs
if ($LASTEXITCODE -ne 0) {
    Write-Host ''
    Write-Host '  push failed.' -ForegroundColor Red
    Write-Host '  If the remote already has commits (auto-created README, etc.), re-run with -Force.' -ForegroundColor Yellow
    Write-Host '  If it is an auth error, the token needs the "repo" scope.' -ForegroundColor Yellow
    exit 1
}

# --- link the local branch to origin ---------------------------------------
& git fetch origin --quiet 2>$null
& git branch --set-upstream-to="origin/$branch" $branch 2>$null | Out-Null

# --- remember the credential so later pushes just work ----------------------
$credInput = "protocol=https`nhost=github.com`nusername=x-access-token`npassword=$Token`n`n"
$credInput | & git credential approve
if ($LASTEXITCODE -eq 0) {
    Write-Host '  credential stored in the git credential helper.' -ForegroundColor DarkGray
}

# --- verify -----------------------------------------------------------------
$info = Invoke-RestMethod -Uri ("https://api.github.com/repos/{0}/{1}" -f $Owner, $Repo) -Headers (ApiHeaders) -Method Get

Write-Host ''
Write-Host '  done.' -ForegroundColor Green
Write-Host ("  {0}" -f $info.html_url) -ForegroundColor White
Write-Host ("  visibility {0}   branch {1}   size {2} KB" -f $info.visibility, $branch, $info.size)
Write-Host ''
Write-Host '  Clone it elsewhere with:' -ForegroundColor DarkGray
Write-Host ("  git clone {0}" -f $remoteUrl) -ForegroundColor DarkGray
Write-Host ''
