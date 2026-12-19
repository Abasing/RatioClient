"use strict";
// Typed wrappers for gberrytest.GberryTestService, recovered from
// launcher.node (recovered/proto/gberrytest.proto).
//
// The recovered service takes and returns empty messages; it is a backend
// liveness test endpoint.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createGberryTestServiceClient = exports.makeGberrytestCodecs = exports.GBERRY_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.GBERRY_SERVICE = 'gberrytest.GberryTestService';
function makeGberrytestCodecs(registry) {
    return {
        GberryTestMessage: (0, codec_1.makeCodec)(registry, 'gberrytest.GberryTestMessage'),
    };
}
exports.makeGberrytestCodecs = makeGberrytestCodecs;
function createGberryTestServiceClient(rpc, codecs) {
    return {
        gberryTest: (request) => rpc.call((0, rpc_1.fullMethod)(exports.GBERRY_SERVICE, 'GberryTest'), codecs.GberryTestMessage, codecs.GberryTestMessage, request),
    };
}
exports.createGberryTestServiceClient = createGberryTestServiceClient;
//# sourceMappingURL=gberrytest.js.map