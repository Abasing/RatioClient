/**
 * Broker-fed event handler tests (13716 check-auth poll, 49682 sanity-error,
 * 94692 launcher-error). Payload shapes follow the broker-events lane catalog
 * (BROKER_EVENT_CATALOG, reconstructed/native-core/src/broker.ts): one valid
 * and one invalid payload case per handler. No DOM - the connect functions
 * stay thin and the parse/poll logic is exercised directly, like the other
 * suites in this package.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import {
  AUTH_STATUS_SILENT_CODES,
  createAuthStatusPoller,
  LAUNCHER_ERROR_MESSAGES,
  parseLauncherErrorPayload,
  parseSanityErrorPayload,
  SANITY_ERROR_MESSAGES,
} from '../src/broker-events.js';
import { RECEIVE_CHANNELS } from '../src/bridge.js';

const fakeBridge = () => {
  const receives = [];
  const launchCalls = [];
  return {
    receives,
    launchCalls,
    available: () => true,
    receive: (channel, callback) => {
      receives.push([channel, callback]);
      return () => {};
    },
    invokeLaunchAppMethod: async (method, ...args) => {
      launchCalls.push([method, ...args]);
      return null;
    },
    invoke: async () => null,
  };
};

const deliverCheckAuth = (bridge, payload) => {
  const entry = bridge.receives.find(([channel]) => channel === 'check-auth');
  if (!entry) throw new Error('no check-auth subscription');
  entry[1](payload);
};

test('check-auth: subscribes the channel and polls getAuthStatus immediately on start (13716)', () => {
  const bridge = fakeBridge();
  const poller = createAuthStatusPoller({ bridge, isAppWindow: () => true });
  poller.start();
  assert.deepEqual(bridge.receives.map(([channel]) => channel), ['check-auth']);
  assert.equal(poller.isSubscribed(), true);
  assert.equal(bridge.launchCalls.length, 1);
  assert.equal(bridge.launchCalls[0][0], 'getAuthStatus');
});

test('check-auth: codes 0 and -11 stay silent, any other code reaches onAuthError (13716 switch)', () => {
  const bridge = fakeBridge();
  const failures = [];
  const poller = createAuthStatusPoller({
    bridge,
    isAppWindow: () => true,
    onAuthError: (code) => failures.push(code),
  });
  poller.start();
  const statusCallback = bridge.launchCalls[bridge.launchCalls.length - 1][1];
  statusCallback(0);
  statusCallback(-11);
  assert.deepEqual(failures, []);
  assert.deepEqual(AUTH_STATUS_SILENT_CODES, [0, -11]);
  statusCallback(-20);
  statusCallback(5000);
  assert.deepEqual(failures, [-20, 5000]);
});

test('check-auth: every message re-polls and the payload is unconsumed, even invalid JSON (13716)', () => {
  const bridge = fakeBridge();
  const poller = createAuthStatusPoller({ bridge, isAppWindow: () => true });
  poller.start();
  const before = bridge.launchCalls.length;
  deliverCheckAuth(bridge, '{"event":"check-auth"}');
  deliverCheckAuth(bridge, 'not-json at all');
  assert.equal(bridge.launchCalls.length, before + 2);
});

test('check-auth: no subscription outside the app-window role (13716 electronAppOrUpdater gate)', () => {
  const bridge = fakeBridge();
  const poller = createAuthStatusPoller({ bridge, isAppWindow: () => false });
  poller.start();
  assert.equal(bridge.receives.length, 0);
  assert.equal(bridge.launchCalls.length, 0);
  assert.equal(poller.isSubscribed(), false);
});

test('check-auth: the poll is suppressed while the auth modal is current (13716 guard)', () => {
  const bridge = fakeBridge();
  let modalOpen = true;
  const poller = createAuthStatusPoller({
    bridge,
    isAppWindow: () => true,
    isAuthModalOpen: () => modalOpen,
  });
  poller.start();
  assert.equal(bridge.launchCalls.length, 0);
  modalOpen = false;
  poller.checkAuthStatus();
  assert.equal(bridge.launchCalls.length, 1);
});

test('sanity-error: err -4 with server names the server (49682 runtime template)', () => {
  // Payload shape per BROKER_EVENT_CATALOG: {err: number, server?: string};
  // the broker forward delivers the whole JSON string under the channel name.
  const decision = parseSanityErrorPayload(
    JSON.stringify({ event: 'sanity-error', err: -4, server: 'mc.hypixel.net' }),
  );
  assert.equal(decision.showModal, true);
  assert.equal(
    decision.message,
    'Something went wrong. It looks like the server "mc.hypixel.net" does not have BAC configured properly. Let them know so they can fix it.',
  );
  assert.equal(decision.link, undefined);
});

test('sanity-error: err -4 without server falls back to "Unknown" (49682 d[-4] fallback)', () => {
  const decision = parseSanityErrorPayload(JSON.stringify({ event: 'sanity-error', err: -4 }));
  assert.equal(
    decision.message,
    'Something went wrong. It looks like the server "Unknown" does not have BAC configured properly. Let them know so they can fix it.',
  );
});

test('sanity-error: err -10 reads maliciousDriver into the runtime template (49682)', () => {
  const decision = parseSanityErrorPayload(
    JSON.stringify({ event: 'sanity-error', err: -10, maliciousDriver: 'cheat.sys' }),
  );
  assert.equal(decision.showModal, true);
  assert.match(decision.message, /Malicious Driver detected: "cheat\.sys"/);
});

test('sanity-error: table entries -1 (plain string) and -5 ({msg, link}) surface as shipped (49682 d table)', () => {
  const plain = parseSanityErrorPayload(JSON.stringify({ event: 'sanity-error', err: -1 }));
  assert.equal(plain.showModal, true);
  assert.equal(plain.message, SANITY_ERROR_MESSAGES['-1']);
  const linked = parseSanityErrorPayload(JSON.stringify({ event: 'sanity-error', err: -5 }));
  assert.equal(linked.message, SANITY_ERROR_MESSAGES['-5'].msg);
  assert.equal(linked.link, 'https://www.badlion.net/wiki/dns');
});

test('sanity-error: err 0 and the string "0" both stay silent (shipped if (r) + "0" !== r gates)', () => {
  assert.equal(
    parseSanityErrorPayload(JSON.stringify({ event: 'sanity-error', err: 0 })).showModal,
    false,
  );
  assert.equal(
    parseSanityErrorPayload(JSON.stringify({ event: 'sanity-error', err: '0' })).showModal,
    false,
  );
});

test('sanity-error invalid payloads: missing err stays silent, malformed JSON throws as shipped', () => {
  const noErr = parseSanityErrorPayload('{"event":"sanity-error"}');
  assert.equal(noErr.showModal, false);
  assert.equal(noErr.code, undefined);
  // The bundle's receive handler JSON.parses without a guard; the main process
  // only forwards parseable broker JSON, so a malformed renderer payload
  // throws the same SyntaxError the shipped code would.
  assert.throws(() => parseSanityErrorPayload('{event:sanity-error}'), SyntaxError);
});

test('launcher-error: err -2 surfaces the out-of-memory entry with its link (94692 p table)', () => {
  const decision = parseLauncherErrorPayload(JSON.stringify({ event: 'launcher-error', err: -2 }));
  assert.equal(decision.showModal, true);
  assert.equal(decision.message, LAUNCHER_ERROR_MESSAGES['-2'].msg);
  assert.equal(decision.link, LAUNCHER_ERROR_MESSAGES['-2'].link);
});

test('launcher-error: err -16 carries an empty link, unknown codes still open the modal (94692)', () => {
  const noLink = parseLauncherErrorPayload(JSON.stringify({ event: 'launcher-error', err: -16 }));
  assert.equal(noLink.showModal, true);
  assert.equal(noLink.link, '');
  const unknown = parseLauncherErrorPayload(JSON.stringify({ event: 'launcher-error', err: 42 }));
  assert.equal(unknown.showModal, true);
  assert.equal(unknown.message, undefined);
});

test('launcher-error: err 0 and missing err stay silent, string codes open the modal (shipped 0 !== err strictness)', () => {
  assert.equal(
    parseLauncherErrorPayload(JSON.stringify({ event: 'launcher-error', err: 0 })).showModal,
    false,
  );
  assert.equal(parseLauncherErrorPayload('{}').showModal, false);
  const stringCode = parseLauncherErrorPayload(JSON.stringify({ event: 'launcher-error', err: '1' }));
  assert.equal(stringCode.showModal, true);
  assert.equal(stringCode.message, LAUNCHER_ERROR_MESSAGES[1].msg);
  assert.equal(stringCode.message, '');
});

test('launcher-error invalid payload: malformed JSON throws like the unguarded bundle JSON.parse', () => {
  assert.throws(() => parseLauncherErrorPayload('not-json'), SyntaxError);
});

test('the handled channels are members of the recovered preload receive whitelist', () => {
  for (const channel of ['check-auth', 'sanity-error', 'launcher-error']) {
    assert.ok(RECEIVE_CHANNELS.includes(channel), `${channel} must be whitelisted`);
  }
});
