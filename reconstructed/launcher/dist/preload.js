"use strict";
// Preload bridge, reconstructed from the 4.5.12 app/preload.js.
//
// Exposes launcherApp to renderers with the recovered channel whitelists
// (ipc-channels.ts). Only whitelisted channels pass through the bridge;
// the launchApp transport (invokeLaunchAppMethod) calls ipcRenderer
// directly exactly like the shipped preload (preload.js:197).
//
// invokeLaunchAppMethod (preload.js:181-201): trailing function arguments
// are replaced with the '__invokeLaunchAppMethod__callback__' sentinel, an
// invocationHash keys the callbacks in launchAppCallbackHandlers
// (preload.js:168-195), and the main process delivers callback invocations
// back on 'launch-app-invoke-callback-response' as
// (invocationHash, { index, callbackArgs }) (preload.js:172-177).
// The shipped hash is md5(`${Date.now()}.${method}.${JSON.stringify(args)}`);
// this skeleton derives an equally unique token without the md5 dependency
// (no-new-dependencies boundary) — the matching contract (exact string
// equality between invoke and callback delivery) is unchanged.
Object.defineProperty(exports, "__esModule", { value: true });
const electron_1 = require("electron");
const ipc_channels_1 = require("./ipc-channels");
const invoke = (channel, ...args) => {
    if (!ipc_channels_1.INVOKE_CHANNELS.includes(channel)) {
        return Promise.reject(new Error(`channel not whitelisted: ${channel}`));
    }
    return electron_1.ipcRenderer.invoke(channel, ...args);
};
const sendSync = (channel, ...args) => {
    if (!ipc_channels_1.INVOKE_CHANNELS.includes(channel)) {
        return undefined;
    }
    return electron_1.ipcRenderer.sendSync(channel, ...args);
};
const receive = (channel, callback) => {
    if (!ipc_channels_1.RECEIVE_CHANNELS.includes(channel)) {
        return false;
    }
    const callbackToUnlisten = (_event, ...args) => callback(...args);
    electron_1.ipcRenderer.on(channel, callbackToUnlisten);
    return callbackToUnlisten;
};
const removeListener = (channel, callback) => {
    if (ipc_channels_1.RECEIVE_CHANNELS.includes(channel)) {
        electron_1.ipcRenderer.removeListener(channel, callback);
    }
};
const removeListeners = (channel) => {
    if (ipc_channels_1.RECEIVE_CHANNELS.includes(channel)) {
        electron_1.ipcRenderer.removeAllListeners(channel);
    }
};
const launchAppCallbackHandlers = [];
electron_1.ipcRenderer.on(ipc_channels_1.LAUNCH_APP_CALLBACK_RESPONSE_CHANNEL, (_event, hash, payload) => {
    const handler = launchAppCallbackHandlers.find(({ invocationHash, argIndex }) => invocationHash === hash && argIndex === payload.index);
    if (handler) {
        handler.callback(...payload.callbackArgs);
    }
});
let invocationSeq = 0;
const isJson = (value) => typeof value === 'string' &&
    (value.startsWith('{') || value.startsWith('[') || value.startsWith('"'));
const invokeLaunchAppMethod = (method, ...args) => {
    // Transform callback arguments into a token (preload.js:182-183).
    const argsParsed = args.map((arg) => typeof arg === 'function' ? ipc_channels_1.LAUNCH_APP_CALLBACK_SENTINEL : arg);
    // Unique per-invocation reference; the shipped preload hashes with md5,
    // this skeleton uses a timestamp+counter token (see header note).
    const invocationHash = `${Date.now()}.${method}.${JSON.stringify(argsParsed)}.${++invocationSeq}`;
    // Look for callback arguments and maintain references (186-195).
    args.forEach((arg, argIndex) => {
        if (typeof arg === 'function') {
            launchAppCallbackHandlers.push({
                invocationHash,
                argIndex,
                callback: arg,
            });
        }
    });
    return electron_1.ipcRenderer
        .invoke('launch-app-invoke-method', method, invocationHash, ...argsParsed)
        .then((invocationResponse) => isJson(invocationResponse) ? JSON.parse(invocationResponse) : invocationResponse);
};
const appLoaded = async () => Boolean(await electron_1.ipcRenderer.invoke('get-app-loaded'));
const appLoadError = async () => electron_1.ipcRenderer.invoke('get-app-load-error');
const appVersion = async () => electron_1.ipcRenderer.invoke('get-app-version');
const restart = async () => {
    void electron_1.ipcRenderer.invoke('restart-application');
};
// shutdown (preload.js:223-231): without a loaded native core the bundle
// quits directly; otherwise the native suicide() runs first.
const shutdown = async () => {
    if (!(await appLoaded())) {
        void invoke('badlion-shutdown');
        return;
    }
    invokeLaunchAppMethod('suicide', () => {
        void invoke('badlion-shutdown');
    });
};
const setJWT = (jwt) => new Promise((resolve) => {
    invokeLaunchAppMethod('setJWT', jwt, (success) => {
        void invoke('backend-auth-state-complete', success);
        resolve(success);
    });
});
const openExternalLink = (href) => {
    void electron_1.shell.openExternal(href);
};
// Streams service access (preload.js:265-290). The bundle's surface is
// request(service, data) / send(service, data) / listen(service, callback) /
// unlisten(callback); the reconstructed renderer passes the method name and
// payload separately, so data is the { method, payload } envelope. listen
// filters incoming messages by response.service and delivers response.data.
const streams = {
    request: (service, method, payload) => invoke('send-streams-request', service, { method, payload }, true),
    send: (service, method, payload) => invoke('send-streams-request', service, { method, payload }, false),
    listen: (service, callback) => receive('receive-streams-message', (data) => {
        if (!data)
            return;
        try {
            const response = JSON.parse(String(data));
            if (response?.service === service) {
                callback(response?.data);
            }
        }
        catch (err) {
            console.error('[streams] invalid JSON payload:', err);
        }
    }),
    unlisten: (callback) => {
        removeListener('receive-streams-message', callback);
    },
};
electron_1.contextBridge.exposeInMainWorld('launcherApp', {
    ipcBridge: { invoke, sendSync, receive, removeListener, removeListeners },
    streams,
    appLoaded,
    appLoadError,
    appVersion,
    restart,
    shutdown,
    setJWT,
    openExternalLink,
    invokeLaunchAppMethod,
    logger: {
        info: (...args) => console.log('[info]', ...args),
        warn: (...args) => console.warn('[warn]', ...args),
        error: (...args) => console.error('[error]', ...args),
        debug: (...args) => console.debug('[debug]', ...args),
    },
    process: {
        arch: () => process.arch,
        platform: () => process.platform,
    },
    versions: {
        app: () => process.env.WING_APP_VERSION ?? '',
        chrome: () => process.versions.chrome ?? '',
        electron: () => process.versions.electron ?? '',
        node: () => process.versions.node ?? '',
        system: () => process.platform,
    },
    config: ipc_channels_1.PRELOAD_CONFIG_DEFAULTS,
});
//# sourceMappingURL=preload.js.map