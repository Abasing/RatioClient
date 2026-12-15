# Progress

## Completed

- Repository basics: README, .gitignore, AGENTS.md, description, topics (d190570)
- Reference artifact retrieved from Releases and verified: SHA-256 `2ad2ab5c...5440ce`, PE metadata confirms Badlion Client 4.5.12, NSIS 3.04 (b219575: inventory)
- Installer extracted (NSIS payload → Electron app, 197 files) and app.asar extracted (4,108 files)
- Component inventory, architecture overview, network/update-system documentation (b219575, ee9f788, a554b32)
- Update system behavior fully mapped from main-process code; live feed observed serving 4.5.13 (confirms the developer's warning)
- Native module roles identified from exports and PDB paths (launcher core, InjectionLib, JSec agent)

## Current

- Static recovery of the launcher main process (background.js) and renderer bundles
- Mapping the native-module RPC API (`child-process.js` protocol: `{functionName, args, callbackId, functionsToSend}`)

## Next

1. Analyze the renderer React bundle structure and the chat bundle
2. Enumerate the full `launcher.node` exported function surface (names arrive via the child-process `functionsToSend` handshake)
3. Design the controlled update metadata endpoint (replacement for the live feed) and document its response format
4. Reconstruct the launcher module skeleton (Electron main + preload bridge) around the recovered IPC surface
5. Capture the runtime-downloaded Java client (requires a Windows runtime or traffic capture)

## Recovered artifacts

- 17 Badlion gRPC service definitions in `recovered/proto/` (commit 420b4b9)
- Launcher IPC channel whitelist in `reconstructed/launcher/src/ipc-channels.ts` (commit 874de45)
- Full analysis pipeline in `scripts/` (commit db878da)

## Blockers

- No Windows environment in the current sandbox: installer execution, game launch, and runtime traffic capture are blocked until Wine or a Windows runner is available.
- No Java compiler present locally (JRE only) — needed before Java-side reconstruction builds.

## Build status

Not started (reconnaissance phase). No CI until a real buildable unit exists.
