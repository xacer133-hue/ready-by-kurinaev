'use strict';

const fs = require('fs');
const path = require('path');
const { bad, forbidden } = require('./util');

/**
 * Resolves paths so that nothing can escape the repository root.
 *
 * Two checks per path:
 *   1. lexical  — path.resolve(root, rel) must stay under root
 *   2. physical — the nearest existing ancestor is realpath'd, so symlinks
 *                 and junctions cannot be used to walk out of the tree
 */
class Sandbox {
  constructor(rootDir) {
    this.root = fs.realpathSync(path.resolve(rootDir));
    this.rootWithSep = this.root.endsWith(path.sep) ? this.root : this.root + path.sep;
  }

  /** Path relative to root, forward slashes, no leading slash. */
  rel(abs) {
    const r = path.relative(this.root, abs);
    return r.split(path.sep).join('/');
  }

  _nearestRealpath(abs) {
    let cur = abs;
    const tail = [];
    for (;;) {
      try {
        const real = fs.realpathSync(cur);
        return tail.length ? path.join(real, ...tail) : real;
      } catch (err) {
        const parent = path.dirname(cur);
        if (parent === cur) return abs;
        tail.unshift(path.basename(cur));
        cur = parent;
      }
    }
  }

  /** Absolute, verified path. Throws 400/403 on escape attempts. */
  resolve(relPath) {
    if (typeof relPath !== 'string' || relPath.trim() === '') {
      throw bad('path is required');
    }
    if (relPath.includes('\0')) throw bad('path contains NUL');
    const cleaned = relPath.replace(/\\/g, '/').replace(/^\/+/, '');
    if (path.isAbsolute(cleaned) || /^[a-zA-Z]:/.test(cleaned)) {
      throw bad('absolute paths are not allowed, use paths relative to the repository root');
    }

    const abs = path.resolve(this.root, cleaned);
    const inside = abs === this.root || abs.startsWith(this.rootWithSep);
    if (!inside) throw forbidden('path escapes the repository root');

    const real = this._nearestRealpath(abs);
    const realInside = real === this.root || real.startsWith(this.rootWithSep);
    if (!realInside) throw forbidden('path resolves outside the repository root through a link');

    return abs;
  }
}

/** Directories the AI may read but must never write to. */
const WRITE_DENY_DIRS = ['.git', '.state', 'node_modules', 'build', 'run', '.gradle', 'out', 'bin'];
/** Directories skipped entirely by tree/search walks. */
const WALK_SKIP_DIRS = new Set(['.git', '.state', 'node_modules', 'build', 'run', '.gradle', 'out']);

function assertWritable(relPath) {
  const parts = relPath.replace(/\\/g, '/').split('/').filter(Boolean);
  if (parts.some((p) => p === '..')) throw bad('path may not contain ".."');
  const head = (parts[0] || '').toLowerCase();
  if (WRITE_DENY_DIRS.includes(head)) {
    throw forbidden(`writing inside "${parts[0]}/" is not allowed through the bridge`);
  }
  // .git and .state are protected wherever they appear, not only at the root
  const guarded = parts.find((p) => p === '.git' || p === '.state');
  if (guarded) throw forbidden(`writing inside "${guarded}/" is not allowed through the bridge`);
}

module.exports = { Sandbox, assertWritable, WALK_SKIP_DIRS };
