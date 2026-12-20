# Project Status — Badlion Client 4.5.12 Reconstruction

## Executive summary

The Badlion Client 4.5.12 reconstruction has reached Phase 8 (integration
planning). All static artifacts are recovered, decompiled, staged, and
verified. Full runtime execution is environment-blocked by the custom
JVMTI classloader (`badlion_js.dll`) and missing native dependencies.

## Component status

| Workstream | Components | Status | Tests |
| --- | ---: | --- | --- |
| Java client | 7 | Recovered + build pipeline | 16 integration tests pass |
| Native runtime | 6 | Analyzed (PE + Ghidra) | 47 native-core tests pass |
| Launcher | 2 | Skeleton (TypeScript) | 203 tests pass |
| Backend integration | 2 | 17 gRPC services recovered | 61 gRPC tests pass |
| UI and assets | 3 | 39 renderer modules recovered | 148 renderer tests (147 pass) |
| Build & distribution | 2 | CI verify workflow | Green on integration |
| Compatibility & testing | 2 | 2 test suites | 88 tests pass |

## Java client (Phase 2 — complete)

- 6,281 staged Java sources (one per directory for case-collision safety)
- 7,247 classes recovered, all byte-identical to original archives
- 3,267 sources compile cleanly; 3,014 use bytecode fallback
- 1,659 case-colliding class groups preserved
- 26 resources packaged, 41/42 byte-identical
- Build: `reconstructed/java-client/build.py` (JDK 8)
- Jar: `target/wing-client-java-4.5.12.jar`

## Attribution (Phase 7 — complete)

| Category | Files | Code LOC | % |
| --- | ---: | ---: | ---: |
| Badlion-owned | 5,773 | 401,313 | 85.0% |
| Minecraft vanilla | 448 | 65,325 | 13.8% |
| Other mod ecosystems | 60 | 5,636 | 1.2% |
| Unknown | 0 | 0 | 0.0% |

Estimated Badlion engineering footprint: ~401 KLOC (85.0%).

## Blockers

| Blocker | Impact |
| --- | --- |
| `badlion_js.dll` JVMTI classloader | JVM startup, class loading, rendering |
| LWJGL native libraries | Graphical rendering |
| `launcher.node` C++ equivalent | Game launching |
| Microsoft token exchange | Authentication |
| External gRPC hosts | Backend integration |
| Expired reference token | Authentication testing |

## Git

- Branch: `integration`
- Commits: `fc067442` (Java client build tree), `de7213a3` (verification + attribution)
- Both pushed to `origin/integration`

## Next milestone

Implement a standalone Java classloader that reads the decrypted
`BLClient.dat`/`.bin` archives and defines classes, bypassing the need for
the `badlion_js.dll` JVMTI agent for local launch testing. This is the
gating item for Phase 8 runtime execution.
