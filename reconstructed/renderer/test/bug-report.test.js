/**
 * Bug-report navigation tests (module 70402): the appLoaded gate, the
 * submitLogs launchApp call with the (resultCode, uploadUrl) callback, the
 * encodeURI link navigation on 0 vs the bare /bug-report fallback, the
 * onCancelled ordering, and verbatim bundle strings.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { existsSync, readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';
import { BUG_REPORT_PATH, submitLogs } from '../src/bug-report.js';

const here = dirname(fileURLToPath(import.meta.url));
const bundlePath = join(here, '..', '..', '..', 'reference', 'asar', 'app', 'static', 'js', 'main.a563641a.js');
const bundleExists = existsSync(bundlePath);
const bundleText = bundleExists ? readFileSync(bundlePath, 'utf8') : '';

test('recovered constants: the /bug-report route path', () => {
  assert.equal(BUG_REPORT_PATH, '/bug-report');
});

test('submitLogs: appLoaded -> submitLogs -> resultCode 0 navigates to the encoded link', async () => {
  const calls = [];
  const bridge = {
    appLoaded: async () => {
      calls.push('appLoaded');
      return true;
    },
    invokeLaunchAppMethod: (method, cb) => {
      calls.push(method);
      cb(0, 'https://bugs.example.com/upload/abc def.txt');
    },
  };
  const navigated = [];
  const cancelled = [];
  const target = await submitLogs({ bridge, onNavigate: (link) => navigated.push(link), onCancelled: () => cancelled.push(true) });
  assert.deepEqual(calls, ['appLoaded', 'submitLogs']);
  assert.deepEqual(cancelled, [true], 'onCancelled fires inside the callback before navigation');
  assert.deepEqual(navigated, ['/bug-report?link=https://bugs.example.com/upload/abc%20def.txt']);
  assert.equal(target, '/bug-report?link=https://bugs.example.com/upload/abc%20def.txt');
});

test('submitLogs: nonzero resultCode navigates to the bare /bug-report', async () => {
  const navigated = [];
  const bridge = {
    appLoaded: async () => true,
    invokeLaunchAppMethod: (method, cb) => cb(-5, 'ignored'),
  };
  const target = await submitLogs({ bridge, onNavigate: (link) => navigated.push(link), onCancelled: () => {} });
  assert.deepEqual(navigated, [BUG_REPORT_PATH]);
  assert.equal(target, BUG_REPORT_PATH);
});

test('submitLogs: app not loaded -> onCancelled then the bare /bug-report, no submitLogs call', async () => {
  const calls = [];
  const navigated = [];
  const cancelled = [];
  const bridge = {
    appLoaded: async () => false,
    invokeLaunchAppMethod: (method) => calls.push(method),
  };
  const target = await submitLogs({ bridge, onNavigate: (link) => navigated.push(link), onCancelled: () => cancelled.push(true), hasLauncherApp: () => true });
  assert.deepEqual(calls, [], 'submitLogs is not invoked before appLoaded');
  assert.deepEqual(cancelled, [true]);
  assert.deepEqual(navigated, [BUG_REPORT_PATH]);
  assert.equal(target, BUG_REPORT_PATH);
});

test('submitLogs: missing launcherApp skips the appLoaded gate entirely', async () => {
  const calls = [];
  const navigated = [];
  const bridge = {
    appLoaded: async () => {
      calls.push('appLoaded');
      return true;
    },
    invokeLaunchAppMethod: (method) => calls.push(method),
  };
  await submitLogs({ bridge, onNavigate: () => {}, hasLauncherApp: () => false });
  assert.deepEqual(calls, []);
  assert.equal(navigated.length, 0);
});

test('round-4 bug-report strings appear verbatim in the bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  for (const shape of [
    '"submitLogs"',
    '"/bug-report"',
    '?link=',
    'appLoaded',
    'encodeURI',
  ]) {
    assert.ok(bundleText.includes(shape), `missing shape: ${shape}`);
  }
});
