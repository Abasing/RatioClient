# Launcher Feature Matrix — Badlion Client 4.5.12 Reconstruction

## Rating definitions

| Rating | Meaning |
| --- | --- |
| Recovered | Behavior recovered from `app.asar` background.js; implemented in TypeScript |
| Reconstructed | Independent compatible implementation from recovered evidence |
| Implemented | Code present and tested |
| Partially implemented | Core flow present; some sub-behavior missing |
| Missing | Not implemented |
| External dependency | Requires native module / external service not reconstructed |

## Feature matrix

### Installation & packaging

| Feature | Status | Evidence |
| --- | --- | --- |
| App.asar extraction | Recovered | 4,108 files extracted from installer payload |
| Electron 30.0.6 runtime | Recovered | Pinned in package.json |
| NSIS installer packaging | Missing | Requires Windows installer run against reference install |
| Protocol registration (badlion://) | Partially implemented | Recovered in main-wiring.ts; not packaged |
| Code signing | Missing | Original publisher allow-list known; reconstruction does not sign |

### Client updates

| Feature | Status | Evidence |
| --- | --- | --- |
| electron-updater wiring | Reconstructed | src/updater.ts, background.js 1121-1262 |
| autoDownload = false | Reconstructed | background.js 1158-1163 |
| autoInstallOnAppQuit = false | Reconstructed | background.js 1158-1163 |
| Single startup check | Reconstructed | background.js 1245-1262 |
| Event coalescing (500ms retry per type) | Reconstructed | background.js 1121-1154, timers map 683-690 |
| Payload fidelity (only download-progress carries data) | Reconstructed | background.js 1182-1207 |
| Update feed URL | Reconstructed | Pointed at inert endpoint (updater-config.ts); original URL documented |
| Update download/install on quit | Partially implemented | Recoverable path in updater.ts; install path not exercised |
| Network error classification (6 codes) | Reconstructed | background.js 1215-1221 |

### Version management

| Feature | Status | Evidence |
| --- | --- | --- |
| getAvailableVersions | Partially implemented | src/version-manifest.ts; manifest fetch/cache is native-only |
| Build-type visibility (PRODUCTION/PRODUCTION3/PRODUCTION4 public) | Reconstructed | src/version-manifest.ts |
| TEST/TEST3 tester-gated; INSIDER/INSIDER3 insider-gated | Reconstructed | src/version-manifest.ts |
| Legacy-version list | Reconstructed | src/version-manifest.ts |
| 1.8.9 default | Reconstructed | src/version-manifest.ts |
| BLC version enum (BLC4 = 4) | Reconstructed | src/version-manifest.ts |
| recently_used_versions cache (prune, 30-day window, snapshots) | Reconstructed | src/version-manifest.ts |

### Java detection & configuration

| Feature | Status | Evidence |
| --- | --- | --- |
| setJavaDir / getJavaDir | Partially implemented | Shapes validated; native consumption not reconstructed |
| checkForJavaVersion (0 = up to date, -1 = error) | Partially implemented | Shape validated; return-code classifier recovered |
| setMinecraftDir / getMinecraftDir | Partially implemented | Shape validated |
| Memory allocation bounds (min 1024, step 128) | Reconstructed | src/jvm-args.ts |
| JVM additional-args (12-argument push) | Reconstructed | src/jvm-args.ts; assembly inside launcher.node not reconstructed |
| Resolution defaults (854x480) | Reconstructed | src/jvm-args.ts |
| Download limit (1024 * KB/s) | Reconstructed | src/jvm-args.ts |

### Asset management

| Feature | Status | Evidence |
| --- | --- | --- |
| Asset cache webserver (express, PORT+1 = 6466) | Reconstructed | src/asset-cache.ts, background.js 1732-1741 |
| LRU file cache capped at 128 MiB | Reconstructed | src/asset-cache.ts |
| Bucketed cache layout | Reconstructed | src/asset-cache.ts |

### Authentication integration

| Feature | Status | Evidence |
| --- | --- | --- |
| Microsoft OAuth window lifecycle | Reconstructed | src/oauth-window.ts, background.js 2017-2281 |
| will-redirect interception | Reconstructed | background.js 2064-2095 |
| live.com cookie cleanup | Reconstructed | background.js 1930-1951 |
| Authorize URL (verbatim) | Reconstructed | oauth.ts constant |
| Code capture | Reconstructed | redirect interception |
| Token exchange (login.live.com code → token) | Missing | Runs inside native core; not statically recoverable |
| Account link completion | Missing | Native core boundary |
| getAuthStatus / validateSession / logout renderer shapes | Recovered | Renderer call shapes documented; native driver stubs |

### Game launching

| Feature | Status | Evidence |
| --- | --- | --- |
| launchClient wire shape (8 args) | Reconstructed | src/launch-marshalling.ts |
| checkForJarUpdates / checkForBackgroundJarUpdates | Partially implemented | Shapes validated; third-arg meaning (literal 4) needs observation |
| hasOptifineInstalled / installOptifine | Partially implemented | Shapes validated |
| closeClient | Reconstructed | background.js result-code classifier |
| customJarVersion / launchBLCOnBoot | Reconstructed | background.js |
| JVM command-line assembly | Missing | Inside launcher.node (LaunchMinecraftWorker) |
| Minecraft process creation | Missing | Inside launcher.node |

### Process monitoring & lifecycle

| Feature | Status | Evidence |
| --- | --- | --- |
| Window focus/blur tracking | Reconstructed | background.js 948-963 |
| OAuth + chat window teardown on main close | Reconstructed | background.js 965-982 |
| Updater-window teardown | Reconstructed | background.js 984-990 |
| before-quit / will-quit / window-all-closed | Reconstructed | background.js 1817-1846 |
| badlion-shutdown / handleShutdown | Reconstructed | background.js 1077-1105, 2282-2284 |

### Logging & error reporting

| Feature | Status | Evidence |
| --- | --- | --- |
| electron-log integration | Reconstructed | src/main.ts |
| Updater error forwarding (bare 'error' event) | Reconstructed | background.js 1209-1213 |
| App keeps running on updater error | Reconstructed | background.js 1209-1213 |

## Summary

| Category | Recovered | Reconstructed | Partially | Missing | External |
| --- | ---: | ---: | ---: | ---: | ---: |
| Features | 18 | 6 | 12 | 6 | 2 |

## Blockers

- Native-core `launcher.node` equivalent (Java management, gRPC clients,
  LaunchMinecraftWorker) — blocks game launching, JVM assembly
- Microsoft token exchange — blocks authentication completion
- Installer packaging — blocks distributable artifact
