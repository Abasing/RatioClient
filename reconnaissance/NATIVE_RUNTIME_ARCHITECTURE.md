# Native Runtime Architecture — Badlion Client 4.5.12 Reconstruction

## Status

Native modules analyzed via PE inspection and Ghidra decompilation. All four
native DLLs are x86-64 PE, built with CMake (cmake-build-release PDB paths
survive), statically linked with gRPC + protobuf + Chilkat. None contain a
`.vmp` section (VMProtect assumption retracted).

## Native modules

| Module | Size | SHA-256 | Role | Exports | Recovery |
| --- | ---: | --- | --- | --- | --- |
| `launcher.node` | 10,646,128 B | 5114de23... | Launcher core (N-API addon) | — | PE inspected, launch contract partially recovered |
| `badlion_js.dll` | 8,776,304 B | be8fed9e... | JVMTI agent (JSec) | Agent_OnLoad, Agent_OnAttach, Agent_OnUnload, Callback_VMInit, Callback_ClassFileLoadHook | Ghidra decompiled, init + hook flow recovered |
| `badlion_electron.dll` | 17,726,576 B | c5a70f34... | InjectionLib | ~50 `Java_net_badlion_client_Wrapper_*` JNI functions | PE inspected, exports analyzed |
| `freetype-jni.dll` | 760,944 B | 597816e8... | FreeType font rendering JNI bridge | — | License present, name-based identification |
| `odin.dll` | — | — | — | — | PE inspected |
| `odinwrapper.dll` | 1,371,648 B | e5ef940d... | Odin wrapper | 13 exports | PE inspected |

## badlion_js.dll — JVMTI agent (JSec)

Recovered behavior (Ghidra 12.2.1):

**Init flow** (0x3cd0): environment/log init, gRPC client setup, reads
`BLC_JAR_PATH\BLClient.dat` and `BLClient.bin`, loads OptiFine jar from
`OPTIFINE_JAR_PATH`, opens encrypted dat archive, inserts stripped class
names into seen-name map, logs "[BadlionJVMTI] Done loading files into
memory".

**ClassFileLoadHook** (0x5340): exempts `sun/`, `com/sun/`, `java/`,
`javax/`, `jdk/` prefixes; skips `EncryptionHooks` and `GLTweaker`;
caches global ref and static method `hookDecryptedLoadClass` from
`net.badlion.clientcommon.hooks.EncryptionHooks`; post-hook filtering.

**Local gRPC JVMTI client**: connects to `127.0.0.1:<BLC_PORT>`
(`CommunicatorService`, `clientcommunicatorstream.proto`). gRPC payload
crypto: Chilkat CkCrypt2, AES-256-ECB, PKCS#7, Base64, separate outbound/
inbound keys.

**JVMScanner**: searches for `EncryptionHooks`, `GLTweaker`,
`net/badlion/client/Wrapper`, `getVersion()Ljava/lang/String;`.

## badlion_electron.dll — InjectionLib

Exports ~50 `Java_net_badlion_client_Wrapper_*` JNI functions:
cosmetics (enable/disable/play/bulk), mod profiles, Hypixel data
(`getHypixelData`, `getLevelHeadBulk`), skins, store, streams, resource
packs, datapacks, Mumble voice, Microsoft profile login, analytics,
crash data, file selectors, cursor control.

Embedded protobuf schemas: auth.pb, cosmetics.pb, crashreporter.pb,
datapackservice.pb, hypixel.pb, menuservice.pb, modprofiles.pb,
playertracker.pb, clientcommunicatorstream.pb.

**Strong hypothesis** (verified via JNI naming): loaded inside the Minecraft
JVM process by `net.badlion.client.Wrapper`, bridges in-game functionality
to launcher/backend via gRPC.

## Custom classloader (JVMTI)

**Why standard JVM loading fails:** The class files in `BLClient.dat`/`.bin`
are valid Java 8 (major 52, magic `cafebabe`) but the standard JVM
rejects them with `ClassFormatError: Extra bytes at the end of class file`.
This is because the original client uses a custom JVMTI classloader
(`badlion_js.dll`) that handles the transformed bytes. Verified: the same
`ClassFormatError` occurs with the original bytes, not a reconstruction
regression.

**Loading pipeline:**
1. JVMTI agent reads `BLClient.dat`/`.bin` (AES-256-CBC outer, inner class
   AES-256-CBC).
2. `ClassFileLoadHook` intercepts class loading, exempts JDK packages.
3. `hookDecryptedLoadClass` delegates to `GLTweaker.hookClass` except for
   `net/badlion/client/redirect/RenderThread`.
4. Transformed class bytes are defined by the custom loader.

**Essential for runtime:** Without this classloader, the Java client cannot
initialize. Full graphical initialization (LWJGL natives, GL display) also
requires native libraries not yet reconstructed.

## Native-core reconstruction (reconstructed/native-core/)

TypeScript modules: broker.ts, child.ts, host.ts, index.ts,
jar-update-background.ts, jar-update.ts, launchapp-surface.ts,
launchapp.ts, oauth.ts, protocol.ts, registry.ts, streams-bridge.ts.

47 tests pass (streams bridge, OAuth driver, broker event surface,
protocol host, jar-update machines, recovered callback payload schemas).

**Not reconstructed:** The C++ native addon equivalent of `launcher.node`
(Java management, gRPC clients, launch execution). The TypeScript native-core
documents the boundary but the native driver is not rebuilt.

## Blockers

- `badlion_js.dll` JVMTI agent — required for class loading; not reconstructed
- LWJGL native libraries — required for rendering; not reconstructed
- `launcher.node` C++ equivalent — required for game launching
