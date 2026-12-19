"use strict";
// Error-path tests: codec encode/decode failures with type context and
// caller-side propagation of transport failures.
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
const codec_1 = require("../src/codec");
const memory_1 = require("../src/transport/memory");
const rpc_1 = require("../src/transport/rpc");
const streams = __importStar(require("../src/services/streams"));
const registry = (0, loader_1.loadProtoRegistry)();
(0, node_test_1.default)('encode rejects values that fail the recovered field types', () => {
    const codec = (0, codec_1.makeCodec)(registry, 'auth.AuthByteMessage');
    strict_1.default.throws(() => codec.encode({ message: 42 }), /cannot encode auth.AuthByteMessage/);
});
(0, node_test_1.default)('decode of a truncated buffer fails with the recovered type name', () => {
    // Length prefix promises 5 payload bytes; only 1 follows.
    const codec = (0, codec_1.makeCodec)(registry, 'auth.AuthByteMessage');
    strict_1.default.throws(() => codec.decode(new Uint8Array([0x0a, 0x05, 0x61])), /cannot decode auth.AuthByteMessage/);
});
(0, node_test_1.default)('decode of invalid wire bytes fails with type context, not a raw range error', () => {
    const codec = (0, codec_1.makeCodec)(registry, 'streams.StreamsByteMessage');
    strict_1.default.throws(() => codec.decode(new Uint8Array([0xff, 0xff, 0xff])), /cannot decode streams.StreamsByteMessage/);
});
(0, node_test_1.default)('rpc caller propagates in-memory handler failures to the client call', async () => {
    const codecs = streams.makeStreamsCodecs(registry);
    const channel = new memory_1.InMemoryChannel({
        [(0, rpc_1.fullMethod)(streams.STREAMS_SERVICE, 'ClientStream')]: () => {
            throw new Error('handler boom');
        },
    });
    const client = streams.createStreamServiceClient((0, rpc_1.createRpcCaller)(channel), codecs);
    await channel.connect();
    await strict_1.default.rejects(() => client.clientStream({ message: new Uint8Array([0x01]) }), /handler boom/);
    await channel.close();
});
//# sourceMappingURL=errors.test.js.map