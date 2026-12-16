# Wing native-core (reconstruction skeleton)

Reconstruction of the Badlion Client 4.5.12 native launcher core host: the child process behind `app/child-process.js` that loaded `native-modules/launcher.node` and answered RPC from the launcher main process. The original core is a native module (embedded type names: `LaunchMinecraftWorker`, `CheckJavaWorker`, `SetJavaWorker`, `CloseMinecraftWorker`, `versionservice`/`MinecraftPatcherService` gRPC stubs); this package provides the JS host, the function registry, and the one flow whose wire behavior is statically recovered (`checkForJarUpdates`).

## Wire protocol

Request (main -> child), identical to the original `app/background.js` `callNativeFunction`:

```
{ functionName, args, callbackId, functionsToSend }
```

`functionsToSend` lists argument indexes the main process replaced with `null` placeholders (JSON IPC cannot carry functions); the child rebuilds a callback shim at every listed index and forwards later invocations as callback replies.

Replies (child -> main) follow the skeleton (`reconstructed/launcher/src/native-client.ts`), which is the transport this package is message-for-message compatible with. Field-name deviations from the original `app/child-process.js` (same shape, different spelling):

| Skeleton (this host) | Original 4.5.12 |
| --- | --- |
| `{ type: 'node_child_process_load', status, error? }` | identical |
| `{ type: 'native_result', callbackId, result }` | `{ type: 'node_child_process_return_value', callback_id, value }` |
| `{ type: 'native_error', callbackId, error }` | `{ type: 'node_child_process_error', callback_id, error }` |
| `{ type: 'native_callback', callbackId, index, args }` | `{ type: 'node_child_process_callback', callback_id, callback_index, callback_args }` |

The original main-process handler rejects with the literal string `'native function not found'` and ignores the error payload; the skeleton rejects with `new Error(String(msg.error))` and forwards the payload. This host targets the skeleton behavior.

## Registered functions

The complete statically recovered launchApp surface: **44 names** = 9 from `reference/asar/app/background.js` direct `launchApp.<name>` call sites + 35 renderer `invokeLaunchAppMethod("<name>")` literals in `static/js/main.a563641a.js` / `static/js/main.ce9e20dd.js` (reached through preload's `launch-app-invoke-method` IPC and dispatched by `background.js` line 1273 onto the same Proxy-backed launchApp object, i.e. the same child RPC wire). **2 renderer names are reconstructed** (`checkForJarUpdates`, `checkForBackgroundJarUpdates`); the remaining 42 names are honest stubs.

- background.js direct calls: `suicide`, `sendScreenshot`, `launchBLCOnBoot`, `cancelMicrosoftOAuth` (2 call sites each), `sendStreamsMessage`, `sendAnalyticStats`, `newMicrosoftOAuth`, `microsoftOAuth`, `messageBroker` (1 each)
- renderer only, reconstructed: `checkForJarUpdates`, `checkForBackgroundJarUpdates`
- renderer only, honest stubs (occurrence counts): `getMinecraftDir` (5), `isClientOpen` (5), `setAdditionalArgs` (4), `getAlts`, `getOperatingSystemInfo`, `openPathSelector`, `removeAlt`, `saveActiveAlt`, `setJavaDir`, `setMinecraftDir` (2 each), `cancelBackgroundPatching`, `checkForJavaVersion`, `closeClient`, `customJarVersion`, `getAuthStatus`, `getAvailableVersions`, `getDefaultJavaDir`, `getDefaultMemory`, `getDefaultMinecraftDir`, `getDesktopDimensions`, `getJavaDir`, `getMaxMemory`, `hasOptifineInstalled`, `installOptifine`, `isAnticheatInstalled`, `isBLCLaunchedOnBoot`, `launchClient`, `logout`, `registerAccount`, `restartMachine`, `submitLogs`, `uninstallAnticheat`, `validateSession` (1 each)

Each stub fails with `not reconstructed: <name>`; names missing from the registry fail with `native function not available: <name>`. Per-name behaviors beyond the two reconstructed variants are not statically recovered and are deliberately not invented.

## Jar-update machines

Both variants share the recovered 54-state machine (`src/jar-update.ts`, module 34205 key order, phases baseCheck -> checkingVersion -> prepareForUpdate -> badlionAssets -> downloadMcDependencies -> downloadGameAssets -> downloadPatch -> patchFiles -> completed). Every event is a JSON string; progress fields sit at the TOP LEVEL of the parsed payload and `extra_data` carries only `fileName` (the renderer falls back to its own `BLClient.jar` constant when absent). Field placement was catalogued from the renderer data-callback switches: `{percent:()=>t.percent}`, `{bytesPerSecond:()=>t.bytesPerSec}`, `{name:()=>t.name}`, `{fileName:()=>extra_data.fileName}`. The renderer switch also handles `assetsUpdateFound` and `checkBLJarHashProgress` (a UI alias grouped with the hash states, not a 34205 machine key); neither is emitted.

`checkForJarUpdates(uuid, v1..v5, onData, onDone)`: `updateFound` event, then the 54 states, then integer completion code 0 on the done callback. The six value-argument semantics are not recovered — validated defensively (uuid string, no functions, both callbacks present). Completion-code documentation for nonzero codes (-9/-13/-23/-25/-26/-27/-29/-31/-32/-33/-34/-36) lives in `src/jar-update.ts`.

`checkForBackgroundJarUpdates(uuid, versions, 4, onData, onDone)` (`src/jar-update-background.ts`): `versions` is an array of `{mcVersion, insiderBuild, testBuild, optifine}` built by the renderer from jsonStorage `recently_used_versions` (launched within 30 days, plus lettered/snapshot versions); the literal `4` sentinel is passed through (semantics not recoverable). Every event carries a top-level `mcVersion`; the done callback receives an OBJECT keyed by mcVersion with per-version completion codes (renderer switch: 0 = done updating, -36 = silent skip, default = error). This reconstruction walks the machine per version sequentially and always reports 0 per version.

Placeholder values (monotonic percent, empty names, 0 bytesPerSec, `BLClient.jar` fileName) stand in for native patcher output. Patch-server contact, file layout, and hash logic are deliberately absent.

## Loading

Two interchangeable topologies, both exercised by tests:

1. **Own dispatching fork entry** — `dist/src/child.js`. It reports `{ type: 'node_child_process_load', status: 'loaded' }` unconditionally: a JS host always loads. `WING_NATIVE_MODULE_PATH` is still honored — when it points at a loadable `launcher.node`, its exported functions override the JS implementations per name; when it is set but unloadable, the JS core continues (reported on stderr) instead of taking the original load-error exit path.
2. **launcher.node substitute module** — `dist/src/launchapp.js` exports the registry as the plain function map the recovered skeleton's own child host (`reconstructed/launcher/src/child-process.ts`) expects from `WING_NATIVE_MODULE_PATH`. Pointing that env var at it drives the reconstructed core through the unmodified recovered skeleton code path (skeleton `NativeClient` forks skeleton `child-process.js`, which requires the module), exactly like the original `background.js -> app/child-process.js -> native-modules/launcher.node` topology.

## Verify

```sh
npm install
npm test           # build + integration tests + recovered-skeleton end-to-end test
npm run typecheck
```

The end-to-end test (`test/e2e-skeleton.test.ts`) compiles the sibling skeleton's `native-client.ts` and `child-process.ts` into a gitignored build dir and runs load report, the full 54-state `checkForJarUpdates` walk, a stub rejection, and an unknown-function rejection through the real skeleton client and child host over real Node IPC. It skips when the sibling `reconstructed/launcher` sources are not present.

## Layout

```
src/protocol.ts             wire message types + skeleton/original mapping
src/registry.ts             function registry (44 recovered names), honest stubs, launcher.node overlay
src/jar-update.ts           checkForJarUpdates 54-state machine + shared event payloads
src/jar-update-background.ts checkForBackgroundJarUpdates multi-version variant
src/host.ts                 RPC dispatch (NativeHost) + child entry wiring
src/child.ts                fork entry (topology 1)
src/launchapp.ts            launcher.node substitute module export (topology 2)
test/                       integration tests (node:test) + recovered-skeleton end-to-end
```
