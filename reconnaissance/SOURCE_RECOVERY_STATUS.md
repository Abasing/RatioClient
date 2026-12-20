# Source Recovery Status — Badlion Client 4.5.12 Java Client

## Summary

| Metric | Value |
| --- | ---: |
| Total staged Java sources | 6,281 |
| Sources compiling cleanly | 3,267 (52.0%) |
| Sources failing compilation | 3,014 (48.0%) |
| Total compiler errors | 13,422 |
| Original `.class` bytecode fallbacks | 3,014 classes |
| Classes byte-identical to original | 7,247 / 7,247 |

## Error classification (aggregate)

| Category | Count | Description | Recoverable? |
| --- | ---: | --- | --- |
| `missing_var` | 7,829 | Referenced field not declared (mostly synthetic inner-class fields) | Mostly no — decompiler artifact |
| `override_mismatch` | 1,224 | Method signature mismatch (generic type erasure) | Partially — requires type analysis |
| `type_erasure` | 1,032 | `Object` cannot be converted to specific type | Partially — requires type analysis |
| `static_context` | 1,009 | Non-static member referenced from static context | Partially |
| `missing_method` | 670 | Referenced method not declared | Partially |
| `synthetic_field` | 285 | `this$N` synthetic field reference | No — decompiler artifact |
| `primitive_deref` | 275 | `float`/`int`/`boolean`/`double` cannot be dereferenced | No — decompiler artifact |
| `private_access` | 270 | Accessing private member | Partially |
| `constructor_mismatch` | 196 | Constructor signature mismatch | Partially |
| `ambiguous_ref` | 137 | Case-collision ambiguous reference | Partially |
| `type_mismatch` | 139 | Incompatible types | Partially |
| `syntax_artifact` | 33 | Illegal start of type / malformed declaration | No — decompiler artifact |
| Other | 179 | Miscellaneous | Mixed |

## Recoverability assessment

### Inherently unrecoverable from source (~60% of errors)

The following categories are decompiler artifacts that cannot be meaningfully
repaired at the source level without access to the original debug symbols:

- **missing_var (7,829)** — The decompiler emits references to fields that were
  synthetic or not reconstructed. Examples: `this$0`, `bHW`, `DB`, `ea`, `aNC`,
  `cqS`, `BS`. These are inner-class synthetic fields and compiler-generated
  temporaries.
- **synthetic_field (285)** — `this$N` references that the decompiler did not
  declare as enclosing-instance fields.
- **primitive_deref (275)** — The decompiler emitted code treating a `float`,
  `int`, `boolean`, or `double` as an object (e.g. calling `.method()` on a
  primitive).
- **syntax_artifact (33)** — Malformed declarations the JDK parser rejects
  outright.

These ~8,114 errors (~60% of the total) are best handled by **bytecode fallback**
— keeping the original `.class` bytes, which are verified byte-identical to the
archives. This is the documented reconstruction policy.

### Potentially recoverable (~40% of errors)

The following categories reflect genuine decompiler reconstruction gaps that
could be addressed with targeted source repair:

- **override_mismatch (1,224)** — Generic type parameter erasure causes method
  signatures to not match the supertype. Requires per-class type analysis.
- **type_erasure (1,032)** — `Object` used where a specific type is expected.
  Requires type inference from bytecode.
- **static_context (1,009)** — Static vs. instance context confusion.
- **missing_method (670)** — Methods referenced but not declared.
- **private_access (270)** — Private member accessed from outside the class.
- **constructor_mismatch (196)** — Constructor argument mismatches.
- **ambiguous_ref (137)** — Case-collision references that javac cannot resolve.

## Priority failing classes (for targeted source recovery)

These classes are entry points, core systems, rendering, networking, or
configuration, and fail compilation:

| File | Errors | Primary category | Notes |
| --- | ---: | --- | --- |
| `s06266/Config.java` | 103 | missing_var | Central configuration class; 57,329 B source |
| `s06273/ConnectedTextures.java` | 72 | type_erasure | OptiFine connected textures rendering |
| `s06277/GuiOtherSettingsOF.java` | 35 | static_context | OptiFine GUI settings |
| `s05120/Launch.java` | 5 | type_erasure | Client bootstrap entry point |
| `s05028/Wrapper.java` | 2 | missing_var | JNI facade to native DLLs |
| `s00204/Db.java` | 2 | type_erasure | Central singleton (alt) |
| `s00178/DB.java` | 2 | missing_var | Central singleton field |
| `s05794/HypixelModAPI.java` | 2 | type_erasure | Hypixel API integration |
| `s05808/ClientboundPartyInfoPacket.java` | 1 | type_erasure | Networking packet |
| Emote classes (8 files) | 1 each | ambiguous_ref | Case-collision references |

## Source recovery policy

1. **Never replace original bytecode with a guess.** If a source cannot be
   repaired with confidence, the original `.class` bytes are used (verified
   byte-identical).
2. **Prioritize entry points and core systems.** `Launch`, `Wrapper`, `db`,
   `Config`, packet handlers, and rendering classes are the highest-value
   targets for source repair.
3. **Do not repair thousands of insignificant synthetic artifacts.** The
   7,829 `missing_var` errors are predominantly inner-class synthetic fields;
   attempting to declare each one correctly would require per-class bytecode
   type analysis and is not a productive use of engineering time.
4. **Use original bytecode to establish correct behavior.** For any repaired
   source, the recompiled `.class` is compared against the original bytes for
   structural equivalence (javap comparison of fields, methods, descriptors,
   access modifiers, superclasses, interfaces).

## Current status of priority classes

- **Launch.java** — compiles with 5 type-erasure errors; core bootstrap logic
  intact (argument parsing, token/uuid/path/port fields, reflective `Main`
  invocation).
- **Config.java** — 103 missing_var errors; central configuration storage;
  bytecode fallback used.
- **Wrapper.java** — 2 missing_var errors; JNI facade; bytecode fallback used.
- **db.java** — 2 type-erasure errors; central singleton; bytecode fallback used.
- **ConnectedTextures.java** — 72 type-erasure errors; OptiFine rendering;
  bytecode fallback used.

## Machine-readable output

See `analysis/out/verification/source_recovery_classification.json` for the
complete per-file classification (all 3,010 failing files with error counts,
categories, and priority flags).
