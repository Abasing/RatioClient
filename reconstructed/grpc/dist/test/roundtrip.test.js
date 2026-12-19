"use strict";
// Round-trip tests: encode a representative message for each priority
// service, decode it back, and assert deep equality. This proves the
// recovered definitions parse and are usable.
//
// No captured wire bytes exist in the repository (see README), so every
// expected value here is derived from the recovered definitions themselves.
var __createBinding = (this && this.__createBinding) || (Object.create ? (function(o, m, k, k2) {
    if (k2 === undefined) k2 = k;
    var desc = Object.getOwnPropertyDescriptor(m, k);
    if (!desc || ("get" in desc ? !m.__esModule : desc.writable || desc.configurable)) {
      desc = { enumerable: true, get: function() { return m[k]; } };
    }
    Object.defineProperty(o, k2, desc);
}) : (function(o, m, k, k2) {
    if (k2 === undefined) k2 = k;
    o[k2] = m[k];
}));
var __setModuleDefault = (this && this.__setModuleDefault) || (Object.create ? (function(o, v) {
    Object.defineProperty(o, "default", { enumerable: true, value: v });
}) : function(o, v) {
    o["default"] = v;
});
var __importStar = (this && this.__importStar) || function (mod) {
    if (mod && mod.__esModule) return mod;
    var result = {};
    if (mod != null) for (var k in mod) if (k !== "default" && Object.prototype.hasOwnProperty.call(mod, k)) __createBinding(result, mod, k);
    __setModuleDefault(result, mod);
    return result;
};
var __importDefault = (this && this.__importDefault) || function (mod) {
    return (mod && mod.__esModule) ? mod : { "default": mod };
};
Object.defineProperty(exports, "__esModule", { value: true });
const node_test_1 = __importDefault(require("node:test"));
const strict_1 = __importDefault(require("node:assert/strict"));
const loader_1 = require("../src/loader");
const versionservice = __importStar(require("../src/services/versionservice"));
const mcauth = __importStar(require("../src/services/mcauth"));
const servermapping = __importStar(require("../src/services/servermapping"));
const clientservice = __importStar(require("../src/services/clientservice"));
const communicator = __importStar(require("../src/services/clientcommunicatorstream"));
const auth = __importStar(require("../src/services/auth"));
const menuservice = __importStar(require("../src/services/menuservice"));
const registry = (0, loader_1.loadProtoRegistry)();
const vs = versionservice.makeVersionserviceCodecs(registry);
const mc = mcauth.makeMcauthCodecs(registry);
const sm = servermapping.makeServermappingCodecs(registry);
const cs = clientservice.makeClientserviceCodecs(registry);
const cm = communicator.makeClientcommunicatorstreamCodecs(registry);
const au = auth.makeAuthCodecs(registry);
const ms = menuservice.makeMenuserviceCodecs(registry);
function utf8(text) {
    return new Uint8Array(Buffer.from(text, 'utf8'));
}
(0, node_test_1.default)('versionservice: ByteMessage request/response round-trip', () => {
    const request = { message: utf8('check-for-update-payload') };
    strict_1.default.deepEqual(vs.CheckForUpdateRequest.decode(vs.CheckForUpdateRequest.encode(request)), request);
    strict_1.default.deepEqual(vs.CheckForUpdateResponse.decode(vs.CheckForUpdateResponse.encode(request)), request);
});
(0, node_test_1.default)('versionservice: FileHashInfo request/response round-trip', () => {
    const request = { message: utf8('file-hash-payload') };
    strict_1.default.deepEqual(vs.FileHashInfoRequest.decode(vs.FileHashInfoRequest.encode(request)), request);
    strict_1.default.deepEqual(vs.FileHashInfoResponse.decode(vs.FileHashInfoResponse.encode(request)), request);
});
(0, node_test_1.default)('versionservice: versioned messages round-trip, including negative int32', () => {
    const getVersions = { version: 12, message: utf8('mc-versions-payload') };
    strict_1.default.deepEqual(vs.GetMinecraftClientVersionsRequest.decode(vs.GetMinecraftClientVersionsRequest.encode(getVersions)), getVersions);
    const update = { version: 4, message: utf8('update-payload') };
    strict_1.default.deepEqual(vs.UpdateRequest.decode(vs.UpdateRequest.encode(update)), update);
    strict_1.default.deepEqual(vs.UpdateResponse.decode(vs.UpdateResponse.encode(update)), update);
    const negative = { version: -1, message: utf8('analytics-payload') };
    strict_1.default.deepEqual(vs.AnalyticsRequest.decode(vs.AnalyticsRequest.encode(negative)), negative);
    strict_1.default.deepEqual(vs.AnalyticsResponse.decode(vs.AnalyticsResponse.encode(negative)), negative);
});
(0, node_test_1.default)('mcauth: Start/Auth ByteMessage round-trip', () => {
    const request = { message: utf8('mcauth-session-payload') };
    strict_1.default.deepEqual(mc.AuthRequest.decode(mc.AuthRequest.encode(request)), request);
    const response = { message: utf8('mcauth-token-payload') };
    strict_1.default.deepEqual(mc.AuthResponse.decode(mc.AuthResponse.encode(response)), response);
});
(0, node_test_1.default)('servermapping: plaintext fields round-trip', () => {
    const request = { ip: 'mc.hypixel.net' };
    strict_1.default.deepEqual(sm.GetServerInfoRequest.decode(sm.GetServerInfoRequest.encode(request)), request);
    const response = {
        server_id: 'server-abc',
        server_name: 'Example Server',
        server_icon_url: 'icon',
    };
    strict_1.default.deepEqual(sm.GetServerInfoResponse.decode(sm.GetServerInfoResponse.encode(response)), response);
});
(0, node_test_1.default)('clientservice: status, byte message and Empty round-trip', () => {
    const status = { message: utf8('player-status-payload') };
    strict_1.default.deepEqual(cs.ClientPlayerStatus.decode(cs.ClientPlayerStatus.encode(status)), status);
    const byteMessage = { message: utf8('perms-payload') };
    strict_1.default.deepEqual(cs.ClientServiceByteMessage.decode(cs.ClientServiceByteMessage.encode(byteMessage)), byteMessage);
    // Empty messages encode to zero-length wire bytes.
    strict_1.default.deepEqual(cs.Empty.decode(cs.Empty.encode({})), {});
    strict_1.default.equal(cs.Empty.encode({}).length, 0);
});
(0, node_test_1.default)('clientcommunicatorstream: command round-trip', () => {
    const request = { command: utf8('command-payload') };
    strict_1.default.deepEqual(cm.CommunicationRequest.decode(cm.CommunicationRequest.encode(request)), request);
    const response = { command: utf8('response-payload') };
    strict_1.default.deepEqual(cm.CommunicationResponse.decode(cm.CommunicationResponse.encode(response)), response);
});
(0, node_test_1.default)('auth: ByteMessage round-trip', () => {
    const payload = { message: utf8('encrypted-jwt-payload') };
    strict_1.default.deepEqual(au.AuthByteMessage.decode(au.AuthByteMessage.encode(payload)), payload);
});
(0, node_test_1.default)('menuservice: empty request and JSON response round-trip', () => {
    strict_1.default.deepEqual(ms.FetchMenuOptionsRequest.decode(ms.FetchMenuOptionsRequest.encode({})), {});
    strict_1.default.equal(ms.FetchMenuOptionsRequest.encode({}).length, 0);
    const response = { json: '{"layout":"main_menu"}' };
    strict_1.default.deepEqual(ms.FetchMenuOptionsResponse.decode(ms.FetchMenuOptionsResponse.encode(response)), response);
});
(0, node_test_1.default)('unset proto3 optional fields are omitted in decode output (explicit presence)', () => {
    // Encode skips unset optional fields; decode omits them (undefined) because
    // protobufjs represents proto3 optional presence via synthetic oneofs.
    const decoded = vs.GetMinecraftClientVersionsRequest.decode(vs.GetMinecraftClientVersionsRequest.encode({ version: 3 }));
    strict_1.default.equal(decoded.version, 3);
    strict_1.default.equal(decoded.message, undefined);
});
(0, node_test_1.default)('encode rejects values that do not match the recovered schema', () => {
    strict_1.default.throws(() => vs.GetMinecraftClientVersionsRequest.encode({ version: 'not-a-number' }), /cannot encode versionservice.GetMinecraftClientVersionsRequest/);
});
//# sourceMappingURL=roundtrip.test.js.map