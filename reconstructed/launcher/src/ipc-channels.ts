// Launcher IPC channel surface, recovered from the 4.5.12 app/preload.js
// whitelist (API_BRIDGE_INVOKE_WHITELIST_CHANNELS / API_BRIDGE_RECEIVE_WHITELIST_CHANNELS).
// Channel names are as shipped; comments describe each channel's observed role.

export const INVOKE_CHANNELS = [
  'open-main-window',
  'main-window-show',
  'main-window-hide',
  'titlebar-minimize',
  'titlebar-close',
  'titlebar-resize',
  'kill-application',
  'badlion-shutdown',
  'check-for-updates',
  'json-storage-get-database',
  'json-storage-set-value',
  'microsoft-oauth-flow-start',
  'microsoft-oauth-cancel',
  'microsoft-new-oauth-flow-start',
  'microsoft-new-oauth-flow-account-info',
  'start-on-system-boot',
  'echo',
  'get-server-list-file',
  'get-single-player-list-file',
  'get-single-player-worlds-json',
  'set-single-player-worlds-json',
  'updater-mounted',
  'send-streams-request',
  'show-chat-window',
  'hide-chat-window',
  'minimize-chat-window',
  'get-main-window-open',
  'get-main-window-focused',
  'get-chat-window-open',
  'get-chat-window-focused',
  'dispatch-auth-change-to-windows',
  'settings-update',
  'chat-settings-update',
  'router-navigate',
  'backend-auth-state-complete',
  // Skeleton transport for the recovered renderer→native bridge
  // (invokeLaunchAppMethod, e.g. checkForJarUpdates). The original exposes
  // this through the preload Proxy with in-process callbacks; structured
  // clone cannot carry functions, so the skeleton marshals them by index.
  'invoke-launch-app-method',
] as const;

export const RECEIVE_CHANNELS = [
  'restart_machine',
  'window-focus',
  'json-storage-get-database',
  'json-storage-set-value',
  'minecraft_start',
  'minecraft_stop',
  'update-available',
  'download-progress',
  'update-downloaded',
  'update-not-available',
  'error',
  'sanity-error',
  'launcher-error',
  'check-auth',
  'microsoft-oauth-flow-end',
  'microsoft-new-oauth-flow-end',
  // Recovered receive channels the reconstructed renderer subscribes to at
  // startup (recovered/renderer/README.md whitelist table): chat view
  // switching (module 52234), the new-OAuth completion payload (35943) and
  // the auth-change fan-out (4294, 64294, 83586). Without them the preload
  // receive guard rejects the renderer's own subscriptions.
  'chat-window-set-view',
  'microsoft-new-oauth-flow-end-with-info',
  'receive-auth-change',
  // Skeleton transport channel for invokeLaunchAppMethod progress/callback
  // delivery (see preload.ts; payload: { callId, index?, args? } for progress
  // and { callId, done: true, result? | error? } for completion).
  'launch-app-callback',
] as const;

// Preload configuration block as shipped in app/preload.js:
//   { isDev: false, updaterEnabled: true, enableAutoupdaterLogger: true, logLevel: 'silly' }
export const PRELOAD_CONFIG_DEFAULTS = {
  isDev: false,
  updaterEnabled: true,
  enableAutoupdaterLogger: true,
  logLevel: 'silly',
} as const;
