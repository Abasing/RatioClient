"use strict";
// Typed wrappers for playertracker.PlayerTracker, recovered from
// badlion_electron.dll (recovered/proto/playertracker.proto).
//
// Track carries the ByteMessage pattern: an opaque `bytes message = 1`
// payload encrypted at the application layer by the native modules.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createPlayerTrackerClient = exports.makePlayertrackerCodecs = exports.PLAYERTRACKER_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.PLAYERTRACKER_SERVICE = 'playertracker.PlayerTracker';
function makePlayertrackerCodecs(registry) {
    return {
        TrackerByteMessage: (0, codec_1.makeCodec)(registry, 'playertracker.TrackerByteMessage'),
    };
}
exports.makePlayertrackerCodecs = makePlayertrackerCodecs;
function createPlayerTrackerClient(rpc, codecs) {
    return {
        track: (request) => rpc.call((0, rpc_1.fullMethod)(exports.PLAYERTRACKER_SERVICE, 'Track'), codecs.TrackerByteMessage, codecs.TrackerByteMessage, request),
    };
}
exports.createPlayerTrackerClient = createPlayerTrackerClient;
//# sourceMappingURL=playertracker.js.map