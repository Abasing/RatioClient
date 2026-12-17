# Progress

## Completed

- Repository basics: README, .gitignore, AGENTS.md, description, topics (d190570)
- Reference artifact retrieved from Releases and verified: SHA-256 `2ad2ab5c...5440ce`, PE metadata confirms Badlion Client 4.5.12, NSIS 3.04 (b219575: inventory)
- Installer extracted (NSIS payload → Electron app, 197 files) and app.asar extracted (4,108 files)
- Component inventory, architecture overview, network/update-system documentation (b219575, ee9f788, a554b32)
- Update system behavior fully mapped from main-process code; live feed observed serving 4.5.13 (confirms the developer's warning)
- Native module roles identified from exports and PDB paths (launcher core, InjectionLib, JSec agent)
- Launcher skeleton reconstructed and type-checked: main process, preload bridge, native-host child RPC, updater controller with the verified flow (66e920b); first CI workflow runs the same check (b7fe984)
- Original runtime pinned: Electron 30.0.6 / Chrome 124.0.6367
- Renderer module inventory and 20 priority modules recovered from the app bundle (`recovered/renderer/`, `renderer-recovery` branch)
- Reconstructed renderer application with build and test harness: bundles ship as classic-script IIFEs, 34 tests pass (`reconstructed/renderer/`, `renderer-recovery` branch)
- gRPC protocol layer over the 18 recovered proto files with typed wrappers for all 19 recovered services, canonical proto3 packed-encoding normalization, wire-conformance goldens and a registry-wide round-trip suite (`reconstructed/grpc/`, `grpc-layer` branch)
- Shell wired to the reconstructed renderer: app.html runs the renderer bundle, the chat window runs hidden behind the recovered show/hide/minimize/get-chat-window-open channels, and the preload exposes the streams surface routed to the native core's sendStreamsMessage (65e9137, 972f38d, 58aec65)
- Native-core streams and auth surface: sendStreamsMessage routes through the recovered streams.StreamService codecs over the injected Channel, setStreamsCallback delivers decoded responses (45-name launchApp surface), Microsoft OAuth driver reconstructs the authorize URL and code capture with the token exchange left an explicit injected-exchanger stub (`streams-auth` branch)
- Minecraft launch pipeline inputs reconstructed from renderer bundle evidence: version manifest parsing/selection with the recovered build-type visibility rules, the exact 12-argument JVM additional-args assembly, launchClient wire order and status-code decision mapping (`launch-pipeline` branch)
- Launcher hardening: wire-shape validation for the 12 recovered launch methods at the renderer→native boundary (`src/launch-marshalling.ts`, wired into `invoke-launch-app-method`), electron-builder packaging configuration from the recovered NSIS installer facts, and the raw-resolution divergence in the first launch-time `setAdditionalArgs` push (`launch-hardening` branch)
- Broker event surface: typed six-event catalog (`copy-image`, `open/close-microsoft-prompt`, `check-auth`, `sanity-error`, `launcher-error`) with the recovered two-callback `messageBroker` contract and the buffer-until-registration policy labeled a reconstruction decision (`broker-events` branch)
- Window surface: the main/chat window state getters, `main-window-show`/`main-window-hide`, and the `dispatch-auth-change-to-windows` fan-out on `receive-auth-change` (module 64294's per-window jsonStorage contract) move from explicit rejection to tested handlers (`window-surface` branch)
- grpc-layer depth: loader failure-path coverage, bytes runtime-contract pins, and the recovered field-type inventory documented (bytes 29 / string 9 / int32 6; no maps, oneofs, enums, streaming, or well-known imports)
- Consolidation: every lane merged onto the integration tree; `scripts/verify_integration.py` gates all lane branches and all suites together
- Renderer flows: broker-fed handlers reconstructed per surface (`check-auth` re-poll with the 13716 table, `sanity-error` 49682 and `launcher-error` 94692 modal surfaces, shipped-quirk fidelity), replacing the merged catalog with the per-surface variants (`renderer-flows`, `renderer-flows-2` branches)
- CI pipeline: `.github/workflows/verify.yml` runs seven jobs on every push (grpc tsc+tests, launcher, native-core, renderer on Node 20 and 24, cross-package e2e contracts, lane ancestry gate); green on `integration` since the grpc Node 20 test-glob fix (8235eaa) (`ci-pipeline`, `e2e-wiring` branches)
- OAuth window lifecycle and main-direction broker consumers: the two-callback `messageBroker` relay with verbatim main-window forward and exception isolation, `copy-image` with the recovered clipboard/ack texts, prompt-window open/close, and the full Microsoft window lifecycle (settings, center-over-main, `will-redirect` interception, closed-cancel suppression, live.com cookie cleanup, verbatim authorize URLs, main-side error mapping) (`oauth-broker-main` branch)
- Renderer accounts surfaces: `minecraft_start`/`minecraft_stop` handler pair (module 41362 primary state + 10194 banner animation), `restart_machine` modal family (98285) replacing the paraphrased stub, quick-launch server-list flow with servers.dat import (53813), and the alts/register/logout surface (69672/41612/63293/83586) (`renderer-accounts` branch)
- Launcher main-direction surface sweep: the full recovered boot sequence with the exact order pinned by `test/boot-order.test.js`, every recovered `ipcMain` handler body (background.js 1294-2323) and the app lifecycle hooks, including the main-process-only channels (`get-server-list-file`, `get-single-player-*`, `start-on-system-boot`, `settings-update`, `router-navigate`, `backend-auth-state-complete`) that previously kept explicit rejections (`oauth-broker-main` round 2, 67f32e2)
- Updater subsystem recovery (round 3): `src/updater.ts` re-derived line-by-line from background.js — per-message-type 500 ms interval queue with coalescing (1121-1154), payload fidelity (only `download-progress` carries data, 1182-1207), the recovered install path (`getActiveWindow() === updaterWindow` gate, `ensureSafeQuitAndInstall`, macOS `setImmediate` vs Windows `setTimeout 1000ms -> native suicide() -> quitAndInstall(true,true) -> handleShutdown() -> app.exit()`, 1182-1208), the six-code exact network classification (1215-1221), and the bare no-catch `check-for-updates` IPC handler (1390-1392); the prior paraphrase missed `autoDownload = false`, forwarded payloads the original does not send, and had no native install step; pinned by `test/updater.test.js` (14 tests)
- Server-list and single-player discovery (round 4): the two channels previously rejected on the `nbt` dependency implemented in `src/server-list.ts` over a self-contained NBT reader (`src/nbt.ts`) derived from the shipped prismarine-nbt 2.5.0 (no new npm dependency) — `get-server-list-file` with every verbatim error branch and the whole parsed tree on `server-list-received` (background.js 1409-1457), `readLevelFile` with the recovered settled-promise and never-settling quirks preserved (1483-1516), the saves-directory walk with per-world `{levelInfo, image, index, folderName}` payloads and the `'{[]}'` quick-launch clear (1518-1621); the reader is differential-tested against the shipped parser from the reference workspace and pinned against synthetic wire fixtures by `test/server-list.test.js`
- Window-state persistence (round 6): the module-scope `createWindow` factory (background.js 44-134) in `src/window-state.ts` replacing fs-jetpack with the equivalent fs contract — restore/clamp from `window-state-<name>.json` in the userData directory, the truthy x/y bounds-check quirk (a window at 0,0 resets to centered defaults), out-of-display reset centered on the primary display (the main window settings carry no width/height, so Electron default placement applies), atomic save on close with the minimized/maximized skip, both call sites wired (`main` 888 through initMainWindow, `chat` 2346 through createChatWindow); pinned by `test/window-state.test.js`
- Tray surface (round 5): the `showMainWindow` tray block (background.js 1003-1056) with the verbatim three-item context menu (Show/Minimize/Quit onto the main window), the platform-dependent icon paths (Windows `icon.ico`, else `small/small.png`), the `Badlion Client` tooltip, the `double-click` show handler, teardown at all three recovered sites (handleShutdown 1079-1082, before-quit 1819-1822, will-quit 1833-1835), and the recovered icon assets copied into `resources/` from the 4.5.12 app bundle
- Progress tracking system: evidence-based component inventory (`tools/component_inventory.json`, every tracked file claimed by exactly one component), deterministic generator (`tools/progress.py`) with executed-test-only reporting, current and historical dashboards deployed to GitHub Pages on pushes to `integration` (`.github/workflows/progress.yml`); live at https://zaminmc.github.io/WingClient/progress.html — the dashboards are the authoritative progress view, this file tracks narrative status. The generator also emits the reconstruction-progress badge (`docs/progress-badge.svg`) shown in the README badge row; the first Pages deployment was confirmed live on 2026-12-17.

## Current

- Integration branch carries every reconstructed module: renderer (incl. broker handlers, server-list import, accounts/alts), launcher shell (window surface + marshalling + packaging + OAuth windows + broker consumers + recovered updater semantics), launch pipeline, native core (streams/auth/broker), the cross-package e2e contract suite, and the full gRPC layer; `scripts/verify_integration.py` gates 15 lane branches, and the GitHub Actions `Verify` workflow is green on `integration`
- In-flight lanes: `native-callbacks` (native-core callback payload schema recovery) and `renderer-presentation` (82998 banner/ui-kit recovery plus the recovered-sources annotation sweep); they merge through the coordinator after their suites go green

## Next

1. Capture the runtime-downloaded Java client (requires a Windows runtime or traffic capture)
2. Microsoft token exchange (oauth20_token has zero hits in the shipped bundle; not statically recoverable — the injected-exchanger contract in the OAuth driver is the documented interface)
3. Live-network validation of the gRPC layer against the real backend (blocked: channel endpoints are constructed at runtime and not yet extracted)

## Recovered artifacts

- 17 Badlion gRPC service definitions in `recovered/proto/` (commit 420b4b9)
- Launcher IPC channel whitelist in `reconstructed/launcher/src/ipc-channels.ts` (commit 874de45)
- Native bridge call sites in `reconstructed/launcher/src/native-bridge.ts` (commit d1f2454)
- Full analysis pipeline in `scripts/` (commit db878da)

## Blockers

- No Windows environment in the current sandbox: installer execution, game launch, and runtime traffic capture are blocked until Wine or a Windows runner is available.
- No Java compiler present locally (JRE only) — needed before Java-side reconstruction builds.

## Build status

Recorded by the full local gate (`scripts/verify_integration.py`, reference corpus present, renderer dist rebuilt) at `ba28cdf0`; the GitHub Actions `Verify` and `Progress` workflows are green on the same commit. CI runners (no reference corpus, no dist) execute the same suites with the reference-dependent snapshot tests skipped.

- `reconstructed/launcher`: `tsc --noEmit` passes (strict mode); 170 tests pass (recovered updater semantics incl. 14 updater tests, boot order, OAuth window lifecycle, broker consumer, window surface, marshalling, packaging, main-direction surface); verified locally and in CI (CI additionally skips 7 reference-corpus snapshot tests).
- `reconstructed/renderer`: `npm run build` emits `dist/renderer-app.js` + `dist/chat-app.js`; 137 tests (136 pass, 1 DOM-environment skip; CI skips 10 reference-corpus verbatim tests additionally). The committed `resources/renderer-app.js` must stay byte-identical to a fresh build from merged src (composition test asserts the surface markers).
- `reconstructed/grpc`: 61 tests pass (19 services, 47 RPCs, packed-encoding conformance, loader failure path, bytes contract). CI runs on Node 20: the test script uses shell-expanded explicit files, not runner-side globs.
- `reconstructed/native-core`: 39 tests pass (streams bridge, OAuth driver, broker event surface, protocol host, jar-update machine).
- `reconstructed/e2e`: 13 tests pass (cross-package catalog-direction contracts against the built dists and renderer ESM sources).
