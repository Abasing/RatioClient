# Discovered network destinations

All entries below are from static analysis of the 4.5.12 binaries. Nothing here has been exercised at runtime yet except where explicitly noted.

## Launcher update infrastructure (verified)

`resources/app-update.yml` (electron-updater 6.3.0, generic provider):

- URL: `https://client-updates.badlion.net/moonsworth`
- Channel: `latest` → resolves to `https://client-updates.badlion.net/moonsworth/latest.yml`
- `useMultipleRangeRequest: false`, cache dir name `@badlionnative-desktop-updater`
- `publisherName`: ESL Gaming Online, Inc. / ESL Gaming GmbH / Moonsworth, LLC (signature subject allow-list for the downloaded installer)

### Feed protocol (confirmed by fetching `latest.yml` on 2026-12-15)

The feed returned HTTP 200 with this exact structure (values as served that day):

```yaml
version: 4.5.13
files:
  - url: Badlion Client Setup 4.5.13.exe
    sha512: <base64 sha512>
    size: 155026432
path: Badlion Client Setup 4.5.13.exe
sha512: <base64 sha512>
releaseDate: '2026-02-27T15:13:58.159Z'
```

**The live feed serves 4.5.13, one patch release above the 4.5.12 reference.** The developer's warning is confirmed: a stock 4.5.12 installation that performs its startup update check will be offered 4.5.13 and, with user consent through the updater UI, will download and install it. The reference 4.5.12 installer must be kept away from this endpoint (see "Endpoint strategy").

### Update behavior (verified in `app/background.js`, main process)

- `autoUpdater.autoInstallOnAppQuit = false` — installs never happen silently on quit.
- `autoUpdater.autoDownload = false` — downloads are explicitly triggered.
- `checkForUpdates()` runs once at startup.
- All updater events are forwarded to the updater window (`checking-for-update`, `update-available`, `update-not-available`, `download-progress`, `update-downloaded`, `error`).
- On `update-downloaded`, only if the updater window is the active window: native teardown via `launcher.node`'s `suicide()` callback, then `quitAndInstall(true, true)`.
- Download errors are classified (`net::ERR_*` list) and surfaced to the UI as `error`; the application continues running the installed version.

### Endpoint strategy for the 4.5.12 baseline

- Pointing the provider URL at `https://example.com/` makes the startup check fetch `https://example.com/latest.yml` and fail (404 → `error` event). The application keeps running 4.5.12; the UI shows an update error. Functionally safe, visually noisy.
- The reconstruction should use a controlled metadata endpoint (or disable the updater) so the 4.5.12 baseline is reproducible. The original endpoint stays documented here and in the reconstruction notes.
- Never let the reconstructed launcher point at the live `client-updates.badlion.net/moonsworth` feed during testing.

## Hosts referenced by the launcher UI/renderer (verified strings)

| Host | Purpose | Evidence |
| --- | --- | --- |
| `assets.badlion.net` | Static assets; `client/launcher_cache/` path used by launcher code | background.js + renderer bundles |
| `owlmessenger.badlion.net` | Owl chat/messaging service | background.js + chat bundle (54 refs) |
| `www.badlion.net` | Website/account web endpoints | renderer bundle (30 refs) |
| `skins.badlion.net`, `cosmetics.badlion.net`, `store.badlion.net` | Player-facing services | renderer bundle |
| `support.badlion.net`, `status.badlion.net`, `suggestions.badlion.net` | Support/status/suggestions | renderer bundle |
| `local.badlion.net:3000` | Local express asset server inside the launcher (dev/prod alias) | background.js |
| `login.live.com/oauth20_authorize.srf` | Microsoft OAuth (Minecraft account login) | background.js |
| `https://github.com/BadlionClient/premium-client/blob/...` | Dead source-link comment (original source repo reference) | background.js |

## Backend services (identified, hosts not yet extracted)

`launcher.node` embeds gRPC/protobuf service definitions: `versionservice` (`GetMinecraftClientVersionsRequest`), `mcauth` (`MinecraftAuth`), `MinecraftPatcherService`, `servermapping` (`GetServerInfoRequest/Response`). `badlion_electron.dll` embeds `auth.pb`, `cosmetics.pb`, `crashreporter.pb`, `datapackservice.pb`, `hypixel.pb`, `menuservice.pb`, `modprofiles.pb`, `playertracker.pb`, `clientcommunicatorstream.pb`. The gRPC channel hosts are constructed at runtime and have not been extracted yet — target of the next investigation pass.

## Unresolved

- Exact gRPC backend hosts and TLS/auth scheme for the services above.
- Minecraft version/library/asset source hosts used by `launcher.node` (expected: Mojang piston-meta; not yet verified in strings).
- Badlion account authentication endpoints (renderer shows `check-auth`, `backend-auth-state-complete` IPC channels; server-side flow not yet mapped).
