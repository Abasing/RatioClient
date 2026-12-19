# Reconstructed Java Client - Build Notes

Project: Wing Client - Badlion Client 4.5.12 Java client reconstruction.

## Source tree

`src/main/java/` contains the staged Java sources recovered from the encrypted
`BLClient.dat` / `BLClient.bin` runtime archives (decompiled with Vineflower
1.11.1, CFR 0.152 fallback). The sources are staged into one directory per file
(`s00001/`, `s00002/`, …) because the obfuscated client contains 1,659 case-colliding
class-name groups that cannot be represented as flat file names on Windows.

`src/main/resources/` contains the client assets extracted from the archives.

## Build toolchain

- JDK 8: `C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe` (major version 52, matches
  all decrypted classes).
- Build runner: `build.py` (Python 3). Maven `pom.xml` is provided for IDE/tooling
  metadata only; the authoritative build is `build.py`.

## Build strategy

`build.py` performs three steps:

1. **Source recompilation (reporting).** Every staged `.java` source is recompiled with
   `javac -source 8 -target 8` against the decrypted archives on the classpath.
   Individual sources that compile cleanly demonstrate source-level reconstructability
   (verified: `net.badlion.a.Bitmap` compiles to `com/mlomb/freetypejni/Bitmap.class`).
   The compiler log is written to `target/javac.log`; `target/build-report.json`
   records how many sources compile cleanly vs. need bytecode fallback.

2. **Authoritative bytecode base.** All `.class` bytes from the decrypted
   `BLClient.dat` and `BLClient.bin` archives are packaged into the jar directly
   from the zip entries (`.dat` wins all name collisions, per the recovered loader
   precedence). The zip entry names are case-sensitive, so all 1,659 case-colliding
   class groups are preserved — they cannot survive extraction to a Windows
   directory tree.

3. **Bytecode fallback.** Classes whose sources fail on inherent decompilation
   artifacts (synthetic `this$N` fields, primitive dereferences, synthetic
   `SwitchMap` arrays, private-access / override-signature mismatches — including
   `net.badlion.a.Yl` and `net.badlion.a.YC`, which do not decompile to compilable
   Java 8) keep the original `.class` bytes from the archive.

The jar is complete and loadable regardless of per-source compile success. In the
current build: 6,281 sources staged, 3,267 compile cleanly, 3,014 fall back to the
original bytecode; the jar contains all 7,247 classes plus resources.

## Dependencies (system scope, local install)

The following jars come from the local Badlion 4.5.12 installation under
`%APPDATA%\.minecraft\libraries` and `versions\BLClient\PRODUCTION4\1.8.9\`;
they are **outside Git** and must be present on the build machine:

- Minecraft 1.8.9 relocated (`analysis/work/mc-relocated/mc-1.8.9-relocated.jar`)
- OptiFine 1.8.9 HD U M5
- gson 2.2.4, guava 17.0, log4j-api/core 2.17.1, netty-all 4.0.23.Final,
  lwjgl 2.9.4-nightly-20150209, joml-jdk8 1.9.25, caffeine 2.8.8, asm-all 5.0.3,
  launchwrapper 1.7, odinwrapper 0.1.2

Stub annotation classes (`javax.annotation.Nullable`, `org.jetbrains.annotations.*`)
are provided under `analysis/work/javac-trial/stub-classes/`.

## Output

`target/wing-client-java-4.5.12.jar` contains the compiled/bytecode classes plus
`src/main/resources/` assets.

## Relationship to reconstruction

This is the Phase 4 functional-equivalence step: a reproducible Java 8 build tree
for the reconstructed runtime client. It is **not** yet the Wing-specific
transformation (Phase 5); no Wing branding or functional changes are introduced
here.
