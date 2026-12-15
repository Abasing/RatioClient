# Progress

## Completed

- Repository basics: README, .gitignore, AGENTS.md, description, topics (d190570)
- Reference artifact retrieved from Releases and verified: SHA-256 `2ad2ab5c...5440ce`, PE metadata confirms Badlion Client 4.5.12, NSIS 3.04 (b219575: inventory)
- Installer extracted (NSIS payload → Electron app, 197 files) and app.asar extracted (4,108 files)
- Component inventory, architecture overview, network/update-system documentation (b219575, ee9f788, a554b32)
- Update system behavior fully mapped from main-process code; live feed observed serving 4.5.13 (confirms the developer's warning)
- Native module roles identified from exports and PDB paths (launcher core, InjectionLib, JSec agent)

## Current

- Static recovery of the launcher main process (background.js) and IPC surface
- Planning gRPC/protobuf descriptor extraction from the native DLLs

## Next

1. Extract protobuf service/message definitions from `launcher.node` / `badlion_electron.dll`
2. Recover launcher renderer structure (React bundle analysis, asset manifest)
3. Reconstruct the launcher module skeleton with a controlled update endpoint
4. Determine Minecraft launch pipeline inputs (version manifest, JVM args) from `launcher.node` strings/behavior
5. Capture the runtime-downloaded Java client (requires a Windows runtime or traffic capture)

## Blockers

- No Windows environment in the current sandbox: installer execution, game launch, and runtime traffic capture are blocked until Wine or a Windows runner is available.
- No Java compiler present locally (JRE only) — needed before Java-side reconstruction builds.

## Build status

Not started (reconnaissance phase). No CI until a real buildable unit exists.
