# Wing gRPC protocol layer

Typed TypeScript protobuf/gRPC layer over the recovered Badlion Client 4.5.12
protocol definitions in `recovered/proto/*.proto`. The recovered `.proto`
files are read-only artifacts; everything in this directory is reconstructed
source over them.

## Load

`src/loader.ts` parses every `recovered/proto/*.proto` file with protobufjs
(`protobuf.parse`, `keepCase: true`, so field names stay as recovered) and
records per-file results. A file that fails to parse is reported with its
verbatim error and does not block the remaining files.

Parse results for the current 18 recovered files:

- **All 18 files parse successfully. 0 failures.**

The recovered packages are preserved per file; note `modprofiles.proto`
declares package `modprofileservice` and `register.proto` declares package
`registering`. `store.proto` defines two services (`store.Products`,
`store.Ranks`), so 18 files cover 19 services.

## Priority service wrappers

`src/services/` contains typed wrappers for the seven priority services.
Each module exports the message types, codec objects (`encode` / `decode`)
built on protobufjs runtime types, the fully qualified service name, and a
typed client bound to a `Channel` through `RpcCaller`.

| Service | Module | RPCs |
| --- | --- | --- |
| `versionservice.MinecraftPatcherService` | `services/versionservice.ts` | CheckForUpdate, CheckForJarAssetsUpdate, CheckForBundleUpdate, CheckForBundleUpdateV4, CheckForBulkBundleUpdateV4, CheckForLauncherUpdate, FileHashUpdate, GetMinecraftClientVersions, GetUpdates, Analytics |
| `mcauth.MinecraftAuth` | `services/mcauth.ts` | Start, Auth |
| `servermapping.ServerMappingService` | `services/servermapping.ts` | GetServerInfo |
| `clientservice.ClientService` | `services/clientservice.ts` | ClientPlayerStat, GetPermsForUser, GetBacServerList, VerifyEncrypted |
| `clientcommunicatorstream.CommunicatorService` | `services/clientcommunicatorstream.ts` | Communicate, SingleCall |
| `auth.Auth` | `services/auth.ts` | VerifyEncryptedJWT, GetEncryptedPermissions |
| `menuservice.MenuService` | `services/menuservice.ts` | FetchMenuOptions |

Wrapper conventions:

- Message field names match the recovered definitions verbatim (snake_case,
  e.g. `server_id`, `server_icon_url`) because the loader keeps case.
- Client method names are camelCase; the gRPC method paths they call carry
  the recovered names (`/versionservice.MinecraftPatcherService/CheckForUpdate`).
- Decoded bytes fields are plain `Uint8Array`. Unset proto3 optional fields
  are omitted in decode output (protobufjs represents their presence via
  synthetic oneofs); `null` is accepted as unset on encode.
- `encode` validates against the recovered schema first and throws on
  mismatch.

## Per-service status

| Service | Parsed | Round-trip tested | Wire-verified |
| --- | --- | --- | --- |
| versionservice.MinecraftPatcherService | Yes | Yes | Not run |
| mcauth.MinecraftAuth | Yes | Yes | Not run |
| servermapping.ServerMappingService | Yes | Yes | Not run |
| clientservice.ClientService | Yes | Yes | Not run |
| clientcommunicatorstream.CommunicatorService | Yes | Yes | Not run |
| auth.Auth | Yes | Yes | Not run |
| menuservice.MenuService | Yes | Yes | Not run |
| cosmetics.CosmeticsService | Yes | Not run | Not run |
| crashreporter.CrashService | Yes | Not run | Not run |
| datapackservice.DataPackService | Yes | Not run | Not run |
| gberrytest.GberryTestService | Yes | Not run | Not run |
| hypixel.HypixelService | Yes | Not run | Not run |
| modprofileservice.ModProfilesService | Yes | Not run | Not run |
| playertracker.PlayerTracker | Yes | Not run | Not run |
| registering.Register | Yes | Not run | Not run |
| resourcepacks.ResourcePacksService | Yes | Not run | Not run |
| store.Products | Yes | Not run | Not run |
| store.Ranks | Yes | Not run | Not run |
| streams.StreamService | Yes | Not run | Not run |

"Parsed": the file's descriptors load and all its types resolve through the
registry (asserted for every file in `test/loader.test.ts`). "Round-trip
tested": encode/decode deep-equality on representative messages (priority
services only, `test/roundtrip.test.ts`). "Wire-verified": decoded captured
wire bytes; not run for any service (see below).

## Wire-byte fixtures

No captured wire bytes exist. The repository contains no fixture files, the
reference artifacts hold no captured traffic, and runtime traffic capture is
blocked in the current environment (Linux without Wine, per
`documentation/LIMITATIONS.md`). No wire-byte fixture tests are included and
none were fabricated.

`test/wireformat.test.ts` contains structural assertions instead: encoded
output is checked against the protobuf wire format implied by the recovered
field numbers and wire types (tag bytes, varint encodings, length prefixes,
presence semantics). These expectations derive from the recovered
definitions, not from captured traffic.

## Transport

`src/transport/channel.ts` defines `Channel` (`connect` / `send` / `close`)
modeling only the message boundary: a fully qualified method path plus
encoded request and response payloads. `src/transport/memory.ts` provides
`InMemoryChannel`, an in-process implementation with per-path handlers for
tests. No real network calls, hosts, or endpoints are implemented here;
endpoint reconnaissance belongs to a separate lane.

## Usage

```ts
import {
  loadProtoRegistry,
  createRpcCaller,
  InMemoryChannel,
  mcauth,
} from './src';

const registry = loadProtoRegistry();
const codecs = mcauth.makeMcauthCodecs(registry);

const channel = new InMemoryChannel({
  '/mcauth.MinecraftAuth/Auth': (request) => ({ payload: request.payload }),
});
await channel.connect();

const client = mcauth.createMinecraftAuthClient(createRpcCaller(channel), codecs);
const response = await client.auth({ message: new Uint8Array([1, 2, 3]) });
await channel.close();
```

## Build and test

- `npm run typecheck` — `tsc --noEmit` (clean).
- `npm test` — compiles and runs the suite with the Node test runner
  (25 tests, all passing). Requires Node >= 18.

## Limitations

- Most recovered messages carry the ByteMessage pattern (`bytes message = 1`):
  the inner payload is encrypted at the application layer by the native
  modules, so the layer works with opaque payloads only.
- The real transport (TLS, hosts, endpoints) is not part of this lane; the
  native modules own the network stack in the original application.
- The non-priority services (cosmetics, crashreporter, datapackservice,
  gberrytest, hypixel, modprofileservice, playertracker, registering,
  resourcepacks, store, streams) parse and resolve but have no typed wrappers
  yet.
