# Java Client Architecture — Badlion Client 4.5.12 Reconstruction

## Status

The Java client runtime is recovered from the encrypted `BLClient.dat` / `BLClient.bin`
archives (downloaded at runtime by the launcher, not bundled in the installer). All
7,247 classes are recovered as original bytecode; 6,281 Java sources are staged for
recompilation. 3,267 sources compile cleanly; 3,014 fall back to original bytecode due
to inherent decompilation artifacts (see `SOURCE_RECOVERY_STATUS.md`).

Authoritative reference: `reconstructed/java-client/target/wing-client-java-4.5.12.jar`
(7,247 classes, byte-identical to original archives, case-sensitive identity preserved).

## Build pipeline

`reconstructed/java-client/build.py` (JDK 8, `javac -source 8 -target 8`):

1. **Source recompilation (reporting only).** Every staged `.java` source is recompiled
   against the decrypted archives on the classpath. Sources that compile cleanly
   demonstrate source-level reconstructability. Sources that fail keep the original
   `.class` bytes — no source is silently replaced with a guess.
2. **Authoritative bytecode base.** All `.class` bytes from the decrypted `BLClient.dat`
   and `BLClient.bin` are packaged into the jar directly from the zip entries (case
   preserved at zip level; `.dat` wins all name collisions per the recovered loader
   precedence in `badlion_js.dll`).
3. **Jar assembly.** `target/wing-client-java-4.5.12.jar` contains 7,247 classes +
   resources, verified byte-identical to the original archives.

## Runtime class-loading (original behavior)

The original client does NOT load these classes through a standard JVM classpath. The
JVMTI agent in `badlion_js.dll` (`Agent_OnLoad` / `ClassFileLoadHook`) intercepts class
loading:

- Reads `BLC_JAR_PATH\BLClient.dat` and `BLClient.bin` (AES-256-CBC outer, inner class
  AES-256-CBC payloads).
- Exempts `sun/`, `com/sun/`, `java/`, `javax/`, `jdk/` prefixes.
- Skips `EncryptionHooks` and `GLTweaker`.
- Inserts stripped class names into a seen-name map; `hookDecryptedLoadClass` from
  `net.badlion.clientcommon.hooks.EncryptionHooks` delegates to `GLTweaker.hookClass`
  except for `net/badlion/client/redirect/RenderThread`.
- Local gRPC JVMTI client to `127.0.0.1:<BLC_PORT>` (`CommunicatorService`,
  `clientcommunicatorstream.proto`).

**Standard JVM class loading fails** with `ClassFormatError` on the original class bytes
— this is an original-client property, not a reconstruction regression. Full runtime
initialization requires the custom classloader (see Phase 4).

## Core class relationships (from decompiled sources)

Entry points and base classes (per `reconnaissance/INVENTORY.md` §6):

- `net.badlion.clientcommon.main.Launch` — parses `--badlionToken`, `--badlionuuid`,
  `--badlionusername`, `--badlionPath`, `--badlionPort`, quick-launch args;
  `--generate-profile`; reflectively invokes `net.minecraft.client.main.Main`.
- `net.badlion.client.tweaker.BadlionTweaker` — implements LaunchWrapper `ITweaker`.
- `net.badlion.client.Wrapper` — JNI facade to native modules.
- `net.badlion.clientcommon.hooks.EncryptionHooks.hookDecryptedLoadClass` — class-loading
  hook delegate.
- `net.badlion.a.db` — central singleton/state class (`getInstance()`).
- `net.badlion.a.aBP` — runtime-retention marker annotation.
- `net.badlion.clientcommon.event.Event` + enum `a` — event model.
- Base classes `yM`, `aiP`, `Ys`, `zu` — dominate the obfuscated core inheritance graph.

## Package structure (6,281 staged sources, 62 packages)

| Package | Files | Role |
| --- | ---: | --- |
| `net.badlion.a` | 5,014 | Obfuscated core (5,672 classes) |
| `net.badlion.clientcommon.mods.render` | 226 | Render mods (HUD, crosshair, keystrokes, mousestrokes) |
| `net.badlion.clientcommon.util` | 190 | Utilities |
| `net.badlion.clientcommon.mods.misc.skyblockaddons.*` | ~249 | SkyBlock Addons |
| `com.mlomb.freetypejni` | 14 | FreeType JNI bridge (HUD text rendering) |
| `net.hypixel.*` | 37 | Hypixel mod API / data |
| `net.badlion.clientcommon.hooks` | 18 | Class-loading hooks |
| `net.badlion.clientcommon.cef` | 31 | CEF browser integration |
| `net.badlion.clientcommon.emotes.*` | 39 | Emotes |
| `net.badlion.clientcommon.type.cosmetics.*` | 30 | Cosmetics DTOs (load/request/response) |
| `mc` (relocated) | 444 | Minecraft 1.8.9 default-package classes, byte-identical to vanilla jar |
| `net.minecraft.client.main` | 3 | Minecraft entry point |
| Other `net.badlion.*` | ~200 | Client wrapper, tweaker, mods, bootstrap |

## Error profile (3,014 failing sources, 13,422 errors)

| Category | Count | Nature |
| --- | ---: | --- |
| `missing_var` | 7,829 | Missing/declared fields (mostly synthetic inner-class fields) |
| `override_mismatch` | 1,224 | Method signature mismatches (generic type erasure) |
| `type_erasure` | 1,032 | `Object` cannot be converted to specific type |
| `static_context` | 1,009 | Non-static member from static context |
| `missing_method` | 670 | Missing method declarations |
| `synthetic_field` | 285 | `this$N` synthetic references |
| `primitive_deref` | 275 | `float`/`int`/`boolean`/`double` cannot be dereferenced |
| `private_access` | 270 | Accessing private members |
| `constructor_mismatch` | 196 | Constructor signature mismatches |
| `ambiguous_ref` | 137 | Case-collision ambiguous references |
| Other | 179 | Miscellaneous |

Roughly 8,114 of 13,422 errors (~60%) are missing/synthetic field issues — decompiler
artifacts rather than logic errors. The remaining ~40% are override/type/access
mismatches that reflect genuine decompiler reconstruction gaps.

## Separation of concerns (engineering rule 5 / 9)

- **Original:** All 7,247 `.class` bytes in the jar are verbatim from the decrypted
  archives. Never modified.
- **Reconstructed:** 6,281 `.java` sources in `reconstructed/java-client/src/main/java/`,
  one per directory for case-collision safety.
- **Bytecode fallback:** 3,014 sources that fail compilation keep original `.class` bytes.
  These are not "repaired" source — they are the original bytes, clearly distinguished.
- **Stubbed/omitted:** Backend/store/cosmetics gRPC DTOs are out of scope (per INVENTORY §6).

## Build reproducibility

- Deterministic: jar assembled from archive entries + resources, no timestamps embedded
  beyond zip metadata.
- Dependency pins: Minecraft 1.8.9 client jar, OptiFine 1.8.9 HD U M5, and the 50
  `BLClient.json` libraries (gson 2.2.4, guava 17.0, log4j 2.17.1, lwjgl 2.9.4,
  joml 1.9.25, asm 5.0.3, launchwrapper 1.7, etc.).
- All dependency jars are local (outside Git); `build.py` resolves them from the
  local Badlion 4.5.12 installation.
