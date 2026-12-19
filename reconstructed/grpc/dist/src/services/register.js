"use strict";
// Typed wrappers for registering.Register, recovered from launcher.node
// (recovered/proto/register.proto).
//
// Register carries the ByteMessage pattern: an opaque `bytes message = 1`
// payload encrypted at the application layer by the native modules.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createRegisterClient = exports.makeRegisteringCodecs = exports.REGISTER_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.REGISTER_SERVICE = 'registering.Register';
function makeRegisteringCodecs(registry) {
    return {
        RegisterRequest: (0, codec_1.makeCodec)(registry, 'registering.RegisterRequest'),
        RegisterResponse: (0, codec_1.makeCodec)(registry, 'registering.RegisterResponse'),
    };
}
exports.makeRegisteringCodecs = makeRegisteringCodecs;
function createRegisterClient(rpc, codecs) {
    return {
        register: (request) => rpc.call((0, rpc_1.fullMethod)(exports.REGISTER_SERVICE, 'Register'), codecs.RegisterRequest, codecs.RegisterResponse, request),
    };
}
exports.createRegisterClient = createRegisterClient;
//# sourceMappingURL=register.js.map