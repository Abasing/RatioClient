"use strict";
// Wire conformance tests: canonical proto3 golden bytes computed by hand from
// the recovered field numbers, wire types and varint rules.
//
// These are NOT captured traffic (none exists in the repository). They pin the
// encoder to spec-canonical proto3 bytes so that any standard proto3 peer,
// including the original 4.5.12 native runtime, reads our output unchanged,
// and they prove our decoder accepts both the canonical packed form and the
// legacy expanded (unpacked) form for repeated fields.
var __importDefault = (this && this.__importDefault) || function (mod) {
    return (mod && mod.__esModule) ? mod : { "default": mod };
};
Object.defineProperty(exports, "__esModule", { value: true });
const node_test_1 = __importDefault(require("node:test"));
const strict_1 = __importDefault(require("node:assert/strict"));
const loader_1 = require("../src/loader");
const codec_1 = require("../src/codec");
const registry = (0, loader_1.loadProtoRegistry)();
const hex = (bytes) => Array.from(bytes).map((b) => b.toString(16).padStart(2, '0'));
(0, node_test_1.default)('StreamsByteMessage bytes field 1 emits tag 0x0A with length prefix', () => {
    const codec = (0, codec_1.makeCodec)(registry, 'streams.StreamsByteMessage');
    const encoded = codec.encode({ message: new Uint8Array([0xde, 0xad]) });
    strict_1.default.deepEqual(hex(encoded), ['0a', '02', 'de', 'ad']);
    const decoded = codec.decode(encoded);
    strict_1.default.ok(decoded.message instanceof Uint8Array);
    strict_1.default.deepEqual(Array.from(decoded.message), [0xde, 0xad]);
});
(0, node_test_1.default)('StreamsByteMessage without the optional field encodes empty', () => {
    const codec = (0, codec_1.makeCodec)(registry, 'streams.StreamsByteMessage');
    strict_1.default.deepEqual(hex(codec.encode({})), []);
    // Proto3 optional presence: unset decodes to undefined, not a default 0.
    const decoded = codec.decode(new Uint8Array([]));
    strict_1.default.strictEqual(decoded.message, undefined);
});
(0, node_test_1.default)('int32 golden decode: positive and 10-byte negative varints', () => {
    const codec = (0, codec_1.makeCodec)(registry, 'versionservice.GetMinecraftClientVersionsRequest');
    strict_1.default.strictEqual(codec.decode(new Uint8Array([0x08, 0x07])).version, 7);
    strict_1.default.strictEqual(codec.decode(new Uint8Array([0x08, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0x01])).version, -1);
});
(0, node_test_1.default)('ProductsGetReq emits the canonical packed multi-field byte sequence', () => {
    // uuid = "abc" (field 1, length-delimited) + store_id = [1, 300] packed
    // (field 2, wire type 2, payload 0x01 0xac 0x02 where 300 = 0b101101100).
    const codec = (0, codec_1.makeCodec)(registry, 'store.ProductsGetReq');
    const encoded = codec.encode({ uuid: 'abc', store_id: [1, 300] });
    strict_1.default.deepEqual(hex(encoded), [
        '0a',
        '03',
        '61',
        '62',
        '63',
        '12',
        '03',
        '01',
        'ac',
        '02',
    ]);
});
(0, node_test_1.default)('ProductsGetReq still decodes the legacy expanded (unpacked) wire form', () => {
    // Same logical values as above, one 0x10-tagged varint per element. Standard
    // proto3 parsers accept both encodings; interoperability requires exactly
    // that on the decode side.
    const codec = (0, codec_1.makeCodec)(registry, 'store.ProductsGetReq');
    const decoded = codec.decode(new Uint8Array([0x0a, 0x03, 0x61, 0x62, 0x63, 0x10, 0x01, 0x10, 0xac, 0x02]));
    strict_1.default.strictEqual(decoded.uuid, 'abc');
    strict_1.default.deepEqual(decoded.store_id, [1, 300]);
});
(0, node_test_1.default)('repeated element order is preserved, not reordered or deduplicated', () => {
    const codec = (0, codec_1.makeCodec)(registry, 'store.ProductsGetReq');
    const encoded = codec.encode({ store_id: [300, 1] });
    strict_1.default.deepEqual(hex(encoded), ['12', '03', 'ac', '02', '01']);
});
(0, node_test_1.default)('absent repeated field decodes to an empty array (defaults + arrays)', () => {
    const codec = (0, codec_1.makeCodec)(registry, 'store.ProductsGetReq');
    const decoded = codec.decode(new Uint8Array([]));
    strict_1.default.strictEqual(decoded.uuid, undefined);
    strict_1.default.deepEqual(decoded.store_id, []);
});
(0, node_test_1.default)('string fields length-prefix utf-8 byte counts, not character counts', () => {
    // "版本" is two code points but six UTF-8 bytes.
    const codec = (0, codec_1.makeCodec)(registry, 'store.ProductsGetClientRes');
    const encoded = codec.encode({ json: '版本' });
    strict_1.default.deepEqual(hex(encoded), ['0a', '06', 'e7', '89', '88', 'e6', '9c', 'ac']);
});
//# sourceMappingURL=wire-conformance.test.js.map