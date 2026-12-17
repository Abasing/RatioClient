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
  launch-errors.js     launch-error-modal: launcher-error receive (94692)
  sanity-errors.js     sanity-error modal variants (49682)
  auth-status.js       check-auth re-poll + legacy mc-auth-modal (13716)
  broker-events.js     minecraft_start/minecraft_stop/restart_machine handlers (41362, 10194, 98285) + presence actions (81839)
  server-list.js       quick-launch slots, slot launch/remove/edit flows, servers.dat import, world slots (53813, 40703, 86376, 94523, 15174, 18755, 26463)
  accounts.js          alt-manager dropdown/header, register modal + open trigger, logout actions (69672, 41612, 63293, 83586, 32777, 85763)
  banner.js            launcher banner: img/video pairs, play/pause + focus receives, RUNNING persist, media selection (10194, 57141, 92451, 92593)
  version-select.js    version select + version slice: build-type gates, legacy labels, latest resolution, recently_used_versions pruning, W5/Bx helpers (34380, 36916/73891/68462/56536, 26463, 56492)
  modal-stack.js       modal stack: UI_MODAL_* actions + stack reducer + getCurrentModal (25073, 10050)
  jar-patcher-modal.js jar-patcher modal: premium video pool, insider gating, hideJarPatcherModal quirk, Cancel Launch (71039, 7643, 81839 XW)
  bug-report.js        submitLogs navigation: appLoaded gate, /bug-report?link= routing (70402)
  app.js               main-window composition (app.html entry)
  chat.js              chat window entry (52234: two-panel layout, divider persistence)
build.js               zero-dependency bundler -> dist/renderer-app.js, dist/chat-app.js
test/                  node:test suites (186 tests: 184 pass + 2 environment skips)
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
| `src/updater-modals.js` | 49051, 83245 | `check-for-updates` poll every 3e5 ms in the "app" window only, `update-available` / `update-not-available` / `error` receive, 6e4 ms auto-hide, "A new Minecraft or Optifine update is available!"; the restart-machine stub (98285) moved to src/broker-events.js with the recovered strings — the stub here carried the error-modal-restart title (15041) and a paraphrased body that does not occur in the bundle |
| `src/store.js` | 64294 | `json-storage-get-database` / `json-storage-set-value`, chat window never writes |
| `src/chat.js` | 52234 | divider clamp 25-50%, debounced persistence of `chat_window_left_panel_width` (default 30), `chat-window-set-view` receive, `getOperatingSystemInfo` invoke |
| `src/boot-gate.js` | 80434, 41362, 44743 | `window.launcherLoadAdditionalArgs` -> `setAdditionalArgs`, `appLoaded()` after mount, 7 settings getters |
| `src/error-handler.js` | 15041 | modal strings ("Error", "Restart Required", "Restart Now", "Understood", "Submit Bug Report", "Updater"), `error` receive |
| `src/launch-errors.js` | 94692 | `launcher-error` receive, `{err}` destructure, nonzero-only `launch-error-modal`, 1/0/-1..-18 message+link table, "More Info" vs "Understood" variants |
| `src/sanity-errors.js` | 49682 | `sanity-error` receive, `{err}` destructure, -4 reads `server` (default "Unknown"), -10 reads `maliciousDriver`, -1..-10 table, "BAC Error" / "Sanity Check" variants |
| `src/auth-status.js` | 13716 | `check-auth` re-poll via `getAuthStatus` (0/-11 healthy), legacy `mc-auth-modal` error tables v/y verbatim, `microsoft-oauth-flow-end` `{err, xstsPayload}` mapping (0 auth, 1 ignored, -50 XErr, else code), `microsoft-oauth-flow-start` / `microsoft-oauth-cancel` |
| `src/broker-events.js` | 41362, 10194, 98285, 81839 | `minecraft_start`/`minecraft_stop` primary pair (running swap + `main-window-hide`/`main-window-show` per `client_minimize_mc_running`, `kill-application` per `client_close_mc_quit`, verbatim silly log lines; both bundle registrations wired), the 10194 banner animation pair (`launcher_play_animation`-gated pause/play), `restart_machine` -> the recovered 98285 modal family (`restart-machine-modal-update` / `-uninstall`, `Computer Restart Required`, `Later`/`Restart Now`, confirm -> `invokeLaunchAppMethod("restartMachine", cb)`, uninstall `Later` persists `bac-uninstall-initiated`); the 41362 dispatches model the recovered 81839 presence actions (`LAUNCH_CANCELLED{stopLaunch:false}`, `MINECRAFT_START{processStatus:RUNNING}`, `MINECRAFT_STOP{processStatus:IDLE}`) and the launch flow's `MINECRAFT_LAUNCHING` |
| `src/server-list.js` | 53813, 40703, 86376, 94523, 15174, 18755, 26463, 44743, 10194 | 10 server slots / 3 world slots / 6e4 ms retry constants, `getItems` -> zero items -> `get-server-list-file` (`client_mc_path` || awaited `getMinecraftDir`) -> nested `payload.value.servers.value.value` import (first 10 via `QuickLaunchService.addItem`), `server-list-error` prefix `Error while loading in multiplayer servers: `, default-seeding fallback via `getDefaultItems` + `LAUNCHER_QUICK_LAUNCH_ADD` analytics shape, slot reorder drop handler; slot launch (40703 K): blcVersion === Q.BLC4 guard, imported-slot edit modal, status routing (`jar-patcher`/`launch-message`/`optifine-installer`), version-list guard (`VERSION_DOES_NOT_EXIST`), `launch-client` modal when non-electron, the 13-arg `setAdditionalArgs` chain (44743 defaults 854x480, verbatim unset coercions), `MINECRAFT_LAUNCHING` dispatch and the 63016 orchestrator handoff with `quickLaunchServer` = `multiplayer:<ip>` / `singleplayer:<folder|name>` + `LAUNCHER_LAUNCH_GAME`; `removeItem` / `updateItemBulk` (failed_items keeps the recovered empty-message quirk) / `updateItem`+`addItem` modal saves (86376: IP locked on edit, 18755 icon-error logging); world slots persist through `set-single-player-worlds-json` (`{newData, minecraftPath}`), first-set ADD event, 26463 comparator downgrade warning; the 15174 error modal maps codes through the 18755 tables (`table[code] || code`); statically `singlePlayerImports` stays `[]` in 53813 (no setter call; zero `get-single-player-*` bundle hits), so the world-discovery producer stays an injected empty list |
| `src/banner.js` | 10194, 57141, 92451, 92593 | launcher banner (round 3): the img/video pair construction verbatim (muted/loop/draggable, zIndex -1, height 240, objectFit cover, display toggling vs `launcher_play_animation`), the window-focus/minecraft_start/minecraft_stop receive pair (the bundle's second registration, cleaned up on unmount), the RUNNING effect persisting `launcher_play_animation: false`, the toggle gate -> `minecraft-running-modal`, slide direction ltr/rtl with re-sync, `blc3`/`blcVersion` writes, media selection (absolute URLs as-is, relative prefixed `http://localhost:6466/assets/`, fallback assets 16776/5709), ZJ button labels/themes and the 15e3 ms autoplay with wrap-around; overlay icon binaries stay typed constants (42702/90064, inline base64, payloads not reproduced) |
| `src/version-select.js` | 34380, 36916, 73891, 68462, 56536, 26463, 56492 | version select (11006 F5) + the version slice (round 4): the getAvailableVersions callback flow (JSON.parse `.versions`, SET_AVAIL_VERSIONS dispatch, the `recently_used_versions` pruning that keeps "snapshots" and writes back only on change, the mcVersion containment check defaulting to 56492's "1.8.9"), the option builder (TEST/TEST3 for testers, INSIDER/INSIDER3 for insiders — the same visibility rules the launcher's recovered version-manifest.ts:92-95 documents — PRODUCTION/PRODUCTION3/PRODUCTION4 public, dedupe by value, the legacy regex /^(1.7.10\|1.14.4\|1.15.2\|1.16.4\|1.20.2\|1.20.6\|1.19.2\|1.20)$/ labels, the "latest ({version})" entry), the Bn persistence (jsonStorage mcVersion + latestReleaseSelected before VERSION_CHANGE), the QL loaded-selection flip and the shipped dead Kq branch; plus the 26463 W5 word-truncation and Bx color helpers |
| `src/modal-stack.js` | 25073, 10050 | modal stack (round 4): UI_MODAL_SHOW prepends and dedupes, UI_MODAL_HIDE removes, UI_MODAL_CLEAR empties (`ModalState = []`), the showModal/hideModal/clearModals creators and the getCurrentModal head consumed by the 69448 countdown guard |
| `src/jar-patcher-modal.js` | 71039, 7643, 81839 | jar-patcher modal (round 4): the "Update Available" DarkModal with the 708x200 premium banner (random video from cloaks/early_access/free_emotes/mini_me .mp4 assets), the insider gating (`premiumWithText` at left 0px for insider non-plus, `premiumPlusWithText` at 10px otherwise, "Upgrade Now" and the store utm link only for non-insiders), the `hideJarPatcherModal` checkbox initializing from `client_hide_jar_patching` with the shipped e.select() quirk before persisting, "Minecraft Version: <HF>", and Cancel Launch ("Patching..." while the XW patching selector is live) invoking closeClient (7643) |
| `src/bug-report.js` | 70402, 80434 | submitLogs navigation (round 4): `await appLoaded()` gate, the launchApp "submitLogs" call with the (resultCode, uploadUrl) callback, onCancelled before navigation, `encodeURI("/bug-report?link=<uploadUrl>")` on resultCode 0 vs the bare "/bug-report"; wired into the 15041 error modal's Submit Bug Report button; the /bug-report screen body is an unrecovered route (named gap) |
| `src/accounts.js` | 69672, 41612, 63293, 83586, 32777, 85763 | `getAlts` parse/`-3` -> `mc-auth-modal`, `removeAlt` (last-active reset, re-activation dispatch, verbatim stale-activeProfile quirk), `saveActiveAlt` set-active shape, register gates (`All fields are required.` / `Email fields do not match.` / `You must agree to the terms.`) + `validateSession`/`registerAccount` code tables (0/-5/-108, -1/-2, -11/-107, -200, INVALID_DATA..ALREADY_REGISTERED with the forgot/support links), example-profile dev fallback (verbatim uuid), `ERR_CANT_PARSE` / `ERR_CANT_CONTACT_MOJANG` recovered verbatim from module 32777 (export A), the register-modal open trigger (63293 offset 2098061: the "No profiles found" box button -> `showModal("mc-auth-modal-register")`; all eight bundle sites live in 63293), logout (83586): `LOGOUT_REQUEST/SUCCESS/ERROR`, native `logout`, `dispatch-auth-change-to-windows(!1)` outside chat windows; the recovered user-menu trigger (85763 offset 1763228: `t("Logout")` item -> hideDropdown + `coreModule.logout()`) stays unwired until a menu consumer exists |

Unresolved (kept as named gaps, not invented): the Qg/ui/Xk modal families
and the `errorCodes.*` message constants (unrecovered modules 59063/50188)
surface as bare result codes to the error subscriber; the `assetsUpdateFound`
launch-message modal dispatch; the full React component tree (this
reconstruction renders the same flows and strings with plain DOM components;
round 3 established that module 82998 is the kit re-export barrel while the
banner component 10194 constructs its own `<video>` elements - mirrored in
src/banner.js - and the remaining React screens stay future work). The
legacy mc-auth-modal is reconstructed as a plain-DOM
modal (src/auth-status.js) carrying the recovered tables v/y, the
`microsoft-oauth-flow-end` mapping and the OAuth start/cancel channels.
Main-direction broker events (`copy-image`,
`open-microsoft-prompt`, `close-microsoft-prompt`) are main-process
consumers in background.js and have no renderer subscription in either
bundle, so they have no renderer handlers here.

## Module coverage matrix (all 39 recovered modules)

Verdicts verified by comparing each recovered file's exports/case labels
against the src files, not by file names. Evidence pointers name the src file
carrying the module and the recovered copy under `recovered/renderer/modules/`.
State after lane `renderer-screens` (the matrix was committed before its
implementation commits; rows updated in place): **30 reconstructed, 6 partial,
3 deferred**.

| Module | Represented in | What carries it | Verdict |
| --- | --- | --- | --- |
| 10194 launcher-banner | `src/banner.js`, `src/broker-events.js` | full banner controller + receive pair + play-animation hook | reconstructed |
| 11006 launch-container-barrel | `src/banner.js` (mapping), `src/play-section.js` (F5) | barrel mapping documented; F5 target reconstructed (version-select); Nu target (55928) not mounted as a panel; Y9 = banner reconstructed | partial |
| 13716 mc-auth-modal | `src/auth-status.js`, `src/login-screen.js` | legacy tables v/y, oauth-end mapping, check-auth re-poll, modal DOM | reconstructed |
| 14563 auth-selectors | (auth state held in controller options) | getJwt/getUuid carried as controller state; permission/role flags and hasBlc2/3/4Access have no store to select from | partial |
| 15041 error-modal-handler | `src/error-handler.js` | full modal family + `error` receive + submitLogs/restart actions | reconstructed |
| 17685 titlebar | `src/titlebar.js` | three buttons + chat-window rerouting | reconstructed |
| 18755 quick-launch-error-tables | `src/server-list.js` | both tables verbatim (s 12 codes, r 4 codes) + `table[code] \|\| code` render | reconstructed |
| 25073 modal-reducer | `src/modal-stack.js` | modal stack reconstructed: SHOW prepend+dedupe / HIDE remove / CLEAR empty + getCurrentModal (the 69448 head) | reconstructed |
| 26463 version-compare | `src/server-list.js`, `src/version-select.js` | gn comparator + downgrade warning (server-list) and the W5 truncation + Bx color helpers (version-select) | reconstructed |
| 32777 error-message-table | `src/accounts.js` | ERR_CANT_PARSE / ERR_CANT_CONTACT_MOJANG + formatters carried; remaining ~48 codes of export A not | partial |
| 34205 jar-patcher-phases | `src/jar-phases.js` | generated verbatim from the recovered module | reconstructed |
| 34380 version-select | `src/play-section.js` via `src/version-select.js` | full recovery: the isTester/isInsider gates (cross-checked against the launcher's recovered version-manifest.ts:92-95 rules), legacy labels, latest entry + resolution, recently_used_versions pruning with the snapshots keep, the mcVersion default via 56492, the QL loaded-selection flip and the shipped dead Kq branch documented | reconstructed |
| 35943 login-screen | `src/login-screen.js` | OAuth state machine + stream + account-info + setJWT gate | reconstructed |
| 36916 version-slice-barrel | `src/version-select.js` | Bn/Kq/Pg (73891 thunks, Bn persists mcVersion + latestReleaseSelected) and CA/HF/QL/su/tn (68462 selectors) over the 56536 action-type table; the slice reducer module itself stays unrecovered (state shape inferred from the selectors, documented in the src header) | reconstructed |
| 36863 minecraft-status-actions | `src/broker-events.js` (81839 set only) | the parallel ClientLauncherState-mapped creator family (minecraftPatchingStarted/Failed/Launching/Started/Stopped) not carried | deferred |
| 4201 launch-status-dropdown | — | status dropdown (getDropdown + 81839 j9/A$/tU selectors) not mounted | deferred |
| 44743 game-settings-loader | `src/boot-gate.js`, `src/server-list.js` | full call surface: 7 settings getters + resolveGameSettingsDefaults + 854x480 defaults in the setAdditionalArgs chain; the settings PAGE itself is unrecovered module 89219 (named gap there) | reconstructed |
| 49051 updater-modal | `src/updater-modals.js` | poller + receives + auto-hide + restart | reconstructed |
| 52234 chat-window | `src/chat.js` | two-panel layout, divider clamp/persist, set-view receive | reconstructed |
| 55799 bl-utils-barrel | `src/store.js`, `src/banner.js` | jsonStorage (64294) carried; BL gRPC namespace, RunAsType, currency, browser/OS detection, popupCenter, time utils, camelToUnderscore not | partial |
| 55928 play-panel | `src/play-section.js` (launch leg), `src/server-list.js` (args chain) | the panel component itself (launch button + memory/args UI + closeClient wiring + presence selectors) not mounted | partial |
| 57141 home-data-slice | `src/banner.js` | HOME_DATA_DEFAULT_STATE + ZJ enum + cd selector carried; OO gRPC thunk and AQ reducer actions not | partial |
| 62186 jar-patcher-progress-modal | `src/jar-progress.js` | progress algorithm + modal + cancel | reconstructed |
| 63016 launch-orchestrator | `src/play-section.js`, `src/server-list.js` | full launch leg + quick-launch handoff | reconstructed |
| 64294 json-storage | `src/store.js` | persistence channels + chat-window write suppression | reconstructed |
| 65094 jar-update-controller | `src/jar-update-controller.js`, `src/jar-progress-messages.js` | full controller + result routing + message table | reconstructed |
| 69448 minecraft-updater-slice | `src/updater-modals.js`, `src/jar-update-controller.js` | full slice: initial mcSeconds 10, the 1e3 ms decrement interval, the restart-at-zero through launcherApp.restart(), the "minecraft-update-available" current-modal guard (via the modal stack), the mcInProgress guard, the Oe/Hf/uP/N9 creators and the 65094 case -27 dispatch routed through the controller | reconstructed |
| 70402 bug-report | `src/bug-report.js`, `src/error-handler.js` | submitLogs reconstructed: appLoaded gate, the launchApp "submitLogs" call with the (resultCode, uploadUrl) callback, encodeURI("/bug-report?link=<url>") on 0 vs the bare path otherwise, onCancelled ordering; the 15041 Submit Bug Report button runs the recovered flow. The /bug-report screen BODY is an unrecovered React route (named gap) | reconstructed |
| 71039 jar-patcher-modal | `src/jar-patcher-modal.js` | "Update Available" DarkModal reconstructed: the 708x200 premium banner with the four recovered video URLs (63169/12272/14862/97582) and the random pick, the insider gating (banner offset 0px/10px, premiumWithText/premiumPlusWithText, "Upgrade Now" only for non-insiders, the store utm link only for non-insiders), the hideJarPatcherModal checkbox persisting `client_hide_jar_patching` with the shipped e.select() quirk and Cancel Launch -> closeClient (7643) gated on the live 81839 XW patching selector | reconstructed |
| 75097 cancel-background-patching | `src/jar-update-controller.js` | cancelBackgroundPatching + window filter | reconstructed |
| 80434 app-entry | `src/app.js`, `src/boot-gate.js`, `src/store.js` | composition, launcherLoadAdditionalArgs hook, appLoaded/appLoadError, store; the React tree itself is out of scope (plain-DOM reconstruction) | reconstructed |
| 81839 presence-actions | `src/broker-events.js` | $4 enum, action types/creators, selectors, reducer default | reconstructed |
| 82998 ui-kit-barrel | (documented) | re-export barrel only; component bodies live in unrecovered modules 3671..14020 - no renderer behavior to carry | deferred |
| 83245 mc-update-modal | `src/updater-modals.js` | modal driven live by the 69448 slice: the countdown line renders mcSeconds each tick and visibility follows the current-modal head | reconstructed |
| 83315 mc-update-thunks | `src/updater-modals.js` | duplicate of the 69448 logic per the recovered file's own annotation; carried by the 69448 reconstruction | reconstructed |
| 92451 banner-arrow | `src/banner.js` | arrow construction + styling | reconstructed |
| 92593 banner-dot | `src/banner.js` | dot indicator + styling | reconstructed |
| 98285 restart-machine-modals | `src/broker-events.js` | both variants + confirm/uninstall flows | reconstructed |
| 10050 modal-actions | `src/modal-stack.js` | showModal/hideModal/clearModals over the UI_MODAL_* types reconstructed | reconstructed |

## Broker-fed error flows

The messageBroker forward is the only delivery path for the renderer-direction
broker events: the main process forwards every well-formed broker message
verbatim (`background.js:155`, `webContents.send(obj.event, data)`), and
`background.js` contains no send site for these channels. The payloads below
are therefore JSON strings, parsed by each handler exactly as the recovered
code does (no parse guard; malformed messages are dropped upstream by the
broker registration catch, background.js:150-166):

- `check-auth` (13716): payload unconsumed; the handler re-polls
  `getAuthStatus`, treating 0 and -11 as healthy and opening the legacy
  auth modal for every other code.
- `sanity-error` (49682): `{err: number, server?, maliciousDriver?}`;
  modal unless err is "0"; -4 names the server, -10 names the driver.
- `launcher-error` (94692): `{err: number}`; nonzero err opens the
  launch-error-modal with the recovered per-code table.
- `minecraft_start` (41362 + 10194): no payload; running swap, window hide
  per `client_minimize_mc_running`, banner animation pause (second
  registration).
- `minecraft_stop` (41362 + 10194): no payload; running swap, window show
  per `client_minimize_mc_running`, `kill-application` per
  `client_close_mc_quit`, banner animation play when
  `launcher_play_animation` is set (second registration).
- `restart_machine` (98285): no payload; shows the
  `restart-machine-modal-update` modal whose Restart Now action hides it and
  invokes `invokeLaunchAppMethod("restartMachine", () => {})`.

All six handler registrations above run in the app window only: the
recovered subscriptions are guarded by `window.electronMode` (and
`window.electronAppOrUpdater === "app"` where recovered) and the chat bundle
(main.ce9e20dd.js) contains none of these channels. They are therefore
bundled into renderer-app.js only (asserted by test/composition.test.js).

Channels deliberately not reconstructed in the renderer (verified, not
assumed): `copy-image`, `open-microsoft-prompt` and `close-microsoft-prompt`
are main-direction broker events consumed by `nativeEventHandler.on` in
`background.js:1884-1921` (clipboard copy + `launchApp.sendScreenshot`
ack; Microsoft window creation/close). The renderer bundle contains zero
occurrences of them and the preload receive whitelist
(API_BRIDGE_RECEIVE_WHITELIST_CHANNELS) does not list them, so there is no
renderer-side behavior to reconstruct; the flows stay in the main-process
lane.

## Recovery-method reproduction

`src/jar-phases.js` and `src/jar-progress-messages.js` are generated from the
recovered modules by `scripts/renderer_extract_phases.py` and
`scripts/renderer_extract_messages.py`, so the reconstruction tables can
never drift from the recovered evidence. Re-run the scripts to regenerate;
`test/jar-phases.test.js` and `test/jar-messages.test.js` assert every
extracted string appears verbatim inside the recovered module files.

## Round 3 — banner presentation (module 10194) and recovery extension

Round 3 recovered the presentation surface behind the round-1/2 "banner
animation video elements" gap and corrected its attribution:

- Module **82998** is not a component module: it is the kit re-export
  barrel (function-form declaration at offset 5511621, Object.defineProperty
  getters for DarkModal/Block/Flex/Icon/... re-exported from dep modules
  3671..14020). The earlier docs attributed the banner `<video>` elements to
  it; that was imprecise.
- The banner `<video>` elements are constructed by module **10194** itself
  (offsets 1831105 fallback pair, 1833205 carousel item map). 10194 exports
  A (the component) and Q (numeric BLC enum {BLC2:2, BLC3:3, BLC4:4}) and
  owns the full banner semantics recovered in `src/banner.js`: the
  `launcher_play_animation` display toggling, the window-focus /
  minecraft_start / minecraft_stop receive pair (the bundle's second
  registration; unregistered on unmount), the RUNNING effect that persists
  `launcher_play_animation: false`, the toggle gate routing to
  `minecraft-running-modal` while Minecraft runs, slide direction ltr/rtl
  with re-sync, the `blc3`/`blcVersion` mount writes, the media-selection
  rule (absolute URLs as-is, relative prefixed `http://localhost:6466/assets/`,
  fallback assets from modules 16776/5709) and the ZJ button labels
  ("Buy Now" / "Upgrade" / "Learn More") with theme yellow for ZJ.SUB.
- Runtime binaries stay typed constants: the play/pause overlay icons are
  inline base64 PNG data URIs (module 42702 shown when paused, offset
  6169038; module 90064 shown when playing, offset 6168707) and their
  payloads are declared, not reproduced. The vendor carousel chrome
  (alice-carousel, module 53863) is reduced to the recovered autoplay
  interval (15e3 ms) and wrap-around arrows/dots (92451/92593); the skeleton
  shimmer presenter (84393) and the settings-page premium banner video
  (module 71039, offset 1766494, the 708x200 "Upgrade Now" video inside the
  jar-patcher modal) remain named gaps.
- `recovered/renderer/` grew from 19 to 39 recovered files: 20 more modules
  extracted through the read-only pipeline as formatted copies with verified
  annotations (role, exports, offsets, reconstructed surface in each file
  header), including the banner source 10194, the kit barrel 82998, the
  jar-patcher modal 71039, the premium.home slice 57141 and the presence
  slice 81839. All 39 files pass the literal-sequence / number-multiset
  verification (`scripts/renderer_verify.py`).

## Round 4 — deferred screens reconstructed (lane renderer-screens)

Round 4 closed the deferred-module gap named in the coverage matrix above.
Ten modules moved from deferred/partial to reconstructed, each with pinning
tests (test/version-select.test.js, test/modal-stack.test.js,
test/updater-slice.test.js, test/jar-patcher-modal.test.js,
test/bug-report.test.js — 38 new tests, all guarding verbatim bundle strings
behind the reference-corpus skip):

- **Version select (34380 + the 36916 slice over 73891/68462/56536)**: the
  full option pipeline (build-type gates matching the launcher's recovered
  `version-manifest.ts:92-95` rules, the legacy-version regex, the
  "latest ({version})" entry and its resolution through Bn, the
  `recently_used_versions` pruning that keeps "snapshots", the mcVersion
  containment default to 56492's "1.8.9", the QL loaded-selection flip).
  The recovered `t.version !== r && Kq(t.version)` dead branch is documented
  and not reproduced. The slice reducer module stays unrecovered; the state
  shape is inferred from the 68462 selectors and marked as such in the src
  header. The play section mounts the recovered controller (the naive
  `refreshVersions` is gone).
- **Modal stack (25073 + 10050)**: the array-stack reducer (SHOW
  prepend+dedupe / HIDE remove / CLEAR empty), the UI_MODAL_* creators and
  getCurrentModal, with the standalone store mirroring the recovered wiring.
- **Minecraft-updater slice (69448 + 83245 + the 65094 case -27)**:
  mcSeconds starts at 10, a 1e3 ms interval decrements it and calls
  `launcherApp.restart()` at zero, the "minecraft-update-available" modal is
  shown only when not already current (the modal-stack head), triggerMcUpdate
  guards on mcInProgress, and the recovered jar-update done callback's
  `case -27: dispatch(mcUpdaterSlice.Qg())` now routes through the
  controller. The 83245 modal renders the live countdown instead of a static
  prop. The recovered reducer decrement reads through a decompiler-shadowed
  binding (`e.mcSeconds`); the effective bundle behavior
  (state.mcSeconds - 1) is implemented and the naming artifact documented.
- **Jar-patcher modal (71039)**: the premium banner (random pick over the
  four recovered mp4 URLs), the insider gating, the
  `client_hide_jar_patching` checkbox with the shipped `e.select()` quirk,
  "Minecraft Version: <HF>" and Cancel Launch -> closeClient gated on the
  live XW patching selector.
- **Bug-report navigation (70402)**: the submitLogs flow wired into the
  15041 error modal's Submit Bug Report button.

Remaining named gaps after round 4 (searched, not found in the recovered
corpus): the 55928 play-panel component surface and the 4201 status dropdown
(both launch-leg behavior is carried elsewhere; the panel chrome is
unrecovered React), the 57141 OO gRPC thunk / AQ reducer actions (need the
streams gRPC surface), the 14563 permission selectors (no auth store to
select from), the 55799 utils barrel beyond jsonStorage, the 32777 remaining
~48 error codes (the register flow consumes two), the 36863
ClientLauncherState creator family (81839's set is carried) and the 82998
kit barrel targets (unrecovered component modules 3671..14020).
