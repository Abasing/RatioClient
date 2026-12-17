/**
 * Modal-stack tests (modules 25073 + 10050): the recovered reducer shape
 * (a stack array: SHOW prepends + dedupes, HIDE removes, CLEAR empties),
 * the action creators over the UI_MODAL_* types, getCurrentModal (the head
 * consumed by 69448's countdown guard) and verbatim bundle strings.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { existsSync, readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';
import {
  MODAL_ACTION_TYPES,
  MODAL_STATE,
  createModalStack,
  getCurrentModal,
  modalActions,
  modalReducer,
} from '../src/modal-stack.js';

const here = dirname(fileURLToPath(import.meta.url));
const bundlePath = join(here, '..', '..', '..', 'reference', 'asar', 'app', 'static', 'js', 'main.a563641a.js');
const bundleExists = existsSync(bundlePath);
const bundleText = bundleExists ? readFileSync(bundlePath, 'utf8') : '';

test('recovered constants: UI_MODAL_* types and the empty stack default', () => {
  assert.deepEqual(MODAL_ACTION_TYPES, {
    UI_MODAL_SHOW: 'UI_MODAL_SHOW',
    UI_MODAL_HIDE: 'UI_MODAL_HIDE',
    UI_MODAL_CLEAR: 'UI_MODAL_CLEAR',
  });
  assert.deepEqual(MODAL_STATE, []);
});

test('modalReducer: SHOW prepends and dedupes the previous occurrence', () => {
  let state = modalReducer(undefined, { type: MODAL_ACTION_TYPES.UI_MODAL_SHOW, payload: 'minecraft-update-available' });
  assert.deepEqual(state, ['minecraft-update-available']);
  state = modalReducer(state, { type: MODAL_ACTION_TYPES.UI_MODAL_SHOW, payload: 'jar-patcher' });
  assert.deepEqual(state, ['jar-patcher', 'minecraft-update-available']);
  // Re-showing an existing name moves it to the head instead of duplicating.
  state = modalReducer(state, { type: MODAL_ACTION_TYPES.UI_MODAL_SHOW, payload: 'minecraft-update-available' });
  assert.deepEqual(state, ['minecraft-update-available', 'jar-patcher']);
});

test('modalReducer: HIDE removes the named entry; unknown entries leave the rest', () => {
  let state = ['jar-patcher', 'minecraft-update-available'];
  state = modalReducer(state, { type: MODAL_ACTION_TYPES.UI_MODAL_HIDE, payload: 'jar-patcher' });
  assert.deepEqual(state, ['minecraft-update-available']);
  state = modalReducer(state, { type: MODAL_ACTION_TYPES.UI_MODAL_HIDE, payload: 'not-shown' });
  assert.deepEqual(state, ['minecraft-update-available']);
});

test('modalReducer: CLEAR empties; unknown actions return the state unchanged', () => {
  let state = modalReducer(['jar-patcher'], { type: MODAL_ACTION_TYPES.UI_MODAL_CLEAR });
  assert.deepEqual(state, []);
  state = modalReducer(['jar-patcher'], { type: 'SOMETHING_ELSE', payload: 'x' });
  assert.deepEqual(state, ['jar-patcher']);
});

test('modalActions dispatch the recovered payload shapes', () => {
  const dispatches = [];
  const actions = modalActions((action) => dispatches.push(action));
  actions.showModal('minecraft-update-available');
  actions.hideModal('jar-patcher');
  actions.clearModals();
  assert.deepEqual(dispatches, [
    { type: 'UI_MODAL_SHOW', payload: 'minecraft-update-available' },
    { type: 'UI_MODAL_HIDE', payload: 'jar-patcher' },
    { type: 'UI_MODAL_CLEAR' },
  ]);
});

test('getCurrentModal: the stack head, null when empty', () => {
  assert.equal(getCurrentModal(['jar-patcher', 'other']), 'jar-patcher');
  assert.equal(getCurrentModal([]), null);
  assert.equal(getCurrentModal(MODAL_STATE), null);
});

test('createModalStack: dispatch reduces and notifies subscribers', () => {
  const stack = createModalStack();
  const seen = [];
  const unsubscribe = stack.subscribe((state) => seen.push([...state]));
  stack.actions.showModal('first');
  stack.actions.showModal('second');
  assert.equal(stack.getCurrentModal(), 'second');
  stack.actions.hideModal('second');
  assert.equal(stack.getCurrentModal(), 'first');
  stack.actions.clearModals();
  assert.deepEqual(stack.getState(), []);
  // subscribe emits the current state immediately (the convention used by
  // the other reconstructed controllers).
  assert.deepEqual(seen, [[], ['first'], ['second', 'first'], ['first'], []]);
  unsubscribe();
  stack.actions.showModal('after');
  assert.equal(seen.length, 5, 'unsubscribed listeners stop receiving');
});

test('round-4 modal-stack strings appear verbatim in the bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  for (const shape of [
    'UI_MODAL_SHOW',
    'UI_MODAL_HIDE',
    'UI_MODAL_CLEAR',
    'clearModals',
    'hideModal',
    'showModal',
  ]) {
    assert.ok(bundleText.includes(shape), `missing shape: ${shape}`);
  }
});
