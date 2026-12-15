# Limitations

- **Native sources not recovered.** `launcher.node`, `badlion_electron.dll`, `badlion_js.dll` are compiled C++ (gRPC/protobuf/Chilkat statically linked, VMProtect SDK marker present). Only interfaces (JNI exports, worker/type names, embedded proto service names) are known; behavior recovery needs runtime analysis on Windows or deep static RE.
- **Java client absent from the installer.** `net.badlion.client.*` is downloaded at runtime; the installer bundles only helper jars (`libs/`) and native bridges. The client must be captured from the update infrastructure before it can be recovered.
- **No runtime verification yet.** The current environment is Linux without Wine; installer execution, launcher startup, and Minecraft launch tests are blocked (documented per test in verification/ when Phase Four starts).
- **Renderer bundles are minified.** The React bundles (8 MB main) are readable but minified and shipped without source maps; original component names are unrecoverable, only behavior is.
- **Backend hosts unresolved.** gRPC channel endpoints used by the native modules are constructed at runtime and have not been extracted; NETWORK.md lists what is confirmed.
- **Encrypted protocol payloads.** Most recovered gRPC messages carry opaque encrypted `bytes message = 1` payloads (e.g. `auth.AuthByteMessage`, `cosmetics.CosmeticsByteMessage`); inner message schemas need runtime capture or native code analysis of the crypt layer.
- **Minified web bundles in the repo:** analysis artifacts stay out of the source tree; only derived documentation and reproducible extraction scripts are committed.
