// Function registry for the native-core host.
//
// launchApp.<name> call sites recovered from reference/asar/app/background.js
// (occurrence counts are literal matches of `launchApp.<name>` in the shipped
// bundle):
//
//   suicide()                x2  - native teardown used before updater install
//   sendScreenshot()         x2
//   launchBLCOnBoot()        x2  - "start on system boot" integration
//   cancelMicrosoftOAuth()   x2
//   sendStreamsMessage()     x1
//   sendAnalyticStats()      x1
//   newMicrosoftOAuth()      x1
//   microsoftOAuth()         x1  - Microsoft OAuth (login.live.com) flow driver
//   messageBroker()          x1
//
// Renderer-reached names: every `invokeLaunchAppMethod("<name>"` literal in
// the shipped renderer bundles (static/js/main.a563641a.js and
// static/js/main.ce9e20dd.js). These flow through preload.js
// ('launch-app-invoke-method' IPC -> background.js ipcMain.handle at line
// 1273), which replaces the literal '__invokeLaunchAppMethod__callback__'
// argument placeholders with callback shims and calls
// launchApp[method].apply(null, argsParsed) - the same Proxy-backed launchApp
// object the background.js direct calls use, so they all arrive on the same
// child RPC wire. Occurrence counts are literal matches in the bundles:
//
//   getMinecraftDir()        x5
//   isClientOpen()           x5
//   setAdditionalArgs()      x4
//   getAlts()                x2
//   getOperatingSystemInfo() x2
//   openPathSelector()       x2
//   removeAlt()              x2
//   saveActiveAlt()          x2
//   setJavaDir()             x2
//   setMinecraftDir()        x2
//   cancelBackgroundPatching()        x1
//   checkForBackgroundJarUpdates()    x1
//   checkForJavaVersion()             x1 (main.ce9e20dd.js)
//   closeClient()                     x1
//   customJarVersion()                x1
//   getAuthStatus()                   x1
//   getAvailableVersions()            x1
//   getDefaultJavaDir()               x1
//   getDefaultMemory()                x1
//   getDefaultMinecraftDir()          x1
//   getDesktopDimensions()            x1
//   getJavaDir()                      x1
//   getMaxMemory()                    x1
//   hasOptifineInstalled()            x1
//   installOptifine()                 x1
//   isAnticheatInstalled()            x1
//   isBLCLaunchedOnBoot()             x1
//   launchClient()                    x1
//   logout()                          x1
//   registerAccount()                 x1
//   restartMachine()                  x1
//   submitLogs()                      x1
//   uninstallAnticheat()              x1
//   validateSession()                 x1
//
// checkForJarUpdates is in the renderer set but not called from background.js:
// it is reconstructed from the recovered state machine (jar-update.ts), as is
// the background variant checkForBackgroundJarUpdates (jar-update-background.ts,
// recovered call layout: uuid + versions array + sentinel 4 + data callback +
// per-version codes object done callback). The remaining renderer names'
// behaviors are not statically recovered - they are
// registered as honest stubs so every recovered call site dispatches through
// the real wire path and fails with 'not reconstructed: <name>' instead of the
// dispatch layer's 'native function not available: <name>'.
//
// Every unreconstructed name registers an honest stub that throws
// 'not reconstructed: <name>'; the dispatch layer turns the throw into a
// native_error reply, which rejects the main-process promise. Names missing
// from the registry entirely take the dispatch layer's
// 'native function not available: <name>' path (skeleton behavior).

import { reconstructCheckForJarUpdates } from './jar-update';
import { reconstructCheckForBackgroundJarUpdates } from './jar-update-background';

export type LaunchAppFunction = (...args: unknown[]) => unknown;

export const BACKGROUND_FUNCTION_NAMES = [
  'cancelMicrosoftOAuth',
  'launchBLCOnBoot',
  'messageBroker',
  'microsoftOAuth',
  'newMicrosoftOAuth',
  'sendAnalyticStats',
  'sendScreenshot',
  'sendStreamsMessage',
  'suicide',
] as const;

export const RENDERER_FUNCTION_NAMES = [
  'cancelBackgroundPatching',
  'checkForBackgroundJarUpdates',
  'checkForJavaVersion',
  'closeClient',
  'customJarVersion',
  'getAlts',
  'getAuthStatus',
  'getAvailableVersions',
  'getDefaultJavaDir',
  'getDefaultMemory',
  'getDefaultMinecraftDir',
  'getDesktopDimensions',
  'getJavaDir',
  'getMaxMemory',
  'getMinecraftDir',
  'getOperatingSystemInfo',
  'hasOptifineInstalled',
  'installOptifine',
  'isAnticheatInstalled',
  'isBLCLaunchedOnBoot',
  'isClientOpen',
  'launchClient',
  'logout',
  'openPathSelector',
  'registerAccount',
  'removeAlt',
  'restartMachine',
  'saveActiveAlt',
  'setAdditionalArgs',
  'setJavaDir',
  'setMinecraftDir',
  'submitLogs',
  'uninstallAnticheat',
  'validateSession',
] as const;

export type BackgroundFunctionName = (typeof BACKGROUND_FUNCTION_NAMES)[number];
export type RendererFunctionName = (typeof RENDERER_FUNCTION_NAMES)[number];

// Renderer-set names whose behavior IS reconstructed (registered with real
// implementations, not stubs).
export const RECONSTRUCTED_RENDERER_FUNCTION_NAMES = [
  'checkForJarUpdates',
  'checkForBackgroundJarUpdates',
] as const;

// Complete statically recovered launchApp surface: every name the shipped
// 4.5.12 bundle can invoke on the native core through the child RPC wire.
export const ALL_FUNCTION_NAMES = [
  ...BACKGROUND_FUNCTION_NAMES,
  ...RENDERER_FUNCTION_NAMES,
  'checkForJarUpdates',
] as const;

function notReconstructed(name: BackgroundFunctionName | RendererFunctionName): LaunchAppFunction {
  return () => {
    throw new Error(`not reconstructed: ${name}`);
  };
}

export function createRegistry(): Map<string, LaunchAppFunction> {
  const registry = new Map<string, LaunchAppFunction>();
  for (const name of BACKGROUND_FUNCTION_NAMES) {
    registry.set(name, notReconstructed(name));
  }
  for (const name of RENDERER_FUNCTION_NAMES) {
    if (!(RECONSTRUCTED_RENDERER_FUNCTION_NAMES as readonly string[]).includes(name)) {
      registry.set(name, notReconstructed(name));
    }
  }
  registry.set('checkForJarUpdates', reconstructCheckForJarUpdates());
  registry.set('checkForBackgroundJarUpdates', reconstructCheckForBackgroundJarUpdates());
  return registry;
}

// Augments the JS registry with functions from a loadable launcher.node.
// Native functions win over the JS reconstruction for the same name, so a
// real native core overrides these stubs per function without code changes.
export function augmentRegistryWithNativeModule(
  registry: Map<string, LaunchAppFunction>,
  nativeModule: Record<string, unknown>,
): void {
  for (const [name, value] of Object.entries(nativeModule)) {
    if (typeof value === 'function') {
      registry.set(name, value as LaunchAppFunction);
    }
  }
}
