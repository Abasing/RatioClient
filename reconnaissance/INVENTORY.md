# Badlion Client 4.5.12 — Component Inventory

Status: verified by static analysis of the release asset. No runtime observation has been performed yet (Windows binaries; sandbox is Linux).

## 1. Reference artifact

| Property | Value |
| --- | --- |
| Release | `V4.5.12` ("Initial release") |
| Asset | `Badlion.Client.Setup.4.5.12.exe` (dot-separated filename variant of "Badlion Client Setup 4.5.12.exe") |
| Size | 155,026,640 bytes (matches release asset metadata exactly) |
| SHA-256 | `2ad2ab5c346b84bcb66ac319a2b40644c4288e528e89948079708239d65440ce` |
| Format | PE32 executable (GUI), i386, **NSIS v3.04** self-extracting installer |
| PE version info | `ProductName = Badlion Client`, `FileVersion = 4.5.12`, `ProductVersion = 4.5.12`, `CompanyName = Badlion`, `Copyright © 2026 Badlion` |
| Installer manifest | `requestedExecutionLevel level="asInvoker"`; supports Win7–Win11 |

The original installer is preserved unmodified at a local reference location and remains available as a GitHub Release asset. All analysis was done on working copies.

## 2. Installer internals (NSIS)

Extracted contents (11 files, ~149 MB compressed):

| Item | Purpose | Confidence |
| --- | --- | --- |
| `$PLUGINSDIR/app-64.7z` | Main application payload (electron-builder package), ~154 MB compressed | Verified |
| `$PLUGINSDIR/nsis7z.dll` | NSIS plugin used by electron-builder to unpack the payload | Verified |
| `$PLUGINSDIR/{UAC.dll, NSISdl.dll, WinShell.dll, nsDialogs.dll, nsExec.dll, StdUtils.dll, System.dll}` | Standard/electron-builder NSIS plugin set (UAC elevation helper, download, shell ops) | Verified |
| `$PLUGINSDIR/modern-wizard.bmp` | Installer wizard bitmap | Verified |
| `$R0/Uninstall Badlion Client.exe` | Generated uninstaller | Verified |

The payload decompresses to the installed application directory: 197 files, ~453 MB.

## 3. Installed application tree

| Path | Contents | Notes |
| --- | --- | --- |
| `Badlion Client.exe` | Electron main executable, 177 MB | Version info: 4.5.12, `SquirrelAwareVersion = 1` |
| `ffmpeg.exe`, `ffmpeg.dll` | Media helpers | Bundled by Electron/electron-builder |
| `resources/app.asar` | Launcher application archive, 72,524,774 bytes | See §4 |
| `resources/app-update.yml` | electron-updater configuration | See §7 — contains the update endpoint |
| `resources/elevate.exe` | electron-builder UAC helper | Verified |
| `resources/roots.pem` | CA bundle | Used for update/auth TLS validation |
| `resources/debug-log4j2.xml` | Log4j2 configuration, 832 bytes | Evidence of Java-side logging config shipped with launcher |
| `native-modules/` | `launcher.node` (10.6 MB), `badlion_electron.dll` (17.7 MB), `badlion_js.dll` (8.7 MB), `freetype-jni.dll` (0.76 MB) | See §5 |
| `libs/` | Bundled Java jars | See §6 |
| `licenses/` | 45 third-party license files | `licenses.dependencies.txt` (420 KB) enumerates the full dependency set |
| `cursors/` | 16 custom cursor images (.cur/.png) | Launcher UI cursors |
| `locales/` | Chromium .pak locale files | Electron runtime |
| VM runtime DLLs | `ucrtbase.dll`, api-ms-win-crt-*, `vulkan-1.dll`, `vk_swiftshader.dll`, `d3dcompiler_47.dll`, `libeay32.dll`, `psapi.dll`, `concrt140.dll` | Electron/Chromium runtime |
| `VMProtectSDK32.dll` | VMProtect SDK marker DLL | Suggests parts of the native stack are protected; see §5 |

## 4. Launcher application (app.asar)

`package.json`: `@badlion/native-desktop` v4.5.12, entry `app/background.js`, `badlion://` protocol scheme, yarn 3.3.1.

Key dependencies (from `package.json` and license files): electron-updater 6.3.0, electron-store 8.0.1, electron-log 4.4.8, express 4.20.0, express-asset-file-cache-middleware 1.3.0, prismarine-nbt 2.5.0, rollbar 2.26.4 (error telemetry), fs-jetpack, plist, lodash, blueimp-md5.

| File | Role | Confidence |
| --- | --- | --- |
| `app/background.js` (104 KB, bundled/minified) | Electron main process: window management, updater wiring, local asset server, Microsoft OAuth handling | Verified by import/strings analysis |
| `app/static/js/main.a563641a.js` (8 MB) + `main.7efd2447.css` (632 KB) | React renderer build (launcher UI, Create React App-style hashed output, react-player chunks) | Verified |
| `app/static/js/main.ce9e20dd.js` (1.9 MB) | Chat renderer bundle (Owl messenger UI) | Verified |
| `app/{app.html, index.html, chat.html, updater.html}` | Renderer entry points | Verified |
| `app/preload.js`, `app/webview-preload.js` | Context-bridge preloads | Verified |
| `app/child-process.js`, `app/updater.js`, `app/chat.js` | Utility renderer/main helpers | Verified |
| `app/icon.ico`, `large/*`, `small/*` | App icons | Verified |
| `app/sitemap.xml`, `app/robots.txt`, `app/asset-manifest.json` | Static metadata | Verified |

Notable code references found in the main bundle: `http://local.badlion.net:3000` (local express asset server), `https://login.live.com/oauth20_authorize.srf` (Microsoft OAuth for Minecraft accounts), `owlmessenger.badlion.net` (chat service), `assets.badlion.net/client/launcher_cache/` (launcher asset downloads), and a dead source-link comment pointing to `github.com/BadlionClient/premium-client/blob/fa10b307.../native-desktop/src/preload.ts` (original source repository name: `premium-client`, TypeScript, `native-desktop` module).

## 5. Native modules (`native-modules/`)

All three are x86-64 PE DLLs built with CMake (`cmake-build-release` PDB paths survive in the binaries) and statically linked with gRPC + protobuf + Chilkat (fingerprint strings: `cknotes.com` release notes, ICP-Brasil certificate policy URLs, WS-Security namespaces).

### launcher.node — launcher core (Node native addon, N-API)

- Role (verified via worker/type names): **Minecraft launching, Java detection/management, version fetching** — `LaunchMinecraftWorker`, `CheckJavaWorker`, `CloseMinecraftWorker`, `SetJavaWorker`, `GetMinecraftClientVersionsRequest` (namespace `versionservice`), `MinecraftAuth` / `MinecraftPatcherService` gRPC stubs (namespace `mcauth`).
- Embedded protobuf service definitions: `versionservice.proto`, `mcauth.proto`, `auth.proto`, `servermapping.proto` (`GetServerInfoRequest`/`GetServerInfoResponse` with `server_icon_url`, `server_id`, `server_name`).
- No plain-text Badlion endpoints; endpoint strings are constructed at runtime (placeholders `http://BUCKET.`, `http://ENDPOINT/`).
- Contains the literal comment "so we must be using 1.13+ which means the sha1 are inside the .jar directly" (version-handling logic).

### badlion_electron.dll — "InjectionLib"

- PDB path: `D:\Badlion\badlionclient\cmake-build-release\badlionclient\InjectionLib\InjectionLib\Release\badlion_electron.pdb`.
- Exports ~50 `Java_net_badlion_client_Wrapper_*` JNI functions: cosmetics (enable/disable/play/bulk), mod profiles (create/save/delete/track), Hypixel data (`getHypixelData`, `getLevelHeadBulk`), skins, store, streams, resource packs and datapacks, Mumble voice (`initMumble`, `updateMumblePosition`), Microsoft profile login inside the game process, analytics, crash data, `submitHash`, file selectors, cursor control.
- Embedded protobuf schemas: `auth.pb`, `cosmetics.pb`, `crashreporter.pb`, `datapackservice.pb`, `hypixel.pb`, `menuservice.pb`, `modprofiles.pb`, `playertracker.pb`, `clientcommunicatorstream.pb`.
- Interpretation: this DLL is loaded inside the Minecraft JVM process by the Java client class `net.badlion.client.Wrapper` and bridges in-game functionality to the launcher/backend (gRPC). **Strong hypothesis** (JNI exports verified; injection into the game process inferred from the JNI naming + InjectionLib name + libs/ licenses).

### badlion_js.dll — "JSec"

- PDB path: `D:\Badlion\badlionclient\cmake-build-release\badlionclient\JSec\JSec\Release\badlion_js.pdb`.
- Exports `Agent_OnLoad`, `Agent_OnAttach`, `Agent_OnUnload`, `Callback_VMInit`, `Callback_ClassFileLoadHook` — the **JVM Tool Interface agent** entry points, i.e. this is an instrumentation agent loaded into the Minecraft JVM (`-javaagent`/`-agentpath`).
- Interpretation: runtime protection/integrity verification of the downloaded Java client classes (`ClassFileLoadHook` intercepts class loading). **Strong hypothesis** (entry points verified; purpose inferred).

### freetype-jni.dll

- FreeType font rendering JNI bridge (license present: `freetype-jni.license.txt`). Used by the Java client for HUD text rendering. Confidence: high (license + name).

## 6. Bundled Java components (`libs/`)

| Jar | Size | Purpose | Confidence |
| --- | --- | --- | --- |
| `optifineinstallwrapper.jar` | 3.4 KB | `net.badlion.optifineinstallwrapper.InstallWrapper`, built with JDK 1.8.0_241 (Maven, 2022); wraps OptiFine installation | Verified (jar inspection) |
| `caffeine-2.8.8.jar` | 922 KB | Third-party caching library | Verified |
| `disruptor-3.4.2.jar` | 83 KB | LMAX Disruptor (event processing) | Verified |
| `joml-jdk8-1.9.25.jar` | 727 KB | Java OpenGL math library (JDK8 build) | Verified |

These are runtime dependencies for the Java side (client or installer-time utilities). The main Java client itself is **not bundled** — it is downloaded at runtime (see §7 and ARCHITECTURE.md).

## 7. Update infrastructure (verified)

`resources/app-update.yml` (electron-updater 6.3.0):

```yaml
provider: generic
url: https://client-updates.badlion.net/moonsworth
channel: latest
useMultipleRangeRequest: false
updaterCacheDirName: '@badlionnative-desktop-updater'
publisherName:
  - ESL Gaming Online, Inc.
  - ESL Gaming GmbH
  - Moonsworth, LLC
```

- The **launcher self-update** uses electron-updater's generic provider pointed at `https://client-updates.badlion.net/moonsworth`, channel `latest` (feeds `<url>/<channel>.yml`, typically `latest.yml`), with standard electron-updater signature verification and the publisher-name allow-list above (ESL Gaming / Moonsworth — the current Badlion owners).
- No occurrence of `client-updates.badlion.net` or `moonsworth` was found in `app.asar` JavaScript or in the native modules: the launcher self-update endpoint lives only in this config file.
- The **Minecraft client version / Java client update path** is separate: `launcher.node` requests versions via gRPC (`versionservice`, `mcauth`, `servermapping`), and renderer/main code references `assets.badlion.net/client/launcher_cache/` for asset downloads. Exact hosts for the gRPC channels are constructed at runtime and have not yet been extracted.
- Detailed protocol analysis continues in `reconnaissance/NETWORK.md`.

## 8. Technology assessment

The application is a **hybrid Electron + C++ + Java system**:

1. **Electron launcher** (JS/TS): UI, updater, local asset server, OAuth flow.
2. **C++ native core** (`launcher.node`, gRPC/protobuf/Chilkat): version fetching, Java management, Minecraft process launching, backend communication.
3. **Java in-game client** (`net.badlion.client.*`, downloaded at runtime): mods/HUD/cosmetics, using JNI bridges (`badlion_electron.dll`, `freetype-jni.dll`) and a JVM agent (`badlion_js.dll`).

Original launcher source repository (referenced in a leftover comment): `BadlionClient/premium-client`, TypeScript under `native-desktop/`.

## 9. Reconstruction difficulties (initial assessment)

1. Native core (`launcher.node`, `badlion_electron.dll`, `badlion_js.dll`) is compiled C++ with static gRPC/protobuf and likely binary protection (`VMProtectSDK32.dll` present); source recovery is partial at best. Runtime behavior analysis on Windows will be required.
2. The Java client (`net.badlion.client.*`) is not in the installer — it must be captured from the update infrastructure or reconstructed from the JNI surface and license manifests.
3. The gRPC protocol schemas are embedded in the binaries; message fields must be recovered from `.pb.cc` string tables.
4. Renderer bundles are minified (8 MB main bundle) but unobfuscated and source-map-less; deobfuscation is mechanical but voluminous.
5. Functional verification requires Windows (installer, game launch); the current sandbox is Linux, so Phase Four testing will need Wine or a Windows environment.

## 10. Recommended reconstruction order

1. Launcher shell (Electron main + renderer) — most recoverable, defines the UX surface.
2. Update system — replace/configure electron-updater for a controlled 4.5.12 baseline.
3. `launcher.node` reimplementation — Minecraft version/launch pipeline behind the same interface.
4. Java-side bridges — `freetype-jni` and the `Wrapper` JNI surface, then the client itself.
5. gRPC protocol reconstruction from embedded `.pb` descriptors.

## 11. Release artifact: installed application snapshot

The repository carries a second reference artifact published by the team as release **"Installed files."** (tag `installed`):

| Property | Value |
| --- | --- |
| Asset | `Badlion.Client.zip` |
| Size | 202,327,977 bytes (matches release metadata exactly) |
| SHA-256 | `81b73f51837eb97f5a52b0a9f9016f2a469b0a98eb97bd2f8f6f85ddd749597d` |
| Content | Single top-level directory `Badlion Client/` (432 MB extracted) — a post-installation application directory snapshot |

Findings from comparing the snapshot against the installer payload (`reference/app/`):

1. **`resources/app.asar` is byte-identical** (`f1ce3f539aec576c0642e6eeae273b22861dfd06f07d466187ceca269c0d602f` in both) — the installed application runs exactly the code shipped in the installer.
2. **`native-modules/` is byte-identical** (`launcher.node`, `badlion_electron.dll`, `badlion_js.dll`, `freetype-jni.dll`) — no post-install native patching.
3. **The only file difference is `resources/app-update.yml`**: its feed URL was replaced with `https://example.com/` on the installed machine (original endpoint `https://client-updates.badlion.net/moonsworth` ships inside the installer payload). This confirms the endpoint-neutralization approach works at the electron-updater config level, and that the snapshot was taken from an installation where the launcher self-update feed was already neutralized. All other yml fields (provider, channel, `useMultipleRangeRequest: false`, `updaterCacheDirName`, publisher names) are unchanged.
4. **Runtime-only additions** visible in the snapshot that the installer payload view emphasizes: `Uninstall Badlion Client.exe`, `VMProtectSDK32/64.dll` loaded at runtime, `discord-rpc.dll`, `ffmpeg.exe`, `libeay32.dll`/`ssleay32.dll` (OpenSSL 1.0.x), `cursors/`, `license/`, and `libs/` (caffeine-2.8.8, disruptor-3.4.2, joml-jdk8-1.9.25, `optifineinstallwrapper.jar`) — the `libs/` jars are copied next to the executable for the Java side, consistent with §6.

Conclusion: the installer payload is the complete authoritative source for the application files; the installed snapshot adds only runtime-environment context and validates the update-feed neutralization. The snapshot is kept unmodified at `reference/installed/` (workspace-only, not committed).

## Provenance and tools note

All findings above come from static analysis (7-Zip 25.01 extraction, pefile, asar extraction script, strings). The REA toolkit (github.com/morluto/rea) was evaluated as optional orchestration tooling; it is not required for these steps and the project does not depend on it (see documentation/DECISIONS.md).
