/**
 * Server-list tests (module 53813): quick-launch slot flow, servers.dat
 * import via get-server-list-file / server-list-received / server-list-error,
 * the "User not logged in" retry and the default-seeding fallback. Valid and
 * invalid payload cases against fake gRPC clients, plus verbatim
 * string-table assertions against reference/asar/app/static/js/
 * main.a563641a.js with the reference-workspace skip guard.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { existsSync, readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';
import {
  DEFAULT_MC_VERSION,
  ITEMS_RETRY_MS,
  MIXPANEL_QUICK_LAUNCH_ADD,
  SERVER_SLOT_COUNT,
  SERVER_LIST_STRINGS,
  createInitialServerSlots,
  createServerListController,
} from '../src/server-list.js';

const here = dirname(fileURLToPath(import.meta.url));
const bundlePath = join(here, '..', '..', '..', 'reference', 'asar', 'app', 'static', 'js', 'main.a563641a.js');
const bundleExists = existsSync(bundlePath);
const bundleText = bundleExists ? readFileSync(bundlePath, 'utf8') : '';

const fakeBridge = ({ available = true } = {}) => {
  const invokes = [];
  const launchCalls = [];
  const receives = {};
  return {
    invokes,
    launchCalls,
    receives,
    available: () => available,
    invoke: async (channel, ...args) => {
      invokes.push([channel, ...args]);
      return null;
    },
    invokeLaunchAppMethod: async (method, ...args) => {
      launchCalls.push([method, ...args]);
      return 'C:\\mc';
    },
    receive: (channel, callback) => {
      (receives[channel] = receives[channel] || []).push(callback);
      return () => delete receives[channel];
    },
    streamsRequest: async () => null,
  };
};

const fakeStorage = (values = {}) => {
  const store = { ...values };
  return {
    get: (key) => store[key],
    set: (key, value) => {
      store[key] = value;
    },
  };
};

const fakeLogger = () => {
  const errors = [];
  return { errors, error: (...args) => errors.push(args.join(' ')), silly: () => {} };
};

/** Recording gRPC client; respond via queue entries per method. */
const fakeQuicklaunch = (queue) => {
  const calls = [];
  const next = (method) => {
    const entry = (queue[method] || []).shift();
    if (!entry) throw new Error(`no queued response for ${method}`);
    return entry;
  };
  return {
    calls,
    getItems: (payload) => {
      calls.push(['getItems', payload]);
      return Promise.resolve(next('getItems'));
    },
    getDefaultItems: (payload) => {
      calls.push(['getDefaultItems', payload]);
      return Promise.resolve(next('getDefaultItems'));
    },
    addItem: (payload) => {
      calls.push(['addItem', payload]);
      return Promise.resolve(next('addItem'));
    },
  };
};

const okItems = (items) => ({ payload: { success: true, items } });

test('initial slot shape mirrors the recovered Array(w) init', () => {
  const slots = createInitialServerSlots();
  assert.equal(slots.length, SERVER_SLOT_COUNT);
  assert.equal(SERVER_SLOT_COUNT, 10);
  assert.deepEqual(slots[0], { server_ip: '', server_name: '', mc_version: '', position: 0, icon_texture: '' });
  assert.deepEqual(slots[9].position, 9);
});

test('getItems with stored items updates each slot by position', async () => {
  const quicklaunch = fakeQuicklaunch({
    getItems: [
      okItems([
        { position: 0, server_ip: 'a', server_name: 'A', mc_version: '1.8.9', default_server: true },
        { position: 3, server_ip: 'b', server_name: 'B', mc_version: '1.16.5', icon_texture: 'tex' },
      ]),
    ],
  });
  const controller = createServerListController({ bridge: fakeBridge(), quicklaunch, storage: fakeStorage({}), jwt: 'j1' });
  await controller.load();
  const state = controller.getState();
  assert.equal(state.loading, false);
  assert.equal(state.slots[0].server_name, 'A');
  assert.equal(state.slots[0].default_server, true);
  assert.equal(state.slots[0].imported_server, false);
  assert.equal(state.slots[3].server_name, 'B');
  assert.equal(state.slots[3].icon_texture, 'tex');
  assert.equal(state.slots[1].server_name, '');
});

test('zero items triggers the servers.dat import with the recovered mc path fallback chain', async () => {
  const bridge = fakeBridge();
  const storage = fakeStorage({ client_mc_path: 'D:\\mc-dir' });
  const quicklaunch = fakeQuicklaunch({ getItems: [okItems([])] });
  const controller = createServerListController({ bridge, quicklaunch, storage, jwt: 'j1' });
  await controller.load();
  assert.deepEqual(bridge.invokes, [['get-server-list-file', 'D:\\mc-dir']]);
  assert.ok(Array.isArray(bridge.receives['server-list-received']));
  assert.ok(Array.isArray(bridge.receives['server-list-error']));
});

test('the import path falls back to the awaited getMinecraftDir when client_mc_path is unset', async () => {
  const bridge = fakeBridge();
  const storage = fakeStorage({});
  const quicklaunch = fakeQuicklaunch({ getItems: [okItems([])] });
  const controller = createServerListController({ bridge, quicklaunch, storage, jwt: 'j1' });
  await controller.load();
  assert.deepEqual(bridge.invokes, [['get-server-list-file', 'C:\\mc']]);
  assert.deepEqual(bridge.launchCalls.map(([method]) => method), ['getMinecraftDir']);
});

test('server-list-received adds the first ten servers by position with the recovered payload nesting', async () => {
  const bridge = fakeBridge();
  const storage = fakeStorage({ mcVersion: '1.20.1' });
  const servers = Array.from({ length: 12 }, (_, i) => ({ ip: { value: `ip${i}` }, name: { value: `srv${i}` } }));
  const addItemResults = Array.from({ length: 12 }, (_, i) => ({
    payload: { success: true, icon_texture: `tex${i}` },
  }));
  const quicklaunch = fakeQuicklaunch({ getItems: [okItems([])], addItem: addItemResults });
  const mixpanel = [];
  const controller = createServerListController({
    bridge,
    quicklaunch,
    storage,
    jwt: 'j1',
    microsoftJwt: 'mj1',
    onMixpanel: (event, payload) => mixpanel.push([event, payload]),
  });
  await controller.load();
  bridge.receives['server-list-received'][0]({
    value: { servers: { value: { value: servers } } },
  });
  await new Promise((resolve) => setTimeout(resolve, 0));
  const addCalls = quicklaunch.calls.filter(([method]) => method === 'addItem');
  assert.equal(addCalls.length, 10);
  addCalls.forEach(([method, payload], position) => {
    assert.equal(method, 'addItem');
    assert.deepEqual(payload.jwt, { jwt: 'j1', microsoft_jwt: 'mj1' });
    assert.equal(payload.item.server_ip, `ip${position}`);
    assert.equal(payload.item.server_name, `srv${position}`);
    assert.equal(payload.item.mc_version, '1.20.1');
    assert.equal(payload.item.position, position);
  });
  assert.equal(controller.getState().slots[0].server_name, 'srv0');
  assert.equal(controller.getState().slots[0].imported_server, true);
  assert.equal(controller.getState().slots[9].server_name, 'srv9');
  const [event, json] = mixpanel[0];
  assert.equal(event, MIXPANEL_QUICK_LAUNCH_ADD);
  const parsed = JSON.parse(json);
  assert.equal(parsed.domain, 'Launcher');
  assert.equal(parsed.launch_type, 'server');
  assert.equal(parsed.$mcVersion, '1.20.1');
  assert.equal(parsed.$serverIP, 'ip0');
});

test('mc_version falls back to the selector value and then to the 56492 default', async () => {
  const storage = fakeStorage({});
  const servers = [{ ip: { value: 'x' }, name: { value: 'X' } }];
  const quicklaunch = fakeQuicklaunch({ getItems: [okItems([])], addItem: [{ payload: { success: true } }] });
  const controller = createServerListController({
    bridge: fakeBridge(),
    quicklaunch,
    storage,
    jwt: 'j1',
    selectedMcVersion: '1.21.4',
  });
  await controller.load();
  controller.handleReceived({ value: { servers: { value: { value: servers } } } });
  await new Promise((resolve) => setTimeout(resolve, 0));
  assert.equal(quicklaunch.calls.find(([m]) => m === 'addItem')[1].item.mc_version, '1.21.4');
  const fallbackController = createServerListController({
    bridge: fakeBridge(),
    quicklaunch: fakeQuicklaunch({ getItems: [okItems([])], addItem: [{ payload: { success: true } }] }),
    storage: fakeStorage({}),
    jwt: 'j1',
  });
  await fallbackController.load();
  fallbackController.handleReceived({ value: { servers: { value: { value: servers } } } });
  await new Promise((resolve) => setTimeout(resolve, 0));
  const add = fallbackController.getState().slots[0];
  assert.equal(add.mc_version, DEFAULT_MC_VERSION);
  assert.equal(DEFAULT_MC_VERSION, '1.8.9');
});

test('ALREADY_EXISTS icon errors are not surfaced; other icon errors are', async () => {
  const bridge = fakeBridge();
  const servers = [{ ip: { value: 'x' }, name: { value: 'X' } }];
  const quicklaunch = fakeQuicklaunch({
    getItems: [okItems([])],
    addItem: [{ payload: { success: true, icon_error: 'ALREADY_EXISTS' } }],
  });
  const controller = createServerListController({ bridge, quicklaunch, storage: fakeStorage({}), jwt: 'j1' });
  await controller.load();
  controller.handleReceived({ value: { servers: { value: { value: servers } } } });
  await new Promise((resolve) => setTimeout(resolve, 0));
  assert.equal(controller.getState().errorMessage, '');

  const failing = fakeQuicklaunch({
    getItems: [okItems([])],
    addItem: [{ payload: { success: true, icon_error: 'ICON_TOO_LARGE' } }],
  });
  const strict = createServerListController({ bridge: fakeBridge(), quicklaunch: failing, storage: fakeStorage({}), jwt: 'j1' });
  await strict.load();
  strict.handleReceived({ value: { servers: { value: { value: servers } } } });
  await new Promise((resolve) => setTimeout(resolve, 0));
  assert.equal(strict.getState().errorMessage, 'ICON_TOO_LARGE');
});

test('server-list-error prefixes the recovered message and falls back to default seeding', async () => {
  const bridge = fakeBridge();
  const quicklaunch = fakeQuicklaunch({
    getItems: [
      okItems([]),
      // Second getItems response consumed by the post-seed refresh.
      okItems([{ position: 0, server_ip: 'd1', server_name: 'D1', mc_version: '1.8.9' }]),
    ],
    getDefaultItems: [{ payload: { success: true, items: [{ server_ip: 'd1', server_name: 'D1', mc_version: '1.8.9' }] } }],
    addItem: [{ payload: { success: true } }],
  });
  const controller = createServerListController({ bridge, quicklaunch, storage: fakeStorage({}), jwt: 'j1' });
  await controller.load();
  bridge.receives['server-list-error'][0]('servers.dat missing');
  await new Promise((resolve) => setTimeout(resolve, 0));
  assert.equal(controller.getState().errorMessage, `${SERVER_LIST_STRINGS.serverListErrorPrefix}servers.dat missing`);
  assert.ok(quicklaunch.calls.some(([method]) => method === 'getDefaultItems'));
  assert.equal(controller.getState().slots[0].server_name, 'D1');
  assert.equal(controller.getState().slots[0].default_server, true);
});

test('"User not logged in" schedules the unbounded 6e4 ms retry', async () => {
  const timers = [];
  const quicklaunch = fakeQuicklaunch({ getItems: [{ payload: { err: 'User not logged in' } }] });
  const controller = createServerListController({
    bridge: fakeBridge(),
    quicklaunch,
    storage: fakeStorage({}),
    jwt: 'j1',
    scheduleTimer: (fn, ms) => timers.push([fn, ms]),
  });
  await controller.load();
  assert.equal(timers.length, 1);
  assert.equal(timers[0][1], ITEMS_RETRY_MS);
  assert.equal(ITEMS_RETRY_MS, 6e4);
});

test('addItem failures surface the payload error; a bare non-success surfaces the recovered import error', async () => {
  const bridge = fakeBridge();
  const servers = [{ ip: { value: 'x' }, name: { value: 'X' } }];
  // Recovered: payload.error -> x(payload.error) verbatim.
  const quicklaunch = fakeQuicklaunch({
    getItems: [okItems([])],
    addItem: [{ payload: { error: 'backend down' } }],
  });
  const controller = createServerListController({ bridge, quicklaunch, storage: fakeStorage({}), jwt: 'j1' });
  await controller.load();
  controller.handleReceived({ value: { servers: { value: { value: servers } } } });
  await new Promise((resolve) => setTimeout(resolve, 0));
  assert.equal(controller.getState().errorMessage, 'backend down');
  // Recovered else branch (neither error nor success): importAddError.
  const fallback = fakeQuicklaunch({
    getItems: [okItems([])],
    addItem: [{ payload: { success: false } }],
  });
  const fallbackController = createServerListController({ bridge: fakeBridge(), quicklaunch: fallback, storage: fakeStorage({}), jwt: 'j1' });
  await fallbackController.load();
  fallbackController.handleReceived({ value: { servers: { value: { value: servers } } } });
  await new Promise((resolve) => setTimeout(resolve, 0));
  assert.equal(fallbackController.getState().errorMessage, SERVER_LIST_STRINGS.importAddError);
});

test('payload without the servers nesting seeds defaults (recovered else branch)', async () => {
  const bridge = fakeBridge();
  const quicklaunch = fakeQuicklaunch({
    getItems: [okItems([])],
    getDefaultItems: [{ payload: { success: true, items: [] } }],
  });
  const controller = createServerListController({ bridge, quicklaunch, storage: fakeStorage({}), jwt: 'j1' });
  await controller.load();
  controller.handleReceived({ value: { servers: { value: { value: null } } } });
  await new Promise((resolve) => setTimeout(resolve, 0));
  assert.ok(quicklaunch.calls.some(([method]) => method === 'getDefaultItems'));
});

test('success false without an error message shows the recovered check error', async () => {
  const quicklaunch = fakeQuicklaunch({ getItems: [{ payload: { success: false } }] });
  const controller = createServerListController({ bridge: fakeBridge(), quicklaunch, storage: fakeStorage({}), jwt: 'j1' });
  await controller.load();
  assert.equal(controller.getState().errorMessage, SERVER_LIST_STRINGS.checkError);
});

test('swapSlots swaps the two positions (recovered K drop handler)', () => {
  const controller = createServerListController({ bridge: fakeBridge(), quicklaunch: fakeQuicklaunch({ getItems: [okItems([])] }), storage: fakeStorage({}), jwt: 'j1' });
  controller.swapSlots(1, 3);
  const state = controller.getState();
  assert.equal(state.slots[1].position, 3);
  assert.equal(state.slots[3].position, 1);
});

test('recovered strings and call shapes appear verbatim in the bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  for (const value of Object.values(SERVER_LIST_STRINGS)) {
    assert.ok(bundleText.includes(value), `missing string: ${value}`);
  }
  assert.ok(bundleText.includes('get-server-list-file'));
  assert.ok(bundleText.includes('QuickLaunchService.getItems'));
  assert.ok(bundleText.includes('QuickLaunchService.getDefaultItems'));
  assert.ok(bundleText.includes('QuickLaunchService.addItem'));
  assert.ok(bundleText.includes('LAUNCHER_QUICK_LAUNCH_ADD'));
  assert.ok(bundleText.includes('await launcherApp.invokeLaunchAppMethod("getMinecraftDir")'));
  assert.ok(bundleText.includes('setTimeout(G,C)'));
  assert.ok(bundleText.includes('const w=10,k=3,C=6e4'));
  assert.ok(bundleText.includes('o.value.servers.value.value'));
});
