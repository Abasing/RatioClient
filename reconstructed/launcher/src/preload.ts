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

contextBridge.exposeInMainWorld('launcherApp', {
  ipcBridge: { invoke, on },
  appLoaded: () => invoke('app-loaded'),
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
