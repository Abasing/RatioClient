"use strict";
// Typed wrappers for servermapping.ServerMappingService, recovered from
// launcher.node (recovered/proto/servermapping.proto).
//
// Unlike most recovered services, GetServerInfo carries plaintext fields:
// a per-IP lookup returning server_id, server_name and server_icon_url.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createServerMappingServiceClient = exports.makeServermappingCodecs = exports.SERVERMAPPING_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.SERVERMAPPING_SERVICE = 'servermapping.ServerMappingService';
function makeServermappingCodecs(registry) {
    return {
        GetServerInfoRequest: (0, codec_1.makeCodec)(registry, 'servermapping.GetServerInfoRequest'),
        GetServerInfoResponse: (0, codec_1.makeCodec)(registry, 'servermapping.GetServerInfoResponse'),
    };
}
exports.makeServermappingCodecs = makeServermappingCodecs;
function createServerMappingServiceClient(rpc, codecs) {
    return {
        getServerInfo: (request) => rpc.call((0, rpc_1.fullMethod)(exports.SERVERMAPPING_SERVICE, 'GetServerInfo'), codecs.GetServerInfoRequest, codecs.GetServerInfoResponse, request),
    };
}
exports.createServerMappingServiceClient = createServerMappingServiceClient;
//# sourceMappingURL=servermapping.js.map