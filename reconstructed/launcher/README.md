# Wing launcher (reconstruction skeleton)

Reconstruction of the Badlion Client 4.5.12 launcher main process. The original package was `@badlion/native-desktop` running on Electron 30.0.6 (Chrome 124.0.6367); this module pins the same runtime version.

## Status

This is a skeleton, not a completed reconstruction. What it has:

- Main process structure recovered from the original bundle: forked child process hosting the native core, boot (updater) window gate, electron-updater wiring with the verified behavior flags (`autoDownload = false`, `autoInstallOnAppQuit = false`, one startup check, download triggered explicitly when an update is available, queued updater events, non-fatal errors).
- Preload bridge with the recovered IPC channel whitelists (`src/ipc-channels.ts`) plus the recovered `streams.{request,send,listen,unlisten}` surface (`sendStreamsMessage` routes to the native core, still a stub there).
- The app window (`resources/app.html`) and chat window (`resources/chat.html`) run the reconstructed renderer bundles (`renderer-app.js` / `chat-app.js`, built from `reconstructed/renderer`) with the recovered window-role globals; the chat window is created hidden and shown by `show-chat-window` (hide/minimize/get-chat-window-open implemented).
- JSON settings storage (electron-store 8.0.1, same major as the original).
- Update feed pointed at an inert controlled endpoint (`src/updater-config.ts`); the original endpoint is documented and must not be used against a 4.5.12 baseline (see reconnaissance/NETWORK.md).

What it does not have yet (every unimplemented IPC channel rejects with an explicit error instead of faking behavior):

- Microsoft OAuth flow, server list handling, native launch paths.
- The native launcher core (`launcher.node` equivalent: Minecraft launch pipeline, Java management, gRPC clients) — the child process reports a load error and the boot flow mirrors the original failure path.
- The remaining renderer backend flows (router navigation, settings/backend auth channels) until their main-process or native counterparts are reconstructed.

## Verify

```sh
npm install        # ELECTRON_SKIP_BINARY_DOWNLOAD=1 to skip the runtime binary
npm run typecheck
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
resources/             window shells (index.html boot window, app.html, chat.html), boot/updater renderer slice (renderer.js, own code), renderer.css, and the built renderer bundles (renderer-app.js / chat-app.js from reconstructed/renderer)
```
