/**
 * Updater / Minecraft-update / restart-machine modals for the reconstructed
 * renderer.
 *
 * Evidence:
 * - recovered module 49051 (electron-updater modal): active only when
 *   window.electronMode && window.electronAppOrUpdater === "app"; invokes
 *   "check-for-updates" on a poll interval, listens for "update-available",
 *   "update-not-available" and "error", and auto-hides the shown modal after
 *   60 seconds (6e4 ms in the recovered text); the restart button calls
 *   launcherApp.restart() (75222 call site).
 * - recovered module 83245 (minecraft-update-available modal): restart button
 *   calls launcherApp.restart(); countdown seconds come from the 69448 slice
 *   selector; the modal text is "A new Minecraft or Optifine update is
 *   available!".
 * - recovered module 98285 (restart-machine modals): the confirm action
 *   invokes launchApp.restartMachine; strings "Restart Required" /
 *   "Restart Now". The restart-machine modal family itself is reconstructed
 *   with the recovered strings and both variants (update/uninstall) in
 *   src/broker-events.js, driven by the restart_machine broker event; the
 *   stub here carried the error-modal-restart title (module 15041) and a
 *   paraphrased body that does not occur in the bundle, so it was removed
 *   during the broker-events reconciliation.
 */
import { createBridge } from './bridge.js';
import { MODAL_ACTION_TYPES } from './modal-stack.js';

export const UPDATER_POLL_INTERVAL_MS = 300000;
export const UPDATER_HIDE_TIMEOUT_MS = 60000;
export const UPDATER_MODAL_TITLE = 'Update Available';
export const UPDATER_MODAL_TEXT = 'An update is available for your client!';
export const MC_UPDATE_MODAL_TEXT = 'A new Minecraft or Optifine update is available!';

/**
 * Minecraft-updater slice, recovered from module 69448
 * (recovered/renderer/modules/69448-minecraft-updater-slice.js; minified
 * export keys preserved): selectors S2/gi/hy/b7/WK, actions Qg/Oe/Hf/uP/N9,
 * reducer Tk. State {mcInProgress: false, mcSeconds: 10, mcUpdatingJar: false,
 * blUpdatingAssets: false, OPUpdatingAssets: false}. triggerMcUpdate guards on
 * mcInProgress and starts the countdown; startMcUpdateCountdown shows the
 * "minecraft-update-available" modal unless it is already the current modal
 * (the modal-stack head, module 25073 via 35908's modalModule), then ticks a
 * 1e3 ms interval that decrements mcSeconds and calls launcherApp.restart()
 * when it reaches zero. The recovered reducer decrement reads through a
 * decompiler-shadowed binding (`e.mcSeconds` where e is the module param);
 * the effective bundle behavior is state.mcSeconds - 1 and is implemented as
 * such here.
 */
export const MC_UPDATER_ACTION_TYPES = {
  MC_UPDATE_CHECK_IN_PROGRESS: 'MC_UPDATE_CHECK_IN_PROGRESS',
  MC_DECREMENT_SECONDS: 'MC_DECREMENT_SECONDS',
  MC_UPDATING_JAR: 'MC_UPDATING_JAR',
  BL_UPDATING_ASSETS: 'BL_UPDATING_ASSETS',
  OPTIFINE_UPDATING: 'OPTIFINE_UPDATING',
  UPDATE_BL_AFTER_JAR: 'UPDATE_BL_AFTER_JAR',
};

export const MC_UPDATER_MODAL_NAME = 'minecraft-update-available';
/** Recovered initial mcSeconds. */
export const MC_UPDATE_COUNTDOWN_SECONDS = 10;
export const MC_UPDATE_TICK_MS = 1e3;

export const mcUpdaterSelectors = {
  S2: (state) => state.minecraftUpdater.mcSeconds,
  gi: (state) => state.minecraftUpdater.mcInProgress,
  hy: (state) => state.minecraftUpdater.mcUpdatingJar,
  b7: (state) => state.minecraftUpdater.blUpdatingAssets,
  WK: (state) => state.minecraftUpdater.OPUpdatingAssets,
};

export const initialMcUpdaterState = () => ({
  mcInProgress: false,
  mcSeconds: MC_UPDATE_COUNTDOWN_SECONDS,
  mcUpdatingJar: false,
  blUpdatingAssets: false,
  OPUpdatingAssets: false,
});

export const mcUpdaterReducer = (state = initialMcUpdaterState(), action) => {
  if (action.type === MC_UPDATER_ACTION_TYPES.MC_DECREMENT_SECONDS) {
    return { ...state, mcSeconds: state.mcSeconds - 1 };
  }
  if (action.type === MC_UPDATER_ACTION_TYPES.MC_UPDATE_CHECK_IN_PROGRESS) {
    return { ...state, mcInProgress: action.payload.mcInProgress };
  }
  if (action.type === MC_UPDATER_ACTION_TYPES.MC_UPDATING_JAR) {
    return { ...state, mcUpdatingJar: action.payload.mcUpdatingJar };
  }
  if (action.type === MC_UPDATER_ACTION_TYPES.BL_UPDATING_ASSETS) {
    return { ...state, blUpdatingAssets: action.payload.blUpdatingAssets };
  }
  if (action.type === MC_UPDATER_ACTION_TYPES.OPTIFINE_UPDATING) {
    return { ...state, OPUpdatingAssets: action.payload.OPUpdatingAssets };
  }
  if (action.type === MC_UPDATER_ACTION_TYPES.UPDATE_BL_AFTER_JAR) {
    return { ...state, BLUpdatingAfterJar: action.payload.BLUpdatingAfterJar };
  }
  return state;
};

export const mcUpdaterActions = (dispatch) => ({
  Oe: (mcUpdatingJar) => dispatch({ type: MC_UPDATER_ACTION_TYPES.MC_UPDATING_JAR, payload: { mcUpdatingJar } }),
  Hf: (blUpdatingAssets) => dispatch({ type: MC_UPDATER_ACTION_TYPES.BL_UPDATING_ASSETS, payload: { blUpdatingAssets } }),
  uP: (OPUpdatingAssets) => dispatch({ type: MC_UPDATER_ACTION_TYPES.OPTIFINE_UPDATING, payload: { OPUpdatingAssets } }),
  N9: (BLUpdatingAfterJar) => dispatch({ type: MC_UPDATER_ACTION_TYPES.UPDATE_BL_AFTER_JAR, payload: { BLUpdatingAfterJar } }),
});

/**
 * triggerMcUpdate (Qg) + startMcUpdateCountdown, with the modal stack wired
 * through modal-stack.js (the 35908 modalModule equivalent). `getCurrentModal`
 * mirrors the recovered showModal/hideModal/getCurrentModal destructuring;
 * the countdown restarts the app through bridge.restart() at zero.
 */
export const createMcUpdaterController = ({ bridge, onStateChange = () => {}, restart = () => bridge && bridge.restart && bridge.restart() } = {}) => {
  let state = initialMcUpdaterState();
  let tickTimer = null;
  // The modal stack (module 25073) this slice reads the current modal from.
  const modals = [];
  const listeners = new Set();
  const emit = () => listeners.forEach((listener) => listener({ ...state }));
  const dispatch = (action) => {
    state = mcUpdaterReducer(state, action);
    if (action.type === MODAL_ACTION_TYPES.UI_MODAL_SHOW) modals.unshift(action.payload);
    else if (action.type === MODAL_ACTION_TYPES.UI_MODAL_HIDE) {
      const index = modals.indexOf(action.payload);
      if (index !== -1) modals.splice(index, 1);
    } else if (action.type === MODAL_ACTION_TYPES.UI_MODAL_CLEAR) modals.length = 0;
    emit();
  };
  const getCurrentModal = () => (modals.length > 0 ? modals[0] : null);
  const showModal = (name) => dispatch({ type: MODAL_ACTION_TYPES.UI_MODAL_SHOW, payload: name });

  // Recovered startMcUpdateCountdown: show unless current, then a 1e3 ms
  // interval decrementing to a restart at zero.
  const startMcUpdateCountdown = () => {
    if (MC_UPDATER_MODAL_NAME !== getCurrentModal()) showModal(MC_UPDATER_MODAL_NAME);
    tickTimer = setInterval(() => {
      dispatch({ type: MC_UPDATER_ACTION_TYPES.MC_DECREMENT_SECONDS, payload: {} });
      if (mcUpdaterSelectors.S2({ minecraftUpdater: state }) === 0) {
        clearInterval(tickTimer);
        tickTimer = null;
        restart();
      }
    }, MC_UPDATE_TICK_MS);
  };

  // Recovered triggerMcUpdate: mcInProgress guard, then set + countdown.
  const triggerMcUpdate = () => {
    if (mcUpdaterSelectors.gi({ minecraftUpdater: state })) return;
    dispatch({ type: MC_UPDATER_ACTION_TYPES.MC_UPDATE_CHECK_IN_PROGRESS, payload: { mcInProgress: true } });
    startMcUpdateCountdown();
  };

  return {
    triggerMcUpdate,
    actions: mcUpdaterActions(dispatch),
    getState: () => ({ ...state }),
    getCurrentModal,
    showModal,
    hideModal: (name) => dispatch({ type: MODAL_ACTION_TYPES.UI_MODAL_HIDE, payload: name }),
    subscribe: (listener) => {
      listeners.add(listener);
      listener({ ...state });
      return () => listeners.delete(listener);
    },
    stop: () => {
      if (tickTimer) {
        clearInterval(tickTimer);
        tickTimer = null;
      }
    },
  };
};

export const createUpdaterPoller = ({ bridge, onState }) => {
  let pollTimer = null;
  let hideTimer = null;
  let shown = false;

  const hide = () => {
    shown = false;
    if (hideTimer) {
      clearTimeout(hideTimer);
      hideTimer = null;
    }
    onState({ shown });
  };

  return {
    start() {
      if (typeof window === 'undefined' || !window.electronMode || window.electronAppOrUpdater !== 'app') {
        return;
      }
      bridge.receive('update-available', () => {
        shown = true;
        if (hideTimer) clearTimeout(hideTimer);
        hideTimer = setTimeout(hide, UPDATER_HIDE_TIMEOUT_MS);
        onState({ shown, updateAvailable: true });
      });
      bridge.receive('update-not-available', () => {
        if (hideTimer) clearTimeout(hideTimer);
        onState({ shown: false, updateAvailable: false });
      });
      bridge.receive('error', () => {
        if (hideTimer) clearTimeout(hideTimer);
        onState({ shown: false, updateAvailable: false, error: true });
      });
      pollTimer = setInterval(() => {
        bridge.invoke('check-for-updates');
      }, UPDATER_POLL_INTERVAL_MS);
    },
    stop() {
      if (pollTimer) clearInterval(pollTimer);
      if (hideTimer) clearTimeout(hideTimer);
    },
    restart: () => bridge.restart(),
    isShown: () => shown,
  };
};

export const mountUpdaterModal = (root, poller) => {
  const container = document.createElement('div');
  container.className = 'modal-overlay';
  container.id = 'updaterModal';

  const panel = document.createElement('div');
  panel.className = 'modal-panel';

  const title = document.createElement('h2');
  title.textContent = UPDATER_MODAL_TITLE;

  const text = document.createElement('p');
  text.textContent = UPDATER_MODAL_TEXT;

  const restartButton = document.createElement('button');
  restartButton.textContent = 'Restart Now';
  restartButton.className = 'btn btn-primary';
  restartButton.addEventListener('click', () => poller.restart());

  panel.append(title, text, restartButton);
  container.appendChild(panel);
  root.appendChild(container);

  const render = ({ shown }) => {
    container.classList.toggle('hidden', !shown);
  };
  return render;
};

/**
 * The minecraft-update-available modal (module 83245) driven live by the
 * 69448 slice: the countdown line renders mcSeconds each tick and the modal
 * shows while the slice has the "minecraft-update-available" modal current.
 * The restart button calls launcherApp.restart() (the recovered 83245
 * action); the countdown auto-restart is the slice's restart-at-zero.
 */
export const mountMcUpdateModal = (root, { bridge, controller }) => {
  const container = document.createElement('div');
  container.className = 'modal-overlay hidden';
  container.id = 'mcUpdateModal';

  const panel = document.createElement('div');
  panel.className = 'modal-panel';

  const title = document.createElement('h2');
  title.textContent = 'Minecraft Update';

  const text = document.createElement('p');
  text.textContent = MC_UPDATE_MODAL_TEXT;

  const countdown = document.createElement('p');
  countdown.id = 'mcUpdateCountdown';

  const restartButton = document.createElement('button');
  restartButton.textContent = 'Restart Now';
  restartButton.className = 'btn btn-primary';
  restartButton.addEventListener('click', () => bridge.restart());

  panel.append(title, text, countdown, restartButton);
  container.appendChild(panel);
  root.appendChild(container);

  const render = (state) => {
    countdown.textContent = `Restarting in ${state.mcSeconds}s`;
    container.classList.toggle('hidden', !controller || controller.getCurrentModal() !== MC_UPDATER_MODAL_NAME);
  };
  if (controller) {
    controller.subscribe(render);
    render(controller.getState());
  } else {
    render({ mcSeconds: MC_UPDATE_COUNTDOWN_SECONDS });
  }
  return container;
};

// The restart-machine modal family (recovered module 98285) lives in
// src/broker-events.js: mountRestartMachineModals with the recovered
// strings and both variants (update/uninstall), driven by the
// restart_machine broker event. The stub that stood here carried the
// error-modal-restart title (module 15041) and a paraphrased body that
// does not occur in the bundle; it was removed in that reconciliation.
