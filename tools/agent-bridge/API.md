# Agent bridge — API

Local HTTP service that lets a remote AI (Retool) read, edit, build and commit
this repository. It runs on your machine; nothing leaves it except what the
tunnel forwards.

Repository: <https://github.com/xacer133-hue/ready-by-kurinaev>

```
base URL    http://127.0.0.1:8787
auth        Authorization: Bearer <token>
token       tools/agent-bridge/.state/token
spec        http://127.0.0.1:8787/openapi.json
mcp         http://127.0.0.1:8787/mcp
```

All paths are relative to the repository root. There is no way to address a
file outside it — `..`, absolute paths, drive letters and symlinks pointing out
of the tree are all rejected.

---

## Start

```powershell
# window 1
powershell -ExecutionPolicy Bypass -File tools/agent-bridge/start.ps1

# window 2 — only needed when the caller is not on this machine
powershell -ExecutionPolicy Bypass -File tools/agent-bridge/tunnel.ps1
```

The tunnel prints an `https://….app.lhr.life` address and the token. That
address dies when the window closes; a fresh one is issued next time.

`tunnel.ps1` defaults to a localhost.run SSH reverse tunnel. Two other providers
exist and both are worse on this network:

- `-Provider pinggy` — also SSH, but the connection is reset a few seconds in.
- `-Provider cloudflare` — needs outbound 7844, which is blocked here; fails
  with Cloudflare error 1033.

All three rotate the address on restart. For something permanent use ngrok with
a reserved domain.

---

## Files

### `GET /tree?path=.&depth=3&maxEntries=2000&sizes=1`

```bash
curl -H "Authorization: Bearer $T" "http://127.0.0.1:8787/tree?path=src/main/java/dev/dimasik/client/module&depth=1"
```

```json
{ "root": "src/main/java/...", "entries": [{ "path": "…/combat", "type": "dir" }], "truncated": false }
```

### `GET /file?path=…&startLine=&endLine=`

Returns `content`, `sha`, `totalLines`, `bytes`, `binary`. Pass the `sha` back
on write to make the write conditional. Binary files come back with
`content: null` — the bridge will not push a PNG through a JSON string.

### `PUT /file`

```bash
curl -X PUT -H "Authorization: Bearer $T" -H "Content-Type: application/json" \
  -d '{"path":"src/main/java/dev/dimasik/Thing.java","content":"package …","expectedSha":"<sha from GET>"}' \
  http://127.0.0.1:8787/file
```

Creates parent directories. Writes are atomic (temp file + rename) and the
previous version is copied to `.state/backups/` first. `409 conflict` means the
file changed since it was read.

### `POST /edit` — exact substring replace

```json
{ "path": "gradle.properties", "oldString": "-Xmx1G", "newString": "-Xmx3G", "replaceAll": false }
```

Byte-exact matching, no whitespace normalisation. Fails with the occurrence
count if the string is ambiguous, and with a hint if it is absent. This is the
one to use for AI edits — cheaper and far safer than rewriting a 900-line class.

### `DELETE /file?path=…`, `POST /move`, `POST /mkdir`

`{"from": "a.java", "to": "b.java"}`, `{"path": "dir"}`.

### `GET /search?q=…&glob=*.java&regex=1&case=0&context=2&max=100`

```json
{ "results": [{ "path": "…/ModuleManager.java", "line": 193, "text": "public class ModuleManager …" }], "count": 1 }
```

Skips `.git`, `build`, `run`, `node_modules`, binaries, and files over 2 MB.

---

## Git

| Method | Path | Body |
|---|---|---|
| GET | `/git/status` | — |
| GET | `/git/diff?path=&staged=1&stat=1` | — |
| GET | `/git/log?limit=20` | — |
| POST | `/git/commit` | `{"message":"…","paths":["…"]}` |
| POST | `/git/push` | `{"remote":"origin","branch":"main"}` |
| POST | `/git/pull` | `{"remote":"origin"}` |

`/git/commit` stages everything when `paths` is omitted. Nothing is pushed
unless you ask.

---

## Build

`POST /gradle`

```json
{ "task": "compileJava", "timeoutSec": 600 }
```

Allowed: `compileJava`, `compileClientJava`, `classes`, `processResources`,
`build`, `jar`, `remapJar`, `clean`, `test`, `runClient`, `genSources`,
`dependencies`, `tasks`, `help`. Returns `exitCode`, `ok`, `durationMs` and the
last 200 lines of output.

`POST /exec` runs an allowlisted binary (`git`, `node`, `npm`, `java`, …) with an
argument array, no shell. Disabled unless `allowExec` is true in `config.json`.

---

## MCP

The same operations are exposed as 16 MCP tools at `POST /mcp`
(Streamable HTTP, JSON-RPC 2.0, protocol 2025-06-18).

```bash
curl -X POST -H "Authorization: Bearer $T" -H "Content-Type: application/json" \
  -d '{"jsonrpc":"2.0","id":1,"method":"tools/list"}' http://127.0.0.1:8787/mcp
```

Tools: `list_tree`, `read_file`, `write_file`, `edit_file`, `delete_file`,
`move_file`, `mkdir`, `search_code`, `git_status`, `git_diff`, `git_log`,
`git_commit`, `git_push`, `git_pull`, `run_gradle`, `run_command`.

---

## Retool

**Option A — REST resource.**

1. Resources → Create new → REST API.
2. Base URL: the tunnel address, e.g. `https://xxx.trycloudflare.com`.
3. Headers: `Authorization` = `Bearer <token>`.
4. Test with a GET to `/health`.

**Option B — import the spec.** Resources → Create new → OpenAPI, paste
`https://<tunnel>/openapi.json`. Every endpoint shows up as a query with the
right parameters.

**Option C — MCP.** If the Retool AI agent supports MCP servers, point it at
`https://<tunnel>/mcp` with the bearer header. It gets tool-calling for free and
no prompt wiring is needed.

A useful first prompt for the agent:

> You are editing a Fabric Minecraft client at the repository root. Use
> `list_tree` and `search_code` to find things, `read_file` before every
> `edit_file`, `run_gradle compileJava` to verify, then `git_commit` with a real
> message. Never write outside `src/`, `build.gradle` and `gradle.properties`.

---

## When no tunnel survives — GitHub as the transport

Free tunnel providers cut the SSH session within minutes on some networks.
Cloudflare needs outbound 7844 and fails with error 1033; pinggy, serveo and
localhost.run all reset the connection under load. When that happens, stop
trying to be reachable and let GitHub carry the traffic.

```powershell
# one window, leave it running
powershell -ExecutionPolicy Bypass -File tools/agent-bridge/sync.ps1
```

`sync.ps1` polls the repository every 10 seconds:

1. `git fetch`; if the remote moved, `git pull --rebase`
2. if `HEAD` changed, run `gradlew compileJava`
3. write `.bridge/status.json`, commit it, push

The agent then works entirely through the GitHub API — Retool has that
connector built in — and never needs a port on this machine:

| the agent does | with |
|---|---|
| list and read files | `GET /repos/:owner/:repo/contents/:path` |
| write a file | `PUT /repos/:owner/:repo/contents/:path` (creates a commit) |
| check that it compiles | `GET /repos/:owner/:repo/contents/.bridge/status.json` |
| force a rebuild | write `.bridge/rebuild` |

`.bridge/status.json` looks like this:

```json
{
  "ts": "2026-12-11T11:45:12.0000000+03:00",
  "head": "3f3d9e1…",
  "task": "compileJava",
  "ok": false,
  "exitCode": 1,
  "durationS": 42,
  "errorCount": 3,
  "errors": ["…/Thing.java:41: error: cannot find symbol"],
  "outputTail": "…last 60 lines of gradle output…"
}
```

Slower than a live HTTP call — one round trip per build — but it works on any
network that can reach github.com, and it needs no open port, no token in a URL
and no third-party tunnel.

---

## Safety

- Token required on everything except `/` and `/health`.
- Rate limit 600 requests/minute.
- Writes blocked in `.git/`, `.state/`, `build/`, `run/`, `.gradle/`, `node_modules/`.
- Every write and delete copies the previous file to `.state/backups/` (last 300 kept).
- Every operation is appended to `.state/logs/bridge-YYYY-MM-DD.log`.
- `autoCommit: true` in `config.json` commits each write automatically — the
  cheapest insurance against an AI that thinks it is being helpful.
- The tunnel URL is public. Anyone with it *and* the token gets write access to
  this folder. Rotate by deleting `.state/token` and restarting.
