# Badlion Client 4.5.12 — Architecture

Verified component relationships from static analysis. Items marked (inferred) are strong conclusions not yet confirmed by runtime observation.

## Process and component map

```
Badlion Client.exe  (Electron shell)
├── main process: app/background.js
│   ├── window management: app.html (main UI), updater.html (boot/updater gate), chat.html (Owl chat)
│   ├── preload.js  — IPC bridge, whitelisted channels, config { isDev, updaterEnabled, logLevel }
│   ├── electron-updater 6.3.0  ← resources/app-update.yml (generic provider)
│   ├── Microsoft OAuth flow (login.live.com) for Minecraft accounts
│   └── express asset server (local.badlion.net:3000) with file-cache middleware
└── forked child process: app/child-process.js
    └── native-modules/launcher.node  (C++ N-API core)
        ├── LaunchMinecraftWorker / CheckJavaWorker / SetJavaWorker / CloseMinecraftWorker
        └── gRPC stubs: versionservice, mcauth (MinecraftAuth), MinecraftPatcherService, servermapping

Minecraft JVM process (launched by launcher.node)
├── Java client  net.badlion.client.*  (downloaded at runtime, not bundled)
├── badlion_electron.dll  (InjectionLib) — JNI bridge net.badlion.client.Wrapper (~50 exported methods)
├── freetype-jni.dll — FreeType text rendering for the Java client
└── badlion_js.dll  (JSec) — JVM TI agent (Agent_OnLoad/OnAttach, ClassFileLoadHook)
```

## Boot and shutdown flow (verified from bundles)

1. `updater.html` window mounts first (`updater.js`): asks the preload bridge for `appLoaded()`. The native module load result is reported to the main process (`node_child_process_load` messages from `child-process.js`).
2. On launch failure, `updater.js` invokes `open-main-window` so the UI can render the error; on success the main window (`app.html` + React bundle) takes over.
3. Shutdown goes through a confirmation flow (`app.js` beforeunload → `launcherApp.shutdown()`), the native `suicide()` path is used before updater installs (`quitAndInstall(true, true)`).

## IPC surface (verified, from preload.js whitelists)

Renderer → main (invoke): `check-for-updates`, `microsoft-oauth-flow-start`, `microsoft-oauth-cancel`, `microsoft-new-oauth-flow-*`, `json-storage-get-database`, `json-storage-set-value`, `kill-application`, `badlion-shutdown`, `open-main-window`, `titlebar-*`, `start-on-system-boot`, `get-server-list-file`, `get-single-player-list-file`, `get-single-player-worlds-json`, `set-single-player-worlds-json`, `updater-mounted`, `send-streams-request`, `show-chat-window`, `router-navigate`, `settings-update`, `dispatch-auth-change-to-windows`, `backend-auth-state-complete`.

Main → renderer (receive): `minecraft_start`, `minecraft_stop`, `update-available`, `download-progress`, `update-downloaded`, `update-not-available`, `check-auth`, `microsoft-oauth-flow-end`, `launcher-error`, `sanity-error`, `restart_machine`, `window-focus`.

The main process drives the native core over Node IPC: `{ functionName, args, callbackId, functionsToSend }` request/response messages against functions exported by `launcher.node` (verified in `child-process.js`).

## Update system

See reconnaissance/NETWORK.md for the endpoint, feed format, and verified behavior flags (auto-download off, install only via updater window, errors non-fatal).

## Native module notes

- All three Badlion DLLs are CMake-built x64 binaries statically linked with gRPC, protobuf, and Chilkat (fingerprint strings), with `GString@badlionclient` as their internal string type.
- `launcher.node`: no PE exports (N-API registration via `node_api_module_get_api_version_v1`-style registration), hosts the Minecraft launch pipeline and backend gRPC clients.
- `badlion_electron.dll` (InjectionLib): loaded inside the Minecraft JVM; the Java client calls it through `net.badlion.client.Wrapper` JNI methods covering cosmetics, mod profiles, Hypixel integration, skins, store, streams, resource/datapacks, Mumble voice, Microsoft profile login, analytics, and crash reporting (inferred from export names).
- `badlion_js.dll` (JSec): JVM TI agent intercepting class loading (`ClassFileLoadHook`); purpose assessed as client integrity protection (inferred).

## Renderer surface (initial findings)

- UI stack: React with hashed production bundles — `main.a563641a.js` (8 MB, app UI) and `main.ce9e20dd.js` (chat), plus react-player chunks for embedded media.
- Recovered jar-update flow strings in the app bundle: `checkForJarUpdates`, `checkForBackgroundJarUpdates`, `prepareForUpdate`, `completed jarUpdate call`, `error-modal-handler-jar-update`, `restart-machine-modal-update`, `minecraft-update-available`, and user-facing text stating a new Minecraft or OptiFine update is available.
- Interpretation: the renderer drives the Java client (jar/bundle) update UX; these hooks map onto `versionservice.MinecraftPatcherService` methods (`CheckForJarAssetsUpdate`, `CheckForBundleUpdateV4`, `CheckForBulkBundleUpdateV4`) reached through the native `messageBroker` RPC. Strong hypothesis, not yet runtime-verified.
- `/login` is a primary renderer route (22 occurrences of the route string).

## Reconstruction mapping (planned module layout)

| Original component | Reconstruction module |
| --- | --- |
| app.asar launcher (main + renderers) | `reconstructed/launcher` (Electron, TypeScript) |
| launcher.node core | `reconstructed/launcher-core` (C++/N-API or JS-first reimplementation, interface-compatible) |
| Java client + JNI bridges | `recovered/java` → `reconstructed/client` |
| Update system | `reconstructed/compatibility` (controlled metadata endpoint) |

Provenance categories (recovered / reconstructed / compatibility / Wing-specific) will be tracked per file as recovery progresses.
