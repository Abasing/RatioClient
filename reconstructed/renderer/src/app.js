/**
 * Main-window composition for the reconstructed renderer (app entry).
 *
 * Mirrors the original single-script dual-window pattern: the window role
 * comes from the URL (app.html = main window). Composition order follows the
 * recovered evidence: title bar (17685), login flow (35943) until
 * authenticated, then the main screen with the play section (63016) and the
 * jar-patcher progress modal (62186); updater (49051), minecraft-update
 * (83245) and restart-machine (98285) modals mount hidden; the error modal
 * family (15041) listens on the whitelisted error surfaces; the boot gate
 * reports appLoaded through the 41362 call site once mounted. The
 * broker-fed error surfaces mount their own recovered handlers: the launch
 * error modal (94692), the sanity-error modal (49682) and the check-auth
 * re-poll with the legacy mc-auth-modal (13716); all three are app-window
 * only (the chat bundle contains none of these handlers).
 */
import { createBridge } from './bridge.js';
import { createStore, createJsonStorage } from './store.js';
import { installAdditionalArgsHook, reportAppLoaded } from './boot-gate.js';
import { mountTitleBar } from './titlebar.js';
import { createLoginController, mountLoginScreen } from './login-screen.js';
import { mountPlaySection } from './play-section.js';
import { createJarUpdateController } from './jar-update-controller.js';
import { mountJarProgressModal } from './jar-progress.js';
import { createUpdaterPoller, mountUpdaterModal } from './updater-modals.js';
import { connectErrorHandler } from './error-handler.js';
import { connectLaunchErrors } from './launch-errors.js';
import { connectSanityErrors } from './sanity-errors.js';
import { connectAuthStatusWatcher } from './auth-status.js';

/** Launch flags read from jsonStorage (63016 call sites: betaJar, testJar, optifine). */
const readLaunchFlags = (storage) => ({
  betaJar: storage.get('betaJar'),
  testJar: storage.get('testJar'),
  optifine: storage.get('optifine'),
});

export const bootstrapMainWindow = async (root, options = {}) => {
  const bridge = options.bridge || createBridge();
  const storage = options.storage || createJsonStorage(bridge);
  await storage.load();
  const store = options.store || createStore(storage.get ? { ...readLaunchFlags(storage) } : {});
  const jarUpdateController =
    options.jarUpdateController || createJarUpdateController(bridge, storage);

  installAdditionalArgsHook(bridge);
  mountTitleBar(root, bridge);
  connectErrorHandler(root, bridge);
  // Broker-fed error surfaces (94692 launcher-error, 49682 sanity-error,
  // 13716 check-auth re-poll + legacy mc-auth-modal), each wired by its own
  // recovered module. App-window only: the chat bundle contains none of
  // these handlers (main.ce9e20dd.js).
  connectLaunchErrors(root, bridge);
  connectSanityErrors(root, bridge);
  connectAuthStatusWatcher(root, bridge);

  const loginDone = options.loginDone
    ? Promise.resolve(options.loginDone)
    : new Promise((resolve) => {
        const controller = createLoginController({
          bridge,
          onAuthenticated: () => {
            screen.unmount();
            resolve(true);
          },
          onError: (message) => screen.showError(message),
        });
        const screen = mountLoginScreen(root, controller);
        controller.start();
      });

  await loginDone;

  const main = document.createElement('main');
  main.className = 'main-screen';
  root.appendChild(main);

  const play = mountPlaySection(main, { bridge, jarUpdateController, store });
  mountJarProgressModal(main, jarUpdateController);
  await play.refreshVersions();

  const poller = createUpdaterPoller({ bridge, onState: render });
  const renderUpdater = mountUpdaterModal(main, poller);
  function render(state) {
    renderUpdater(state);
  }
  poller.start();

  reportAppLoaded(bridge);
  return { bridge, store, jarUpdateController, play, poller };
};
