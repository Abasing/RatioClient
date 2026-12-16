# Reconstructed renderer (main + chat windows)

Buildable renderer application for the Wing launcher, reconstructed from the
recovered Badlion Client 4.5.12 modules (`recovered/renderer/modules/`). Every
component cites its source module ids; string literals, state tables and
bridge signatures are verbatim from the recovered evidence. Unresolved names
(modal families from unrecovered modules) are marked as such rather than
invented.

## Layout

```
src/                   ES-module sources (tests import them directly)
  bridge.js            launcherApp client; method/channel catalogs from recovered/renderer/README.md
  store.js             pub/sub store + jsonStorage persistence (module 64294)
  boot-gate.js         appLoaded/appLoadError, launcherLoadAdditionalArgs, settings getters (80434, 41362, 44743)
  titlebar.js          frameless title bar with chat-window rerouting (17685)
  login-screen.js      Microsoft OAuth flow (35943) + legacy modal path (13716)
  play-section.js      launch orchestrator (63016) + DOM play section
  jar-phases.js        stateToPhase + patcherPhases tables, extracted verbatim from 34205
  jar-progress-messages.js  state -> i18n modal message table, extracted verbatim from 65094
  jar-update-controller.js  checkForJarUpdates / checkForBackgroundJarUpdates / cancel (65094, 75097)
  jar-progress.js      progress modal with the recovered 62186 progress algorithm
  updater-modals.js    electron-updater poller (49051), minecraft-update (83245), restart-machine (98285)
  error-handler.js     error modal family (15041)
  broker-events.js     broker-fed event handlers: check-auth poll (13716), sanity-error (49682), launcher-error (94692)
  app.js               main-window composition (app.html entry)
  chat.js              chat window entry (52234: two-panel layout, divider persistence)
build.js               zero-dependency bundler -> dist/renderer-app.js, dist/chat-app.js
test/                  node:test suites (50 tests)
```

## Build and test

```
npm run build   # node build.js -> dist/renderer-app.js + dist/chat-app.js
npm test        # node --test test/
npm run extract-phases  # regenerate src/jar-phases.js from recovered module 34205
```

`dist/` is generated and gitignored; run `npm run build` before wiring the
bundles into the launcher resources. Both bundles are classic scripts (IIFE),
so `app.html` / `chat.html` load them without a module system. The window
role is detected the way the original bundle detects it: the entry checks
`window.electronIsChatWindow` and dispatches to `bootstrapChatWindow` /
`bootstrapMainWindow`.

## Bridge surface

`src/bridge.js` exports the complete recovered catalogs (`LAUNCH_APP_METHODS`,
`INVOKE_CHANNELS`, `RECEIVE_CHANNELS`) and a guarded wrapper over
`window.launcherApp`. `test/bridge.test.js` fails if a method or channel
string is invented or dropped - the catalogs must stay identical to
`recovered/renderer/README.md`. The gRPC `microsoftAuth` stream (login flow)
routes through the `send-streams-request` invoke channel until the preload
exposes the full `streams.{request,listen}` surface.

## Evidence map

| Reconstructed file | Recovered module(s) | What is mirrored |
| --- | --- | --- |
| `src/jar-phases.js` | 34205 | 54 patcher states -> 9 UI phases, slice arithmetic 2+3+6+24+4+5+2+7+1, `patchFiles` repeated 3, phase labels ("Base Check" ... "Update Done") |
| `src/jar-progress-messages.js` | 65094 | 55 modal-path state messages, verbatim incl. `{percent}`/`{name}`/`{fileName}`/`{bytesPerSecond}` tokens |
| `src/jar-update-controller.js` | 65094, 75097 | `checkForJarUpdates(uuid, mcVersion, betaJar, testJar, blcVersionNumber, optifine, dataCb, doneCb)`; JSON events `{type, extra_data.fileName}`; result codes 0/-36/-23/-29/-25/-33/-34/-9/-13/-26/-27/-31/-32 routing; background variant filters `recently_used_versions` within 2592e6 ms |
| `src/jar-progress.js` | 62186 | `onProgress` algorithm: phase share `1/(phaseCount-1)`, file offset `(files-1)*types`, completed sub/parent steps, `completedFiles = ["BLClient.jar"]` |
| `src/play-section.js` | 63016, 73952 | `isClientOpen` guard ("Client is already open."), `hasOptifineInstalled` (0 = installed), `installOptifine` JSON progress strings, handover `{version, optifine, betaJar, testJar, blcVersionNumber, progress, callback, quickLaunchServer}` |
| `src/login-screen.js` | 35943, 13716 | `microsoft-new-oauth-flow-start` / `-end` / `-end-with-info`, error strings "Microsoft login window closed." / "Microsoft login error: %s.", `microsoftAuth` stream `{auth_token, fill_ip: true, source: "mwlauncher"}`, `setJWT` gated on `electronAppOrUpdater === "app"` |
| `src/titlebar.js` | 17685 | `titlebar-close` / `titlebar-resize` / `titlebar-minimize`; chat-window rerouting to `hide-chat-window` / `minimize-chat-window`, resize omitted |
| `src/updater-modals.js` | 49051, 83245, 98285 | `check-for-updates` poll every 3e5 ms in the "app" window only, `update-available` / `update-not-available` / `error` receive, 6e4 ms auto-hide, "A new Minecraft or Optifine update is available!", restart-machine via `launchApp.restartMachine` |
| `src/store.js` | 64294 | `json-storage-get-database` / `json-storage-set-value`, chat window never writes |
| `src/chat.js` | 52234 | divider clamp 25-50%, debounced persistence of `chat_window_left_panel_width` (default 30), `chat-window-set-view` receive, `getOperatingSystemInfo` invoke |
| `src/boot-gate.js` | 80434, 41362, 44743 | `window.launcherLoadAdditionalArgs` -> `setAdditionalArgs`, `appLoaded()` after mount, 7 settings getters |
| `src/error-handler.js` | 15041 | modal strings ("Error", "Restart Required", "Restart Now", "Understood", "Submit Bug Report", "Updater"), updater `error` receive; the `launcher-error` receive moved to `src/broker-events.js` with the recovered payload gating |
| `src/broker-events.js` | 13716, 49682, 94692 | `check-auth` -> immediate + per-message `getAuthStatus` poll (0/-11 silent, else auth error), `sanity-error` `{err, server?, maliciousDriver?}` message table verbatim incl. the -4 "Unknown" server fallback and -10 driver template, `launcher-error` `{err}` nonzero -> launch-error-modal; modal names/titles "sanity-error-modal" ("BAC Error", noClose) and "launch-error-modal" ("Launch Error"); delivery path is the background.js:155 broker forward (no direct background.js send sites; catalog cross-checked against `reconstructed/native-core/src/broker.ts` on the broker-events branch) |

Unresolved (kept as named gaps, not invented): the Qg/ui/Xk modal families
and the `errorCodes.*` message constants (unrecovered modules 59063/50188)
surface as bare result codes to the error subscriber; the `assetsUpdateFound`
launch-message modal dispatch; the full React component tree (this
reconstruction renders the same flows and strings with plain DOM components;
porting the recovered React modules is future work once the ui-kit module
82998 is recovered). The legacy mc-auth-modal component (its OAuth-end
payload handling and error/help-link tables) is not reconstructed - the
check-auth poll contract is. Main-direction broker events (`copy-image`,
`open-microsoft-prompt`, `close-microsoft-prompt`) are main-process
consumers in background.js and have no renderer subscription in either
bundle, so they have no renderer handlers here.

## Recovery-method reproduction

`src/jar-phases.js` and `src/jar-progress-messages.js` are generated from the
recovered modules by `scripts/renderer_extract_phases.py` and
`scripts/renderer_extract_messages.py`, so the reconstruction tables can
never drift from the recovered evidence. Re-run the scripts to regenerate;
`test/jar-phases.test.js` and `test/jar-messages.test.js` assert every
extracted string appears verbatim inside the recovered module files.
