# Launcher Architecture — Badlion Client 4.5.12 Reconstruction

## Status

Skeleton reconstruction, not a completed product. The launcher is the Electron
main process (`@badlion/native-desktop` v4.5.12, Electron 30.0.6 / Chrome
124.0.6367). All behavior is recovered from the extracted `app.asar`
(`app/background.js`, line numbers cited throughout). Unimplemented IPC
channels reject with an explicit error — no faked behavior.

## Topology

```
Electron main process (reconstructed/launcher/src/main.ts)
  ├─ NativeClient child process (native-core stub) — forked at module scope
  ├─ json-storage (electron-store, settings)
  ├─ Asset cache server (express, PORT+1 = 6466)
  ├─ Updater controller (electron-updater, inert endpoint)
  ├─ OAuth windows (Microsoft login.live.com flow)
  ├─ IPC dispatcher (invokeLaunchAppMethod → native-core child RPC)
  ├─ Streams broker (sendStreamsMessage → native core)
  └─ Window controller (main window + hidden chat window)
```

The native host child process is forked at module scope (2364-2366).
`asyncMain` runs only once the child reports its load status (2369-2379).
A child load failure still wires the process — windows exist but every
`launchApp`-method invocation reports the recovered "launchApp was not
available" error.

## Boot sequence (src/main-wiring.ts, pinned by test/boot-order.test.js)

1. **Module scope**: fork native host, register every IPC handler
   (1273-2323), the three `nativeEventHandler.on` consumers (1884-1921),
   OAuth controller, json-storage listeners (529-547).
2. **whenReady phase** (1690-1882): GPU switches, application menu,
   single-instance lock, badlion:// protocol claim, `--login`/`--setlogin`
   argv handling, screen shrink below 1400x800, updater window +
   auto-updater init + single startup check, hidden main window via
   `initMainWindow` (884-931), boot-time Microsoft cookie cleanup
   (1815-1830), before-quit/will-quit/window-all-closed hooks,
   `web-contents-created` webview security hooks, chat window (1873),
   streams broker registration with `setStreamsCallback` (1875-1881).
3. `launchApp.messageBroker` registers on main window dom-ready/ready-to-show,
   once (911-929) — after window creation, never at boot.
4. `open-main-window` (1297-1300) runs `showMainWindow` (932-1076): bounds
   clamp, focus/blur handlers, closed-handling, updater-window teardown,
   `opensMinimized` gate, `main-window-ready`, 1s visibility analytics.

## IPC surface

Every recovered whitelist member is implemented with its recovered body:
`get-app-loaded` / `get-app-load-error` / `get-app-version` (1294-1296),
`restart-application` (1306-1322), `main-window-show` (1331-1340),
`titlebar-resize` (maximize/unmaximize toggle, 1350-1359),
`titlebar-close`/`titlebar-minimize` (main window only, 1342-1365),
`start-on-system-boot` (1367-1382), `echo` (1384-1389),
`router-navigate`/`router-navigate-received` (1403-1407),
`backend-auth-state-complete` relay (2253-2258),
`settings-update`/`chat-settings-update` cross-window relays keyed on
`event.sender.id` (2312-2323),
`get-single-player-worlds-json`/`set-single-player-worlds-json` (1623-1689),
`badlion-shutdown`/`handleShutdown` (2282-2284, 1077-1105),
chat-window handlers (2285-2342).

Wire-shape validation at the renderer→native boundary
(`src/launch-marshalling.ts`): every call checked against recovered argument
shapes before crossing the child RPC boundary. Mismatches reject with an
explicit error naming the argument.

## Not reconstructed (deliberate stubs)

- **Microsoft OAuth token exchange** — no token endpoint exists in the
  bundle (grep `oauth20_token` over app.asar: 0 hits). The exchange runs
  inside the native core; its HTTP surface is not statically recoverable.
  The driver rejects with an explicit not-reconstructed error.
- **Native launch paths** — `launcher.node` equivalent
  (LaunchMinecraftWorker/CheckJavaWorker/SetJavaWorker/CloseMinecraftWorker)
  is not reconstructed; the child process reports a load error.
- **Installer behavior** — NSIS packaging, protocol registration,
  oneClick/per-machine selection, uninstall registry key, code-signing —
  need a Windows installer run against the reference installation.
- **Remaining renderer backend flows** — router navigation,
  settings/backend auth channels until their main-process/native
  counterparts are reconstructed.

## Deliverables

- `reconstructed/launcher/` — TypeScript skeleton, `tsc --noEmit` passes,
  203 tests pass
- `reconnaissance/LAUNCHER_FEATURE_MATRIX.md` — feature-by-feature status
- Blocked by: native-core `launcher.node` equivalent, Microsoft token exchange
