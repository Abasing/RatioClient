# JVMTI Reconstruction — Badlion Client 4.5.12 Custom Classloader

## Objective

Understand and document why standard JVM class loading fails for the
recovered `BLClient.dat`/`.bin` class bytes, and define what is needed to
reconstruct the loading pipeline.

## Finding (verified)

The original class bytes are valid Java 8 (major version 52, magic
`cafebabe`) but the standard JVM rejects them:

```
java.lang.ClassFormatError: Extra bytes at the end of class file
  net/badlion/a/ek
    at java.lang.ClassLoader.defineClass1(Native Method)
```

This occurs with the **original** bytes too — it is an original-client
property, not a reconstruction regression. Parsing the class file shows
6,517 trailing bytes after the constant pool ends (for `ek.class`), which
the custom JVMTI agent handles but `sun.misc.Launcher`/`URLClassLoader`
does not.

## JVMTI agent (badlion_js.dll)

Recovered via Ghidra 12.2.1 decompilation:

**Entry points:**
- `Agent_OnLoad`, `Agent_OnAttach`, `Agent_OnUnload`
- `Callback_VMInit`
- `Callback_ClassFileLoadHook` (0x5340)

**Init flow** (0x3cd0):
1. Environment/log initialization
2. gRPC client setup
3. Read `BLC_JAR_PATH\BLClient.dat` and `BLClient.bin`
4. Load OptiFine jar from `OPTIFINE_JAR_PATH`
5. Open encrypted dat archive (AES-256-CBC outer)
6. Insert stripped class names into seen-name map (`obj+0xa0`)
7. Log "[BadlionJVMTI] Done loading files into memory"

**ClassFileLoadHook** (0x5340):
- Exempt prefixes: `sun/`, `com/sun/`, `java/`, `javax/`, `jdk/`
- Skip class names: `EncryptionHooks`, `GLTweaker`
- Cache global ref + static method
  `hookDecryptedLoadClass(Ljava/lang/String;Ljava/nio/ByteBuffer;)[B`
  from `net.badlion.clientcommon.hooks.EncryptionHooks`
- Post-hook filtering (0x6b80, `optifine/` check)

**Local gRPC client:** connects to `127.0.0.1:<BLC_PORT>`
(`CommunicatorService`, `clientcommunicatorstream.proto`, `bytes command =
1`).

## What would be needed to reconstruct

1. **Custom classloader implementation** — a Java `ClassLoader` subclass
   that reads the decrypted archives and defines the transformed class
   bytes, matching the `hookDecryptedLoadClass` contract.
2. **JVMTI agent equivalent** — or bypass the agent entirely by implementing
   the classloader directly in the launcher (the agent's archive-reading
   and hook logic is recovered; the gRPC client to localhost is optional
   for local launch).
3. **Archive decryption** — AES-256-CBC keys and IVs are recovered
   (documented in reconnaissance/INVENTORY.md §6 and NETWORK.md).
4. **Class transformation handling** — determine whether `GLTweaker.hookClass`
   modifies bytes; if so, replicate the transformation or load untransformed
   bytes for classes that don't need it.

## Current status

- Archive decryption: **solved** (keys/IV recovered, CRCs valid)
- Class file format: **understood** (valid Java 8, trailing bytes handled by custom loader)
- Classloader implementation: **not implemented** — blocked on native agent analysis
- Runtime class loading: **not testable** without custom classloader

## Recommendation

Implement a standalone Java classloader that:
1. Reads `BLClient.dat`/`.bin` (decrypting with recovered keys)
2. Defines classes from the decrypted bytes
3. Delegates to the system classloader for JDK packages (`sun/`, `java/`, etc.)

This bypasses the need for the JVMTI agent for local launch testing while
preserving original behavior.
