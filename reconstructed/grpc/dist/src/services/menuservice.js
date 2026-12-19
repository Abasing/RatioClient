"use strict";
// Typed wrappers for menuservice.MenuService, recovered from
// badlion_electron.dll (recovered/proto/menuservice.proto).
//
// FetchMenuOptions takes an empty request and returns the menu options as a
// JSON string, as recovered.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createMenuServiceClient = exports.makeMenuserviceCodecs = exports.MENUSERVICE_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.MENUSERVICE_SERVICE = 'menuservice.MenuService';
function makeMenuserviceCodecs(registry) {
    return {
        FetchMenuOptionsRequest: (0, codec_1.makeCodec)(registry, 'menuservice.FetchMenuOptionsRequest'),
        FetchMenuOptionsResponse: (0, codec_1.makeCodec)(registry, 'menuservice.FetchMenuOptionsResponse'),
    };
}
exports.makeMenuserviceCodecs = makeMenuserviceCodecs;
function createMenuServiceClient(rpc, codecs) {
    return {
        fetchMenuOptions: (request) => rpc.call((0, rpc_1.fullMethod)(exports.MENUSERVICE_SERVICE, 'FetchMenuOptions'), codecs.FetchMenuOptionsRequest, codecs.FetchMenuOptionsResponse, request),
    };
}
exports.createMenuServiceClient = createMenuServiceClient;
//# sourceMappingURL=menuservice.js.map