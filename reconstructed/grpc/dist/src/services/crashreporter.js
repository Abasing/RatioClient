"use strict";
// Typed wrappers for crashreporter.CrashService, recovered from
// badlion_electron.dll (recovered/proto/crashreporter.proto).
//
// ClientCrashData carries an opaque `bytes message = 1` payload and returns
// an empty message.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createCrashServiceClient = exports.makeCrashreporterCodecs = exports.CRASHREPORTER_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.CRASHREPORTER_SERVICE = 'crashreporter.CrashService';
function makeCrashreporterCodecs(registry) {
    return {
        CrashMessage: (0, codec_1.makeCodec)(registry, 'crashreporter.CrashMessage'),
        Empty: (0, codec_1.makeCodec)(registry, 'crashreporter.Empty'),
    };
}
exports.makeCrashreporterCodecs = makeCrashreporterCodecs;
function createCrashServiceClient(rpc, codecs) {
    return {
        clientCrashData: (request) => rpc.call((0, rpc_1.fullMethod)(exports.CRASHREPORTER_SERVICE, 'ClientCrashData'), codecs.CrashMessage, codecs.Empty, request),
    };
}
exports.createCrashServiceClient = createCrashServiceClient;
//# sourceMappingURL=crashreporter.js.map