/**
 * Main-window composition for the reconstructed renderer (app entry).
 *
 * Mirrors the original single-script dual-window pattern: the window role
 * comes from the URL (app.html = main window). Composition order follows the
 * recovered evidence: title bar (17685), login flow (35943) until
 * authenticated, then the main screen with the play section (63016) and the
 * jar-patcher progress modal (62186); updater (49051), minecraft-update
 * (83245) and restart-machine (98285) modals mount hidden; the error modal
 * family (15041) listens on the updater error surface and the broker-fed
 * event surfaces (13716 check-auth poll, 49682 sanity-error, 94692
 * launcher-error) run app-window-side; the boot gate reports appLoaded
 * through the 41362 call site once mounted.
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
import {
  AUTH_POLL_DEFAULT_ERROR_TEXT,
  connectBrokerEventSurfaces,
  createAuthStatusPoller,
} from './broker-events.js';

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
  // Broker-fed event surfaces (13716 check-auth poll, 49682 sanity-error,
  // 94692 launcher-error); the module gates to the app-window role like the
  // bundle's useEffect guards, and the chat window subscribes to none of
  // these channels (main.ce9e20dd.js).
  connectBrokerEventSurfaces(root, { bridge });

  let loginSurface = null;
  // 13716 mounts the getAuthStatus poll inside the legacy auth modal for the
  // window lifetime; the reconstruction starts it with the login phase. The
  // original default branch dispatches showModal("mc-auth-modal"); the
  // reconstructed app surfaces the failure on the login screen with the
  // 13716 v.DEFAULT text (documented presentation decision).
  const authStatusPoller = createAuthStatusPoller({
    bridge,
    onAuthError: () => {
      if (loginSurface) loginSurface.showError(AUTH_POLL_DEFAULT_ERROR_TEXT);
    },
  });
  authStatusPoller.start();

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
        loginSurface = screen;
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
  return { bridge, store, jarUpdateController, play, poller, authStatusPoller };
};
