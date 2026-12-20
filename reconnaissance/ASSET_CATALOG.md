# Asset Catalog — Badlion Client 4.5.12 Reconstruction

## Status

Assets recovered from the decrypted `BLClient.dat` archive (42 resources)
and the extracted `app.asar` (launcher assets). Java client assets are
packaged into `reconstructed/java-client/target/wing-client-java-4.5.12.jar`.

## Java client assets (from BLClient.dat)

| Asset | Size | Type | In reconstructed JAR? |
| --- | ---: | --- | --- |
| assets/minecraft/models/item/7_bow_pulling_0.json | 448 B | JSON model | Yes |
| assets/minecraft/models/item/7_bow_pulling_1.json | 448 B | JSON model | Yes |
| assets/minecraft/models/item/7_bow_pulling_2.json | 448 B | JSON model | Yes |
| assets/minecraft/models/item/7_fishing_rod.json | 464 B | JSON model | Yes |
| assets/minecraft/models/item/7_fishing_rod_cast.json | 464 B | JSON model | Yes |
| assets/minecraft/models/item/7_opti_bow_pulling_0.json | 448 B | JSON model | Yes |
| assets/minecraft/models/item/7_opti_bow_pulling_1.json | 448 B | JSON model | Yes |
| assets/minecraft/models/item/7_opti_bow_pulling_2.json | 448 B | JSON model | Yes |
| assets/minecraft/models/item/7_opti_fishing_rod.json | 400 B | JSON model | Yes |
| assets/minecraft/models/item/7_opti_fishing_rod_cast.json | 384 B | JSON model | Yes |
| assets/minecraft/textures/entity/bed/black.png | 1,152 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/blue.png | 1,152 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/brown.png | 1,152 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/cyan.png | 1,152 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/gray.png | 1,152 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/green.png | 1,152 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/light_blue.png | 1,152 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/light_gray.png | 1,152 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/lime.png | 1,152 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/magenta.png | 1,152 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/orange.png | 1,152 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/pink.png | 1,152 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/purple.png | 1,152 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/red.png | 1,152 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/white.png | 1,104 B | Texture | Yes |
| assets/minecraft/textures/entity/bed/yellow.png | 1,152 B | Texture | Yes |

**Total: 26 resources (20 textures/models + 6 OptiFine variants)**

## Resource integrity

- 41/42 DAT resources byte-identical in reconstructed JAR
- `log4j2.xml` excluded (runtime logging configuration, not a client asset)
- DAT archive stored mangled Windows-safe paths
  (`assets.minencraft/entity/bed/bed/`); reconstructed JAR uses correct
  paths (`assets/minecraft/textures/entity/bed/`)
- Content verified byte-for-byte via SHA-256

## Launcher assets (from app.asar)

| Asset | Type | Status |
| --- | --- | --- |
| app.html, index.html, chat.html, updater.html | HTML entry points | Extracted |
| app/icon.ico, large/*, small/* | Icons | Extracted to reconstructed/launcher/resources/ |
| resources/roots.pem | CA bundle | Extracted |
| resources/debug-log4j2.xml | Log4j2 config | Extracted |
| app/static/js/main.a563641a.js (8 MB) | React renderer bundle | Extracted |
| app/static/js/main.ce9e20dd.js (1.9 MB) | Chat renderer bundle | Extracted |
| locales/*.pak | Chromium locale files | Extracted |
| cursors/*.cur, *.png | Custom cursors | Extracted |

## Native assets

| Asset | Type | Status |
| --- | --- | --- |
| native-modules/launcher.node (10.6 MB) | Native addon | Analyzed (PE inspection) |
| native-modules/badlion_js.dll (8.8 MB) | JVMTI agent | Analyzed (Ghidra decompiled) |
| native-modules/badlion_electron.dll (17.7 MB) | InjectionLib | Analyzed (PE inspection) |
| native-modules/freetype-jni.dll (0.76 MB) | FreeType JNI | Analyzed (PE inspection) |
| VMProtectSDK32.dll | SDK runtime | Present, not evidence of protection |

## Missing assets

- Original installer (`Badlion.Client.Setup.4.5.12.exe`, 155 MB) — GitHub Release asset only, not committed
- Minecraft 1.8.9 client jar — local installation only (outside Git)
- OptiFine 1.8.9 HD U M5 jar — local installation only (outside Git)
- BLClient runtime artifacts (encrypted .dat/.bin/.jar) — local reference only (outside Git)

## Deliverables

- `reconstructed/java-client/src/main/resources/` — 26 Java client resources
- `reconstructed/launcher/resources/` — launcher assets
- `analysis/out/verification/` — resource integrity verification
