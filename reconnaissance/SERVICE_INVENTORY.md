# Service Inventory — Badlion Client 4.5.12 Reconstruction

## Summary

| Source binary | Services | RPCs |
| --- | ---: | ---: |
| launcher.node | 7 | 21 |
| badlion_electron.dll | 9 | 23 |
| badlion_js.dll | 1 | 2 |
| **Total** | **17** | **46** |

## Per-service inventory

| # | Service | Package | Source binary | RPCs | External dep? | Local-only? |
| --- | --- | --- | --- | ---: | --- | --- |
| 1 | Auth | auth | launcher.node | 2 | Yes | No |
| 2 | MinecraftPatcherService | versionservice | launcher.node | 11 | Yes | No |
| 3 | MinecraftAuth | mcauth | launcher.node | 2 | Yes | No |
| 4 | ServerMappingService | servermapping | launcher.node | 1 | Yes | No |
| 5 | Register | registering | launcher.node | 1 | Yes | No |
| 6 | GberryTestService | gberrytest | launcher.node | 1 | No | No |
| 7 | StreamService | streams | launcher.node | 1 | Yes | No |
| 8 | CosmeticsService | cosmetics | badlion_electron.dll | 10 | Yes | No |
| 9 | ModProfilesService | modprofileservice | badlion_electron.dll | 4 | Yes | No |
| 10 | DataPackService | datapackservice | badlion_electron.dll | 2 | Yes | No |
| 11 | CrashService | crashreporter | badlion_electron.dll | 1 | Yes | No |
| 12 | PlayerTracker | playertracker | badlion_electron.dll | 1 | Yes | No |
| 13 | ResourcePacksService | resourcepacks | badlion_electron.dll | 1 | Yes | No |
| 14 | Products | store | badlion_electron.dll | 1 | Yes | No |
| 15 | Ranks | store | badlion_electron.dll | 1 | Yes | No |
| 16 | HypixelService | hypixel | badlion_electron.dll | 2 | Yes | No |
| 17 | MenuService | menuservice | badlion_electron.dll | 1 | Yes | No |
| 18 | CommunicatorService | clientcommunicatorstream | badlion_js.dll | 2 | No | **Yes** |

## Capability classification

### A. Operate locally (no external service)
- CommunicatorService — local JVMTI channel between Java client and native agent

### B. Require external service (endpoints constructed at runtime)
- All 17 remaining services — endpoints not statically extracted from binaries

### C. Replacement service feasible (simple request/response)
- ServerMappingService.GetServerInfo — simple string in/out
- MenuService.FetchMenuOptions — JSON in/out
- versionservice.GetMinecraftClientVersions — version list
- store.Products.GetClient — product catalog
- cosmetics.* — cosmetic enable/disable/play

### D. Cannot currently reproduce
- Microsoft OAuth token exchange (oauth20_token: 0 hits in bundle)
- External gRPC channel hosts (runtime-constructed)

## Backend compatibility implementation

**Not implemented.** Per engineering rule 9 and the mission constraints:
- No replacement backend stand-up (would impersonate Badlion's infrastructure)
- No unauthorized credential use
- Local offline functionality preserved where possible

The `reconstructed/grpc/` package (61 tests pass) provides the protocol
layer (codecs, transport, clients, services) for building a compatible
backend client, but no server is run.

## RPC detail (from .proto files)

See `recovered/proto/*.proto` for full service definitions. All 17 files
are recovered from serialized `FileDescriptorProto` embedded in the native
binaries; formatting reconstructed, field names/numbers/types as recovered.
