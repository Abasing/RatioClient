"use strict";
// Typed wrappers for cosmetics.CosmeticsService, recovered from
// badlion_electron.dll (recovered/proto/cosmetics.proto).
//
// Most RPCs carry the ByteMessage pattern: an opaque `bytes message = 1`
// payload encrypted at the application layer by the native modules.
// HasCosmeticBulk is the exception: plain string requests/responses.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createCosmeticsServiceClient = exports.makeCosmeticsCodecs = exports.COSMETICS_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.COSMETICS_SERVICE = 'cosmetics.CosmeticsService';
function makeCosmeticsCodecs(registry) {
    return {
        CosmeticsByteMessage: (0, codec_1.makeCodec)(registry, 'cosmetics.CosmeticsByteMessage'),
        HasCosmeticBulkRequest: (0, codec_1.makeCodec)(registry, 'cosmetics.HasCosmeticBulkRequest'),
        HasCosmeticBulkResponse: (0, codec_1.makeCodec)(registry, 'cosmetics.HasCosmeticBulkResponse'),
    };
}
exports.makeCosmeticsCodecs = makeCosmeticsCodecs;
function createCosmeticsServiceClient(rpc, codecs) {
    const service = exports.COSMETICS_SERVICE;
    return {
        disableCosmeticPlain: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'DisableCosmeticPlain'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
        enableCosmeticPlain: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'EnableCosmeticPlain'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
        availableCosmeticsPlain: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'AvailableCosmeticsPlain'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
        updateCosmeticDataPlain: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'UpdateCosmeticDataPlain'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
        hasCosmeticBulk: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'HasCosmeticBulk'), codecs.HasCosmeticBulkRequest, codecs.HasCosmeticBulkResponse, request),
        playCosmetic: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'PlayCosmetic'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
        getPendingImageUploads: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'GetPendingImageUploads'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
        enableCosmeticBulkPlain: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'EnableCosmeticBulkPlain'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
        disableCosmeticBulkPlain: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'DisableCosmeticBulkPlain'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
    };
}
exports.createCosmeticsServiceClient = createCosmeticsServiceClient;
//# sourceMappingURL=cosmetics.js.map