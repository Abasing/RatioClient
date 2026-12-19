"use strict";
// Typed wrappers for auth.Auth, recovered from launcher.node
// (recovered/proto/auth.proto).
//
// Both RPCs carry the ByteMessage pattern: an opaque `bytes message = 1`
// payload encrypted at the application layer by the native modules.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createAuthClient = exports.makeAuthCodecs = exports.AUTH_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.AUTH_SERVICE = 'auth.Auth';
function makeAuthCodecs(registry) {
    return {
        AuthByteMessage: (0, codec_1.makeCodec)(registry, 'auth.AuthByteMessage'),
    };
}
exports.makeAuthCodecs = makeAuthCodecs;
function createAuthClient(rpc, codecs) {
    const service = exports.AUTH_SERVICE;
    return {
        verifyEncryptedJWT: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'VerifyEncryptedJWT'), codecs.AuthByteMessage, codecs.AuthByteMessage, request),
        getEncryptedPermissions: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'GetEncryptedPermissions'), codecs.AuthByteMessage, codecs.AuthByteMessage, request),
    };
}
exports.createAuthClient = createAuthClient;
//# sourceMappingURL=auth.js.map