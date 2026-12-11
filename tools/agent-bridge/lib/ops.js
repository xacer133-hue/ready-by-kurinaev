'use strict';

const fs = require('fs');
const fsp = require('fs/promises');
const path = require('path');
const { spawnSync } = require('child_process');

const { bad, notFound, conflict, forbidden, sha256, nowIso, clampInt } = require('./util');
const { Sandbox, assertWritable, WALK_SKIP_DIRS } = require('./sandbox');

const MAX_READ_BYTES = 4 * 1024 * 1024;
const MAX_WRITE_BYTES = 16 * 1024 * 1024;
const MAX_SEARCH_FILE = 2 * 1024 * 1024;
const BACKUP_KEEP = 300;

const GRADLE_TASKS = new Set([
  'compileJava', 'compileClientJava', 'classes', 'processResources', 'build', 'jar',
  'remapJar', 'clean', 'test', 'runClient', 'genSources', 'dependencies', 'tasks', 'help',
]);

function isBinary(buf) {
  const n = Math.min(buf.length, 8192);
  for (let i = 0; i < n; i += 1) if (buf[i] === 0) return true;
  return false;
}

class Ops {
  constructor(rootDir, opts = {}) {
    this.root = rootDir;
    this.sandbox = new Sandbox(rootDir);
    this.stateDir = path.join(this.sandbox.root, 'tools', 'agent-bridge', '.state');
    this.backupDir = path.join(this.stateDir, 'backups');
    this.journalPath = path.join(this.stateDir, 'journal.jsonl');
    this.allowExec = Boolean(opts.allowExec);
    this._backupCounter = 0;
    fs.mkdirSync(this.backupDir, { recursive: true });
  }

  // ---------------------------------------------------------------- helpers

  _journal(entry) {
    try {
      fs.appendFileSync(this.journalPath, JSON.stringify({ ts: nowIso(), ...entry }) + '\n');
    } catch (_) { /* journal is best effort */ }
  }

  _backup(absPath, relPath) {
    let buf;
    try {
      buf = fs.readFileSync(absPath);
    } catch (_) {
      return null; // new file, nothing to back up
    }
    const stamp = new Date().toISOString().replace(/[:.]/g, '-');
    const safe = relPath.replace(/[\\/]/g, '__');
    const dest = path.join(this.backupDir, `${stamp}__${safe}`);
    try {
      fs.writeFileSync(dest, buf);
    } catch (_) {
      return null;
    }
    this._backupCounter += 1;
    if (this._backupCounter % 25 === 0) this._pruneBackups();
    return path.relative(this.sandbox.root, dest).split(path.sep).join('/');
  }

  _pruneBackups() {
    try {
      const files = fs.readdirSync(this.backupDir)
        .map((name) => {
          const p = path.join(this.backupDir, name);
          return { p, mtime: fs.statSync(p).mtimeMs };
        })
        .sort((a, b) => b.mtime - a.mtime);
      for (const f of files.slice(BACKUP_KEEP)) fs.unlinkSync(f.p);
    } catch (_) { /* ignore */ }
  }

  async _stat(absPath) {
    try {
      return await fsp.stat(absPath);
    } catch (err) {
      if (err.code === 'ENOENT') return null;
      throw err;
    }
  }

  // ------------------------------------------------------------------- read

  async readFile({ path: relPath, startLine, endLine, encoding = 'utf8' }) {
    const abs = this.sandbox.resolve(relPath);
    const st = await this._stat(abs);
    if (!st) throw notFound(`no such file: ${relPath}`);
    if (st.isDirectory()) throw bad(`"${relPath}" is a directory, use list_tree`);
    if (st.size > MAX_READ_BYTES) throw bad(`file is ${st.size} bytes, larger than the ${MAX_READ_BYTES} byte read limit`);

    const buf = await fsp.readFile(abs);
    if (isBinary(buf)) {
      return {
        path: this.sandbox.rel(abs),
        binary: true,
        bytes: st.size,
        sha: sha256(buf),
        content: null,
        note: 'binary file, content not returned',
      };
    }

    const text = buf.toString(encoding === 'utf8' ? 'utf8' : encoding);
    const allLines = text.split('\n');
    const from = clampInt(startLine, 1, 1, Math.max(1, allLines.length));
    const to = clampInt(endLine, allLines.length, from, Math.max(from, allLines.length));
    const slice = startLine || endLine ? allLines.slice(from - 1, to) : allLines;

    return {
      path: this.sandbox.rel(abs),
      binary: false,
      bytes: st.size,
      sha: sha256(buf),
      totalLines: allLines.length,
      fromLine: startLine || endLine ? from : 1,
      toLine: startLine || endLine ? to : allLines.length,
      content: slice.join('\n'),
      mtime: st.mtime.toISOString(),
    };
  }

  // ------------------------------------------------------------------ write

  async writeFile({ path: relPath, content, expectedSha }) {
    if (typeof content !== 'string') throw bad('content must be a string');
    const bytes = Buffer.byteLength(content, 'utf8');
    if (bytes > MAX_WRITE_BYTES) throw bad(`content is ${bytes} bytes, over the ${MAX_WRITE_BYTES} byte limit`);

    const abs = this.sandbox.resolve(relPath);
    const rel = this.sandbox.rel(abs);
    assertWritable(rel);

    const st = await this._stat(abs);
    if (st && st.isDirectory()) throw bad(`"${rel}" is a directory`);

    const previous = st ? await fsp.readFile(abs) : null;
    const prevSha = previous ? sha256(previous) : null;
    if (expectedSha && prevSha && expectedSha !== prevSha) {
      throw conflict('file changed since it was read, re-read before writing', { currentSha: prevSha });
    }

    const backup = previous ? this._backup(abs, rel) : null;
    await fsp.mkdir(path.dirname(abs), { recursive: true });

    const tmp = abs + '.bridge-tmp-' + process.pid;
    await fsp.writeFile(tmp, content, 'utf8');
    await fsp.rename(tmp, abs);

    const out = {
      path: rel,
      created: !previous,
      bytes,
      lines: content.split('\n').length,
      sha: sha256(Buffer.from(content, 'utf8')),
      previousSha: prevSha,
      backup,
    };
    this._journal({ op: 'write_file', path: rel, ...out });
    return out;
  }

  async editFile({ path: relPath, oldString, newString, replaceAll = false }) {
    if (typeof oldString !== 'string' || oldString === '') throw bad('oldString is required');
    if (typeof newString !== 'string') throw bad('newString must be a string');

    const abs = this.sandbox.resolve(relPath);
    const rel = this.sandbox.rel(abs);
    assertWritable(rel);

    const st = await this._stat(abs);
    if (!st) throw notFound(`no such file: ${rel}`);

    const text = await fsp.readFile(abs, 'utf8');
    const parts = text.split(oldString);
    const hits = parts.length - 1;
    if (hits === 0) {
      throw bad('oldString not found in file — read the file again and copy the exact text, whitespace included', {
        path: rel,
        hint: 'the bridge does exact substring matching, it does not normalise whitespace',
      });
    }
    if (hits > 1 && !replaceAll) {
      throw conflict(`oldString appears ${hits} times, pass replaceAll:true or include more context`, { occurrences: hits });
    }

    const next = parts.join(newString);
    const backup = this._backup(abs, rel);
    await fsp.writeFile(abs, next, 'utf8');

    const out = {
      path: rel,
      replacements: replaceAll ? hits : 1,
      bytes: Buffer.byteLength(next, 'utf8'),
      sha: sha256(Buffer.from(next, 'utf8')),
      backup,
    };
    this._journal({ op: 'edit_file', path: rel, ...out });
    return out;
  }

  async deleteFile({ path: relPath }) {
    const abs = this.sandbox.resolve(relPath);
    const rel = this.sandbox.rel(abs);
    assertWritable(rel);
    const st = await this._stat(abs);
    if (!st) throw notFound(`no such file: ${rel}`);
    if (st.isDirectory()) throw bad('refusing to delete a directory through this endpoint');

    const backup = this._backup(abs, rel);
    await fsp.unlink(abs);
    this._journal({ op: 'delete_file', path: rel, backup });
    return { path: rel, deleted: true, backup };
  }

  async moveFile({ from, to }) {
    const absFrom = this.sandbox.resolve(from);
    const absTo = this.sandbox.resolve(to);
    const relFrom = this.sandbox.rel(absFrom);
    const relTo = this.sandbox.rel(absTo);
    assertWritable(relFrom);
    assertWritable(relTo);

    if (!(await this._stat(absFrom))) throw notFound(`no such file: ${relFrom}`);
    if (await this._stat(absTo)) throw conflict(`destination already exists: ${relTo}`);

    await fsp.mkdir(path.dirname(absTo), { recursive: true });
    await fsp.rename(absFrom, absTo);
    this._journal({ op: 'move_file', from: relFrom, to: relTo });
    return { from: relFrom, to: relTo, moved: true };
  }

  async mkdir({ path: relPath }) {
    const abs = this.sandbox.resolve(relPath);
    const rel = this.sandbox.rel(abs);
    assertWritable(rel);
    await fsp.mkdir(abs, { recursive: true });
    return { path: rel, created: true };
  }

  // ------------------------------------------------------------------- tree

  async listTree({ path: relPath = '.', depth = 3, maxEntries = 2000, includeSizes = false }) {
    const abs = this.sandbox.resolve(relPath || '.');
    const st = await this._stat(abs);
    if (!st) throw notFound(`no such path: ${relPath}`);
    if (!st.isDirectory()) throw bad('list_tree expects a directory, use read_file');

    const maxDepth = clampInt(depth, 3, 0, 12);
    const limit = clampInt(maxEntries, 2000, 1, 20000);
    const entries = [];

    const walk = async (dir, level) => {
      if (entries.length >= limit || level > maxDepth) return;
      let names;
      try {
        names = await fsp.readdir(dir, { withFileTypes: true });
      } catch (_) {
        return;
      }
      names.sort((a, b) => (b.isDirectory() ? 1 : 0) - (a.isDirectory() ? 1 : 0) || a.name.localeCompare(b.name));
      for (const d of names) {
        if (entries.length >= limit) return;
        if (d.isDirectory() && WALK_SKIP_DIRS.has(d.name)) continue;
        const child = path.join(dir, d.name);
        const relChild = this.sandbox.rel(child);
        if (d.isDirectory()) {
          entries.push({ path: relChild, type: 'dir' });
          await walk(child, level + 1);
        } else {
          const item = { path: relChild, type: 'file' };
          if (includeSizes) {
            try {
              item.size = (await fsp.stat(child)).size;
            } catch (_) { /* ignore */ }
          }
          entries.push(item);
        }
      }
    };

    await walk(abs, 0);
    return { root: this.sandbox.rel(abs) || '.', entries, truncated: entries.length >= limit };
  }

  // ----------------------------------------------------------------- search

  async searchCode({ query, glob, maxResults = 100, regex = false, caseSensitive = true, contextLines = 0 }) {
    if (typeof query !== 'string' || query === '') throw bad('query is required');
    const limit = clampInt(maxResults, 100, 1, 1000);
    let matcher;
    if (regex) {
      try {
        matcher = new RegExp(query, caseSensitive ? '' : 'i');
      } catch (err) {
        throw bad(`invalid regular expression: ${err.message}`);
      }
    }
    const needle = caseSensitive ? query : query.toLowerCase();
    const globRe = glob ? new RegExp('^' + glob.replace(/[.+^${}()|[\]\\]/g, '\\$&').replace(/\*/g, '.*').replace(/\?/g, '.') + '$', 'i') : null;

    const results = [];
    const skipped = [];

    const walk = async (dir) => {
      if (results.length >= limit) return;
      let names;
      try {
        names = await fsp.readdir(dir, { withFileTypes: true });
      } catch (_) {
        return;
      }
      for (const d of names) {
        if (results.length >= limit) return;
        if (d.isDirectory()) {
          if (WALK_SKIP_DIRS.has(d.name)) continue;
          await walk(path.join(dir, d.name));
          continue;
        }
        const abs = path.join(dir, d.name);
        const rel = this.sandbox.rel(abs);
        if (globRe && !globRe.test(rel) && !globRe.test(d.name)) continue;
        let st;
        try {
          st = await fsp.stat(abs);
        } catch (_) {
          continue;
        }
        if (st.size > MAX_SEARCH_FILE) {
          skipped.push(rel);
          continue;
        }
        let buf;
        try {
          buf = await fsp.readFile(abs);
        } catch (_) {
          continue;
        }
        if (isBinary(buf)) continue;
        const lines = buf.toString('utf8').split('\n');
        for (let i = 0; i < lines.length; i += 1) {
          const line = lines[i];
          const hit = matcher ? matcher.test(line) : (caseSensitive ? line.includes(needle) : line.toLowerCase().includes(needle));
          if (!hit) continue;
          const from = Math.max(0, i - contextLines);
          const to = Math.min(lines.length - 1, i + contextLines);
          results.push({
            path: rel,
            line: i + 1,
            text: line.length > 400 ? line.slice(0, 400) + '…' : line,
            context: contextLines ? lines.slice(from, to + 1).join('\n') : undefined,
          });
          if (results.length >= limit) break;
        }
      }
    };

    await walk(this.sandbox.root);
    return { query, results, count: results.length, truncated: results.length >= limit, skippedLargeFiles: skipped.slice(0, 20) };
  }

  // -------------------------------------------------------------------- git

  git(args, { timeoutMs = 120000 } = {}) {
    const r = spawnSync('git', args, {
      cwd: this.sandbox.root,
      encoding: 'utf8',
      timeout: timeoutMs,
      maxBuffer: 32 * 1024 * 1024,
      windowsHide: true,
    });
    if (r.error) throw bad(`git failed to start: ${r.error.message}`);
    return { code: r.status, stdout: r.stdout || '', stderr: r.stderr || '' };
  }

  gitStatus() {
    const out = this.git(['status', '--porcelain=v1', '-b', '--untracked-files=all']);
    const lines = out.stdout.split('\n').filter(Boolean);
    const branchLine = lines.shift() || '';
    const branch = branchLine.replace(/^##\s*/, '').split('...')[0] || '(unknown)';
    const files = lines.map((l) => ({ status: l.slice(0, 2).trim(), path: l.slice(3) }));
    return { branch, clean: files.length === 0, changed: files.length, files };
  }

  gitDiff({ path: relPath, staged = false, statOnly = false, maxLines = 4000 }) {
    const args = ['diff', '--no-color'];
    if (staged) args.push('--cached');
    if (statOnly) args.push('--stat');
    if (relPath) {
      const abs = this.sandbox.resolve(relPath);
      args.push('--', this.sandbox.rel(abs));
    }
    const out = this.git(args);
    const lines = out.stdout.split('\n');
    const truncated = lines.length > maxLines;
    return { diff: lines.slice(0, maxLines).join('\n'), lines: lines.length, truncated, stderr: out.stderr || undefined };
  }

  gitLog({ limit = 20 } = {}) {
    const n = clampInt(limit, 20, 1, 200);
    const out = this.git(['log', `-${n}`, '--pretty=format:%h%x09%an%x09%ad%x09%s', '--date=short']);
    return { commits: out.stdout.split('\n').filter(Boolean).map((l) => {
      const [hash, author, date, subject] = l.split('\t');
      return { hash, author, date, subject };
    }) };
  }

  gitCommit({ message, paths, all = true }) {
    if (typeof message !== 'string' || !message.trim()) throw bad('message is required');
    if (Array.isArray(paths) && paths.length) {
      const rels = paths.map((p) => this.sandbox.rel(this.sandbox.resolve(p)));
      const add = this.git(['add', '--', ...rels]);
      if (add.code !== 0) throw bad(`git add failed: ${add.stderr}`);
    } else if (all) {
      const add = this.git(['add', '-A']);
      if (add.code !== 0) throw bad(`git add failed: ${add.stderr}`);
    }
    const staged = this.git(['diff', '--cached', '--name-only']);
    if (!staged.stdout.trim()) return { committed: false, reason: 'nothing staged' };

    const r = this.git(['commit', '-m', message]);
    if (r.code !== 0) throw bad(`git commit failed: ${r.stderr || r.stdout}`);
    const head = this.git(['rev-parse', '--short', 'HEAD']);
    const files = staged.stdout.split('\n').filter(Boolean);
    this._journal({ op: 'git_commit', message, files: files.length });
    return { committed: true, hash: head.stdout.trim(), files: files.length, message };
  }

  gitPush({ remote = 'origin', branch, setUpstream = true } = {}) {
    const args = ['push'];
    if (setUpstream) args.push('-u');
    args.push(remote);
    if (branch) args.push(branch);
    const r = this.git(args, { timeoutMs: 300000 });
    return { code: r.code, ok: r.code === 0, stdout: r.stdout, stderr: r.stderr };
  }

  gitPull({ remote = 'origin', branch } = {}) {
    const args = ['pull', remote];
    if (branch) args.push(branch);
    const r = this.git(args, { timeoutMs: 300000 });
    return { code: r.code, ok: r.code === 0, stdout: r.stdout, stderr: r.stderr };
  }

  // ------------------------------------------------------------------- exec

  runGradle({ task = 'compileJava', timeoutSec = 600 } = {}) {
    const tasks = String(task).trim().split(/\s+/).filter(Boolean);
    if (!tasks.length) throw bad('task is required');
    for (const t of tasks) {
      if (!GRADLE_TASKS.has(t)) {
        throw forbidden(`gradle task "${t}" is not on the allowlist: ${[...GRADLE_TASKS].join(', ')}`);
      }
    }
    const timeoutMs = clampInt(timeoutSec, 600, 10, 1800) * 1000;
    const isWin = process.platform === 'win32';
    const started = Date.now();
    const r = isWin
      ? spawnSync('cmd.exe', ['/d', '/s', '/c', 'gradlew.bat', ...tasks, '--console=plain'], {
          cwd: this.sandbox.root, encoding: 'utf8', timeout: timeoutMs, maxBuffer: 64 * 1024 * 1024, windowsHide: true,
        })
      : spawnSync('./gradlew', [...tasks, '--console=plain'], {
          cwd: this.sandbox.root, encoding: 'utf8', timeout: timeoutMs, maxBuffer: 64 * 1024 * 1024,
        });

    const durationMs = Date.now() - started;
    const stdout = r.stdout || '';
    const stderr = r.stderr || '';
    const all = (stdout + (stderr ? '\n' + stderr : '')).split('\n');
    const tail = all.slice(-200).join('\n');
    const result = {
      tasks,
      exitCode: r.status,
      timedOut: r.error && r.error.code === 'ETIMEDOUT',
      durationMs,
      ok: r.status === 0,
      outputTail: tail,
      totalLines: all.length,
      truncated: all.length > 200,
    };
    this._journal({ op: 'run_gradle', tasks, ok: result.ok, durationMs });
    return result;
  }

  runCommand({ command, args = [], timeoutSec = 120, cwd }) {
    if (!this.allowExec) {
      throw forbidden('run_command is disabled. Set "allowExec": true in tools/agent-bridge/config.json and restart the bridge.');
    }
    const ALLOWED = new Set(['git', 'node', 'npm', 'npx', 'java', 'javac', 'python', 'py', 'gradlew.bat', 'gradlew']);
    const bin = String(command || '').trim();
    if (!ALLOWED.has(bin)) throw forbidden(`command "${bin}" is not allowed`);
    if (!Array.isArray(args) || args.some((a) => typeof a !== 'string')) throw bad('args must be an array of strings');
    if (bin === 'git') {
      const banned = ['-c', '--exec-path', '--upload-pack', '--receive-pack', '-C', '--git-dir', '--work-tree'];
      const badArg = args.find((a) => banned.some((b) => a === b || a.startsWith(b + '=')));
      if (badArg) throw forbidden(`git argument "${badArg}" is blocked`);
    }
    const workdir = cwd ? this.sandbox.resolve(cwd) : this.sandbox.root;
    const timeoutMs = clampInt(timeoutSec, 120, 5, 1800) * 1000;
    const isWin = process.platform === 'win32' && /\.bat$/i.test(bin);
    const started = Date.now();
    const r = isWin
      ? spawnSync('cmd.exe', ['/d', '/s', '/c', bin, ...args], { cwd: workdir, encoding: 'utf8', timeout: timeoutMs, maxBuffer: 64 * 1024 * 1024, windowsHide: true })
      : spawnSync(bin, args, { cwd: workdir, encoding: 'utf8', timeout: timeoutMs, maxBuffer: 64 * 1024 * 1024, windowsHide: true });

    const out = (r.stdout || '') + (r.stderr ? '\n' + r.stderr : '');
    this._journal({ op: 'run_command', command: bin, args, exitCode: r.status });
    return {
      command: [bin, ...args].join(' '),
      exitCode: r.status,
      ok: r.status === 0,
      durationMs: Date.now() - started,
      output: out.split('\n').slice(-200).join('\n'),
      truncated: out.split('\n').length > 200,
    };
  }
}

module.exports = { Ops };
