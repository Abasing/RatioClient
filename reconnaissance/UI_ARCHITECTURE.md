# UI Architecture — Badlion Client 4.5.12 Reconstruction

## Status

Renderer UI reconstructed from recovered renderer modules (39 modules in
`recovered/renderer/modules/`). The launcher shell runs reconstructed
renderer bundles (`renderer-app.js`, `chat-app.js`) built from
`reconstructed/renderer/`.

## Renderer modules (39 recovered)

| Module | Purpose | Evidence |
| --- | --- | --- |
| 10050-modal-actions | Modal action handlers | background.js |
| 10194-launcher-banner | Launcher banner animation | background.js |
| 11006-launch-container-barrel | Launch container barrel | background.js |
| 13716-mc-auth-modal | Minecraft auth modal | background.js |
| 14563-auth-selectors | Auth selectors | background.js |
| 15041-error-modal-handler | Error modal handling | background.js |
| 17685-titlebar | Titlebar UI | background.js |
| 18755-quick-launch-error-tables | Quick-launch error tables | background.js |
| 25073-modal-reducer | Modal state reducer | background.js |
| 26463-version-compare | Version comparison | background.js |
| 32777-error-message-table | Error message table | background.js |
| 34205-jar-patcher-phases | Jar patcher phases | background.js |
| 34380-version-select | Version selection UI | background.js |
| 35943-login-screen | Login screen | background.js |
| 36863-minecraft-status-actions | Minecraft status actions | background.js |
| 36916-version-slice-barrel | Version slice barrel | background.js |
| 4201-launch-status-dropdown | Launch status dropdown | background.js |
| 44743-game-settings-loader | Game settings loader | background.js |
| 49051-updater-modal | Updater modal | background.js |
| 52234-chat-window | Chat window | background.js |
| 55799-bl-utils-barrel | BL utils barrel | background.js |
| 55928-play-panel | Play panel | background.js |
| 57141-home-data-slice | Home data slice | background.js |
| 62186-jar-patcher-progress-modal | Jar patcher progress modal | background.js |
| 63016-launch-orchestrator | Launch orchestrator | background.js |
| + 13 more | — | background.js |

## UI surfaces recovered

- Login screen (module 35943)
- Minecraft auth modal (module 13716)
- Quick-launch panel (module 55928)
- Updater modal (module 49051)
- Chat window (module 52234)
- Error modals (module 15041)
- Titlebar (module 17685)
- Version selection (module 34380)
- Game settings loader (module 44743)
- Home data (module 57141)

## Launcher windows

| Window | Status | Evidence |
| --- | --- | --- |
| Main window | Reconstructed | background.js 884-931, showMainWindow 932-1076 |
| Chat window | Reconstructed (hidden by default) | background.js 1873, show/hide channels |
| Updater window | Reconstructed | background.js 1763-1797 |
| Microsoft OAuth window | Reconstructed | background.js 2017-2281 |
| About window (macOS) | Reconstructed | background.js 757-836 |

## UI → functionality integration

Renderer modules connect to launcher functionality via:
- `invokeLaunchAppMethod` → IPC → native-core child RPC
- `sendStreamsMessage` → streams broker → native core
- `messageBroker` two-callback relay → main window forward
- IPC channels (whitelist in `src/ipc-channels.ts`)

**Not faked:** UI components that depend on unreconstructed native
functionality (token exchange, game launching) surface explicit errors
rather than placeholder data.

## Blockers

- Graphical rendering initialization (LWJGL, GL display) — requires native libraries
- Microsoft token exchange — blocks auth completion UI flow

## Deliverables

- `recovered/renderer/modules/` — 39 recovered modules
- `reconstructed/renderer/` — renderer reconstruction (148 tests, 147 pass)
- `reconstructed/launcher/` — launcher shell running renderer bundles
