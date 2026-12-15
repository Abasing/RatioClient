# Analysis scripts

Scripts used during reconnaissance of the original 4.5.12 application. They are committed so every documented finding can be reproduced from the release asset.

Requirements: Python 3.8+, `pip install pefile protobuf`, and (for installer extraction) a static 7-Zip binary (https://www.7-zip.org/, e.g. `7zz`).

## Pipeline used for the 4.5.12 inventory

1. Extract the NSIS installer payload:
   `7zz x "Badlion Client Setup 4.5.12.exe" -o extracted/` → `$PLUGINSDIR/app-64.7z`
2. Extract the application payload:
   `7zz x "$PLUGINSDIR/app-64.7z" -o app/`
3. Extract the launcher archive:
   `python3 scripts/asar_extract.py app/resources/app.asar asar/`
4. Recover gRPC definitions from native modules:
   `python3 scripts/recover_protos.py app/native-modules/launcher.node recovered/proto/`
   (run for each of `launcher.node`, `badlion_electron.dll`, `badlion_js.dll`; stock third-party descriptors are filtered out of the repository)
5. Inspect PE metadata and exports:
   `python3 scripts/pe_info.py <exe>`, `python3 scripts/pe_exports.py <dll>`

## Script reference

| Script | Purpose |
| --- | --- |
| `asar_extract.py` | Dependency-free Electron asar extractor (header pickle + JSON index + payload copy) |
| `recover_protos.py` | Scans a binary for serialized `FileDescriptorProto` blobs, validates by re-serialization, writes reconstructed `.proto` files |
| `hexctx.py` | Hexdump context around byte-pattern occurrences in a binary (string layout analysis) |
| `pe_info.py` | PE version-info resource, header, and section summary (requires `pefile`) |
| `pe_exports.py` | PE export table dump (requires `pefile`) |
