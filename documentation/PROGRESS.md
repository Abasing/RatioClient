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

## Current

- Renderer (React bundle) analysis for the launcher UI recovery

## Next

1. Map the renderer bundle structure (routes, IPC usage, update UI states)
2. Reimplement `messageBroker` RPC paths and the Minecraft launch pipeline inputs (version manifest, JVM args) — requires runtime observation on Windows
3. Microsoft OAuth flow reconstruction (login.live.com code exchange via native core)
4. Capture the runtime-downloaded Java client (requires a Windows runtime or traffic capture)
5. Packaging (electron-builder) once the launcher is more complete

## Recovered artifacts

- 17 Badlion gRPC service definitions in `recovered/proto/` (commit 420b4b9)
- Launcher IPC channel whitelist in `reconstructed/launcher/src/ipc-channels.ts` (commit 874de45)
- Native bridge call sites in `reconstructed/launcher/src/native-bridge.ts` (commit d1f2454)
- Full analysis pipeline in `scripts/` (commit db878da)

## Blockers

- No Windows environment in the current sandbox: installer execution, game launch, and runtime traffic capture are blocked until Wine or a Windows runner is available.
- No Java compiler present locally (JRE only) — needed before Java-side reconstruction builds.

## Build status

- `reconstructed/launcher`: `tsc --noEmit` passes (strict mode); verified locally and enforced by the `Verify` workflow on every push.
