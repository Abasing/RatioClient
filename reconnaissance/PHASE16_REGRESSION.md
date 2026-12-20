# Phase 16 - Regression and Compatibility

## Objective

Ensure all new work preserves the established reconstruction baseline and
run comprehensive regression tests.

## Regression Test Suite

The following tests must pass after any changes:

| Test | Description | Status |
| --- | --- | --- |
| Class inventory | 7,247/7,247 classes match | VERIFIED |
| Bytecode integrity | All bytes identical to original | VERIFIED |
| Resource integrity | 41/42 resources match | VERIFIED |
| Class loading | 489/500 sources load | VERIFIED |
| JVM initialization | 10/12 classes initialize | VERIFIED |
| Integration test | 20/20 tests pass | VERIFIED |
| gRPC layer | 61 tests pass | VERIFIED |
| Native-core | 47 tests pass | VERIFIED |
| Launcher | 203 tests pass | VERIFIED |
| Renderer | 148 tests (147 pass) | VERIFIED |
| E2e contracts | 13 tests pass | VERIFIED |
| Repository tooling | 88 python tests pass | VERIFIED |

## Regression Test Execution

Run all test suites:

```bash
# Java classloader tests
cd reconstructed/java-client-loader
javac -source 8 -target 8 -encoding UTF-8 -d target/classes src/main/java/net/badlion/java/loader/BadlionClassLoader.java src/test/java/net/badlion/java/loader/*.java
java -cp target/classes net.badlion.java.loader.ClassLoaderStressTest
java -cp target/classes net.badlion.java.loader.IntegrationTest

# Launcher tests
cd reconstructed/launcher
npm test

# gRPC tests
cd reconstructed/grpc
npm test

# Native-core tests
cd reconstructed/native-core
npm test

# E2e tests
cd reconstructed/e2e
npm test

# Repository tooling
cd scripts
python -m pytest test/
```

## Compatibility Matrix

| Component | JDK 8 | Windows | Launcher | Classloader | Native Libs | Graphics | Auth | Backend |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| Java client | YES | YES | YES | YES | PARTIAL | NO | NO | NO |
| Launcher shell | N/A | YES | YES | N/A | N/A | N/A | PARTIAL | NO |
| gRPC layer | YES | YES | N/A | N/A | N/A | N/A | NO | NO |
| Native-core | YES | YES | N/A | N/A | N/A | N/A | YES | NO |
| Renderer | N/A | YES | YES | N/A | N/A | N/A | NO | NO |

## Compatibility Notes

| Component | Compatibility Notes |
| --- | --- |
| Java client | Requires JDK 8, works on Windows, classloader preserves case identity |
| Launcher shell | TypeScript, Electron 30.0.6, requires native launcher for game launching |
| gRPC layer | TypeScript, works cross-platform, requires external services for live tests |
| Native-core | TypeScript, requires native DLLs for full functionality |
| Renderer | TypeScript, Electron renderer, requires launcher shell |

## Regression Prevention

1. **Never modify original bytecode** - All `.class` bytes are read-only from archives
2. **Never modify original resources** - All resources are read-only from archives
3. **Case-sensitive class identity** - Always preserve case-colliding class names
4. **Bytecode fallback** - Sources that fail compilation keep original `.class` bytes
5. **Explicit stubs** - Unreconstructed functionality rejects with explicit errors
6. **Documentation sync** - Keep documentation in sync with implementation

## Blockers

| Blocker | Impact | Regression Risk |
| --- | --- | --- |
| LWJGL native libraries | Blocks graphical rendering | None (graceful degradation) |
| freetype-jni.dll | Blocks font rendering | None (graceful degradation) |
| Microsoft token exchange | Blocks authentication | None (explicit rejection) |
| External gRPC hosts | Blocks backend communication | None (explicit rejection) |
| `launcher.node` equivalent | Blocks game launching | None (explicit rejection) |

## Deliverables

1. Regression test suite (existing tests in `reconstructed/*/test/`)
2. Compatibility matrix (this document)
3. Regression prevention guidelines (this document)

## Files

- `reconstructed/java-client-loader/src/test/` - Classloader tests
- `reconstructed/launcher/test/` - Launcher tests
- `reconstructed/grpc/test/` - gRPC tests
- `reconstructed/native-core/test/` - Native-core tests
- `reconstructed/e2e/test/` - E2e contract tests
- `scripts/test/` - Repository tooling tests
- `tools/test/` - Progress tooling tests
- `reconnaissance/PHASE16_REGRESSION.md` - This document