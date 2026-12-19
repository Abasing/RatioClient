"use strict";
// Loader failure-path coverage.
//
// The loader must record a broken .proto file with its verbatim error and
// still produce a working registry for the remaining files. Uses a synthetic
// proto directory; the real recovered files are read-only artifacts and stay
// untouched.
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
const fs = __importStar(require("fs"));
const os = __importStar(require("os"));
const path = __importStar(require("path"));
const loader_1 = require("../src/loader");
const codec_1 = require("../src/codec");
const VALID_PROTO = [
    'syntax = "proto3";',
    'package loaderfailuretest;',
    'message Sample {',
    '  optional bytes blob = 1;',
    '  repeated int32 nums = 2;',
    '}',
    '',
].join('\n');
const BROKEN_PROTO = [
    'syntax = "proto3";',
    'package loaderfailuretest;',
    'message Broken {',
    '  optional bytes = 1',
    '}',
    '',
].join('\n');
(0, node_test_1.default)('a broken proto file is reported verbatim without blocking the others', () => {
    const dir = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-grpc-loader-'));
    try {
        // Sorted order matters: the valid file sorts before the broken one.
        fs.writeFileSync(path.join(dir, 'aaa_valid.proto'), VALID_PROTO);
        fs.writeFileSync(path.join(dir, 'zzz_broken.proto'), BROKEN_PROTO);
        const registry = (0, loader_1.loadProtoRegistry)(dir);
        strict_1.default.equal(registry.results.length, 2);
        strict_1.default.equal(registry.parsedCount, 1);
        strict_1.default.equal(registry.failures.length, 1);
        const [valid, broken] = registry.results;
        strict_1.default.deepEqual({ file: valid.file, parsed: valid.parsed, package: valid.package }, { file: 'aaa_valid.proto', parsed: true, package: 'loaderfailuretest' });
        strict_1.default.equal(broken.file, 'zzz_broken.proto');
        strict_1.default.equal(broken.parsed, false);
        strict_1.default.equal(typeof broken.error, 'string');
        strict_1.default.ok((broken.error ?? '').length > 0, 'failure must carry a verbatim error message');
        strict_1.default.equal(valid.error, undefined);
    }
    finally {
        fs.rmSync(dir, { recursive: true, force: true });
    }
});
(0, node_test_1.default)('the surviving registry is fully usable including packed encoding', () => {
    const dir = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-grpc-loader-'));
    try {
        fs.writeFileSync(path.join(dir, 'aaa_valid.proto'), VALID_PROTO);
        fs.writeFileSync(path.join(dir, 'zzz_broken.proto'), BROKEN_PROTO);
        const registry = (0, loader_1.loadProtoRegistry)(dir);
        // Types from the parsed file resolve normally.
        const type = registry.lookupType('loaderfailuretest.Sample');
        const names = type.fieldsArray.map((field) => `${field.name}:${field.id}:${field.type}`);
        strict_1.default.deepEqual(names, ['blob:1:bytes', 'nums:2:int32']);
        strict_1.default.equal(type.fieldsArray[1].repeated, true);
        // The proto3 packed normalization (applied after the merge) reaches the
        // synthetic package too: canonical packed bytes, not one tag per element.
        const codec = (0, codec_1.makeCodec)(registry, 'loaderfailuretest.Sample');
        const encoded = codec.encode({ nums: [1, 2, 3] });
        strict_1.default.deepEqual(Array.from(encoded), [0x12, 0x03, 0x01, 0x02, 0x03]);
    }
    finally {
        fs.rmSync(dir, { recursive: true, force: true });
    }
});
(0, node_test_1.default)('resolveProtoDir throws a clear error when no recovered/proto exists above', () => {
    const dir = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-grpc-nowhere-'));
    try {
        strict_1.default.throws(() => (0, loader_1.resolveProtoDir)(dir), /could not locate recovered\/proto above/);
    }
    finally {
        fs.rmSync(dir, { recursive: true, force: true });
    }
});
//# sourceMappingURL=loader-failures.test.js.map