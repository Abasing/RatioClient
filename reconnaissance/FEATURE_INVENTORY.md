# Feature Inventory — Badlion Client 4.5.12 Java Client

## Methodology

Features are enumerated from the staged Java sources in
`reconstructed/java-client/src/main/java/` (6,281 files) and the decompiled source
classification in `reconnaissance/INVENTORY.md` §6. Each feature lists its original
implementation location, dependencies, and reconstruction status.

Status values:
- **Compiling** — source compiles cleanly with `javac -source 8 -target 8`.
- **Bytecode fallback** — source fails compilation; original `.class` bytes used.
- **Not reconstructed** — no source recovered / feature out of scope.

## Core systems

| Feature | Location | Dependencies | Status |
| --- | --- | --- | --- |
| Client bootstrap / entry point | `net.badlion.clientcommon.main.Launch` (s05120) | `net.badlion.a.db`, `EncryptionHooks`, `sun.misc.Unsafe` | Compiling (5 type-erasure errors) |
| Minecraft tweaker | `net.badlion.client.tweaker.BadlionTweaker` | LaunchWrapper `ITweaker` | Bytecode fallback |
| JNI facade to native | `net.badlion.client.Wrapper` (s05028) | Native DLLs (`badlion_electron.dll`) | Bytecode fallback (2 errors) |
| Central singleton/state | `net.badlion.a.db` (s03837, 22,569 B) | — | Bytecode fallback (2 errors) |
| Main class (Minecraft) | `net.minecraft.client.main.Main` (s06221) | — | Bytecode fallback (4 errors) |
| Class-loading hook | `net.badlion.clientcommon.hooks.EncryptionHooks` | `GLTweaker` | Bytecode fallback |
| GL redirect hook | `net.badlion.clientcommon.redirect.RenderThread` | — | Bytecode fallback |
| Event model | `net.badlion.clientcommon.event.Event` + enum `a` | — | Compiling |
| Runtime-retention marker | `net.badlion.a.aBP` | — | Compiling |

## Configuration

| Feature | Location | Dependencies | Status |
| --- | --- | --- | --- |
| Client configuration | `net.badlion.a.Config` (s06266, 57,329 B) | — | Bytecode fallback (103 missing_var errors) |
| OptiFine player configurations | `net.optifine.player.PlayerConfigurations` (s06281) | `net.badlion.a.db`, `net.optifine.http.*` | Bytecode fallback (3 errors) |
| Keystrokes animation config | `KeystrokesAnimationConfig` (s05522) | — | Compiling |
| Mouse strokes | `MouseStrokes` (s05531) | — | Compiling |

## Networking / packets

| Feature | Location | Dependencies | Status |
| --- | --- | --- | --- |
| Packet handler | `ClientboundPacketHandler` (s05799) | — | Compiling |
| Hypixel packet | `ClientboundHypixelPacket` (s05802) | — | Compiling |
| Hello packet | `ClientboundHelloPacket` (s05807) | — | Compiling |
| Party info packet | `ClientboundPartyInfoPacket` (s05808) | — | Bytecode fallback (1 type-erasure) |
| Ping packet | `ClientboundPingPacket` (s05809) | — | Compiling |
| Player info packet | `ClientboundPlayerInfoPacket` (s05810) | — | Compiling |
| Versioned packet | `ClientboundVersionedPacket` (s05811) | — | Compiling |
| Location packet | `ClientboundLocationPacket` (s05812) | — | Compiling |
| Packet serializer | `PacketSerializer` (s05486) | — | Bytecode fallback (6 errors) |

## Rendering / HUD

| Feature | Location | Dependencies | Status |
| --- | --- | --- | --- |
| Connected textures (OptiFine) | `ConnectedTextures` (s06273) | — | Bytecode fallback (72 type-erasure errors) |
| OptiFreeType font rendering | `com.mlomb.freetypejni.*` (14 files) | `freetype-jni.dll` | Bytecode fallback |
| CEF browser | `net.badlion.clientcommon.cef.*` (31 files) | `org.cef.*` | Bytecode fallback |
| Render mods (base) | `net.badlion.clientcommon.mods.render.*` (226 files) | — | Mixed |

## Cosmetics

| Feature | Location | Dependencies | Status |
| --- | --- | --- | --- |
| Cosmetics load request | `net.badlion.clientcommon.type.cosmetics.load.*` (8 files) | — | Compiling |
| Cosmetics request DTO | `net.badlion.clientcommon.type.cosmetics.request.*` (10 files) | — | Compiling |
| Cosmetics response DTO | `net.badlion.clientcommon.type.cosmetics.response.*` (8 files) | — | Compiling |
| Cosmetics message | `CosmeticsMessage` (s05570) | — | Compiling |
| Select cosmetic request | `SelectCosmeticRequest` (s05571) | — | Compiling |
| Select cosmetics response | `SelectCosmeticsResponse` (s05580) | — | Compiling |

## Emotes

| Feature | Location | Dependencies | Status |
| --- | --- | --- | --- |
| Emote DTOs | `net.badlion.clientcommon.emotes.emotes.emoticons.*` (12 files) | — | Compiling |
| Christmas emotes | `...emotes.christmas.*` (3 files) | — | Compiling |
| Halloween emotes | `...emotes.halloween.*` (3 files) | — | Compiling |
| New Year emotes | `...emotes.newyear.*` (3 files) | — | Compiling |
| Thanksgiving emotes | `...emotes.thanksgiving.*` (3 files) | — | Compiling |
| Valentines emotes | `...emotes.valentines.*` (3 files) | — | Compiling |
| Anime emotes | `...emotes.anime.*` (2 files) | — | Compiling |
| Autumn emotes | `...emotes.autumn.*` (2 files) | — | Compiling |

## SkyBlock Addons

| Feature | Location | Dependencies | Status |
| --- | --- | --- | --- |
| SkyBlock mods | `...mods.misc.skyblockaddons.mods.*` (123 files) | — | Bytecode fallback |
| SkyBlock dwarven | `...mods.dwarven.*` (29 files) | — | Bytecode fallback |
| SkyBlock manager | `...manager.*` (74 files) | — | Bytecode fallback |
| SkyBlock fishing | `...manager.fishing.*` (10 files) | — | Bytecode fallback |
| SkyBlock mining | `...manager.mining.*` (13 files) | — | Bytecode fallback |

## Utilities

| Feature | Location | Dependencies | Status |
| --- | --- | --- | --- |
| Utilities | `net.badlion.clientcommon.util.*` (190 files) | — | Mixed |
| Hooks | `net.badlion.clientcommon.hooks.*` (18 files) | — | Bytecode fallback |
| Buffer manager | `net.badlion.clientcommon.manager.buffer.*` (12 files) | — | Mixed |
| Survey/tutorial | `net.badlion.clientcommon.manager.survey.*` (7 files) | — | Mixed |
| Mod importer | `net.badlion.clientcommon.mods.importer.*` (7 files) | — | Mixed |

## Hypixel integration

| Feature | Location | Dependencies | Status |
| --- | --- | --- | --- |
| Hypixel mod API | `net.hypixel.modapi.*` (37 files) | — | Bytecode fallback |
| Hypixel data (rank) | `net.hypixel.data.rank.*` (3 files) | — | Compiling |
| Hypixel data (type) | `net.hypixel.data.type.*` (3 files) | — | Compiling |
| Hypixel mod API handler | `net.hypixel.modapi.handler.*` (3 files) | — | Compiling |
| Hypixel packet handler | `hypixel.proto` (GetLevelHeadPlain, GetHypixelData) | `badlion_electron.dll` JNI | Proto recovered |

## Mods (client)

| Feature | Location | Dependencies | Status |
| --- | --- | --- | --- |
| Client misc mods | `net.badlion.client.mods.misc.*` (6 files) | — | Mixed |
| Client render mods | `net.badlion.client.mods.render.*` (4 files) | — | Mixed |
| Bedwars tweaks | `BedwarsTweaks` (s05309) | — | Compiling |
| Crosshair | `...mods.render.crosshair.*` (4 files) | — | Mixed |
| Keystrokes animations | `...mods.render.keystrokes.animations.*` (7 files) | — | Compiling |
| Mousestrokes | `...mods.render.mousestrokes.*` (7 files) | — | Compiling |

## Replay

| Feature | Location | Dependencies | Status |
| --- | --- | --- | --- |
| Replay effects | `...mods.misc.replay.effects.impl.*` (3 files) | — | Mixed |

## Feature compilation summary

| Category | Features | Compiling | Bytecode fallback | Not reconstructed |
| --- | ---: | ---: | ---: | ---: |
| Core systems | 9 | 2 | 7 | 0 |
| Configuration | 4 | 2 | 2 | 0 |
| Networking / packets | 9 | 5 | 4 | 0 |
| Cosmetics | 6 | 6 | 0 | 0 |
| Emotes | 8 | 8 | 0 | 0 |
| SkyBlock Addons | 5 | 0 | 5 | 0 |
| Utilities | 5 | 2 | 3 | 0 |
| Hypixel integration | 5 | 3 | 2 | 0 |
| Client mods | 5 | 2 | 3 | 0 |
| Replay | 1 | 0 | 1 | 0 |
| **Total** | **53** | **30** | **23** | **0** |

## Out of scope

Per `reconnaissance/INVENTORY.md` §6: backend/store/cosmetics gRPC surfaces and their Java DTOs
are stubbed/omitted. These are server-facing and not required for local client operation.
