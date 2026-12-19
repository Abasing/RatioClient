"use strict";
// Transport tests: the Channel interface with the in-memory implementation.
// No network is involved and no endpoints are modeled.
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
const memory_1 = require("../src/transport/memory");
const rpc_1 = require("../src/transport/rpc");
const mcauth = __importStar(require("../src/services/mcauth"));
const servermapping = __importStar(require("../src/services/servermapping"));
const versionservice = __importStar(require("../src/services/versionservice"));
const streams = __importStar(require("../src/services/streams"));
const store = __importStar(require("../src/services/store"));
const registry = (0, loader_1.loadProtoRegistry)();
function utf8(text) {
    return new Uint8Array(Buffer.from(text, 'utf8'));
}
(0, node_test_1.default)('InMemoryChannel rejects send before connect, unknown paths, and send after close', async () => {
    const channel = new memory_1.InMemoryChannel({});
    await strict_1.default.rejects(() => channel.send({ path: '/mcauth.MinecraftAuth/Auth', payload: new Uint8Array() }), /not connected/);
    await channel.connect();
    await strict_1.default.rejects(() => channel.send({ path: '/unknown.Service/Method', payload: new Uint8Array() }), /no in-memory handler registered for \/unknown.Service\/Method/);
    await channel.close();
    await strict_1.default.rejects(() => channel.send({ path: '/mcauth.MinecraftAuth/Auth', payload: new Uint8Array() }), /not connected/);
});
(0, node_test_1.default)('MinecraftAuth client round-trips through the in-memory channel', async () => {
    const codecs = mcauth.makeMcauthCodecs(registry);
    const channel = new memory_1.InMemoryChannel({
        [(0, rpc_1.fullMethod)(mcauth.MCAUTH_SERVICE, 'Auth')]: (request) => ({ payload: request.payload }),
    });
    const client = mcauth.createMinecraftAuthClient((0, rpc_1.createRpcCaller)(channel), codecs);
    await channel.connect();
    const response = await client.auth({ message: utf8('session-payload') });
    strict_1.default.deepEqual(response, { message: utf8('session-payload') });
    await channel.close();
});
(0, node_test_1.default)('ServerMappingService client decodes request and returns a typed response', async () => {
    const codecs = servermapping.makeServermappingCodecs(registry);
    const channel = new memory_1.InMemoryChannel({
        [(0, rpc_1.fullMethod)(servermapping.SERVERMAPPING_SERVICE, 'GetServerInfo')]: (request) => {
            const decoded = codecs.GetServerInfoRequest.decode(request.payload);
            if (decoded.ip !== 'mc.hypixel.net') {
                throw new Error(`unexpected request ip: ${decoded.ip}`);
            }
            return {
                payload: codecs.GetServerInfoResponse.encode({
                    server_id: 'server-abc',
                    server_name: 'Example Server',
                    server_icon_url: 'icon',
                }),
            };
        },
    });
    const client = servermapping.createServerMappingServiceClient((0, rpc_1.createRpcCaller)(channel), codecs);
    await channel.connect();
    const response = await client.getServerInfo({ ip: 'mc.hypixel.net' });
    strict_1.default.deepEqual(response, {
        server_id: 'server-abc',
        server_name: 'Example Server',
        server_icon_url: 'icon',
    });
    await channel.close();
});
(0, node_test_1.default)('MinecraftPatcherService client routes distinct update RPCs independently', async () => {
    const codecs = versionservice.makeVersionserviceCodecs(registry);
    const channel = new memory_1.InMemoryChannel({
        [(0, rpc_1.fullMethod)(versionservice.VERSIONSERVICE_SERVICE, 'CheckForUpdate')]: (request) => {
            const decoded = codecs.CheckForUpdateRequest.decode(request.payload);
            if (decoded.message === null) {
                throw new Error('unexpected empty request payload');
            }
            return {
                payload: codecs.CheckForUpdateResponse.encode({ message: utf8('update-available') }),
            };
        },
        [(0, rpc_1.fullMethod)(versionservice.VERSIONSERVICE_SERVICE, 'CheckForLauncherUpdate')]: () => {
            throw new Error('CheckForLauncherUpdate should not be called');
        },
    });
    const client = versionservice.createMinecraftPatcherServiceClient((0, rpc_1.createRpcCaller)(channel), codecs);
    await channel.connect();
    const request = { message: utf8('check-for-update-payload') };
    const response = await client.checkForUpdate(request);
    strict_1.default.deepEqual(response, { message: utf8('update-available') });
    await channel.close();
});
(0, node_test_1.default)('StreamService client round-trips through the in-memory channel', async () => {
    const codecs = streams.makeStreamsCodecs(registry);
    const channel = new memory_1.InMemoryChannel({
        [(0, rpc_1.fullMethod)(streams.STREAMS_SERVICE, 'ClientStream')]: (request) => ({ payload: request.payload }),
    });
    const client = streams.createStreamServiceClient((0, rpc_1.createRpcCaller)(channel), codecs);
    await channel.connect();
    const response = await client.clientStream({ message: utf8('streams-request') });
    strict_1.default.deepEqual(response, { message: utf8('streams-request') });
    await channel.close();
});
(0, node_test_1.default)('Products client encodes store ids and returns the catalog response', async () => {
    const codecs = store.makeStoreCodecs(registry);
    const channel = new memory_1.InMemoryChannel({
        [(0, rpc_1.fullMethod)(store.STORE_PRODUCTS_SERVICE, 'GetClient')]: (request) => {
            const decoded = codecs.ProductsGetReq.decode(request.payload);
            if (decoded.uuid !== 'player-uuid' || decoded.store_id === undefined) {
                throw new Error(`unexpected request: ${JSON.stringify(decoded)}`);
            }
            return {
                payload: codecs.ProductsGetClientRes.encode({ json: '{"products":[]}' }),
            };
        },
    });
    const client = store.createProductsClient((0, rpc_1.createRpcCaller)(channel), codecs);
    await channel.connect();
    const response = await client.getClient({ uuid: 'player-uuid', store_id: [1, 2] });
    strict_1.default.deepEqual(response, { json: '{"products":[]}' });
    await channel.close();
});
//# sourceMappingURL=transport.test.js.map