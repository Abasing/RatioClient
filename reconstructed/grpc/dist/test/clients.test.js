"use strict";
// Tests for the all-clients factory: every recovered service is bound to one
// Channel and routes through the shared RpcCaller.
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
const clients_1 = require("../src/clients");
const rpc_1 = require("../src/transport/rpc");
const streams = __importStar(require("../src/services/streams"));
const menuservice = __importStar(require("../src/services/menuservice"));
const registry = (0, loader_1.loadProtoRegistry)();
(0, node_test_1.default)('createAllClients binds all 19 recovered service clients', () => {
    const channel = new memory_1.InMemoryChannel({});
    const clients = (0, clients_1.createAllClients)(channel, registry);
    strict_1.default.deepEqual(Object.keys(clients).sort(), [
        'auth',
        'clientcommunicatorstream',
        'clientservice',
        'cosmetics',
        'crashreporter',
        'datapackservice',
        'gberrytest',
        'hypixel',
        'mcauth',
        'menuservice',
        'modprofiles',
        'playertracker',
        'products',
        'ranks',
        'register',
        'resourcepacks',
        'servermapping',
        'streams',
        'versionservice',
    ]);
});
(0, node_test_1.default)('clients created by the factory route calls through the shared channel', async () => {
    const codecs = streams.makeStreamsCodecs(registry);
    const menuCodecs = menuservice.makeMenuserviceCodecs(registry);
    const channel = new memory_1.InMemoryChannel({
        [(0, rpc_1.fullMethod)(streams.STREAMS_SERVICE, 'ClientStream')]: (request) => {
            const decoded = codecs.StreamsByteMessage.decode(request.payload);
            if (decoded.message === undefined) {
                throw new Error('unexpected empty streams payload');
            }
            return { payload: request.payload };
        },
        [(0, rpc_1.fullMethod)(menuservice.MENUSERVICE_SERVICE, 'FetchMenuOptions')]: () => ({
            payload: menuCodecs.FetchMenuOptionsResponse.encode({ json: '{"menu":[]}' }),
        }),
    });
    const clients = (0, clients_1.createAllClients)(channel, registry);
    await channel.connect();
    const streamsResponse = await clients.streams.clientStream({
        message: new Uint8Array([0xaa, 0xbb]),
    });
    strict_1.default.deepEqual(streamsResponse, { message: new Uint8Array([0xaa, 0xbb]) });
    const menuResponse = await clients.menuservice.fetchMenuOptions({});
    strict_1.default.deepEqual(menuResponse, { json: '{"menu":[]}' });
    await channel.close();
});
//# sourceMappingURL=clients.test.js.map