# Wing launcher (reconstruction skeleton)

Reconstruction of the Badlion Client 4.5.12 launcher main process. The original package was `@badlion/native-desktop` running on Electron 30.0.6 (Chrome 124.0.6367); this module pins the same runtime version.

## Status

This is a skeleton, not a completed reconstruction. What it has:

- Main process structure recovered from the original bundle: forked child process hosting the native core, boot (updater) window gate, electron-updater wiring with the verified behavior flags (`autoDownload = false`, `autoInstallOnAppQuit = false`, one startup check, download triggered explicitly when an update is available, queued updater events, non-fatal errors).
- Preload bridge with the recovered IPC channel whitelists (`src/ipc-channels.ts`) plus the recovered `streams.{request,send,listen,unlisten}` surface (`sendStreamsMessage` routes to the native core, still a stub there).
- The app window (`resources/app.html`) and chat window (`resources/chat.html`) run the reconstructed renderer bundles (`renderer-app.js` / `chat-app.js`, built from `reconstructed/renderer`) with the recovered window-role globals; the chat window is created hidden and shown by `show-chat-window` (hide/minimize/get-chat-window-open implemented).
- JSON settings storage (electron-store 8.0.1, same major as the original).
- Update feed pointed at an inert controlled endpoint (`src/updater-config.ts`); the original endpoint is documented and must not be used against a 4.5.12 baseline (see reconnaissance/NETWORK.md).
- Launch pipeline input surface (`src/version-manifest.ts`, `src/jvm-args.ts`, `src/launch-pipeline.ts`), reconstructed from the renderer bundles as pure, unit-tested modules:
  - Version list: `getAvailableVersions` result parsing, build-type visibility (PRODUCTION/PRODUCTION3/PRODUCTION4 public; TEST/TEST3 tester-gated; INSIDER/INSIDER3 insider-gated), the legacy-version list, the `1.8.9` default, the BLC version enum (BLC4 = 4) and the `recently_used_versions` cache (prune, 30-day window, `snapshots` grouping). The manifest request/cache below `getAvailableVersions` is native-only (versionservice gRPC); no JS bundle fetches it.
  - JVM inputs: the exact 12-argument `setAdditionalArgs` push (heap `-Xmx{memory}M`, resolution defaults 854x480, boolean defaults, `1024 * KB/s` download limit), memory bounds (min 1024, step 128, fallbacks 9999/1024) and the `setJavaDir` result codes. The JVM command line itself is assembled inside launcher.node (LaunchMinecraftWorker).
  - Launch wire shapes: `launchClient(version, optifine, betaJar, testJar, blcVersionNumber, progress, callback, quickLaunchServer)`, the module 51401 status-code table with the module 4236 decision mapping, `checkForJarUpdates` / `checkForBackgroundJarUpdates`, `hasOptifineInstalled` / `installOptifine`, `checkForJavaVersion` (0 = up to date, -1 = error, other = update needed), `closeClient`, `customJarVersion` and `launchBLCOnBoot` (start-on-system-boot / `--setlogin`, Windows string values only).
  - Recovered launch order: startup pushes `setAdditionalArgs` + `setMinecraftDir` + `setJavaDir` once (module 80434), the launch click re-pushes `setAdditionalArgs`, then `checkForJarUpdates` runs before `launchClient`; the flow is skipped while the renderer's `stopLaunch` flag is set.

What it does not have yet (every unimplemented IPC channel rejects with an explicit error instead of faking behavior):

- Microsoft OAuth flow, server list handling, native launch paths.
- The native launcher core (`launcher.node` equivalent: Java management, gRPC clients, the launch execution behind LaunchMinecraftWorker/CheckJavaWorker/SetJavaWorker/CloseMinecraftWorker) — the child process reports a load error and the boot flow mirrors the original failure path. Pipeline inputs still requiring Windows runtime observation: the manifest fetch/cache and JVM command-line assembly inside launcher.node, the meaning of the `checkForBackgroundJarUpdates` third argument (literal 4), the `setJavaDir` -4 result code, and the actual `LaunchMinecraftWorker`/`CheckJavaWorker` parameter handling.
- The remaining renderer backend flows (router navigation, settings/backend auth channels) until their main-process or native counterparts are reconstructed.

## Verify

```sh
npm install        # ELECTRON_SKIP_BINARY_DOWNLOAD=1 to skip the runtime binary
npm run typecheck
npm test           # builds dist/ then runs node --test on test/*.test.js
```

## Run

Requires the Electron runtime (`npm run build && npm start`). Without a reconstructed native core the launcher boots into the error path — this matches the original behavior when its native module fails to load.

## Layout

```
src/main.ts            Electron main process
src/preload.ts         contextBridge (launcherApp API)
src/ipc-channels.ts    recovered IPC whitelists + preload config defaults
src/native-client.ts   RPC client for the forked native host child
src/child-process.ts   child entry hosting the native core
src/updater.ts         electron-updater controller (recovered flow)
src/updater-config.ts  controlled update feed configuration
src/version-manifest.ts  available-versions parsing/selection + recently-used cache
src/jvm-args.ts        setAdditionalArgs 12-arg push, memory bounds, launcher dirs
src/launch-pipeline.ts launch/jar-update/java-check wire shapes + status tables
test/                  node --test suites over the compiled dist/ modules
resources/             window shells (index.html boot window, app.html, chat.html), boot/updater renderer slice (renderer.js, own code), renderer.css, and the built renderer bundles (renderer-app.js / chat-app.js from reconstructed/renderer)
```
