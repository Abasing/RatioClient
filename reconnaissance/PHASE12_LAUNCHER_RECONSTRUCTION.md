# Phase 12 - Native Launcher Reconstruction

## Objective

Reconstruct the `launcher.node` native module - the core native component that manages
the Java client lifecycle, gRPC communication, and Minecraft process launching.

## Current State

`launcher.node` (10,646,128 bytes, SHA-256: 5114de23...) has been analyzed via PE
inspection and Ghidra decompilation. Key findings are documented in
`reconnaissance/NATIVE_RUNTIME_ARCHITECTURE.md`.

## Launcher.node Analysis

### Binary Properties

| Property | Value |
| --- | --- |
| Size | 10,646,128 bytes |
| Architecture | x86-64 (0x8664) |
| Subsystem | Windows GUI (3) |
| VMProtect | No (no `.vmp` section) |
| Exports | 0 (no exported functions) |
| Imports | 13 DLLs (RPCRT4, WSOCK32, WS2_32, ADVAPI32, KERNEL32, etc.) |

### Environment Variables

The launcher reads these environment variables:
- `BLC_JAR_PATH` - Path to BLClient.jar
- `BLC_3_JAR` - Flag at obj+0x180
- `BLC_4_JAR_MULTICORE` - Flag at obj+0x181
- `BLC_USE_INTERNAL_DEV_PROXY` - Development proxy flag

### gRPC Services (19 services, 46 RPCs)

Launcher.node contains embedded protobuf definitions for:
- `versionservice.MinecraftPatcherService` - 11 RPCs (CheckForUpdate, GetMinecraftClientVersions, GetUpdates, etc.)
- `mcauth.MinecraftAuth` - 2 RPCs (Start, Auth)
- `auth.Auth` - 2 RPCs (VerifyEncryptedJWT, GetEncryptedPermissions)
- `register.Register` - 1 RPC (Register)
- `servermapping.ServerMappingService` - 1 RPC (GetServerInfo)
- `streams.StreamService` - 1 RPC (ClientStream)
- `clientservice.ClientService` - 4 RPCs
- `gberrytest.GberryTestService` - 1 RPC (test)
- Plus Envoy/gRPC infrastructure services

### gRPC Endpoints (Hosts)

| Host | Purpose |
| --- | --- |
| login.microsoftonline.com | Microsoft OAuth |
| resources.download.minecraft.net | Minecraft resource download |
| user.auth.xboxlive.com | Xbox Live authentication |
| http://ENDPOINT/ | Placeholder - runtime constructed |
| http://BUCKET. / https://BUCKET. | Placeholder - runtime constructed |

### Java Integration (JVMTI)

Launcher.node uses `badlion_js.dll` as a JVMTI agent that:
- Reads `BLClient.dat` and `BLClient.bin` archives
- Applies class transformations via `GLTweaker.hookClass`
- Intercepts class loading via `ClassFileLoadHook`
- Connects to local gRPC at `127.0.0.1:<BLC_PORT>`
- Manages the Java classpath and class loading order

### Java Management Responsibilities

| Responsibility | Status |
| --- | --- |
| JVM discovery and selection | Documented, not implemented |
| JVM argument construction | Documented (12-argument push) |
| Class loading via JVMTI | Documented via badlion_js.dll |
| Minecraft process launching | Documented via LaunchMinecraftWorker |
| Native library loading | Documented |
| Update checking | Documented via versionservice gRPC |

## Reconstruction Approach

### Option A: Reconstruct launcher.node in C++

**Pros:** Exact behavioral compatibility, direct JVMTI access
**Cons:** Requires reverse engineering 10MB of x86-64 machine code, Windows-only build toolchain

### Option B: Independent Java launcher

**Pros:** Cross-platform, easier to maintain, uses existing Java classloader
**Cons:** Cannot directly replace launcher.node's JVMTI integration, different process architecture

### Recommended: Hybrid Approach

1. **Java launcher** (`reconstructed/launcher/`) handles:
   - Version selection and download
   - Java runtime detection
   - Minecraft process launching (via ProcessBuilder)
   - Update checking via gRPC
   - Authentication flow coordination

2. **Java classloader** (`reconstructed/java-client-loader/`) handles:
   - Loading BLClient.dat/.bin classes
   - Case-sensitive class identity
   - Class initialization

3. **Native stubs** (minimal C++) for:
   - freetype-jni.dll replacement (if needed for font rendering)
   - JVMTI agent replacement (if direct class injection needed)

## Dependencies Required

| Dependency | Source | Status |
| --- | --- | --- |
| JDK 8 | Local installation | Available |
| Minecraft 1.8.9 client jar | Local installation | Available |
| OptiFine 1.8.9 HD U M5 | Local installation | Available |
| BLClient.dat/.bin | Decrypted archives | Available |
| BLClient.jar | Local installation | Available |
| freetype-jni.dll | Local installation | Available (native) |
| badlion_electron.dll | Local installation | Available (native, JNI facade) |
| launcher.node | Local installation | Available (native, to be replaced) |

## Build Configuration

- Language: C++ (for native parts) + Java (for launcher logic)
- Build tool: CMake (matching original) or Gradle/Maven (for Java parts)
- Target: Windows x86-64
- Runtime: JDK 8

## Deliverables

1. `reconnaissance/LAUNCHER_RECONSTRUCTION_PLAN.md` - Detailed reconstruction plan
2. `reconstructed/launcher/` - TypeScript launcher shell (already exists, needs Java integration)
3. Java launcher main class that:
   - Discovers JDK 8
   - Constructs JVM arguments
   - Loads classes via BadlionClassLoader
   - Launches Minecraft with Badlion modifications
4. Build scripts for reproducible builds

## Blockers

- `badlion_js.dll` JVMTI agent - required for original class loading; our classloader replaces this
- `freetype-jni.dll` - required for font rendering; native DLL available but needs java.library.path
- `badlion_electron.dll` - JNI facade for in-game features; native DLL available
- External gRPC hosts - runtime-constructed, not statically extractable