'use strict';

const { HttpError } = require('./util');

const SERVER_INFO = { name: 'ready-agent-bridge', version: '1.0.0' };
const SUPPORTED_VERSIONS = ['2025-06-18', '2025-03-26', '2024-11-05'];

const TOOLS = [
  {
    name: 'list_tree',
    description: 'List files and directories under a path in the repository. Use this first to orient yourself in the codebase.',
    inputSchema: {
      type: 'object',
      properties: {
        path: { type: 'string', description: 'Directory relative to the repo root. Default "."' },
        depth: { type: 'integer', description: 'How deep to recurse (0-12). Default 3.' },
        maxEntries: { type: 'integer', description: 'Cap on returned entries. Default 2000.' },
        includeSizes: { type: 'boolean', description: 'Include byte size per file.' },
      },
    },
  },
  {
    name: 'read_file',
    description: 'Read a UTF-8 text file. Returns the sha256 of the file — pass it back as expectedSha when writing to avoid clobbering concurrent edits.',
    inputSchema: {
      type: 'object',
      properties: {
        path: { type: 'string', description: 'File path relative to the repo root.' },
        startLine: { type: 'integer', description: '1-based first line to return.' },
        endLine: { type: 'integer', description: '1-based last line to return (inclusive).' },
      },
      required: ['path'],
    },
  },
  {
    name: 'write_file',
    description: 'Create or overwrite a whole file. Prefer edit_file for small changes to existing files. Creates parent directories.',
    inputSchema: {
      type: 'object',
      properties: {
        path: { type: 'string', description: 'File path relative to the repo root.' },
        content: { type: 'string', description: 'Full new file contents (UTF-8).' },
        expectedSha: { type: 'string', description: 'Optional sha256 from read_file. Write is rejected if the file changed.' },
      },
      required: ['path', 'content'],
    },
  },
  {
    name: 'edit_file',
    description: 'Replace an exact substring in a file. oldString must match byte-for-byte including indentation. Returns the number of replacements.',
    inputSchema: {
      type: 'object',
      properties: {
        path: { type: 'string', description: 'File path relative to the repo root.' },
        oldString: { type: 'string', description: 'Exact text to replace.' },
        newString: { type: 'string', description: 'Replacement text.' },
        replaceAll: { type: 'boolean', description: 'Replace every occurrence instead of failing on ambiguity.' },
      },
      required: ['path', 'oldString', 'newString'],
    },
  },
  {
    name: 'delete_file',
    description: 'Delete a single file. A copy is kept in the bridge backup directory.',
    inputSchema: {
      type: 'object',
      properties: { path: { type: 'string', description: 'File path relative to the repo root.' } },
      required: ['path'],
    },
  },
  {
    name: 'move_file',
    description: 'Move or rename a file.',
    inputSchema: {
      type: 'object',
      properties: {
        from: { type: 'string', description: 'Existing path.' },
        to: { type: 'string', description: 'New path, must not exist.' },
      },
      required: ['from', 'to'],
    },
  },
  {
    name: 'mkdir',
    description: 'Create a directory (recursive).',
    inputSchema: {
      type: 'object',
      properties: { path: { type: 'string', description: 'Directory path relative to the repo root.' } },
      required: ['path'],
    },
  },
  {
    name: 'search_code',
    description: 'Search file contents across the repository. Returns path, line number and matched text. Skips binaries, .git, build and run directories.',
    inputSchema: {
      type: 'object',
      properties: {
        query: { type: 'string', description: 'Literal text, or a regular expression when regex is true.' },
        glob: { type: 'string', description: 'Optional filename filter, e.g. "*.java" or "src/**/module/*.java".' },
        maxResults: { type: 'integer', description: 'Default 100, max 1000.' },
        regex: { type: 'boolean', description: 'Treat query as a JS regular expression.' },
        caseSensitive: { type: 'boolean', description: 'Default true.' },
        contextLines: { type: 'integer', description: 'Lines of surrounding context to include.' },
      },
      required: ['query'],
    },
  },
  {
    name: 'git_status',
    description: 'Branch, and the list of added/modified/deleted files in the working tree.',
    inputSchema: { type: 'object', properties: {} },
  },
  {
    name: 'git_diff',
    description: 'Show the current diff. Use this to review what changed before committing.',
    inputSchema: {
      type: 'object',
      properties: {
        path: { type: 'string', description: 'Limit the diff to one path.' },
        staged: { type: 'boolean', description: 'Show the staged diff instead of the working tree.' },
        statOnly: { type: 'boolean', description: 'Return only the diffstat.' },
      },
    },
  },
  {
    name: 'git_log',
    description: 'Recent commits, newest first.',
    inputSchema: {
      type: 'object',
      properties: { limit: { type: 'integer', description: 'Default 20, max 200.' } },
    },
  },
  {
    name: 'git_commit',
    description: 'Stage changes and commit them. Write a message in the imperative mood that says what changed and why.',
    inputSchema: {
      type: 'object',
      properties: {
        message: { type: 'string', description: 'Commit message.' },
        paths: { type: 'array', items: { type: 'string' }, description: 'Optional explicit list of paths to stage. Defaults to everything.' },
      },
      required: ['message'],
    },
  },
  {
    name: 'git_push',
    description: 'Push the current branch to origin.',
    inputSchema: {
      type: 'object',
      properties: {
        remote: { type: 'string', description: 'Default "origin".' },
        branch: { type: 'string', description: 'Default: current branch.' },
      },
    },
  },
  {
    name: 'git_pull',
    description: 'Pull from origin into the working tree.',
    inputSchema: {
      type: 'object',
      properties: {
        remote: { type: 'string', description: 'Default "origin".' },
        branch: { type: 'string', description: 'Default: current branch.' },
      },
    },
  },
  {
    name: 'run_gradle',
    description: 'Run a Gradle task and return the tail of the output. Use compileJava to check that edits compile.',
    inputSchema: {
      type: 'object',
      properties: {
        task: {
          type: 'string',
          description: 'One of: compileJava, classes, processResources, build, jar, remapJar, clean, test, runClient, genSources, dependencies, tasks, help.',
        },
        timeoutSec: { type: 'integer', description: 'Default 600, max 1800.' },
      },
      required: ['task'],
    },
  },
  {
    name: 'run_command',
    description: 'Run an allowlisted local binary with explicit arguments (no shell). Disabled unless "allowExec": true in the bridge config.',
    inputSchema: {
      type: 'object',
      properties: {
        command: { type: 'string', description: 'One of: git, node, npm, npx, java, javac, python, py, gradlew.bat.' },
        args: { type: 'array', items: { type: 'string' }, description: 'Argument list.' },
        cwd: { type: 'string', description: 'Working directory relative to the repo root.' },
        timeoutSec: { type: 'integer', description: 'Default 120, max 1800.' },
      },
      required: ['command'],
    },
  },
];

const HANDLERS = {
  list_tree: (ops, a) => ops.listTree(a),
  read_file: (ops, a) => ops.readFile(a),
  write_file: (ops, a) => ops.writeFile(a),
  edit_file: (ops, a) => ops.editFile(a),
  delete_file: (ops, a) => ops.deleteFile(a),
  move_file: (ops, a) => ops.moveFile(a),
  mkdir: (ops, a) => ops.mkdir(a),
  search_code: (ops, a) => ops.searchCode(a),
  git_status: (ops) => ops.gitStatus(),
  git_diff: (ops, a) => ops.gitDiff(a),
  git_log: (ops, a) => ops.gitLog(a),
  git_commit: (ops, a) => ops.gitCommit(a),
  git_push: (ops, a) => ops.gitPush(a),
  git_pull: (ops, a) => ops.gitPull(a),
  run_gradle: (ops, a) => ops.runGradle(a),
  run_command: (ops, a) => ops.runCommand(a),
};

const JSONRPC_PARSE_ERROR = -32700;
const JSONRPC_INVALID_REQUEST = -32600;
const JSONRPC_METHOD_NOT_FOUND = -32601;
const JSONRPC_INVALID_PARAMS = -32602;
const JSONRPC_INTERNAL = -32603;

function rpcError(id, code, message, data) {
  return { jsonrpc: '2.0', id: id === undefined ? null : id, error: { code, message, ...(data ? { data } : {}) } };
}

function rpcResult(id, result) {
  return { jsonrpc: '2.0', id, result };
}

/**
 * Handles one JSON-RPC message. Returns { body, sessionId } — body may be null
 * for notifications, which the HTTP layer turns into 202 Accepted.
 */
async function handleMessage(ops, msg, session) {
  if (!msg || typeof msg !== 'object' || msg.jsonrpc !== '2.0') {
    return { body: rpcError(msg && msg.id, JSONRPC_INVALID_REQUEST, 'expected a JSON-RPC 2.0 message') };
  }

  const isNotification = msg.id === undefined || msg.id === null;
  const { method } = msg;

  if (method === 'initialize') {
    const requested = msg.params && msg.params.protocolVersion;
    const protocolVersion = SUPPORTED_VERSIONS.includes(requested) ? requested : SUPPORTED_VERSIONS[0];
    session.initialized = true;
    return {
      body: rpcResult(msg.id, {
        protocolVersion,
        capabilities: { tools: { listChanged: false } },
        serverInfo: SERVER_INFO,
        instructions:
          'Local bridge to a Fabric Minecraft client repository (ready-by-kurinaev, MC 26.2, Java 25). ' +
          'Paths are relative to the repository root. Read before you write, run run_gradle compileJava after changing Java, ' +
          'and commit with a real message.',
      }),
      sessionId: session.id,
    };
  }

  if (method === 'notifications/initialized' || (isNotification && method === 'initialized')) {
    return { body: null };
  }

  if (method === 'ping') return { body: rpcResult(msg.id, {}) };

  if (method === 'tools/list') {
    return { body: rpcResult(msg.id, { tools: TOOLS }) };
  }

  if (method === 'tools/call') {
    const params = msg.params || {};
    const name = params.name;
    const handler = HANDLERS[name];
    if (!handler) return { body: rpcError(msg.id, JSONRPC_INVALID_PARAMS, `unknown tool: ${name}`) };
    try {
      const result = await handler(ops, params.arguments || {});
      return {
        body: rpcResult(msg.id, {
          content: [{ type: 'text', text: JSON.stringify(result, null, 2) }],
          isError: false,
        }),
      };
    } catch (err) {
      const isHttp = err instanceof HttpError;
      const text = isHttp ? `${err.code}: ${err.message}` : `internal_error: ${err.message}`;
      return {
        body: rpcResult(msg.id, {
          content: [{ type: 'text', text }],
          isError: true,
          ...(isHttp && err.extra ? { _meta: err.extra } : {}),
        }),
      };
    }
  }

  if (method === 'resources/list') return { body: rpcResult(msg.id, { resources: [] }) };
  if (method === 'prompts/list') return { body: rpcResult(msg.id, { prompts: [] }) };

  if (isNotification) return { body: null };
  return { body: rpcError(msg.id, JSONRPC_METHOD_NOT_FOUND, `method not found: ${method}`) };
}

async function handlePayload(ops, payload, session) {
  if (Array.isArray(payload)) {
    if (payload.length === 0) return { body: rpcError(null, JSONRPC_INVALID_REQUEST, 'empty batch') };
    const bodies = [];
    let sessionId;
    for (const msg of payload) {
      const r = await handleMessage(ops, msg, session);
      if (r.sessionId) sessionId = r.sessionId;
      if (r.body) bodies.push(r.body);
    }
    return { body: bodies.length ? bodies : null, sessionId };
  }
  return handleMessage(ops, payload, session);
}

module.exports = { handlePayload, TOOLS, SERVER_INFO, JSONRPC_PARSE_ERROR };
