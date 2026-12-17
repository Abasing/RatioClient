/**
 * Version-select tests (modules 34380 + 36916/73891/68462/56536 + 26463
 * remainder): the recovered option gates, the latest resolution and
 * selection persistence, the recently_used_versions pruning, the
 * mcVersion default fallback, the W5/Bx helpers and verbatim bundle
 * strings (guard-skipped like the existing suites).
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { existsSync, readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';
import {
  DEFAULT_VERSION,
  KIT_THEME,
  LEGACY_VERSION_PATTERN,
  VERSION_ACTION_TYPES,
  buildVersionOptions,
  createInitialVersionState,
  createVersionActions,
  createVersionSelectController,
  mountVersionSelect,
  toColorHex,
  truncateAtWord,
  versionSelectors,
} from '../src/version-select.js';

const here = dirname(fileURLToPath(import.meta.url));
const bundlePath = join(here, '..', '..', '..', 'reference', 'asar', 'app', 'static', 'js', 'main.a563641a.js');
const bundleExists = existsSync(bundlePath);
const bundleText = bundleExists ? readFileSync(bundlePath, 'utf8') : '';

const fakeStorage = (values = {}) => {
  const store = { ...values };
  return {
    get: (key) => store[key],
    set: (key, value) => {
      store[key] = value;
    },
  };
};

const VERSIONS = [
  { version: '1.8.9', buildType: 'PRODUCTION', latest: false, displayName: '1.8.9' },
  { version: '1.20', buildType: 'PRODUCTION', latest: false, displayName: '1.20' },
  { version: '1.21.1', buildType: 'PRODUCTION', latest: true, displayName: '1.21.1' },
  { version: '1.21.9', buildType: 'TEST', latest: false, displayName: '1.21.9-test' },
  { version: '1.21.8', buildType: 'INSIDER', latest: false, displayName: '1.21.8-insider' },
];

test('recovered constants: action types, selectors, default, legacy pattern, kit palette, initial state', () => {
  assert.deepEqual(VERSION_ACTION_TYPES, {
    VERSION_CHANGE: 'VERSION_CHANGE',
    SET_AVAIL_VERSIONS: 'SET_AVAIL_VERSIONS',
    SET_LATEST_VERSION: 'SET_LATEST_VERSION',
    UPDATE_RECENT_VERSIONS: 'UPDATE_RECENT_VERSIONS',
  });
  const state = { version: { version: '1.8.9', latestReleaseSelected: true, availableVersions: [1], latestVersion: '1.21.1', appVersion: '4.5.12' } };
  assert.equal(versionSelectors.HF(state), '1.8.9');
  assert.equal(versionSelectors.QL(state), true);
  assert.deepEqual(versionSelectors.tn(state), [1]);
  assert.equal(versionSelectors.CA(state), '1.21.1');
  assert.equal(versionSelectors.su(state), '4.5.12');
  assert.equal(DEFAULT_VERSION, '1.8.9');
  assert.equal(LEGACY_VERSION_PATTERN.test('1.7.10'), true);
  assert.equal(LEGACY_VERSION_PATTERN.test('1.20'), true);
  assert.equal(LEGACY_VERSION_PATTERN.test('1.21.1'), false);
  assert.equal(KIT_THEME.night, '#1f1f1f');
  assert.equal(KIT_THEME.blue, '#1dc3ff');
  assert.equal(KIT_THEME.transitionDuration, '200ms');
  assert.deepEqual(createInitialVersionState(), {
    version: { version: null, latestReleaseSelected: false, availableVersions: [], latestVersion: null, appVersion: null },
  });
});

test('26463 remainder: W5 truncates at the first space at/after the index; Bx pads hex to 6', () => {
  assert.equal(truncateAtWord('one two three', 5), 'one two...');
  assert.equal(truncateAtWord('one two three', 20), 'one two three');
  assert.equal(toColorHex(0xff0000), '#ff0000');
  assert.equal(toColorHex(0x1dc3ff), '#1dc3ff');
  assert.equal(toColorHex(255), '#ff0000');
});

test('option building: production always, test/insider gated, dedupe, legacy labels, latest entry', () => {
  const anon = buildVersionOptions(VERSIONS);
  assert.deepEqual(anon.options.map((option) => option.value), ['latest', '1.8.9', '1.20', '1.21.1']);
  assert.equal(anon.latestVersion, '1.21.1');
  assert.equal(anon.options[0].label, 'latest (1.21.1)');
  // The legacy pattern applies to 1.20 regardless of displayName.
  assert.equal(anon.options.find((option) => option.value === '1.20').label, '1.20 (legacy)');
  const tester = buildVersionOptions(VERSIONS, { isTester: true });
  assert.ok(tester.options.find((option) => option.value === '1.21.9'), 'TEST entry included for testers');
  assert.equal(tester.latestVersion, '1.21.1');
  const insider = buildVersionOptions(VERSIONS, { isInsider: true });
  assert.ok(insider.options.find((option) => option.value === '1.21.8'), 'INSIDER entry included for insiders');
  const both = buildVersionOptions(VERSIONS, { isTester: true, isInsider: true });
  assert.equal(both.options.filter((option) => option.value === '1.21.9').length, 1, 'dedupe by value');
  assert.equal(buildVersionOptions([]).options.length, 0);
  assert.equal(buildVersionOptions([]).latestVersion, '');
});

test('Bn persists mcVersion and latestReleaseSelected before dispatching; Pg/Kq payload shapes', () => {
  const dispatches = [];
  const storage = fakeStorage();
  const actions = createVersionActions(storage, (action) => dispatches.push(action));
  actions.Bn('1.21.1', true);
  assert.equal(storage.get('mcVersion'), '1.21.1');
  assert.equal(storage.get('latestReleaseSelected'), true);
  assert.deepEqual(dispatches, [{ type: 'VERSION_CHANGE', payload: { version: '1.21.1', latestReleaseSelected: true } }]);
  actions.Pg(VERSIONS);
  assert.deepEqual(dispatches[1], { type: 'SET_AVAIL_VERSIONS', payload: { availableVersions: VERSIONS } });
  actions.Kq('1.21.1');
  assert.deepEqual(dispatches[2], { type: 'SET_LATEST_VERSION', payload: { latestVersion: '1.21.1' } });
});

test('loadVersions: dispatches the list, prunes recently_used_versions (keeps snapshots), defaults when mcVersion missing', async () => {
  const invokes = [];
  const bridge = {
    invokeLaunchAppMethod: (method, cb) => {
      invokes.push(method);
      cb(JSON.stringify({ versions: VERSIONS }));
    },
  };
  const storage = fakeStorage({ recently_used_versions: { '1.8.9': 1, snapshots: 2, '2.0.0': 3 }, mcVersion: '9.9.9' });
  const controller = createVersionSelectController({ bridge, storage });
  const state = await controller.loadVersions();
  assert.deepEqual(invokes, ['getAvailableVersions']);
  assert.deepEqual(state.version.availableVersions, VERSIONS);
  assert.deepEqual(storage.get('recently_used_versions'), { '1.8.9': 1, snapshots: 2 });
  assert.equal(state.version.version, DEFAULT_VERSION, 'stored mcVersion not present -> default 1.8.9 selected');
  assert.equal(state.loading, false);
});

test('loadVersions: no pruning write when nothing changed; stored mcVersion present -> no default select', async () => {
  let setCalls = 0;
  const recent = { '1.8.9': 1, snapshots: 2 };
  const storage = fakeStorage({ recently_used_versions: { ...recent }, mcVersion: '1.8.9' });
  const raw = storage.set;
  storage.set = (key, value) => {
    setCalls += 1;
    raw(key, value);
  };
  const bridge = {
    invokeLaunchAppMethod: (method, cb) => cb(JSON.stringify({ versions: VERSIONS })),
  };
  const controller = createVersionSelectController({ bridge, storage });
  const state = await controller.loadVersions();
  assert.deepEqual(storage.get('recently_used_versions'), recent, 'unchanged map is not rewritten');
  assert.equal(setCalls, 0);
  assert.equal(state.version.version, null, 'mcVersion included -> no default selection');
});

test('loadVersions: empty recently_used_versions skips the pruning block; errors route to the recovered logger string', async () => {
  const logged = [];
  const bridge = {
    invokeLaunchAppMethod: () => {
      throw new Error('boom');
    },
    // The recovered guard calls launcherApp.logger through the wrapper.
  };
  const controller = createVersionSelectController({
    bridge,
    storage: fakeStorage({ recently_used_versions: {} }),
    logger: { error: (...args) => logged.push(args) },
  });
  await controller.loadVersions();
  assert.equal(logged.length, 1);
  assert.equal(logged[0][0], 'error getting client variable bounds from electron');
  assert.ok(logged[0][1] instanceof Error);
});

test('selectVersion: plain selection persists; latest resolves to the captured latest version', async () => {
  const bridge = {
    invokeLaunchAppMethod: (method, cb) => cb(JSON.stringify({ versions: VERSIONS })),
  };
  const storage = fakeStorage({ recently_used_versions: {}, mcVersion: '1.8.9' });
  const controller = createVersionSelectController({ bridge, storage });
  await controller.loadVersions();
  controller.selectVersion('1.20');
  assert.equal(controller.getState().version.version, '1.20');
  assert.equal(storage.get('mcVersion'), '1.20');
  assert.equal(storage.get('latestReleaseSelected'), false);
  controller.selectVersion('latest');
  assert.equal(controller.getState().version.version, '1.21.1', 'latest resolves to the latest: true entry');
  assert.equal(controller.getState().version.latestReleaseSelected, true);
  assert.equal(storage.get('latestReleaseSelected'), true);
});

test('applyLoadedSelection: slice version or 1.8.9; QL flips to latest', async () => {
  const bridge = {
    invokeLaunchAppMethod: (method, cb) => cb(JSON.stringify({ versions: VERSIONS })),
  };
  const controller = createVersionSelectController({ bridge, storage: fakeStorage({ recently_used_versions: {}, mcVersion: '1.8.9' }) });
  await controller.loadVersions();
  assert.equal(controller.applyLoadedSelection(false), DEFAULT_VERSION, 'HF falsy -> 1.8.9');
  assert.equal(controller.applyLoadedSelection(true), '1.21.1', 'QL set -> latest resolved');
});

test('mountVersionSelect: Version label, loading state, loaded options, change wiring', () => {
  const makeEl = (tag) => ({
    tagName: tag,
    children: [],
    dataset: {},
    attrs: {},
    listeners: {},
    className: '',
    textContent: '',
    value: '',
    disabled: false,
    selected: false,
    setAttribute(name, value) {
      this.attrs[name] = value;
    },
    addEventListener(name, fn) {
      this.listeners[name] = fn;
    },
    appendChild(child) {
      this.children.push(child);
    },
    append(...kids) {
      this.children.push(...kids);
    },
    replaceChildren(...kids) {
      this.children = kids;
    },
  });
  const doc = { createElement: makeEl };
  const root = makeEl('root');
  const bridge = {
    invokeLaunchAppMethod: (method, cb) => cb(JSON.stringify({ versions: VERSIONS })),
  };
  const controller = createVersionSelectController({ bridge, storage: fakeStorage({ recently_used_versions: {}, mcVersion: '1.8.9' }) });
  const view = mountVersionSelect(root, controller, { documentRef: doc });
  assert.equal(root.children.length, 1);
  const wrap = root.children[0];
  const label = wrap.children[0];
  assert.equal(label.textContent, 'Version');
  assert.ok(label.attrs.style.includes('text-transform: uppercase;'));
  const control = view.control;
  assert.equal(control.tagName, 'select');
  assert.equal(control.children[0].textContent, 'Loading...');
  assert.equal(control.disabled, true);

  return controller.loadVersions().then(() => {
    const production = control.children.filter((node) => !node.value.includes('test') && !node.value.includes('insider'));
    assert.equal(control.disabled, false);
    assert.ok(control.children.some((node) => node.value === '1.8.9'));
    assert.ok(control.children.some((node) => node.value === 'latest'));
    assert.ok(control.children.every((node) => node.value !== '1.21.9'), 'TEST entry hidden without isTester');
    assert.ok(production.length > 0);
    assert.equal(control.attrs['data-max-menu-height'], '145');
    assert.equal(typeof control.listeners.change, 'function');
    control.value = '1.20';
    control.listeners.change();
    assert.equal(controller.getState().version.version, '1.20');
  });
});

test('round-4 version-select strings appear verbatim in the bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  for (const shape of [
    '"error getting client variable bounds from electron"',
    '"recently_used_versions"',
    'getAvailableVersions',
    '"snapshots"',
    '"latest"',
    '"Loading..."',
    'VERSION_CHANGE',
    'SET_AVAIL_VERSIONS',
    'SET_LATEST_VERSION',
    'UPDATE_RECENT_VERSIONS',
    '"1.8.9"',
    '"latestReleaseSelected"',
    'availableVersions:',
    'latestVersion:',
    'appVersion:',
    '(1.7.10|1.14.4|1.15.2|1.16.4|1.20.2|1.20.6|1.19.2|1.20)',
    '(legacy)',
  ]) {
    assert.ok(bundleText.includes(shape), `missing shape: ${shape}`);
  }
});
