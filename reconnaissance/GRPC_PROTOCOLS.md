# gRPC Protocols — Badlion Client 4.5.12 Reconstruction

## Status

17 service definitions recovered from serialized `FileDescriptorProto`
embedded in the native binaries. All use `proto3` syntax with `bytes
message = 1` envelopes and Chilkat AES-256-ECB payload encryption.

## Service definitions (recovered verbatim, formatting reconstructed)

### From launcher.node

**auth** (Auth service)
```
rpc VerifyEncryptedJWT(auth.AuthByteMessage) returns (auth.AuthByteMessage);
rpc GetEncryptedPermissions(auth.AuthByteMessage) returns (auth.AuthByteMessage);
```

**versionservice** (MinecraftPatcherService) — 11 RPCs:
CheckForUpdate, CheckForJarAssetsUpdate, CheckForBundleUpdate,
CheckForBundleUpdateV4, CheckForBulkBundleUpdateV4,
CheckForLauncherUpdate, FileHashUpdate, GetMinecraftClientVersions,
GetUpdates, Analytics

**mcauth** (MinecraftAuth) — 2 RPCs: Start, Auth

**servermapping** (ServerMappingService) — 1 RPC: GetServerInfo
(request: ip string; response: server_id, server_name, server_icon_url strings)

**register** (Register) — 1 RPC: Register

**gberrytest** (GberryTestService) — 1 RPC: GberryTest

**streams** (StreamService) — 1 RPC: ClientStream

### From badlion_electron.dll

**cosmetics** (CosmeticsService) — 10 RPCs:
DisableCosmeticPlain, EnableCosmeticPlain, AvailableCosmeticsPlain,
UpdateCosmeticDataPlain, HasCosmeticBulk, PlayCosmetic,
GetPendingImageUploads, EnableCosmeticBulkPlain, DisableCosmeticBulkPlain

**modprofileservice** (ModProfilesService) — 4 RPCs:
CreateOrUpdateModProfile, GetModProfiles, BrowseModProfiles,
TrackModProfileDownload

**datapackservice** (DataPackService) — 2 RPCs: SearchDataPacks,
IncrementPackStat

**crashreporter** (CrashService) — 1 RPC: ClientCrashData

**playertracker** (PlayerTracker) — 1 RPC: Track

**resourcepacks** (ResourcePacksService) — 1 RPC: ResourcePacks

**store** — 2 services:
- Products: GetClient (ProductsGetReq → ProductsGetClientRes)
- Ranks: GetClient (StoreByteMessage → StoreByteMessage)

**hypixel** (HypixelService) — 2 RPCs: GetLevelHeadPlain, GetHypixelData

**menuservice** (MenuService) — 1 RPC: FetchMenuOptions

### From badlion_js.dll

**clientcommunicatorstream** (CommunicatorService) — 2 RPCs:
Communicate, SingleCall

## Message envelope pattern

All services use `optional bytes message = 1` (or `command` for
clientcommunicatorstream). The actual payload is encrypted with Chilkat
AES-256-ECB + PKCS#7 + Base64 before being placed in the bytes field.
Inner message structure is not statically recoverable (encrypted).

## Payload crypto keys

| Direction | Key (hex) | IV (hex, unused in ECB) |
| --- | --- | --- |
| Outbound (client→server) | 537B6D343E473B2B5F534B3D774A7E342156536A5C223332382766347B325172 | 63752A5868224E404D455C732C5F3366 |
| Inbound (server→client) | 332B3547565A3F6E404870404879394C6D23665A404A413F53565A3F6E405F2B | 4848776A50233938723266214D6D3565 |

## Local JVMTI channel (clientcommunicatorstream)

JSON envelope fields: `sender` (int, client=1), `command` (int),
`blc_version` (string). Stream handshake: plaintext `zing` → `zong`.
`command=4` = `kys` shutdown. Requires non-empty object with integer
nonzero `sender` and integer `command`.

## Recovery status

| Aspect | Status |
| --- | --- |
| 17 service definitions | Recovered (from binary embedded FileDescriptorProto) |
| Message schemas | `bytes message` envelopes only; inner structure encrypted |
| Payload crypto | Recovered (keys, IV, algorithm, padding, encoding) |
| External channel endpoints | Not extracted (constructed at runtime) |
| Local gRPC channel (127.0.0.1:<BLC_PORT>) | Identified |
| gRPC reconstruction (reconstructed/grpc/) | Reconstructed, 61 tests pass |
