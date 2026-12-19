"use strict";
// Typed wrappers for resourcepacks.ResourcePacksService, recovered from
// badlion_electron.dll (recovered/proto/resourcepacks.proto).
//
// ResourcePacks carries the ByteMessage pattern: an opaque
// `bytes message = 1` payload encrypted at the application layer.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createResourcePacksServiceClient = exports.makeResourcepacksCodecs = exports.RESOURCEPACKS_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.RESOURCEPACKS_SERVICE = 'resourcepacks.ResourcePacksService';
function makeResourcepacksCodecs(registry) {
    return {
        ResourcePackRequest: (0, codec_1.makeCodec)(registry, 'resourcepacks.ResourcePackRequest'),
        ResourcePackResponse: (0, codec_1.makeCodec)(registry, 'resourcepacks.ResourcePackResponse'),
    };
}
exports.makeResourcepacksCodecs = makeResourcepacksCodecs;
function createResourcePacksServiceClient(rpc, codecs) {
    return {
        resourcePacks: (request) => rpc.call((0, rpc_1.fullMethod)(exports.RESOURCEPACKS_SERVICE, 'ResourcePacks'), codecs.ResourcePackRequest, codecs.ResourcePackResponse, request),
    };
}
exports.createResourcePacksServiceClient = createResourcePacksServiceClient;
//# sourceMappingURL=resourcepacks.js.map