# Renderer surface (reconnaissance)

Findings from static analysis of the extracted 4.5.12 renderer files (`app/index.html`, `app/app.html`, `app/chat.html`, `app/app.js` (2.7 KB), `app/chat.js` (1.4 KB), `app/updater.js` (291 B), `static/js/main.a563641a.js` (8.0 MB app bundle), `static/js/main.ce9e20dd.js` (chat bundle), 13 react-player chunks).

## Entry points and window roles

- `index.html` — boot/updater window shell; loads the **full app bundle** (`main.a563641a.js`) plus `main.7efd2447.css`.
- `app.html` — main window; loads `app.js` (unminified glue: platform debug logging via `launcherApp.logger`, `shutdownInProgress` flag, confirm-shutdown popup state) plus the **same React bundle**.
- `chat.html` + `chat.js` — chat window.
- `updater.js` — boot gate executed in the updater window: `const appLoaded = await launcherApp.appLoaded(); if (!appLoaded) launcherApp.ipcBridge.invoke('open-main-window');` with the comment "if we failed to launch, proceed to main window which will display a proper error for us."
- One React bundle serves both boot and main windows; the window role comes from the URL. The reconstruction skeleton mirrors this (boot shell + app shell + shared renderer).

## Routes recovered from the app bundle (24)

`/account`, `/account/settings/account`, `/account/settings/debug`, `/account/settings/game`, `/account/settings/launcher`, `/account/settings/premium`, `/account/settings/privacy`, `/account/settings/social`, `/alerts`, `/bug-report`, `/giveaway`, `/help`, `/login`, `/news`, `/news/article`, `/premium`, `/premium/checkout-complete/:order_id`, `/profile/:username`, `/redeem/:code_id`, `/register`, `/skins` (plus framework artifacts `/_next/image`, `/api/1/item/`).

## IPC invoke usage in the app bundle (occurrence counts)

`show-chat-window` 6, `start-on-system-boot` 5, `microsoft-new-oauth-flow-account-info` 5, `main-window-show` 5, `get-chat-window-open` 5, `set-single-player-worlds-json` 3, `microsoft-new-oauth-flow-start` 2, `get-chat-window-focused` 2, `dispatch-auth-change-to-windows` 1, `settings-update` 1, `router-navigate` 1, `microsoft-oauth-flow-start` 1, `microsoft-oauth-cancel` 1, `main-window-hide` 1, `kill-application` 1, `json-storage-set-value` 1, `hide-chat-window` 1, `get-server-list-file` 1, `get-main-window-open` 1, `get-main-window-focused` 1, `echo` 1, `check-for-updates` 1, `chat-settings-update` 1.

Also used (literal count; a first-pass regex missed them): `titlebar-minimize` / `titlebar-close` / `titlebar-resize` (1 each), `json-storage-get-database` (1), `backend-auth-state-complete` (4).

Whitelist channels with **no** renderer-side literal: `get-single-player-list-file` and `send-streams-request` (each referenced only in `background.js`), `updater-mounted` (only in `background.js`), `app-loaded` (used as `launcherApp.appLoaded()` in `updater.js`). Consistent with the preload whitelist in `reconstructed/launcher/src/ipc-channels.ts` — no whitelisted channel is unused by the app side, so the whitelist stands.

## electron-updater event consumption

- Senders (main process, `background.js`): `checking-for-update`, `update-available`, `update-not-available`, `download-progress`, `update-downloaded` — 5 references each.
- Renderer-side literals found: `update-available` (9), `update-not-available` (1) in the app bundle.
- `checking-for-update`, `download-progress`, `update-downloaded` have **no renderer-side literal in any app file**. Consumption mechanism unresolved statically (candidates: dynamically constructed channel names, or delivery via the native `messageBroker`). Flagged for runtime verification; the reconstruction skeleton renders all five states defensively so the UI slice works under either mechanism.

## Jar/bundle update UI (phased progress component)

- Phase labels from a progress component: "Version Check" (types slice 2–5), "Prepare Update" (5–11), "Badlion Assets" (11–35), "Download M…" (truncated string, presumably the Minecraft download phase).
- Related strings: `checkForJarUpdates`, `checkForBackgroundJarUpdates`, `prepareForUpdate`, `completed jarUpdate call`, `error-modal-handler-jar-update`, `restart-machine-modal-update`, `minecraft-update-available`, `fetchingUpdateInformation`, "Quick launch error adding servers after update", "A new Minecraft or OptiFine update is available!".
- Locale strings ("Automatische Updates", "Early Access to Updates", "Frequent Updates") indicate full i18n with premium marketing copy in the bundle.
- Interpretation: the in-app Java client (jar/bundle) update UX drives the `versionservice.MinecraftPatcherService` gRPC methods through the native `messageBroker` (see reconnaissance/ARCHITECTURE.md and NETWORK.md). Not yet runtime-verified.

## Chat bundle notes

`main.ce9e20dd.js` contains transport-style event names (`connect`, `close`, `heartbeat`, `packet`, `drain`, `grpc`, `auth`, `reconnect`) — consistent with a realtime chat backend connection (gRPC-web or WebSocket, host unresolved). The `grpc` string supports the gRPC-family transport hypothesis; runtime capture needed for the endpoint.

## Reconstruction implications

1. Shared bundle across boot/main windows → structure the reconstructed renderer the same way.
2. The boot gate (`appLoaded` → `open-main-window` on failure) is already implemented in the skeleton's `updater.html`.
3. Renderer invoke usage is fully covered by the recovered whitelist — the skeleton's preload bridge can serve the real UI without whitelist changes.
4. Unresolved items carry over to the runtime-verification blocker: update-progress consumption mechanism, chat transport endpoint, jar-update phase mapping to gRPC methods.
