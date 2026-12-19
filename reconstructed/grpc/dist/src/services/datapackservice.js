"use strict";
// Typed wrappers for datapackservice.DataPackService, recovered from
// badlion_electron.dll (recovered/proto/datapackservice.proto).
//
// Both RPCs carry the ByteMessage pattern: an opaque `bytes message = 1`
// payload encrypted at the application layer by the native modules.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createDataPackServiceClient = exports.makeDatapackserviceCodecs = exports.DATAPACKS_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.DATAPACKS_SERVICE = 'datapackservice.DataPackService';
function makeDatapackserviceCodecs(registry) {
    return {
        DataPackByteMessage: (0, codec_1.makeCodec)(registry, 'datapackservice.DataPackByteMessage'),
    };
}
exports.makeDatapackserviceCodecs = makeDatapackserviceCodecs;
function createDataPackServiceClient(rpc, codecs) {
    const service = exports.DATAPACKS_SERVICE;
    return {
        searchDataPacks: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'SearchDataPacks'), codecs.DataPackByteMessage, codecs.DataPackByteMessage, request),
        incrementPackStat: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'IncrementPackStat'), codecs.DataPackByteMessage, codecs.DataPackByteMessage, request),
    };
}
exports.createDataPackServiceClient = createDataPackServiceClient;
//# sourceMappingURL=datapackservice.js.map