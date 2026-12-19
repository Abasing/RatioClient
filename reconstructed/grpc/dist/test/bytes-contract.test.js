"use strict";
// Bytes-field runtime contract.
//
// The codec documents that bytes fields decode to plain Uint8Array values
// (never Buffer) so consumers can rely on the runtime shape across Node and
// browser contexts. These tests pin that contract on a recovered message
// instead of a synthetic one.
var __importDefault = (this && this.__importDefault) || function (mod) {
    return (mod && mod.__esModule) ? mod : { "default": mod };
};
Object.defineProperty(exports, "__esModule", { value: true });
const node_test_1 = __importDefault(require("node:test"));
const strict_1 = __importDefault(require("node:assert/strict"));
const loader_1 = require("../src/loader");
const codec_1 = require("../src/codec");
const registry = (0, loader_1.loadProtoRegistry)();
(0, node_test_1.default)('decoded bytes fields are plain Uint8Array, never Buffer', () => {
    // auth.AuthByteMessage { optional bytes message = 1 }
    const codec = (0, codec_1.makeCodec)(registry, 'auth.AuthByteMessage');
    const payload = [0x01, 0x02, 0xfe, 0x00, 0xff];
    const encoded = codec.encode({ message: new Uint8Array(payload) });
    const decoded = codec.decode(encoded);
    strict_1.default.ok(decoded.message instanceof Uint8Array);
    strict_1.default.equal(Buffer.isBuffer(decoded.message), false);
    strict_1.default.deepEqual(Array.from(decoded.message ?? []), payload);
});
(0, node_test_1.default)('encode accepts Buffer values interchangeably with Uint8Array', () => {
    const codec = (0, codec_1.makeCodec)(registry, 'auth.AuthByteMessage');
    const bytes = [0xde, 0xad, 0xbe, 0xef];
    const fromBuffer = codec.encode({ message: Buffer.from(bytes) });
    const fromBytes = codec.encode({ message: new Uint8Array(bytes) });
    strict_1.default.deepEqual(Array.from(fromBuffer), [0x0a, bytes.length, ...bytes]);
    strict_1.default.deepEqual(Array.from(fromBuffer), Array.from(fromBytes));
});
(0, node_test_1.default)('bytes normalization does not mangle string, int32, or repeated fields', () => {
    // store.ProductsGetReq { optional string uuid = 1; repeated int32 store_id = 2 }
    // The normalizer walks decoded values recursively, so this pins the exact
    // runtime type of every field kind the recovered corpus contains: string
    // stays string, repeated int32 stays number[], bytes stays plain Uint8Array.
    const type = registry.lookupType('store.ProductsGetReq');
    const codec = (0, codec_1.makeCodec)(registry, 'store.ProductsGetReq');
    const decoded = codec.decode(codec.encode({ uuid: '550e8400-e29b', store_id: [1, 2, 3] }));
    strict_1.default.equal(typeof decoded.uuid, 'string');
    strict_1.default.equal(decoded.uuid, '550e8400-e29b');
    strict_1.default.ok(Array.isArray(decoded.store_id));
    strict_1.default.deepEqual(decoded.store_id, [1, 2, 3]);
    strict_1.default.ok(decoded.store_id?.every((n) => typeof n === 'number'));
    // Cross-check the recovered field inventory the contract is pinned on.
    const kinds = type.fieldsArray.map((field) => `${field.name}:${field.type}:${field.repeated}`);
    strict_1.default.deepEqual(kinds, ['uuid:string:false', 'store_id:int32:true']);
});
//# sourceMappingURL=bytes-contract.test.js.map