"use strict";
// Typed wrappers for mcauth.MinecraftAuth, recovered from launcher.node
// (recovered/proto/mcauth.proto).
//
// Both RPCs carry the ByteMessage pattern: an opaque `bytes message = 1`
// payload encrypted at the application layer by the native modules.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createMinecraftAuthClient = exports.makeMcauthCodecs = exports.MCAUTH_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.MCAUTH_SERVICE = 'mcauth.MinecraftAuth';
function makeMcauthCodecs(registry) {
    return {
        AuthRequest: (0, codec_1.makeCodec)(registry, 'mcauth.AuthRequest'),
        AuthResponse: (0, codec_1.makeCodec)(registry, 'mcauth.AuthResponse'),
    };
}
exports.makeMcauthCodecs = makeMcauthCodecs;
function createMinecraftAuthClient(rpc, codecs) {
    const service = exports.MCAUTH_SERVICE;
    return {
        start: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'Start'), codecs.AuthRequest, codecs.AuthResponse, request),
        auth: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'Auth'), codecs.AuthRequest, codecs.AuthResponse, request),
    };
}
exports.createMinecraftAuthClient = createMinecraftAuthClient;
//# sourceMappingURL=mcauth.js.map