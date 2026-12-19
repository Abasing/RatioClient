"use strict";
// Round-trip tests for the services wrapped after the initial priority set:
// encode a representative message, decode it back, and assert deep equality.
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
const cosmetics = __importStar(require("../src/services/cosmetics"));
const crashreporter = __importStar(require("../src/services/crashreporter"));
const datapackservice = __importStar(require("../src/services/datapackservice"));
const gberrytest = __importStar(require("../src/services/gberrytest"));
const hypixel = __importStar(require("../src/services/hypixel"));
const modprofiles = __importStar(require("../src/services/modprofiles"));
const playertracker = __importStar(require("../src/services/playertracker"));
const register = __importStar(require("../src/services/register"));
const resourcepacks = __importStar(require("../src/services/resourcepacks"));
const store = __importStar(require("../src/services/store"));
const streams = __importStar(require("../src/services/streams"));
const registry = (0, loader_1.loadProtoRegistry)();
const co = cosmetics.makeCosmeticsCodecs(registry);
const cr = crashreporter.makeCrashreporterCodecs(registry);
const dp = datapackservice.makeDatapackserviceCodecs(registry);
const gb = gberrytest.makeGberrytestCodecs(registry);
const hp = hypixel.makeHypixelCodecs(registry);
const mp = modprofiles.makeModprofilesCodecs(registry);
const pt = playertracker.makePlayertrackerCodecs(registry);
const rg = register.makeRegisteringCodecs(registry);
const rp = resourcepacks.makeResourcepacksCodecs(registry);
const st = store.makeStoreCodecs(registry);
const sm = streams.makeStreamsCodecs(registry);
function utf8(text) {
    return new Uint8Array(Buffer.from(text, 'utf8'));
}
(0, node_test_1.default)('cosmetics: ByteMessage and bulk-string messages round-trip', () => {
    const payload = { message: utf8('cosmetic-enable-payload') };
    strict_1.default.deepEqual(co.CosmeticsByteMessage.decode(co.CosmeticsByteMessage.encode(payload)), payload);
    const bulk = { requests: 'cape=1,hat=2' };
    strict_1.default.deepEqual(co.HasCosmeticBulkRequest.decode(co.HasCosmeticBulkRequest.encode(bulk)), bulk);
    const bulkResponse = { responses: 'cape=true,hat=false' };
    strict_1.default.deepEqual(co.HasCosmeticBulkResponse.decode(co.HasCosmeticBulkResponse.encode(bulkResponse)), bulkResponse);
});
(0, node_test_1.default)('crashreporter: crash payload round-trip and empty response', () => {
    const crash = { message: utf8('crash-blob') };
    strict_1.default.deepEqual(cr.CrashMessage.decode(cr.CrashMessage.encode(crash)), crash);
    strict_1.default.deepEqual(cr.Empty.decode(cr.Empty.encode({})), {});
    strict_1.default.equal(cr.Empty.encode({}).length, 0);
});
(0, node_test_1.default)('datapackservice: ByteMessage round-trip', () => {
    const payload = { message: utf8('datapack-search-payload') };
    strict_1.default.deepEqual(dp.DataPackByteMessage.decode(dp.DataPackByteMessage.encode(payload)), payload);
});
(0, node_test_1.default)('gberrytest: empty request/response round-trip', () => {
    strict_1.default.deepEqual(gb.GberryTestMessage.decode(gb.GberryTestMessage.encode({})), {});
    strict_1.default.equal(gb.GberryTestMessage.encode({}).length, 0);
});
(0, node_test_1.default)('hypixel: message with recovered `bytes` field name round-trip', () => {
    const payload = { bytes: utf8('levelhead-payload') };
    strict_1.default.deepEqual(hp.HypixelMessage.decode(hp.HypixelMessage.encode(payload)), payload);
});
(0, node_test_1.default)('modprofileservice: request/response round-trip', () => {
    const request = { message: utf8('profile-payload') };
    strict_1.default.deepEqual(mp.ModProfileRequest.decode(mp.ModProfileRequest.encode(request)), request);
    const response = { message: utf8('profile-response-payload') };
    strict_1.default.deepEqual(mp.ModProfileResponse.decode(mp.ModProfileResponse.encode(response)), response);
});
(0, node_test_1.default)('playertracker: ByteMessage round-trip', () => {
    const payload = { message: utf8('tracker-payload') };
    strict_1.default.deepEqual(pt.TrackerByteMessage.decode(pt.TrackerByteMessage.encode(payload)), payload);
});
(0, node_test_1.default)('registering: ByteMessage round-trip', () => {
    const request = { message: utf8('register-payload') };
    strict_1.default.deepEqual(rg.RegisterRequest.decode(rg.RegisterRequest.encode(request)), request);
    const response = { message: utf8('register-response-payload') };
    strict_1.default.deepEqual(rg.RegisterResponse.decode(rg.RegisterResponse.encode(response)), response);
});
(0, node_test_1.default)('resourcepacks: ByteMessage round-trip', () => {
    const request = { message: utf8('resourcepack-payload') };
    strict_1.default.deepEqual(rp.ResourcePackRequest.decode(rp.ResourcePackRequest.encode(request)), request);
    const response = { message: utf8('resourcepack-response-payload') };
    strict_1.default.deepEqual(rp.ResourcePackResponse.decode(rp.ResourcePackResponse.encode(response)), response);
});
(0, node_test_1.default)('store: plaintext product request with repeated int32 round-trips', () => {
    const request = { uuid: 'player-uuid', store_id: [1, 2, 3] };
    strict_1.default.deepEqual(st.ProductsGetReq.decode(st.ProductsGetReq.encode(request)), request);
    const response = { json: '{"products":[]}' };
    strict_1.default.deepEqual(st.ProductsGetClientRes.decode(st.ProductsGetClientRes.encode(response)), response);
});
(0, node_test_1.default)('store: ranks ByteMessage round-trip', () => {
    const payload = { message: utf8('ranks-payload') };
    strict_1.default.deepEqual(st.StoreByteMessage.decode(st.StoreByteMessage.encode(payload)), payload);
});
(0, node_test_1.default)('streams: ByteMessage round-trip', () => {
    const payload = { message: utf8('streams-payload') };
    strict_1.default.deepEqual(sm.StreamsByteMessage.decode(sm.StreamsByteMessage.encode(payload)), payload);
});
//# sourceMappingURL=roundtrip-remaining.test.js.map