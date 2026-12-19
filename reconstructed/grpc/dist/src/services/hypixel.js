"use strict";
// Typed wrappers for hypixel.HypixelService, recovered from
// badlion_electron.dll (recovered/proto/hypixel.proto).
//
// The message field is literally named `bytes` in the recovered definition
// (`optional bytes bytes = 1`); the wrapper keeps the recovered name.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createHypixelServiceClient = exports.makeHypixelCodecs = exports.HYPIXEL_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.HYPIXEL_SERVICE = 'hypixel.HypixelService';
function makeHypixelCodecs(registry) {
    return {
        HypixelMessage: (0, codec_1.makeCodec)(registry, 'hypixel.HypixelMessage'),
    };
}
exports.makeHypixelCodecs = makeHypixelCodecs;
function createHypixelServiceClient(rpc, codecs) {
    const service = exports.HYPIXEL_SERVICE;
    return {
        getLevelHeadPlain: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'GetLevelHeadPlain'), codecs.HypixelMessage, codecs.HypixelMessage, request),
        getHypixelData: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'GetHypixelData'), codecs.HypixelMessage, codecs.HypixelMessage, request),
    };
}
exports.createHypixelServiceClient = createHypixelServiceClient;
//# sourceMappingURL=hypixel.js.map