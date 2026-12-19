"use strict";
// Typed wrappers for clientservice.ClientService, recovered from
// launcher.node (recovered/proto/clientservice.proto).
//
// Byte-message RPCs carry an opaque `bytes message = 1` payload encrypted at
// the application layer by the native modules. ClientPlayerStat returns an
// empty message.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createClientServiceClient = exports.makeClientserviceCodecs = exports.CLIENTSERVICE_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.CLIENTSERVICE_SERVICE = 'clientservice.ClientService';
function makeClientserviceCodecs(registry) {
    return {
        ClientPlayerStatus: (0, codec_1.makeCodec)(registry, 'clientservice.ClientPlayerStatus'),
        Empty: (0, codec_1.makeCodec)(registry, 'clientservice.Empty'),
        ClientServiceByteMessage: (0, codec_1.makeCodec)(registry, 'clientservice.ClientServiceByteMessage'),
    };
}
exports.makeClientserviceCodecs = makeClientserviceCodecs;
function createClientServiceClient(rpc, codecs) {
    const service = exports.CLIENTSERVICE_SERVICE;
    return {
        clientPlayerStat: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'ClientPlayerStat'), codecs.ClientPlayerStatus, codecs.Empty, request),
        getPermsForUser: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'GetPermsForUser'), codecs.ClientServiceByteMessage, codecs.ClientServiceByteMessage, request),
        getBacServerList: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'GetBacServerList'), codecs.ClientServiceByteMessage, codecs.ClientServiceByteMessage, request),
        verifyEncrypted: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'VerifyEncrypted'), codecs.ClientServiceByteMessage, codecs.ClientServiceByteMessage, request),
    };
}
exports.createClientServiceClient = createClientServiceClient;
//# sourceMappingURL=clientservice.js.map