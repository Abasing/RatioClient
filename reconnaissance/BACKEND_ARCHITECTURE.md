# Backend Architecture — Badlion Client 4.5.12 Reconstruction

## Status

Backend communication uses gRPC over protobuf with Chilkat AES-256-ECB
payload encryption. 17 service definitions recovered from serialized
`FileDescriptorProto` embedded in the native binaries (`launcher.node`,
`badlion_electron.dll`, `badlion_js.dll`). External channel endpoints are
constructed at runtime and not yet extracted.

## Communication topology

```
Java client (in-game)
  ├─ badlion_js.dll JVMTI agent → local gRPC (127.0.0.1:<BLC_PORT>)
  │     ├─ CommunicatorService (Communicate, SingleCall)
  │     └─ Payload crypto: Chilkat AES-256-ECB, PKCS#7, Base64
  │
Electron launcher
  ├─ launcher.node → external gRPC (endpoints constructed at runtime)
  │     ├─ versionservice (MinecraftPatcherService)
  │     ├─ mcauth (MinecraftAuth)
  │     ├─ servermapping (ServerMappingService)
  │     ├─ auth (Auth)
  │     ├─ register (Register)
  │     └─ gberrytest (GberryTestService)
  │
badlion_electron.dll (in-game JNI)
  ├─ cosmetics (CosmeticsService)
  ├─ modprofiles (ModProfilesService)
  ├─ datapack (DataPackService)
  ├─ crashreporter (CrashService)
  ├─ playertracker (PlayerTracker)
  ├─ register (Register)
  ├─ resourcepacks (ResourcePacksService)
  ├─ store (Products, Ranks)
  ├─ hypixel (HypixelService)
  ├─ menuservice (MenuService)
  └─ clientcommunicatorstream (CommunicatorService - from badlion_js.dll)
```

## Payload encryption

All gRPC payloads use Chilkat `CkCrypt2`:
- Algorithm: AES-256-ECB
- Padding: PKCS#7 (PaddingScheme=0)
- Encoding: Base64 (EncodingMode=base64)
- IVs configured but unused in ECB mode

**Outbound (client→server):**
- Key hex: `537B6D343E473B2B5F534B3D774A7E342156536A5C223332382766347B325172`
- IV hex: `63752A5868224E404D455C732C5F3366`

**Inbound (server→client):**
- Key hex: `332B3547565A3F6E404870404879394C6D23665A404A413F53565A3F6E405F2B`
- IV hex: `4848776A50233938723266214D6D3565`

**Local JVMTI channel:** JSON envelopes with fields `sender` (int; client
sends 1), `command` (int), `blc_version` (string). Stream keys `zing`/
`zong`. `command=4` = `kys` (shutdown).

## Service classification

| Category | Services | Can operate locally? | Requires external service? |
| --- | --- | --- | --- |
| Version/update | versionservice | No (server responses) | Yes |
| Auth | auth, mcauth | No | Yes |
| Server mapping | servermapping | No | Yes |
| Registration | register | No | Yes |
| Cosmetics | cosmetics | No | Yes |
| Mod profiles | modprofiles | No | Yes |
| Datapacks | datapack | No | Yes |
| Crash reporting | crashreporter | No | Yes |
| Player tracking | playertracker | No | Yes |
| Resource packs | resourcepacks | No | Yes |
| Store | store | No | Yes |
| Hypixel | hypixel | No | Yes |
| Menus | menuservice | No | Yes |
| Local streams | clientcommunicatorstream | Yes (localhost) | No |

## Backend capability classification

### A. Operate locally
- `clientcommunicatorstream` — local JVMTI channel between Java client and native agent

### B. Require external service
- All 16 remaining services — endpoints constructed at runtime, not statically extracted

### C. Replacement service feasible
- Version checking, server mapping, cosmetics, mod profiles — simple request/response
  patterns with `bytes message` envelopes; could be replaced with a local mock

### D. Cannot currently reproduce
- Microsoft OAuth token exchange (oauth20_token: 0 hits in bundle)
- External gRPC channel hosts (constructed at runtime)

## Not reconstructed (deliberate)

- No replacement backend implemented — would require stand-up of
  unauthorized infrastructure and impersonation of Badlion's production
  endpoints, which is outside scope.
- Local offline functionality preserved where possible (cached version
  data, local streams).

## Deliverables

- `reconnaissance/GRPC_PROTOCOLS.md` — all 17 service definitions
- `reconnaissance/SERVICE_INVENTORY.md` — per-service RPC inventory
- `recovered/proto/` — 17 recovered `.proto` files
