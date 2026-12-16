// Preload bridge, reconstructed from the 4.5.12 app/preload.js.
//
// Exposes launcherApp to renderers with the recovered channel whitelists
// (ipc-channels.ts). Only whitelisted channels pass through.

import { contextBridge, ipcRenderer, shell } from 'electron';
import { INVOKE_CHANNELS, RECEIVE_CHANNELS, PRELOAD_CONFIG_DEFAULTS } from './ipc-channels';

const invoke = (channel: string, ...args: unknown[]): Promise<unknown> => {
  if (!INVOKE_CHANNELS.includes(channel as (typeof INVOKE_CHANNELS)[number])) {
    return Promise.reject(new Error(`channel not whitelisted: ${channel}`));
  }
  return ipcRenderer.invoke(channel, ...args);
};

const on = (channel: string, callback: (...args: unknown[]) => void): void => {
  if (!RECEIVE_CHANNELS.includes(channel as (typeof RECEIVE_CHANNELS)[number])) {
    throw new Error(`channel not whitelisted: ${channel}`);
  }
  ipcRenderer.on(channel, (_event, ...args: unknown[]) => callback(...args));
};

// Recovered renderer→native bridge: the original preload exposes
// invokeLaunchAppMethod for direct launchApp.<name> calls such as
// checkForJarUpdates (see reconnaissance/RENDERER.md). IPC structured clone
// cannot carry function arguments, so trailing function args are marshalled
// to null + index list (same convention as native-client.ts) and callback
// invocations are delivered back over 'launch-app-callback', keyed by call
// id and argument index. Completion of the native method itself resolves the
// returned promise; asynchronous progress arrives only through the callbacks.
type LaunchCallbackMessage = {
  callId: string;
  index?: number;
  args?: unknown[];
  done?: boolean;
  result?: unknown;
  error?: string;
};

const pendingLaunchCallbacks = new Map<string, Map<number, (...cbArgs: unknown[]) => void>>();
const pendingLaunchDone = new Map<string, (value: unknown) => void>();
let launchCallSeq = 0;

ipcRenderer.on('launch-app-callback', (_event, msg: LaunchCallbackMessage) => {
  if (msg.done) {
    pendingLaunchCallbacks.delete(msg.callId);
    const done = pendingLaunchDone.get(msg.callId);
    pendingLaunchDone.delete(msg.callId);
    done?.(msg.error ? undefined : msg.result);
    if (msg.error) console.error('[launch-app]', msg.error);
    return;
  }
  const cb = pendingLaunchCallbacks.get(msg.callId)?.get(msg.index as number);
  cb?.(...(msg.args ?? []));
});

const invokeLaunchAppMethod = (method: string, ...args: unknown[]): Promise<unknown> => {
  const callId = `launch-${++launchCallSeq}`;
  const callbacks = new Map<number, (...cbArgs: unknown[]) => void>();
  const marshalled = args.map((value, index) => {
    if (typeof value === 'function') {
      callbacks.set(index, value as (...cbArgs: unknown[]) => void);
      return null;
    }
    return value;
  });
  pendingLaunchCallbacks.set(callId, callbacks);
  return new Promise((resolve) => {
    pendingLaunchDone.set(callId, resolve);
    void invoke('invoke-launch-app-method', method, callId, marshalled, [...callbacks.keys()]);
  });
};

// Recovered stream access (recovered/renderer/README.md): the original
// preload exposes streams.{request,send,listen,unlisten}. Only request has a
// recovered renderer call site (the microsoftAuth login stream, module
// 35943); it is forwarded over the whitelisted 'send-streams-request'
// channel to the main process, which routes it to the native core. The
// other three methods have no statically recovered call sites and reject
// explicitly instead of inventing semantics.
const streams = {
  request: (service: string, method: string, payload: unknown): Promise<unknown> =>
    invoke('send-streams-request', { service, method, payload }),
  send: (): Promise<unknown> =>
    Promise.reject(new Error('stream method not reconstructed yet: send')),
  listen: (): Promise<unknown> =>
    Promise.reject(new Error('stream method not reconstructed yet: listen')),
  unlisten: (): Promise<unknown> =>
    Promise.reject(new Error('stream method not reconstructed yet: unlisten')),
};

contextBridge.exposeInMainWorld('launcherApp', {
  ipcBridge: { invoke, on },
  streams,
  // app-loaded is an internal channel the original preload calls directly;
  // it is not part of the renderer-facing API_BRIDGE whitelist.
  appLoaded: () => ipcRenderer.invoke('app-loaded'),
  invokeLaunchAppMethod,
  shutdown: () => invoke('badlion-shutdown'),
  openExternalLink: (href: string) => shell.openExternal(href),
  logger: {
    info: (...args: unknown[]) => console.log('[info]', ...args),
    warn: (...args: unknown[]) => console.warn('[warn]', ...args),
    error: (...args: unknown[]) => console.error('[error]', ...args),
    debug: (...args: unknown[]) => console.debug('[debug]', ...args),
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
  config: PRELOAD_CONFIG_DEFAULTS,
});
