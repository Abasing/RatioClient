# Phase 14 - Backend and gRPC Recovery

## Objective

Understand and document Badlion Client's backend communication architecture,
recover client-side gRPC protocol definitions, and implement local test
infrastructure for protocol validation.

## Current State

17 gRPC service definitions have been recovered from serialized
`FileDescriptorProto` embedded in the native binaries (`launcher.node`,
`badlion_electron.dll`, `badlion_js.dll`). These are documented in
`recovered/proto/` and summarized in `reconnaissance/GRPC_PROTOCOLS.md`.

## Recovered gRPC Services (17 services, 46 RPCs)

| # | Service | Package | Source | RPCs |
| --- | --- | --- | --- | --- |
| 1 | Auth | auth | launcher.node | 2 |
| 2 | MinecraftPatcherService | versionservice | launcher.node | 11 |
| 3 | MinecraftAuth | mcauth | launcher.node | 2 |
| 4 | ServerMappingService | servermapping | launcher.node | 1 |
| 5 | Register | registering | launcher.node | 1 |
| 6 | GberryTestService | gberrytest | launcher.node | 1 |
| 7 | StreamService | streams | launcher.node | 1 |
| 8 | CosmeticsService | cosmetics | badlion_electron.dll | 10 |
| 9 | ModProfilesService | modprofileservice | badlion_electron.dll | 4 |
| 10 | DataPackService | datapackservice | badlion_electron.dll | 2 |
| 11 | CrashService | crashreporter | badlion_electron.dll | 1 |
| 12 | PlayerTracker | playertracker | badlion_electron.dll | 1 |
| 13 | ResourcePacksService | resourcepacks | badlion_electron.dll | 1 |
| 14 | Products | store | badlion_electron.dll | 1 |
| 15 | Ranks | store | badlion_electron.dll | 1 |
| 16 | HypixelService | hypixel | badlion_electron.dll | 2 |
| 17 | MenuService | menuservice | badlion_electron.dll | 1 |
| 18 | CommunicatorService | clientcommunicatorstream | badlion_js.dll | 2 |

## Payload Encryption

All gRPC payloads use Chilkat `CkCrypt2` AES-256-ECB with PKCS#7 padding and
Base64 encoding.

| Direction | Key (hex) | IV (hex, unused in ECB) |
| --- | --- | --- |
| Outbound (client→server) | 537B6D343E473B2B5F534B3D774A7E342156536A5C223332382766347B325172 | 63752A5868224E404D455C732C5F3366 |
| Inbound (server→client) | 332B3547565A3F6E404870404879394C6D23665A404A413F53565A3F6E405F2B | 4848776A50233938723266214D6D3565 |

## Message Envelope Pattern

All services use `optional bytes message = 1` (or `command` for
clientcommunicatorstream). The actual payload is encrypted before being placed
in the bytes field. Inner message structure is not statically recoverable
(encrypted).

## Local JVMTI Channel (clientcommunicatorstream)

JSON envelope fields: `sender` (int, client=1), `command` (int),
`blc_version` (string). Stream handshake: plaintext `zing` → `zong`.
`command=4` = `kys` (shutdown). Requires non-empty object with integer
nonzero `sender` and integer `command`.

## External Channel Endpoints

External gRPC channel endpoints are **constructed at runtime** and not statically
extractable. Known runtime-constructed destinations:
- `login.live.com` - Microsoft authentication
- `resources.download.minecraft.net` - Minecraft resource download
- `user.auth.xboxlive.com` - Xbox Live authentication

Placeholder URLs found in binary:
- `http://ENDPOINT/`
- `http://BUCKET.` / `https://BUCKET.`

## gRPC Reconstruction Status

| Component | Status | Notes |
| --- | --- | --- |
| 17 service definitions | RECOVERED | From binary embedded FileDescriptorProto |
| Message schemas | `bytes message` envelopes only | Inner structure encrypted |
| Payload crypto | RECOVERED | Keys, IV, algorithm, padding, encoding |
| Local gRPC channel | IDENTIFIED | `127.0.0.1:<BLC_PORT>` |
| External channel endpoints | NOT EXTRACTED | Runtime constructed |
| gRPC client implementation | RECONSTRUCTED | `reconstructed/grpc/` (61 tests pass) |
| gRPC server implementation | NOT IMPLEMENTED | Would impersonate Badlion infrastructure |

## gRPC Client Implementation (`reconstructed/grpc/`)

The gRPC layer provides:
- Protocol codec (packed encoding)
- Transport layer
- Service clients for all 17 services
- 47 RPC implementations
- 61 tests pass

## Local Test Infrastructure

For protocol validation without external services:

1. **Local test gRPC server** - Implement a mock server that accepts
   encrypted clientcommunicatorstream messages and returns encrypted responses

2. **Protocol fixtures** - Create test fixtures with known plaintext/encrypted
   payload pairs

3. **Round-trip tests** - Verify encode/decode round-trips for all message types

## Deliverables

1. `reconnaissance/PHASE14_GRPC_RECOVERY.md` - This document (builds on existing
   `BACKEND_ARCHITECTURE.md`, `GRPC_PROTOCOLS.md`, `SERVICE_INVENTORY.md`)
2. Local gRPC test server (optional, for protocol validation)
3. Protocol test fixtures

## Blockers

| Blocker | Impact |
| --- | --- |
| External gRPC hosts | Cannot test against real Badlion services |
| Encrypted payload inner structure | Cannot validate message semantics without decryption keys for inner content |
| Microsoft authentication | Required for authenticated RPCs |

## Files

- `recovered/proto/*.proto` - 17 recovered service definitions
- `reconstructed/grpc/` - gRPC client implementation (61 tests pass)
- `reconnaissance/BACKEND_ARCHITECTURE.md` - Backend architecture overview
- `reconnaissance/GRPC_PROTOCOLS.md` - Service definitions
- `reconnaissance/SERVICE_INVENTORY.md` - Per-service inventory
- `reconnaissance/PHASE14_GRPC_RECOVERY.md` - This document