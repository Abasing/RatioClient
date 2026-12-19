"use strict";
// Typed wrappers for streams.StreamService, recovered from launcher.node
// (recovered/proto/streams.proto).
//
// ClientStream carries the ByteMessage pattern: an opaque
// `bytes message = 1` payload encrypted at the application layer by the
// native modules. The launcher surfaces this through sendStreamsMessage.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createStreamServiceClient = exports.makeStreamsCodecs = exports.STREAMS_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.STREAMS_SERVICE = 'streams.StreamService';
function makeStreamsCodecs(registry) {
    return {
        StreamsByteMessage: (0, codec_1.makeCodec)(registry, 'streams.StreamsByteMessage'),
    };
}
exports.makeStreamsCodecs = makeStreamsCodecs;
function createStreamServiceClient(rpc, codecs) {
    return {
        clientStream: (request) => rpc.call((0, rpc_1.fullMethod)(exports.STREAMS_SERVICE, 'ClientStream'), codecs.StreamsByteMessage, codecs.StreamsByteMessage, request),
    };
}
exports.createStreamServiceClient = createStreamServiceClient;
//# sourceMappingURL=streams.js.map