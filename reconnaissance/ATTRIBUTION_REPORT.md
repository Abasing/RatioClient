# Source Attribution Report — Badlion Client 4.5.12 Java Client

## Methodology

Every staged source file in `reconstructed/java-client/src/main/java/` (6,281 files)
was inventoried with: path, package declaration, declared type names, physical LOC,
nonblank LOC, comment LOC, estimated code LOC, SHA-256 content hash, and synthetic
marker (`$` in class name).

Classification is by package prefix with confidence levels:

- **HIGH**: strong package-signature evidence (`net.badlion.*`, `net.minecraft.*`,
  `mc.*`, `net.optifine.*`, `com.mlomb.freetypejni`, `org.cef.*`, `net.hypixel.*`)
- **MEDIUM**: JDK/internal packages
- **LOW/UNKNOWN**: no matching signature (none in this tree — all files classified HIGH)

Duplicate detection by exact SHA-256 content hash was performed to separate raw
volume from unique volume. No exact-content duplicates were found.

Primary attribution categories are mutually exclusive and sum to 100% of code LOC.

## Inventory

| Metric | Value |
| --- | ---: |
| Total source files | 6,281 |
| Total physical LOC | 550,760 |
| Total nonblank LOC | 473,441 |
| Total estimated code LOC | 472,274 |
| Distinct packages | 62 |
| Synthetic/generated (`$` in class name) | 188 files |
| Exact-content duplicate groups | 0 |
| Raw duplicate volume | 0 files |
| Unique volume (deduped) | 6,281 files |

## Primary Attribution (mutually exclusive, code LOC)

| Category | Files | Code LOC | % of code | Confidence |
| --- | ---: | ---: | ---: | --- |
| Badlion-owned | 5,773 | 401,313 | 85.0% | HIGH |
| Minecraft vanilla | 448 | 65,325 | 13.8% | HIGH |
| Other mod ecosystems | 60 | 5,636 | 1.2% | HIGH |
| Unknown/unclassified | 0 | 0 | 0.0% | — |
| **Total** | **6,281** | **472,274** | **100.0%** | |

## Category Detail

### Badlion-owned (85.0% of code)

All `net.badlion.*` sources, including the obfuscated core (`net.badlion.a`, 5,014
files), client wrapper, bootstrap (`net.badlion.clientcommon.main.Launch`),
hooks/transformers/redirect, event model, cosmetics DTOs, emotes, SkyBlock Addons,
render mods, utilities, and Hypixel mod API integration.

Evidence: `net.badlion.*` namespace; decompiled entry points (`Launch`, `Wrapper`,
`BadlionTweaker`, `EncryptionHooks`, `db` singleton) documented in INVENTORY §6.

### Minecraft vanilla (13.8% of code)

- `mc` package (444 files, 65,151 code LOC): default-package Minecraft 1.8.9 classes
  relocated by the JVMTI loader into package `mc`; byte-identical to vanilla Minecraft
  1.8.9 client jar (sha1 `3870888a6c3d349d3771a3e9d16c9bf5e076b908`, per INVENTORY §6).
- `net.minecraft.*` (4 files, 174 code LOC): `net.minecraft.client.main.Main` (3) and
  `net.minecraft.client.model` (1).

Evidence: INVENTORY §6 — "The 2,507 non-stub BLClient.jar classes are byte-identical
to the vanilla Minecraft 1.8.9 client jar and serve as the Minecraft dependency."

### Other mod ecosystems (1.2% of code)

| Sub-package | Files | Code LOC | Origin |
| --- | ---: | ---: | --- |
| net.optifine | 12 | 3,316 | OptiFine 1.8.9 HD U M5 |
| net.hypixel | 32 | 1,391 | Hypixel mod API / data |
| com.mlomb.freetypejni | 14 | 627 | FreeType JNI bridge (HUD text rendering) |
| org.cef | 2 | 302 | Chromium Embedded Framework browser |

Evidence: package names, license files in `libs/` and `licenses/` (INVENTORY §3, §6),
freetype-jni.dll (INVENTORY §5).

## Third-party Libraries (dependency jars, not sources)

The following third-party libraries are supplied as JAR dependencies (not reconstructed
source). They are **not** included in the source LOC totals above:

- gson 2.2.4, guava 17.0, log4j-api/core 2.17.1, netty-all 4.0.23.Final,
- lwjgl 2.9.4-nightly-20150209, joml-jdk8 1.9.25, caffeine 2.8.8,
- asm-all 5.0.3, launchwrapper 1.7, odinwrapper 0.1.2,
- authlib 1.5.25, realms 1.7.59, commons-lang3 3.3.2, commons-io 2.4,
- commons-codec 1.9, icu4j-core-mojang 51.2, oshi-core 1.1, jna 3.4.0,
- jinput 2.0.5, jopts-simple 4.6, lz4-java 1.7.1, twitch 6.5,
- JetBrains annotations stub (org.jetbrains.annotations)

Source: INVENTORY §6 "Dependency pins"; `%APPDATA%\.minecraft\libraries`.

## Generated/Synthetic Code

188 files contain `$` in the class name (inner/anonymous/synthetic classes). These are
included in their package's primary category rather than counted separately, to avoid
double-counting. No compiler-generated artifacts were found beyond decompiler-emitted
inner classes.

## Duplicated Code

No exact-content duplicate files were found (0 duplicate groups by SHA-256). Raw volume
equals unique volume (6,281 files). This is expected for an obfuscated client where each
class has a unique obfuscated name.

## Attribution Summary

| Metric | Value |
| --- | --- |
| Estimated Badlion-owned code | ~401,313 code LOC (85.0%) |
| Minecraft vanilla code | ~65,325 code LOC (13.8%) |
| Other mod ecosystem code | ~5,636 code LOC (1.2%) |
| Unknown/unclassified | 0 code LOC (0.0%) |

**Estimated Badlion engineering footprint: ~401 KLOC of original Java implementation**
(85.0% of the reconstructed Java client source volume), with the remainder being
Minecraft vanilla (13.8%), OptiFine/Hypixel/FreeType/CEF (1.2%).

## Confidence

All 6,281 files classified at HIGH confidence based on package signatures. The
85.0% Badlion-owned figure is an estimate derived from package attribution; it is not
an exact measure of hand-written lines (decompiler artifacts, renamed identifiers, and
inlined third-party logic may inflate or deflate the true original-engineering count).

## Machine-readable outputs

- `analysis/out/attribution/attribution.json` — file-level attribution (6,281 records)
- `analysis/out/attribution/statistics.json` — aggregate statistics
