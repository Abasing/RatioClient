"use strict";
// Typed wrappers for versionservice.MinecraftPatcherService, recovered from
// launcher.node (recovered/proto/versionservice.proto).
//
// This is the launcher<->backend client update protocol: versioned requests
// (int32 version) plus FileHashUpdate integrity data. Most payloads follow
// the ByteMessage pattern: an opaque `bytes message` field encrypted at the
// application layer by the native modules.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createMinecraftPatcherServiceClient = exports.makeVersionserviceCodecs = exports.VERSIONSERVICE_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.VERSIONSERVICE_SERVICE = 'versionservice.MinecraftPatcherService';
function makeVersionserviceCodecs(registry) {
    return {
        CheckForUpdateRequest: (0, codec_1.makeCodec)(registry, 'versionservice.CheckForUpdateRequest'),
        CheckForUpdateResponse: (0, codec_1.makeCodec)(registry, 'versionservice.CheckForUpdateResponse'),
        FileHashInfoRequest: (0, codec_1.makeCodec)(registry, 'versionservice.FileHashInfoRequest'),
        FileHashInfoResponse: (0, codec_1.makeCodec)(registry, 'versionservice.FileHashInfoResponse'),
        GetMinecraftClientVersionsRequest: (0, codec_1.makeCodec)(registry, 'versionservice.GetMinecraftClientVersionsRequest'),
        UpdateRequest: (0, codec_1.makeCodec)(registry, 'versionservice.UpdateRequest'),
        UpdateResponse: (0, codec_1.makeCodec)(registry, 'versionservice.UpdateResponse'),
        AnalyticsRequest: (0, codec_1.makeCodec)(registry, 'versionservice.AnalyticsRequest'),
        AnalyticsResponse: (0, codec_1.makeCodec)(registry, 'versionservice.AnalyticsResponse'),
    };
}
exports.makeVersionserviceCodecs = makeVersionserviceCodecs;
function createMinecraftPatcherServiceClient(rpc, codecs) {
    const service = exports.VERSIONSERVICE_SERVICE;
    return {
        checkForUpdate: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'CheckForUpdate'), codecs.CheckForUpdateRequest, codecs.CheckForUpdateResponse, request),
        checkForJarAssetsUpdate: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'CheckForJarAssetsUpdate'), codecs.CheckForUpdateRequest, codecs.CheckForUpdateResponse, request),
        checkForBundleUpdate: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'CheckForBundleUpdate'), codecs.CheckForUpdateRequest, codecs.CheckForUpdateResponse, request),
        checkForBundleUpdateV4: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'CheckForBundleUpdateV4'), codecs.CheckForUpdateRequest, codecs.CheckForUpdateResponse, request),
        checkForBulkBundleUpdateV4: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'CheckForBulkBundleUpdateV4'), codecs.CheckForUpdateRequest, codecs.CheckForUpdateResponse, request),
        checkForLauncherUpdate: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'CheckForLauncherUpdate'), codecs.CheckForUpdateRequest, codecs.CheckForUpdateResponse, request),
        fileHashUpdate: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'FileHashUpdate'), codecs.FileHashInfoRequest, codecs.FileHashInfoResponse, request),
        getMinecraftClientVersions: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'GetMinecraftClientVersions'), codecs.GetMinecraftClientVersionsRequest, codecs.CheckForUpdateResponse, request),
        getUpdates: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'GetUpdates'), codecs.UpdateRequest, codecs.UpdateResponse, request),
        analytics: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'Analytics'), codecs.AnalyticsRequest, codecs.AnalyticsResponse, request),
    };
}
exports.createMinecraftPatcherServiceClient = createMinecraftPatcherServiceClient;
//# sourceMappingURL=versionservice.js.map