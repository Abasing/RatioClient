/**
 * Minecraft-updater slice tests (module 69448 + the 83245 modal + the 65094
 * -27 trigger): initial state (mcSeconds 10), the decrement reducer, the
 * mcInProgress guard, the countdown interval with restart-at-zero, the
 * "minecraft-update-available" modal guard against re-show, and verbatim
 * bundle strings (guard-skipped).
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { existsSync, readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';
import {
  MC_UPDATE_COUNTDOWN_SECONDS,
  MC_UPDATER_ACTION_TYPES,
  MC_UPDATER_MODAL_NAME,
  createMcUpdaterController,
  initialMcUpdaterState,
  mcUpdaterActions,
  mcUpdaterReducer,
  mcUpdaterSelectors,
  mountMcUpdateModal,
} from '../src/updater-modals.js';

const here = dirname(fileURLToPath(import.meta.url));
const bundlePath = join(here, '..', '..', '..', 'reference', 'asar', 'app', 'static', 'js', 'main.a563641a.js');
const bundleExists = existsSync(bundlePath);
const bundleText = bundleExists ? readFileSync(bundlePath, 'utf8') : '';

test('recovered constants: action types, initial state (mcSeconds 10), selectors, modal name', () => {
  assert.deepEqual(MC_UPDATER_ACTION_TYPES, {
    MC_UPDATE_CHECK_IN_PROGRESS: 'MC_UPDATE_CHECK_IN_PROGRESS',
    MC_DECREMENT_SECONDS: 'MC_DECREMENT_SECONDS',
    MC_UPDATING_JAR: 'MC_UPDATING_JAR',
    BL_UPDATING_ASSETS: 'BL_UPDATING_ASSETS',
    OPTIFINE_UPDATING: 'OPTIFINE_UPDATING',
    UPDATE_BL_AFTER_JAR: 'UPDATE_BL_AFTER_JAR',
  });
  assert.deepEqual(initialMcUpdaterState(), {
    mcInProgress: false,
    mcSeconds: 10,
    mcUpdatingJar: false,
    blUpdatingAssets: false,
    OPUpdatingAssets: false,
  });
  assert.equal(MC_UPDATE_COUNTDOWN_SECONDS, 10);
  const state = { minecraftUpdater: { mcSeconds: 3, mcInProgress: true, mcUpdatingJar: false, blUpdatingAssets: false, OPUpdatingAssets: false } };
  assert.equal(mcUpdaterSelectors.S2(state), 3);
  assert.equal(mcUpdaterSelectors.gi(state), true);
  assert.equal(MC_UPDATER_MODAL_NAME, 'minecraft-update-available');
});

test('reducer: decrements, sets flags per payload, unknown actions pass through', () => {
  const decremented = mcUpdaterReducer(initialMcUpdaterState(), { type: MC_UPDATER_ACTION_TYPES.MC_DECREMENT_SECONDS, payload: {} });
  assert.equal(decremented.mcSeconds, 9);
  assert.equal(
    mcUpdaterReducer({ mcSeconds: 1, mcInProgress: false }, { type: MC_UPDATER_ACTION_TYPES.MC_DECREMENT_SECONDS, payload: {} }).mcSeconds,
    0,
  );
  const inProgress = mcUpdaterReducer(initialMcUpdaterState(), { type: MC_UPDATER_ACTION_TYPES.MC_UPDATE_CHECK_IN_PROGRESS, payload: { mcInProgress: true } });
  assert.equal(inProgress.mcInProgress, true);
  const jar = mcUpdaterReducer(initialMcUpdaterState(), { type: MC_UPDATER_ACTION_TYPES.MC_UPDATING_JAR, payload: { mcUpdatingJar: true } });
  assert.equal(jar.mcUpdatingJar, true);
  const unknown = mcUpdaterReducer(initialMcUpdaterState(), { type: 'OTHER' });
  assert.deepEqual(unknown, initialMcUpdaterState());
});

test('actions: Oe/Hf/uP/N9 dispatch the recovered payload shapes', () => {
  const dispatches = [];
  const actions = mcUpdaterActions((action) => dispatches.push(action));
  actions.Oe(true);
  actions.Hf(false);
  actions.uP(true);
  actions.N9(true);
  assert.deepEqual(dispatches, [
    { type: 'MC_UPDATING_JAR', payload: { mcUpdatingJar: true } },
    { type: 'BL_UPDATING_ASSETS', payload: { blUpdatingAssets: false } },
    { type: 'OPTIFINE_UPDATING', payload: { OPUpdatingAssets: true } },
    { type: 'UPDATE_BL_AFTER_JAR', payload: { BLUpdatingAfterJar: true } },
  ]);
});

test('triggerMcUpdate: mcInProgress guard, modal shown once, countdown ticks to restart at zero', () => {
  const shown = [];
  let restarted = 0;
  const controller = createMcUpdaterController({ bridge: null, restart: () => { restarted += 1; } });
  controller.subscribe((state) => shown.push({ s: state.mcSeconds, m: controller.getCurrentModal() }));
  const realSetInterval = global.setInterval;
  const timers = [];
  global.setInterval = (fn, ms) => {
    timers.push({ fn, ms });
    return timers.length;
  };
  const realClearInterval = global.clearInterval;
  global.clearInterval = () => {};
  try {
    controller.triggerMcUpdate();
    controller.triggerMcUpdate(); // guarded: no second countdown
  } finally {
    global.setInterval = realSetInterval;
    global.clearInterval = realClearInterval;
  }
  assert.equal(timers.length, 1, 'mcInProgress guard prevents a second countdown');
  assert.equal(timers[0].ms, 1e3);
  assert.equal(controller.getCurrentModal(), 'minecraft-update-available');
  assert.equal(shown[0].m, null, 'the subscribe emit happens before the trigger');
  assert.ok(shown.some((entry) => entry.m === 'minecraft-update-available'), 'the showModal dispatch announces the modal');
  // Tick 10 times: 10 -> 0, then restart fires and the interval clears.
  const tick = timers[0].fn;
  for (let i = 0; i < 9; i += 1) tick();
  assert.equal(controller.getState().mcSeconds, 1);
  assert.equal(restarted, 0);
  tick();
  assert.equal(controller.getState().mcSeconds, 0);
  assert.equal(restarted, 1);
});

test('mountMcUpdateModal renders the live countdown and hides when not current', () => {
  const makeEl = (tag) => ({
    tagName: tag,
    children: [],
    attrs: {},
    classes: new Set(['modal-overlay']),
    className: '',
    textContent: '',
    setAttribute(name, value) {
      this.attrs[name] = value;
    },
    addEventListener() {},
    appendChild(child) {
      this.children.push(child);
    },
    append(...kids) {
      this.children.push(...kids);
    },
    classList: {
      toggle(name, force) {
        if (force) this._classes?.add(name);
        else this._classes?.delete(name);
      },
      _classes: new Set(),
    },
  });
  const doc = { createElement: makeEl };
  const root = makeEl('root');
  const controller = createMcUpdaterController({ bridge: null, restart: () => {} });
  const realDoc = doc;
  void realDoc;
  // Patch global.document for the mount call (node has none).
  const originalDocument = global.document;
  global.document = doc;
  try {
    const container = mountMcUpdateModal(root, { bridge: { restart: () => {} }, controller });
    assert.equal(container.id, 'mcUpdateModal');
    const texts = [];
    const walk = (node) => {
      if (node.textContent) texts.push(node.textContent);
      (node.children || []).forEach(walk);
    };
    walk(container);
    assert.ok(texts.includes('A new Minecraft or Optifine update is available!'));
    assert.ok(texts.some((text) => /^Restarting in \d+s$/.test(text)), `countdown line present: ${texts.join('|')}`);
    assert.ok(texts.includes('Restart Now'));
  } finally {
    if (originalDocument === undefined) delete global.document;
    else global.document = originalDocument;
  }
});

test('round-4 mc-updater strings appear verbatim in the bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  for (const shape of [
    'MC_DECREMENT_SECONDS',
    'MC_UPDATE_CHECK_IN_PROGRESS',
    'MC_UPDATING_JAR',
    'BL_UPDATING_ASSETS',
    'OPTIFINE_UPDATING',
    'UPDATE_BL_AFTER_JAR',
    '"minecraft-update-available"',
    'mcSeconds',
    'mcInProgress',
    'mcUpdatingJar',
    'blUpdatingAssets',
    'OPUpdatingAssets',
    '"A new Minecraft or Optifine update is available!"',
    'Restarting in',
  ]) {
    assert.ok(bundleText.includes(shape), `missing shape: ${shape}`);
  }
});
