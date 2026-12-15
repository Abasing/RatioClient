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

`launchApp.<name>` call sites recovered from `reference/asar/app/background.js`: `suicide`, `sendScreenshot`, `launchBLCOnBoot`, `cancelMicrosoftOAuth` (2 call sites each), `sendStreamsMessage`, `sendAnalyticStats`, `newMicrosoftOAuth`, `microsoftOAuth`, `messageBroker` (1 each). Each unreconstructed name is an honest stub that fails with `not reconstructed: <name>`; names missing from the registry fail with `native function not available: <name>`.

`checkForJarUpdates` (renderer-only, reached through the preload `invokeLaunchAppMethod` bridge) is reconstructed as the recovered 54-state jar-update machine (`src/jar-update.ts`): `updateFound` progress event, the 54 raw patcher states in webpack module 34205 order (phases baseCheck -> checkingVersion -> prepareForUpdate -> badlionAssets -> downloadMcDependencies -> downloadGameAssets -> downloadPatch -> patchFiles -> completed), then completion code 0 on the done callback. extra_data field shapes follow the renderer's data-callback switch; concrete percent/name values are placeholders. The six value-argument semantics are not recovered — they are validated defensively (uuid string, no functions, both callbacks present). Patch-server contact, file layout, and hash logic are deliberately absent.

## Loading

The fork entry is `dist/src/child.js`. It reports `{ type: 'node_child_process_load', status: 'loaded' }` unconditionally: a JS host always loads. `WING_NATIVE_MODULE_PATH` is still honored — when it points at a loadable `launcher.node`, its exported functions override the JS implementations per name; when it is set but unloadable, the JS core continues (reported on stderr) instead of taking the original load-error exit path.

## Verify

```sh
npm install
npm test           # build + integration tests (in-process message pairs + forked entry)
npm run typecheck
```

## Layout

```
src/protocol.ts    wire message types + skeleton/original mapping
src/registry.ts    function registry, honest stubs, launcher.node overlay
src/jar-update.ts  checkForJarUpdates 54-state machine
src/host.ts        RPC dispatch (NativeHost) + child entry wiring
src/child.ts       fork entry
test/              integration tests (node:test)
```
