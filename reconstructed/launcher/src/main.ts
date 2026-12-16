// Main process for the reconstructed launcher.
//
// Reconstructed from the 4.5.12 bundle (app/background.js):
// - forks a child process hosting the native core (native-client.ts)
// - boots an updater window first (boot gate), which mounts before the main window
// - wires electron-updater per updater.ts and runs one startup check
// - serves the recovered IPC whitelist from ipc-channels.ts
//
// Not reconstructed yet (returns explicit errors, no fake behavior):
// - server list handling, native launch paths, the token exchange below the
//   OAuth windows (native-core/src/oauth.ts documents that boundary)
//
// Wired: the app window runs the reconstructed renderer bundle
// (resources/renderer-app.js), a second hidden BrowserWindow runs the
// chat window bundle (resources/chat.html, shown on 'show-chat-window'),
// the streams surface routes stream requests to the native core
// (sendStreamsMessage, still a stub there), the messageBroker consumer
// relays native events (src/broker-consumer.ts), and the Microsoft OAuth
// window lifecycle is served by src/oauth-window.ts with the native-core
// OAuth driver behind it.

import { app, BrowserWindow, clipboard, ipcMain, nativeImage, session, shell } from 'electron';
import log from 'electron-log';
import Store from 'electron-store';
import { join } from 'path';
import {
  NativeEventHandler,
  registerCopyImageHandler,
  registerMessageBroker,
  registerMicrosoftPromptHandlers,
} from './broker-consumer';
import { INVOKE_CHANNELS, RECEIVE_CHANNELS } from './ipc-channels';
import { validateLaunchMethodCall } from './launch-marshalling';
import { NativeClient } from './native-client';
import { createOAuthWindowController, OAuthWindowController } from './oauth-window';
import { UpdaterController } from './updater';
import {
  dispatchAuthChangeToWindows,
  getWindowFocused,
  getWindowOpen,
  hideMainWindow,
  showMainWindow,
} from './window-surface';
import { AUTO_DOWNLOAD, AUTO_INSTALL_ON_APP_QUIT, ORIGINAL_UPDATE_FEED_URL, UPDATE_FEED_URL } from './updater-config';

type StoreSchema = Record<string, unknown>;

const jsonDatabase = new Store<StoreSchema>({ name: 'settings' });
const native = new NativeClient();
// nativeEventHandler (background.js:143-144): main-process fan-out for the
// messageBroker forward; the three recovered consumers register on it.
const nativeEvents = new NativeEventHandler();
let updaterWindow: BrowserWindow | null = null;
let mainWindow: BrowserWindow | null = null;
let chatWindow: BrowserWindow | null = null;
let updater: UpdaterController | null = null;
// Assigned inside whenReady: the controller touches session.defaultSession,
// which is only available after app ready.
let oauthWindows: OAuthWindowController | null = null;

function sendToActiveWindow(channel: string, data?: unknown): void {
  // Updater/boot window gets priority while it exists (recovered behavior:
  // updater messages are queued and flushed to the boot window first).
  const target = updaterWindow ?? mainWindow;
  if (target && RECEIVE_CHANNELS.includes(channel as (typeof RECEIVE_CHANNELS)[number])) {
    target.webContents.send(channel, data);
  }
}

function createUpdaterWindow(): void {
  updaterWindow = new BrowserWindow({
    width: 800,
    height: 600,
    title: 'Wing',
    webPreferences: {
      preload: pathJoin('preload.js'),
      contextIsolation: true,
    },
  });
  updaterWindow.on('closed', () => {
    updaterWindow = null;
  });
  void updaterWindow.loadFile(resourcePath('index.html'));
}

function createMainWindow(): void {
  if (mainWindow && !mainWindow.isDestroyed()) {
    mainWindow.show();
    return;
  }
  mainWindow = new BrowserWindow({
    width: 1000,
    height: 700,
    title: 'Wing',
    webPreferences: {
      preload: pathJoin('preload.js'),
      contextIsolation: true,
    },
  });
  mainWindow.on('closed', () => {
    mainWindow = null;
  });
  void mainWindow.loadFile(resourcePath('app.html'));
}

// Recovered structure (reference/asar/app/chat.html + renderer module
// 52234): the chat window is a second BrowserWindow running the same
// renderer bundle in the chat role - chat.html sets
// window.electronIsChatWindow the way the original page does, which makes
// the bundle dispatch to the chat bootstrap and keeps jsonStorage writes
// disabled (64294). It is created hidden and only shown by the recovered
// 'show-chat-window' channel (call sites 41362, 48373, 59160, 82318).
function createChatWindow(): void {
  if (chatWindow && !chatWindow.isDestroyed()) {
    return;
  }
  chatWindow = new BrowserWindow({
    width: 1000,
    height: 700,
    show: false,
    title: 'Wing',
    webPreferences: {
      preload: pathJoin('preload.js'),
      contextIsolation: true,
    },
  });
  chatWindow.on('closed', () => {
    chatWindow = null;
  });
  void chatWindow.loadFile(resourcePath('chat.html'));
}

function resourcePath(name: string): string {
  return join(__dirname, '..', 'resources', name);
}
function pathJoin(name: string): string {
  return join(__dirname, name);
}

function registerIpc(oauthWindows: OAuthWindowController): void {
  // Echo relay (background.js:1384-1389): the renderer invokes echo with a
  // channel name and args; the main process forwards them to the main
  // window. The bundle's only echo self-invocation targets check-auth.
  ipcMain.handle('echo', (_e, channel: unknown, ...args: unknown[]) => {
    if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
      mainWindow.webContents.send(channel as string, args);
    }
  });

  ipcMain.handle('app-loaded', () => {
    // Recovered flow (app/updater.js): the boot window asks whether the
    // launcher core loaded; failure routes to the main window error state.
    return native.load?.status === 'loaded';
  });

  ipcMain.handle('updater-mounted', () => {
    updater?.onMounted();
    return true;
  });

  ipcMain.handle('check-for-updates', async () => {
    await updater?.checkForUpdates();
    return true;
  });

  ipcMain.handle('open-main-window', () => {
    createMainWindow();
    return true;
  });

  ipcMain.handle('kill-application', () => {
    app.quit();
    return true;
  });

  ipcMain.handle('badlion-shutdown', () => {
    app.quit();
    return true;
  });

  ipcMain.handle('titlebar-minimize', () => {
    (updaterWindow ?? mainWindow)?.minimize();
    return true;
  });

  ipcMain.handle('titlebar-close', () => {
    (updaterWindow ?? mainWindow)?.close();
    return true;
  });

  ipcMain.handle('titlebar-resize', (_e, width: number, height: number) => {
    (updaterWindow ?? mainWindow)?.setSize(width, height);
    return true;
  });

  // Chat window channels (recovered renderer modules 52234/17685/82318):
  // the chat title bar maps close/minimize onto hide/minimize-chat-window,
  // and get-chat-window-open reports whether the chat window is currently
  // visible. The window is created hidden at startup and shown here.
  ipcMain.handle('show-chat-window', () => {
    createChatWindow();
    chatWindow?.show();
    return true;
  });

  ipcMain.handle('hide-chat-window', () => {
    chatWindow?.hide();
    return true;
  });

  ipcMain.handle('minimize-chat-window', () => {
    chatWindow?.minimize();
    return true;
  });

  ipcMain.handle('get-chat-window-open', () =>
    Boolean(chatWindow && !chatWindow.isDestroyed() && chatWindow.isVisible()),
  );

  // Main window surface (renderer module 82318 call sites, see
  // window-surface.ts for the evidence): plain Electron window state and
  // controls, mirroring the chat window handlers above.
  ipcMain.handle('get-main-window-open', () => getWindowOpen(mainWindow));

  ipcMain.handle('get-main-window-focused', () => getWindowFocused(mainWindow));

  ipcMain.handle('get-chat-window-focused', () => getWindowFocused(chatWindow));

  ipcMain.handle('main-window-show', () => showMainWindow(mainWindow));

  ipcMain.handle('main-window-hide', () => hideMainWindow(mainWindow));

  // Auth-change fan-out (renderer module 83586 invoke; recovered module
  // 64294 subscribes receive-auth-change in every window's jsonStorage):
  // forward the payload verbatim to all windows.
  ipcMain.handle('dispatch-auth-change-to-windows', (_e, authChange: unknown) =>
    dispatchAuthChangeToWindows(BrowserWindow.getAllWindows(), authChange),
  );

  ipcMain.handle('json-storage-get-database', () => jsonDatabase.store);

  ipcMain.handle('json-storage-set-value', (_e, key: string, value: unknown) => {
    jsonDatabase.set(key, value);
    return true;
  });

  // Renderer→native bridge (recovered invokeLaunchAppMethod): the preload
  // marshals trailing function arguments to null + index list; rebuild them
  // as stubs that forward child-side callback invocations to every window,
  // keyed by call id and argument index (see preload.ts).
  ipcMain.handle(
    'invoke-launch-app-method',
    (_e, method: unknown, callId: unknown, marshalled: unknown[], functions: number[]) => {
      const functionSet = new Set(functions);
      const rebuilt = marshalled.map((value, index) =>
        functionSet.has(index)
          ? (...cbArgs: unknown[]) => {
              for (const w of BrowserWindow.getAllWindows()) {
                w.webContents.send('launch-app-callback', { callId, index, args: cbArgs });
              }
            }
          : value,
      );
      const broadcast = (payload: Record<string, unknown>): void => {
        for (const w of BrowserWindow.getAllWindows()) {
          w.webContents.send('launch-app-callback', payload);
        }
      };
      // Recovered-shape validation (PROGRESS.md item 2): reject calls whose
      // rebuilt arguments do not match the wire shapes recovered from the
      // bundles before they cross the child RPC boundary. Unknown methods
      // pass through (launch-marshalling.ts pass-through contract).
      const marshalling = validateLaunchMethodCall(String(method), rebuilt);
      if (!marshalling.ok) {
        broadcast({ callId, done: true, error: marshalling.error });
        return Promise.resolve(false);
      }
      return native
        .call(String(method), ...rebuilt)
        .then((result) => {
          broadcast({ callId, done: true, result });
          return true;
        })
        .catch((err: unknown) => {
          const error = err instanceof Error ? err.message : String(err);
          broadcast({ callId, done: true, error });
          return false;
        });
    },
  );

  // Streams transport (recovered preload surface streams.{request,send,
  // listen,unlisten}, renderer call site: the microsoftAuth login stream,
  // module 35943). Requests arrive as {service, method, payload} and are
  // forwarded to the native core's sendStreamsMessage entry (background.js
  // direct launchApp call site, registered in reconstructed/native-core).
  // Its real signature is not statically recovered, so the skeleton forwards
  // the envelope as one argument; the native-core entry is a stub until its
  // gRPC clients are reconstructed, and the stub error surfaces to the
  // renderer's login error state unchanged.
  ipcMain.handle('send-streams-request', (_e, request: unknown) => {
    const { service, method, payload } = (request ?? {}) as {
      service?: unknown;
      method?: unknown;
      payload?: unknown;
    };
    if (typeof service !== 'string' || typeof method !== 'string') {
      throw new Error('send-streams-request expects { service, method, payload }');
    }
    return native.call('sendStreamsMessage', { service, method, payload });
  });

  // Microsoft OAuth window lifecycle (background.js:2259-2274): the invoke
  // channels open/close the Microsoft windows and hand the new-flow account
  // info to the native-core driver. The token exchange stays below the
  // windows (see src/oauth-window.ts).
  ipcMain.handle('microsoft-oauth-flow-start', () => {
    oauthWindows.createMicrosoftWindow();
  });

  ipcMain.handle('microsoft-oauth-cancel', () => {
    oauthWindows.closeMicrosoftPrompt();
  });

  ipcMain.handle('microsoft-new-oauth-flow-start', () => {
    oauthWindows.createNewMicrosoftWindow();
  });

  ipcMain.handle('microsoft-new-oauth-flow-account-info', (_e, data: unknown) => {
    oauthWindows.handleMicrosoftAccountInfo(data);
  });

  // Explicitly not reconstructed: reject instead of faking behavior.
  const notReconstructed = new Set<string>([
    'start-on-system-boot',
    'get-server-list-file',
    'get-single-player-list-file',
    'get-single-player-worlds-json',
    'set-single-player-worlds-json',
    'settings-update',
    'chat-settings-update',
    'router-navigate',
    'backend-auth-state-complete',
  ]);
  for (const channel of notReconstructed) {
    ipcMain.handle(channel, () => {
      throw new Error(`channel not reconstructed yet: ${channel}`);
    });
  }

  // Guard: reject any whitelisted channel that has no real handler above.
  const handled = new Set<string>([
    'echo',
    'app-loaded',
    'updater-mounted',
    'check-for-updates',
    'open-main-window',
    'kill-application',
    'badlion-shutdown',
    'titlebar-minimize',
    'titlebar-close',
    'titlebar-resize',
    'json-storage-get-database',
    'json-storage-set-value',
    // Registered directly above (renderer→native bridge); listing it here
    // keeps the whitelist guard below from registering a second handler,
    // which Electron rejects at startup.
    'invoke-launch-app-method',
    'send-streams-request',
    'show-chat-window',
    'hide-chat-window',
    'minimize-chat-window',
    'get-chat-window-open',
    'get-main-window-open',
    'get-main-window-focused',
    'get-chat-window-focused',
    'main-window-show',
    'main-window-hide',
    'dispatch-auth-change-to-windows',
  ]);
  for (const channel of INVOKE_CHANNELS) {
    if (!handled.has(channel) && !notReconstructed.has(channel)) {
      ipcMain.handle(channel, () => {
        throw new Error(`channel not reconstructed yet: ${channel}`);
      });
    }
  }
}

app.whenReady().then(() => {
  log.transports.file.level = 'silly';
  log.info('starting launcher', {
    app: app.getVersion(),
    electron: process.versions.electron,
    node: process.versions.node,
    // Fidelity note: original runtime was Electron 30.0.6 / Chrome 124.0.6367.
    updateFeed: UPDATE_FEED_URL,
    originalFeed: ORIGINAL_UPDATE_FEED_URL,
  });

  native.start();
  native.on('load', (result) => {
    log.info('native core load result', result);
  });

  // Microsoft OAuth window lifecycle (background.js:2017-2281, see
  // src/oauth-window.ts for the evidence). callNative is the launchApp Proxy
  // equivalent over the child RPC; the native-core OAuth driver behind it
  // stays the documented not-reconstructed boundary for the token exchange.
  const windows = createOAuthWindowController({
    createWindow: (settings) => new BrowserWindow(settings),
    getMainWindow: () => mainWindow,
    callNative: (name, ...args) => {
      native.call(name, ...args).catch((error: unknown) => {
        log.error(`native call ${name} failed`, error);
      });
    },
    cookies: session.defaultSession.cookies,
    logger: log,
  });
  oauthWindows = windows;

  // messageBroker registration (background.js:916/927 register the broker
  // with mainWindow once the main window loads; the skeleton registers at
  // startup and resolves the forward window lazily — the pipeline guards
  // every send with the same `if (window)` check, background.js:153-156).
  registerMessageBroker(
    { messageBroker: (onData, onEnd) => native.call('messageBroker', onData, onEnd) },
    nativeEvents,
    { getWindow: () => mainWindow, logger: log },
  );
  // The bundle's full main-direction handler set (background.js:1884-1921).
  registerCopyImageHandler(nativeEvents, {
    nativeImage,
    clipboard,
    sendScreenshot: (success, cb) => {
      native.call('sendScreenshot', success, cb).catch((error: unknown) => {
        log.error('sendScreenshot failed', error);
      });
    },
    logger: log,
  });
  registerMicrosoftPromptHandlers(nativeEvents, {
    onOpen: () => windows.openMicrosoftPrompt(),
    onClose: () => windows.closeMicrosoftPrompt(),
  });

  updater = new UpdaterController(
    // eslint-disable-next-line @typescript-eslint/no-var-requires
    require('electron-updater').autoUpdater,
    log,
    sendToActiveWindow,
  );
  updater.init();

  registerIpc(windows);
  createUpdaterWindow();
  // The chat window lives from startup, hidden until the renderer asks for
  // it through 'show-chat-window' (recovered show-chat-window call sites).
  createChatWindow();

  // Recovered behavior: one startup check; download starts automatically when
  // an update is available (AUTO_DOWNLOAD=false only disables silent download
  // inside electron-updater; the explicit downloadUpdate call replicates the
  // original "we trigger it instead" flow).
  void updater.checkForUpdates();
});

app.on('window-all-closed', () => {
  native.stop();
  app.quit();
});
