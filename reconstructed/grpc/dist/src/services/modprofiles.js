"use strict";
// Typed wrappers for modprofileservice.ModProfilesService, recovered from
// badlion_electron.dll (recovered/proto/modprofiles.proto).
//
// All RPCs carry the ByteMessage pattern: an opaque `bytes message = 1`
// payload encrypted at the application layer by the native modules.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createModProfilesServiceClient = exports.makeModprofilesCodecs = exports.MODPROFILES_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.MODPROFILES_SERVICE = 'modprofileservice.ModProfilesService';
function makeModprofilesCodecs(registry) {
    return {
        ModProfileRequest: (0, codec_1.makeCodec)(registry, 'modprofileservice.ModProfileRequest'),
        ModProfileResponse: (0, codec_1.makeCodec)(registry, 'modprofileservice.ModProfileResponse'),
    };
}
exports.makeModprofilesCodecs = makeModprofilesCodecs;
function createModProfilesServiceClient(rpc, codecs) {
    const service = exports.MODPROFILES_SERVICE;
    return {
        createOrUpdateModProfile: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'CreateOrUpdateModProfile'), codecs.ModProfileRequest, codecs.ModProfileResponse, request),
        getModProfiles: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'GetModProfiles'), codecs.ModProfileRequest, codecs.ModProfileResponse, request),
        browseModProfiles: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'BrowseModProfiles'), codecs.ModProfileRequest, codecs.ModProfileResponse, request),
        trackModProfileDownload: (request) => rpc.call((0, rpc_1.fullMethod)(service, 'TrackModProfileDownload'), codecs.ModProfileRequest, codecs.ModProfileResponse, request),
    };
}
exports.createModProfilesServiceClient = createModProfilesServiceClient;
//# sourceMappingURL=modprofiles.js.map