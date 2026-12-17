/**
 * Jar-patcher modal tests (module 71039): the premium video pool and the
 * random pick, the insider gating (banner offset, icon, Upgrade Now, store
 * link), the hideJarPatcherModal checkbox initialization and persist with
 * the shipped e.select() quirk, the Cancel Launch -> closeClient flow with
 * the "Patching..." disabled state, and verbatim bundle strings.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { existsSync, readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';
import {
  CLIENT_HIDE_JAR_PATCHING_KEY,
  JAR_PATCHER_MODAL_NAME,
  JAR_PATCHER_PREMIUM_VIDEOS,
  JAR_PATCHER_STORE_URL,
  JAR_PATCHER_STRINGS,
  createJarPatcherModalController,
  handleHideJarPatcherClick,
  isJarPatcherCurrent,
  pickPremiumVideo,
} from '../src/jar-patcher-modal.js';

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

test('recovered constants: video pool, modal name, store URL, strings, storage key', () => {
  assert.deepEqual(JAR_PATCHER_PREMIUM_VIDEOS, [
    'static/media/cloaks.1cf029ae4a4e55d7cd63.mp4',
    'static/media/early_access.0ab6f6c5974be16c06cf.mp4',
    'static/media/free_emotes.804977daedf91d3f77fd.mp4',
    'static/media/mini_me.4b7dacc712abc69033a6.mp4',
  ]);
  assert.equal(JAR_PATCHER_MODAL_NAME, 'jar-patcher');
  assert.equal(
    JAR_PATCHER_STORE_URL,
    'https://store.badlion.net/category/premium?utm_campaign=JarPatcher&utm_medium=launcher&utm_source=Patching-popup',
  );
  assert.deepEqual(JAR_PATCHER_STRINGS, {
    title: 'Update Available',
    minecraftVersion: 'Minecraft Version',
    hideLabel: 'Hide this window when patching',
    upgradeNow: 'Upgrade Now',
    patching: 'Patching...',
    cancelLaunch: 'Cancel Launch',
  });
  assert.equal(CLIENT_HIDE_JAR_PATCHING_KEY, 'client_hide_jar_patching');
});

test('pickPremiumVideo: lodash-random equivalent over the pool', () => {
  assert.equal(pickPremiumVideo(JAR_PATCHER_PREMIUM_VIDEOS, () => 0), JAR_PATCHER_PREMIUM_VIDEOS[0]);
  assert.equal(pickPremiumVideo(JAR_PATCHER_PREMIUM_VIDEOS, () => 0.999), JAR_PATCHER_PREMIUM_VIDEOS[3]);
  const seen = new Set();
  for (let i = 0; i < 50; i += 1) seen.add(pickPremiumVideo(JAR_PATCHER_PREMIUM_VIDEOS, Math.random));
  assert.equal(seen.size, 4);
});

test('checkbox click: the shipped e.select() quirk then the jsonStorage persist', () => {
  const selected = [];
  const checkbox = {
    checked: true,
    select: () => selected.push('select'),
  };
  const storage = fakeStorage();
  handleHideJarPatcherClick(checkbox, storage);
  assert.deepEqual(selected, ['select'], 'the e.select() call happens before the persist');
  assert.equal(storage.get(CLIENT_HIDE_JAR_PATCHING_KEY), true);
  handleHideJarPatcherClick({ checked: false }, storage);
  assert.equal(storage.get(CLIENT_HIDE_JAR_PATCHING_KEY), false);
  handleHideJarPatcherClick(null, storage);
  assert.equal(storage.get(CLIENT_HIDE_JAR_PATCHING_KEY), false);
});

test('controller: Cancel Launch invokes closeClient only when not patching; patching flag swaps the label data', () => {
  const closed = [];
  let patching = false;
  const controller = createJarPatcherModalController({
    bridge: null,
    storage: fakeStorage(),
    isPatching: () => patching,
    onCloseClient: () => closed.push('closeClient'),
  });
  controller.cancelLaunch();
  assert.deepEqual(closed, ['closeClient']);
  patching = true;
  controller.cancelLaunch();
  assert.deepEqual(closed, ['closeClient'], 'no closeClient while patching');
  assert.equal(controller.getState().patching, true);
});

test('controller: insider gating state drives the banner layout flags', () => {
  const insiderPlus = createJarPatcherModalController({
    bridge: null,
    storage: fakeStorage(),
    isInsider: () => true,
    isPremiumPlus: () => true,
  });
  assert.equal(insiderPlus.getState().isInsider, true);
  assert.equal(insiderPlus.getState().isPremiumPlus, true);
  const outsider = createJarPatcherModalController({ bridge: null, storage: fakeStorage() });
  assert.equal(outsider.getState().isInsider, false);
});

test('isJarPatcherCurrent: matches the recovered modal name', () => {
  assert.equal(isJarPatcherCurrent(() => 'jar-patcher'), true);
  assert.equal(isJarPatcherCurrent(() => 'minecraft-update-available'), false);
});

test('round-4 jar-patcher strings appear verbatim in the bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  for (const shape of [
    '"jar-patcher"',
    '"Update Available"',
    '"Minecraft Version"',
    '"Hide this window when patching"',
    '"Upgrade Now"',
    '"Patching..."',
    '"Cancel Launch"',
    'hideJarPatcherModal',
    '"client_hide_jar_patching"',
    'store.badlion.net/category/premium?utm_campaign=JarPatcher',
    'premiumWithText',
    'premiumPlusWithText',
    'jarPatcherIcon',
    'static/media/cloaks.',
    'static/media/early_access.',
    'static/media/free_emotes.',
    'static/media/mini_me.',
  ]) {
    assert.ok(bundleText.includes(shape), `missing shape: ${shape}`);
  }
});
