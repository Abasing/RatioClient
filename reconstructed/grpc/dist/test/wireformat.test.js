"use strict";
// Wire-format structural assertions.
//
// These check that encoding produces the protobuf wire bytes implied by the
// recovered field numbers and wire types (tag = (field_number << 3) | wire_type).
// They are NOT captured traffic: no wire bytes exist anywhere in the
// repository, so there are no captured-byte fixture tests. See README.md.
var __importDefault = (this && this.__importDefault) || function (mod) {
    return (mod && mod.__esModule) ? mod : { "default": mod };
};
Object.defineProperty(exports, "__esModule", { value: true });
const node_test_1 = __importDefault(require("node:test"));
const strict_1 = __importDefault(require("node:assert/strict"));
const loader_1 = require("../src/loader");
const codec_1 = require("../src/codec");
const registry = (0, loader_1.loadProtoRegistry)();
(0, node_test_1.default)('bytes field 1 encodes as tag 0x0A with length prefix', () => {
    // auth.AuthByteMessage { optional bytes message = 1 }
    const codec = (0, codec_1.makeCodec)(registry, 'auth.AuthByteMessage');
    const encoded = codec.encode({ message: new Uint8Array([0xaa, 0xbb]) });
    strict_1.default.deepEqual(Array.from(encoded), [0x0a, 0x02, 0xaa, 0xbb]);
});
(0, node_test_1.default)('explicitly set empty bytes are written with zero length (presence)', () => {
    const codec = (0, codec_1.makeCodec)(registry, 'mcauth.AuthRequest');
    const encoded = codec.encode({ message: new Uint8Array(0) });
    strict_1.default.deepEqual(Array.from(encoded), [0x0a, 0x00]);
});
(0, node_test_1.default)('int32 field 1 encodes as tag 0x08 followed by a varint', () => {
    // versionservice.GetMinecraftClientVersionsRequest { optional int32 version = 1 }
    const codec = (0, codec_1.makeCodec)(registry, 'versionservice.GetMinecraftClientVersionsRequest');
    const encoded = codec.encode({ version: 7 });
    strict_1.default.deepEqual(Array.from(encoded), [0x08, 0x07]);
    // Proto3 optional with explicit presence: zero is still written.
    const zero = codec.encode({ version: 0 });
    strict_1.default.deepEqual(Array.from(zero), [0x08, 0x00]);
});
(0, node_test_1.default)('negative int32 encodes as a 10-byte two-complement varint', () => {
    const codec = (0, codec_1.makeCodec)(registry, 'versionservice.GetMinecraftClientVersionsRequest');
    const encoded = codec.encode({ version: -1 });
    strict_1.default.deepEqual(Array.from(encoded), [0x08, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0x01]);
});
(0, node_test_1.default)('string field 1 encodes as tag 0x0A with utf-8 length prefix', () => {
    // servermapping.GetServerInfoRequest { optional string ip = 1 }
    const codec = (0, codec_1.makeCodec)(registry, 'servermapping.GetServerInfoRequest');
    const encoded = codec.encode({ ip: '1.2.3.4' });
    const ascii = '1.2.3.4'.split('').map((c) => c.charCodeAt(0));
    strict_1.default.deepEqual(Array.from(encoded), [0x0a, 0x07, ...ascii]);
});
(0, node_test_1.default)('encoding is stable across a decode/encode cycle', () => {
    const codec = (0, codec_1.makeCodec)(registry, 'clientservice.ClientServiceByteMessage');
    const payload = new Uint8Array([0x01, 0x02, 0x03, 0xff]);
    const first = codec.encode({ message: payload });
    const second = codec.encode(codec.decode(first));
    strict_1.default.deepEqual(Array.from(second), Array.from(first));
});
(0, node_test_1.default)('repeated int32 field 2 encodes packed per proto3 defaults', () => {
    // store.ProductsGetReq { optional string uuid = 1; repeated int32 store_id = 2 }
    // proto3 packs repeated numerics: one 0x12-tagged length-prefixed run of
    // varints. The loader normalizes this explicitly; see wire-conformance tests.
    const codec = (0, codec_1.makeCodec)(registry, 'store.ProductsGetReq');
    const encoded = codec.encode({ uuid: 'u', store_id: [1, 2] });
    strict_1.default.deepEqual(Array.from(encoded), [0x0a, 0x01, 0x75, 0x12, 0x02, 0x01, 0x02]);
});
//# sourceMappingURL=wireformat.test.js.map