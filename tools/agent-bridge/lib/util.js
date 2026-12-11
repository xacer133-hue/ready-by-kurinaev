'use strict';

const crypto = require('crypto');

class HttpError extends Error {
  constructor(status, code, message, extra) {
    super(message);
    this.status = status;
    this.code = code;
    this.extra = extra || null;
  }
}

const bad = (msg, extra) => new HttpError(400, 'bad_request', msg, extra);
const forbidden = (msg) => new HttpError(403, 'forbidden', msg);
const notFound = (msg) => new HttpError(404, 'not_found', msg);
const conflict = (msg, extra) => new HttpError(409, 'conflict', msg, extra);

function sha256(buf) {
  return crypto.createHash('sha256').update(buf).digest('hex');
}

function nowIso() {
  return new Date().toISOString();
}

/** Constant-time string compare that tolerates length mismatch. */
function safeEqual(a, b) {
  const ab = Buffer.from(String(a || ''), 'utf8');
  const bb = Buffer.from(String(b || ''), 'utf8');
  if (ab.length !== bb.length) {
    // still burn a comparison so timing does not leak length
    crypto.timingSafeEqual(ab, ab);
    return false;
  }
  return crypto.timingSafeEqual(ab, bb);
}

function clampInt(value, def, min, max) {
  const n = Number.parseInt(value, 10);
  if (!Number.isFinite(n)) return def;
  return Math.min(max, Math.max(min, n));
}

module.exports = { HttpError, bad, forbidden, notFound, conflict, sha256, nowIso, safeEqual, clampInt };
