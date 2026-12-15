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
// checkForJarUpdates is not called from background.js: the renderer reaches it
// through the preload invokeLaunchAppMethod bridge ('launch-app-invoke-method'
// IPC -> launchApp Proxy). Its reconstruction lives in jar-update.ts. Other
// renderer-invoked names (e.g. setAdditionalArgs, checkForBackgroundJarUpdates)
// are not statically enumerated in background.js and take the dispatch layer's
// 'native function not available' path until they are reconstructed.
//
// Every unreconstructed name registers an honest stub that throws
// 'not reconstructed: <name>'; the dispatch layer turns the throw into a
// native_error reply, which rejects the main-process promise. Names missing
// from the registry entirely take the dispatch layer's
// 'native function not available: <name>' path (skeleton behavior).

import { reconstructCheckForJarUpdates } from './jar-update';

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

export type BackgroundFunctionName = (typeof BACKGROUND_FUNCTION_NAMES)[number];

function notReconstructed(name: BackgroundFunctionName): LaunchAppFunction {
  return () => {
    throw new Error(`not reconstructed: ${name}`);
  };
}

export function createRegistry(): Map<string, LaunchAppFunction> {
  const registry = new Map<string, LaunchAppFunction>();
  for (const name of BACKGROUND_FUNCTION_NAMES) {
    registry.set(name, notReconstructed(name));
  }
  registry.set('checkForJarUpdates', reconstructCheckForJarUpdates());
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
