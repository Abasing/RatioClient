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
- Consolidation: `grpc-layer` + `streams-auth` + `launch-pipeline` merged onto the integration tree; all four suites pass together (148 tests, 0 failures)

## Current

- Integration branch carries every reconstructed module: renderer, launcher shell, launch pipeline, native core (streams/auth), and the full gRPC layer

## Next

1. Reconstruct the native-core messageBroker event surface: the broker callback is registered but delivers nothing; event names and payload shapes must be mined from the main-process forwarding region and the recovered renderer handlers, then emitted from the jar-update machine and launch flow with typed payloads
2. Launcher native-surface marshalling depth (argument validation for the recovered 12-argument setAdditionalArgs and 8-argument launchClient shapes before crossing the child RPC boundary) and packaging prep (electron-builder configuration from the recovered NSIS installer layout)
3. Capture the runtime-downloaded Java client (requires a Windows runtime or traffic capture)
4. Microsoft token exchange (oauth20_token has zero hits in the shipped bundle; not statically recoverable — the injected-exchanger contract in the OAuth driver is the documented interface)

## Recovered artifacts

- 17 Badlion gRPC service definitions in `recovered/proto/` (commit 420b4b9)
- Launcher IPC channel whitelist in `reconstructed/launcher/src/ipc-channels.ts` (commit 874de45)
- Native bridge call sites in `reconstructed/launcher/src/native-bridge.ts` (commit d1f2454)
- Full analysis pipeline in `scripts/` (commit db878da)

## Blockers

- No Windows environment in the current sandbox: installer execution, game launch, and runtime traffic capture are blocked until Wine or a Windows runner is available.
- No Java compiler present locally (JRE only) — needed before Java-side reconstruction builds.

## Build status

- `reconstructed/launcher`: `tsc --noEmit` passes (strict mode); 28 tests pass; verified locally and enforced by the `Verify` workflow on every push.
- `reconstructed/renderer`: `npm run build` emits `dist/renderer-app.js` + `dist/chat-app.js`; 34 tests pass. On Node 24 run plain `node --test` — the `--test <dir>` invocation does not discover the suite there.
- `reconstructed/grpc`: 55 tests pass (19 services, 47 RPCs, packed-encoding conformance).
- `reconstructed/native-core`: 31 tests pass (streams bridge, OAuth driver, protocol host, jar-update machine).
