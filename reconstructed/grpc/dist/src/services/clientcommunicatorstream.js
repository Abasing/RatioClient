"use strict";
// Typed wrappers for clientcommunicatorstream.CommunicatorService, recovered
// from badlion_js.dll (recovered/proto/clientcommunicatorstream.proto).
//
// Both RPCs carry an opaque `bytes command = 1` payload; the command framing
// inside is handled by the native modules.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createCommunicatorServiceClient = exports.makeClientcommunicatorstreamCodecs = exports.COMMUNICATOR_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.COMMUNICATOR_SERVICE = 'clientcommunicatorstream.CommunicatorService';
function makeClientcommunicatorstreamCodecs(registry) {
    return {
        CommunicationRequest: (0, codec_1.makeCodec)(registry, 'clientcommunicatorstream.CommunicationRequest'),
        CommunicationResponse: (0, codec_1.makeCodec)(registry, 'clientcommunicatorstream.CommunicationResponse'),
    };
}
exports.makeClientcommunicatorstreamCodecs = makeClientcommunicatorstreamCodecs;
function createCommunicatorServiceClient(rpc, codecs) {
    const service = exports.COMMUNICATOR_SERVICE;
    return {
        communicate: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'Communicate'), codecs.CommunicationRequest, codecs.CommunicationResponse, request),
        singleCall: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'SingleCall'), codecs.CommunicationRequest, codecs.CommunicationResponse, request),
    };
}
exports.createCommunicatorServiceClient = createCommunicatorServiceClient;
//# sourceMappingURL=clientcommunicatorstream.js.map