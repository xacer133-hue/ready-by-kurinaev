'use strict';

const http = require('http');
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');

const { Ops } = require('./lib/ops');
const { handlePayload, TOOLS } = require('./lib/mcp');
const { HttpError, safeEqual, clampInt, nowIso } = require('./lib/util');

const BRIDGE_DIR = __dirname;
const DEFAULT_ROOT = path.resolve(BRIDGE_DIR, '..', '..');
const STATE_DIR = path.join(BRIDGE_DIR, '.state');
const CONFIG_PATH = path.join(BRIDGE_DIR, 'config.json');
const TOKEN_PATH = path.join(STATE_DIR, 'token');
const LOG_DIR = path.join(STATE_DIR, 'logs');
const MAX_BODY = 20 * 1024 * 1024;

fs.mkdirSync(STATE_DIR, { recursive: true });
fs.mkdirSync(LOG_DIR, { recursive: true });

// ------------------------------------------------------------------ config

function loadConfig() {
  let file = {};
  if (fs.existsSync(CONFIG_PATH)) {
    try {
      file = JSON.parse(fs.readFileSync(CONFIG_PATH, 'utf8'));
    } catch (err) {
      console.error(`[bridge] config.json is not valid JSON: ${err.message}`);
      process.exit(1);
    }
  }

  let token = process.env.AGENT_BRIDGE_TOKEN || file.token;
  if (!token) {
    if (fs.existsSync(TOKEN_PATH)) {
      token = fs.readFileSync(TOKEN_PATH, 'utf8').trim();
    }
    if (!token) {
      token = crypto.randomBytes(32).toString('hex');
      fs.writeFileSync(TOKEN_PATH, token, { encoding: 'utf8', mode: 0o600 });
    }
  }

  return {
    root: path.resolve(file.root || DEFAULT_ROOT),
    host: file.host || '127.0.0.1',
    port: clampInt(file.port || process.env.PORT, 8787, 1, 65535),
    token,
    allowExec: file.allowExec === true,
    autoCommit: file.autoCommit === true,
    cors: file.cors !== false,
    rateLimitPerMinute: clampInt(file.rateLimitPerMinute, 600, 30, 100000),
    publicUrl: file.publicUrl || null,
  };
}

const config = loadConfig();
const ops = new Ops(config.root, { allowExec: config.allowExec });

// ------------------------------------------------------------- rate limiter

const buckets = new Map();
function rateLimited(key) {
  const now = Date.now();
  const windowMs = 60_000;
  let b = buckets.get(key);
  if (!b || now - b.start > windowMs) {
    b = { start: now, count: 0 };
    buckets.set(key, b);
  }
  b.count += 1;
  return b.count > config.rateLimitPerMinute;
}

// ------------------------------------------------------------------- logs

const logPath = path.join(LOG_DIR, `bridge-${nowIso().slice(0, 10)}.log`);
function log(entry) {
  try {
    fs.appendFileSync(logPath, JSON.stringify({ ts: nowIso(), ...entry }) + '\n');
  } catch (_) { /* logging must never break a request */ }
}

// --------------------------------------------------------------- responses

function send(res, status, body, headers = {}) {
  const payload = typeof body === 'string' || Buffer.isBuffer(body) ? body : JSON.stringify(body, null, 2);
  res.writeHead(status, {
    'Content-Type': typeof body === 'string' ? 'text/plain; charset=utf-8' : 'application/json; charset=utf-8',
    'Cache-Control': 'no-store',
    ...(config.cors ? {
      'Access-Control-Allow-Origin': '*',
      'Access-Control-Allow-Headers': 'Authorization, Content-Type, X-Bridge-Token, Mcp-Session-Id, Accept',
      'Access-Control-Allow-Methods': 'GET, POST, PUT, DELETE, OPTIONS',
      'Access-Control-Expose-Headers': 'Mcp-Session-Id',
    } : {}),
    ...headers,
  });
  res.end(payload);
}

function readBody(req) {
  return new Promise((resolve, reject) => {
    const chunks = [];
    let size = 0;
    req.on('data', (chunk) => {
      size += chunk.length;
      if (size > MAX_BODY) {
        reject(new HttpError(413, 'payload_too_large', `request body over ${MAX_BODY} bytes`));
        req.destroy();
        return;
      }
      chunks.push(chunk);
    });
    req.on('end', () => {
      if (!chunks.length) return resolve({});
      const raw = Buffer.concat(chunks).toString('utf8');
      try {
        resolve(JSON.parse(raw));
      } catch (err) {
        reject(new HttpError(400, 'invalid_json', `body is not valid JSON: ${err.message}`));
      }
    });
    req.on('error', reject);
  });
}

function authorized(req, url) {
  const header = req.headers.authorization || '';
  const bearer = header.toLowerCase().startsWith('bearer ') ? header.slice(7).trim() : '';
  const alt = req.headers['x-bridge-token'];
  const qs = url.searchParams.get('token');
  return safeEqual(bearer, config.token) || safeEqual(alt, config.token) || safeEqual(qs, config.token);
}

// ------------------------------------------------------------------ routes

const sessions = new Map();

async function route(req, res, url) {
  const { pathname } = url;
  const method = req.method;

  if (method === 'OPTIONS') return send(res, 204, '');

  if (pathname === '/' && method === 'GET') {
    return send(res, 200, landingPage(), { 'Content-Type': 'text/html; charset=utf-8' });
  }

  if (pathname === '/health') {
    const status = ops.gitStatus();
    return send(res, 200, {
      ok: true,
      root: ops.sandbox.root,
      branch: status.branch,
      dirty: status.changed,
      allowExec: config.allowExec,
      autoCommit: config.autoCommit,
      tools: TOOLS.length,
      time: nowIso(),
    });
  }

  if (pathname === '/openapi.json' && method === 'GET') {
    return send(res, 200, openapi(url));
  }

  if (!authorized(req, url)) {
    return send(res, 401, { error: 'unauthorized', message: 'send Authorization: Bearer <token> — the token is in tools/agent-bridge/.state/token' });
  }

  if (rateLimited(config.token)) {
    return send(res, 429, { error: 'rate_limited', message: `over ${config.rateLimitPerMinute} requests per minute` });
  }

  // ---- MCP over HTTP
  if (pathname === '/mcp') {
    if (method === 'GET') {
      return send(res, 405, { error: 'method_not_allowed', message: 'this server does not offer an SSE stream; POST JSON-RPC to /mcp' }, { Allow: 'POST' });
    }
    if (method === 'DELETE') {
      const id = req.headers['mcp-session-id'];
      if (id) sessions.delete(id);
      return send(res, 200, { ok: true });
    }
    if (method !== 'POST') return send(res, 405, { error: 'method_not_allowed' }, { Allow: 'POST' });

    const raw = await readRaw(req);
    let payload;
    try {
      payload = JSON.parse(raw);
    } catch (err) {
      return send(res, 400, { jsonrpc: '2.0', id: null, error: { code: -32700, message: 'parse error' } });
    }

    const sessionHeader = req.headers['mcp-session-id'];
    let session = sessionHeader ? sessions.get(sessionHeader) : null;
    const fresh = !session;
    if (!session) {
      session = { id: crypto.randomUUID(), initialized: false, created: Date.now() };
      sessions.set(session.id, session);
    }

    const out = await handlePayload(ops, payload, session);
    if (out.body === null) {
      return send(res, 202, '', { 'Mcp-Session-Id': session.id });
    }
    const headers = { 'Mcp-Session-Id': session.id };
    if (fresh && session.initialized) headers['Mcp-Session-Id'] = session.id;
    return send(res, 200, out.body, headers);
  }

  // ---- filesystem
  if (pathname === '/tree' && method === 'GET') {
    return send(res, 200, await ops.listTree({
      path: url.searchParams.get('path') || '.',
      depth: url.searchParams.get('depth') || undefined,
      maxEntries: url.searchParams.get('maxEntries') || undefined,
      includeSizes: url.searchParams.get('sizes') === '1',
    }));
  }

  if (pathname === '/file' && method === 'GET') {
    return send(res, 200, await ops.readFile({
      path: url.searchParams.get('path'),
      startLine: url.searchParams.get('startLine') || undefined,
      endLine: url.searchParams.get('endLine') || undefined,
    }));
  }

  if (pathname === '/file' && (method === 'PUT' || method === 'POST')) {
    const body = await readBody(req);
    const result = await ops.writeFile(body);
    await maybeAutoCommit(`bridge: update ${result.path}`);
    return send(res, result.created ? 201 : 200, result);
  }

  if (pathname === '/file' && method === 'DELETE') {
    const target = url.searchParams.get('path');
    const result = await ops.deleteFile({ path: target });
    await maybeAutoCommit(`bridge: delete ${result.path}`);
    return send(res, 200, result);
  }

  if (pathname === '/edit' && method === 'POST') {
    const result = await ops.editFile(await readBody(req));
    await maybeAutoCommit(`bridge: edit ${result.path}`);
    return send(res, 200, result);
  }

  if (pathname === '/mkdir' && method === 'POST') {
    return send(res, 200, await ops.mkdir(await readBody(req)));
  }

  if (pathname === '/move' && method === 'POST') {
    const result = await ops.moveFile(await readBody(req));
    await maybeAutoCommit(`bridge: move ${result.from} -> ${result.to}`);
    return send(res, 200, result);
  }

  if (pathname === '/search' && method === 'GET') {
    return send(res, 200, await ops.searchCode({
      query: url.searchParams.get('q') || url.searchParams.get('query'),
      glob: url.searchParams.get('glob') || undefined,
      maxResults: url.searchParams.get('max') || undefined,
      regex: url.searchParams.get('regex') === '1',
      caseSensitive: url.searchParams.get('case') !== '0',
      contextLines: url.searchParams.get('context') || 0,
    }));
  }

  // ---- git
  if (pathname === '/git/status' && method === 'GET') return send(res, 200, ops.gitStatus());
  if (pathname === '/git/diff' && method === 'GET') {
    return send(res, 200, ops.gitDiff({
      path: url.searchParams.get('path') || undefined,
      staged: url.searchParams.get('staged') === '1',
      statOnly: url.searchParams.get('stat') === '1',
    }));
  }
  if (pathname === '/git/log' && method === 'GET') {
    return send(res, 200, ops.gitLog({ limit: url.searchParams.get('limit') || undefined }));
  }
  if (pathname === '/git/commit' && method === 'POST') {
    return send(res, 200, ops.gitCommit(await readBody(req)));
  }
  if (pathname === '/git/push' && method === 'POST') {
    return send(res, 200, ops.gitPush(await readBody(req)));
  }
  if (pathname === '/git/pull' && method === 'POST') {
    return send(res, 200, ops.gitPull(await readBody(req)));
  }

  // ---- build
  if (pathname === '/gradle' && method === 'POST') {
    return send(res, 200, ops.runGradle(await readBody(req)));
  }
  if (pathname === '/exec' && method === 'POST') {
    return send(res, 200, ops.runCommand(await readBody(req)));
  }

  return send(res, 404, { error: 'not_found', message: `no route for ${method} ${pathname}`, see: '/openapi.json' });
}

function readRaw(req) {
  return new Promise((resolve, reject) => {
    const chunks = [];
    let size = 0;
    req.on('data', (c) => {
      size += c.length;
      if (size > MAX_BODY) {
        reject(new HttpError(413, 'payload_too_large', 'body too large'));
        req.destroy();
        return;
      }
      chunks.push(c);
    });
    req.on('end', () => resolve(Buffer.concat(chunks).toString('utf8')));
    req.on('error', reject);
  });
}

async function maybeAutoCommit(message) {
  if (!config.autoCommit) return;
  try {
    ops.gitCommit({ message, all: true });
  } catch (_) { /* auto-commit must not fail the write */ }
}

// ---------------------------------------------------------------- openapi

function openapi(url) {
  const base = config.publicUrl || `${url.protocol}//${url.host}`;
  const body = (schema) => ({ required: true, content: { 'application/json': { schema } } });
  const json = (schema, description) => ({ description, content: { 'application/json': { schema } } });
  const q = (name, type, description) => ({ name, in: 'query', required: false, description, schema: { type } });

  return {
    openapi: '3.0.3',
    info: {
      title: 'ready-agent-bridge',
      version: '1.0.0',
      description: 'Local filesystem, git and Gradle bridge for the ready-by-kurinaev repository. Every request needs a bearer token.',
    },
    servers: [{ url: base }],
    security: [{ bearerAuth: [] }],
    components: {
      securitySchemes: { bearerAuth: { type: 'http', scheme: 'bearer' } },
      schemas: {
        FileRef: { type: 'object', properties: { path: { type: 'string' }, content: { type: 'string' }, expectedSha: { type: 'string' } } },
        EditRequest: { type: 'object', properties: { path: { type: 'string' }, oldString: { type: 'string' }, newString: { type: 'string' }, replaceAll: { type: 'boolean' } }, required: ['path', 'oldString', 'newString'] },
      },
    },
    paths: {
      '/health': { get: { summary: 'Liveness, branch and dirty count', responses: { 200: json({ type: 'object' }, 'ok') } } },
      '/tree': { get: { summary: 'List a directory tree', parameters: [q('path', 'string', 'default "."'), q('depth', 'integer', 'default 3'), q('maxEntries', 'integer', 'default 2000'), q('sizes', 'string', '"1" to include byte sizes')], responses: { 200: json({ type: 'object' }, 'entries') } } },
      '/file': {
        get: { summary: 'Read a text file', parameters: [q('path', 'string', 'file path'), q('startLine', 'integer', ''), q('endLine', 'integer', '')], responses: { 200: json({ type: 'object' }, 'file with sha and content') } },
        put: { summary: 'Create or overwrite a file', requestBody: body({ $ref: '#/components/schemas/FileRef' }), responses: { 200: json({ type: 'object' }, 'written') } },
        delete: { summary: 'Delete a file', parameters: [q('path', 'string', 'file path')], responses: { 200: json({ type: 'object' }, 'deleted') } },
      },
      '/edit': { post: { summary: 'Exact-substring replace inside a file', requestBody: body({ $ref: '#/components/schemas/EditRequest' }), responses: { 200: json({ type: 'object' }, 'edited') } } },
      '/mkdir': { post: { summary: 'Create a directory', requestBody: body({ type: 'object', properties: { path: { type: 'string' } }, required: ['path'] }), responses: { 200: json({ type: 'object' }, 'created') } } },
      '/move': { post: { summary: 'Move or rename a file', requestBody: body({ type: 'object', properties: { from: { type: 'string' }, to: { type: 'string' } }, required: ['from', 'to'] }), responses: { 200: json({ type: 'object' }, 'moved') } } },
      '/search': { get: { summary: 'Search file contents', parameters: [q('q', 'string', 'literal or regex'), q('glob', 'string', 'e.g. *.java'), q('regex', 'string', '"1"'), q('case', 'string', '"0" for insensitive'), q('context', 'integer', 'context lines'), q('max', 'integer', 'default 100')], responses: { 200: json({ type: 'object' }, 'matches') } } },
      '/git/status': { get: { summary: 'Working tree status', responses: { 200: json({ type: 'object' }, 'status') } } },
      '/git/diff': { get: { summary: 'Working tree diff', parameters: [q('path', 'string', ''), q('staged', 'string', '"1"'), q('stat', 'string', '"1"')], responses: { 200: json({ type: 'object' }, 'diff') } } },
      '/git/log': { get: { summary: 'Recent commits', parameters: [q('limit', 'integer', 'default 20')], responses: { 200: json({ type: 'object' }, 'commits') } } },
      '/git/commit': { post: { summary: 'Stage and commit', requestBody: body({ type: 'object', properties: { message: { type: 'string' }, paths: { type: 'array', items: { type: 'string' } } }, required: ['message'] }), responses: { 200: json({ type: 'object' }, 'commit') } } },
      '/git/push': { post: { summary: 'Push to origin', requestBody: body({ type: 'object', properties: { remote: { type: 'string' }, branch: { type: 'string' } } }), responses: { 200: json({ type: 'object' }, 'push result') } } },
      '/git/pull': { post: { summary: 'Pull from origin', requestBody: body({ type: 'object', properties: { remote: { type: 'string' }, branch: { type: 'string' } } }), responses: { 200: json({ type: 'object' }, 'pull result') } } },
      '/gradle': { post: { summary: 'Run an allowlisted Gradle task', requestBody: body({ type: 'object', properties: { task: { type: 'string' }, timeoutSec: { type: 'integer' } }, required: ['task'] }), responses: { 200: json({ type: 'object' }, 'build output tail') } } },
      '/exec': { post: { summary: 'Run an allowlisted binary (disabled by default)', requestBody: body({ type: 'object', properties: { command: { type: 'string' }, args: { type: 'array', items: { type: 'string' } }, cwd: { type: 'string' }, timeoutSec: { type: 'integer' } }, required: ['command'] }), responses: { 200: json({ type: 'object' }, 'output') } } },
      '/mcp': { post: { summary: 'MCP JSON-RPC endpoint (Streamable HTTP)', requestBody: body({ type: 'object' }), responses: { 200: json({ type: 'object' }, 'json-rpc response') } } },
    },
  };
}

// ----------------------------------------------------------------- landing

function landingPage() {
  const masked = config.token.slice(0, 8) + '…' + config.token.slice(-4);
  const rows = [
    ['GET', '/health', 'alive, branch, dirty count'],
    ['GET', '/tree?path=&depth=', 'list files'],
    ['GET', '/file?path=', 'read file'],
    ['PUT', '/file', 'write file {path, content}'],
    ['POST', '/edit', 'exact replace {path, oldString, newString}'],
    ['GET', '/search?q=', 'search contents'],
    ['GET', '/git/status', 'branch + changed files'],
    ['GET', '/git/diff', 'diff'],
    ['POST', '/git/commit', '{message}'],
    ['POST', '/git/push', 'push to origin'],
    ['POST', '/gradle', '{task: "compileJava"}'],
    ['POST', '/mcp', 'MCP JSON-RPC for AI agents'],
    ['GET', '/openapi.json', 'import into Retool as a resource'],
  ];
  const table = rows.map(([m, p, d]) => `<tr><td class="m">${m}</td><td><code>${p}</code></td><td class="d">${d}</td></tr>`).join('');
  return `<!doctype html><html><head><meta charset="utf-8"><title>agent bridge</title>
<style>
:root{color-scheme:dark}
body{background:#101214;color:#d6dbdf;font:14px/1.5 ui-monospace,Consolas,monospace;margin:0;padding:40px}
h1{font-size:16px;font-weight:600;letter-spacing:.04em;text-transform:uppercase;color:#8b949e;margin:0 0 24px}
code{color:#79c0ff}
table{border-collapse:collapse;width:100%;max-width:900px}
td{padding:6px 12px 6px 0;border-bottom:1px solid #1d2125;vertical-align:top}
.m{color:#7ee787;width:60px}
.d{color:#8b949e}
.kv{margin:0 0 28px}
.kv div{margin:2px 0}
.b{color:#d2a8ff}
</style></head><body>
<h1>ready · agent bridge</h1>
<div class="kv">
<div>root &nbsp;<span class="b">${ops.sandbox.root}</span></div>
<div>token <span class="b">${masked}</span> &nbsp;<span class="d">full value in tools/agent-bridge/.state/token</span></div>
<div>exec &nbsp;<span class="b">${config.allowExec ? 'enabled' : 'disabled'}</span> &nbsp;·&nbsp; auto-commit <span class="b">${config.autoCommit ? 'on' : 'off'}</span></div>
</div>
<table>${table}</table>
</body></html>`;
}

// ------------------------------------------------------------------ server

const server = http.createServer((req, res) => {
  const started = Date.now();
  const host = req.headers.host || `${config.host}:${config.port}`;
  let url;
  try {
    url = new URL(req.url, `http://${host}`);
  } catch (_) {
    return send(res, 400, { error: 'bad_url' });
  }

  route(req, res, url)
    .catch((err) => {
      const status = err instanceof HttpError ? err.status : 500;
      const payload = err instanceof HttpError
        ? { error: err.code, message: err.message, ...(err.extra || {}) }
        : { error: 'internal_error', message: err.message };
      if (status >= 500) console.error('[bridge]', err);
      if (!res.headersSent) send(res, status, payload);
    })
    .finally(() => {
      log({ method: req.method, path: url.pathname, status: res.statusCode, ms: Date.now() - started });
    });
});

server.keepAliveTimeout = 65_000;
server.headersTimeout = 70_000;

server.listen(config.port, config.host, () => {
  const line = '─'.repeat(64);
  console.log(line);
  console.log('  ready · agent bridge');
  console.log(line);
  console.log(`  root      ${ops.sandbox.root}`);
  console.log(`  listen    http://${config.host}:${config.port}`);
  console.log(`  token     ${config.token}`);
  console.log(`  exec      ${config.allowExec ? 'enabled' : 'disabled'}`);
  console.log(`  mcp       http://${config.host}:${config.port}/mcp`);
  console.log(`  openapi   http://${config.host}:${config.port}/openapi.json`);
  console.log(line);
  console.log('  For Retool, expose this port with:  powershell -File tools/agent-bridge/tunnel.ps1');
  console.log(line);
});

process.on('SIGINT', () => {
  console.log('\n[bridge] shutting down');
  server.close(() => process.exit(0));
  setTimeout(() => process.exit(0), 2000);
});
