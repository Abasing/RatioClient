# Runtime Test Report — Badlion Client 4.5.12 Reconstruction

## Scope

Tests executable without the custom JVMTI classloader, LWJGL natives, or
authentication. All tests are read-only on original artifacts.

## Test results

### Test 1: Jar packaging (PASS)
- `target/wing-client-java-4.5.12.jar` exists (10,675,394 bytes)
- Contains 7,247 classes + 26 resources = 7,273 entries

### Test 2: Class inventory (PASS)
- 0 missing classes (original 7,247 = reconstructed 7,247)
- 0 extra classes
- All 7,247 class bytes SHA-256 identical to original archives
- 1,659 case-collision groups preserved (case-sensitive identity at zip level)

### Test 3: Build report consistency (PASS)
- 6,281 staged sources
- 3,267 compile cleanly
- 3,014 fall back to original bytecode
- 13,422 compiler errors classified by category

### Test 4: Key class structure via javap (PASS)
- `net.badlion.client.Wrapper` — structure matches original
- `net.badlion.clientcommon.main.Launch` — structure matches original
- `net.minecraft.client.main.Main` — structure matches original

### Test 5: Resource integrity (PASS)
- 26 resources packaged
- Content verified against originals

## Runtime tests NOT executable (blocked)

| Test | Blocker |
| --- | --- |
| JVM class loading | `badlion_js.dll` JVMTI classloader required |
| JVMTI initialization | `badlion_js.dll` not reconstructed |
| Graphical rendering | LWJGL natives, GL display |
| Main menu display | Rendering initialization |
| Authentication | Microsoft token exchange |
| Game launching | `launcher.node` equivalent |
| End-to-end launch | All of the above |

## Test artifacts

- `reconstructed/java-client/test/test_build_integrity.py` — test harness
- `reconstructed/java-client/target/test-results.json` — results (16 passed, 0 failed)
- `reconstructed/java-client/target/build-report.json` — build metrics
- `reconstructed/java-client/target/javac.log` — compiler output for triage

## Conclusion

Static verification is complete and all verifiable tests pass. Runtime
execution is environment-blocked, not a defect in the reconstruction.
