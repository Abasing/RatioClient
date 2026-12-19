"use strict";
// Registry-wide coverage tests.
//
// Complement the hand-written per-service tests with total coverage: every
// message type in the recovered definitions is dynamically round-tripped,
// and every RPC's request/response types must resolve. The recovered field
// inventory (bytes, string, int32, repeated int32) is fully handled by the
// representative builder; an unknown field type fails loudly instead of
// being skipped.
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
const protobuf = __importStar(require("protobufjs"));
const loader_1 = require("../src/loader");
const codec_1 = require("../src/codec");
const registry = (0, loader_1.loadProtoRegistry)();
function collectTypes(ns) {
    const types = [];
    for (const nested of ns.nestedArray) {
        if (nested instanceof protobuf.Type) {
            types.push(nested);
        }
        else if (nested instanceof protobuf.Namespace) {
            types.push(...collectTypes(nested));
        }
    }
    return types;
}
function collectServices(ns) {
    const services = [];
    for (const nested of ns.nestedArray) {
        if (nested instanceof protobuf.Service) {
            services.push(nested);
        }
        else if (nested instanceof protobuf.Namespace) {
            services.push(...collectServices(nested));
        }
    }
    return services;
}
function representativeValue(type) {
    const value = {};
    for (const field of type.fieldsArray) {
        if (field.repeated) {
            value[field.name] = [42, -7];
        }
        else if (field.type === 'bytes') {
            value[field.name] = new Uint8Array([0x13, 0x37]);
        }
        else if (field.type === 'string') {
            value[field.name] = `sample-${field.name}`;
        }
        else if (field.type === 'int32') {
            value[field.name] = 42;
        }
        else {
            throw new Error(`unhandled field type in coverage builder: ${type.fullName}.${field.name}: ${field.type}`);
        }
    }
    return value;
}
(0, node_test_1.default)('every message type in the recovered registry round-trips', () => {
    const types = collectTypes(registry.root);
    strict_1.default.equal(types.length, 40);
    const failures = [];
    for (const type of types) {
        try {
            const codec = (0, codec_1.makeCodec)(registry, type.fullName);
            const value = representativeValue(type);
            strict_1.default.deepEqual(codec.decode(codec.encode(value)), value, type.fullName);
        }
        catch (err) {
            failures.push(`${type.fullName}: ${err instanceof Error ? err.message : String(err)}`);
        }
    }
    strict_1.default.deepEqual(failures, []);
});
(0, node_test_1.default)('every RPC method resolves its request and response types', () => {
    const services = collectServices(registry.root);
    strict_1.default.equal(services.length, 19);
    const failures = [];
    let methods = 0;
    for (const service of services) {
        for (const methodName of Object.keys(service.methods)) {
            methods += 1;
            const method = service.methods[methodName];
            try {
                strict_1.default.ok(registry.root.lookupType(method.requestType) instanceof protobuf.Type);
                strict_1.default.ok(registry.root.lookupType(method.responseType) instanceof protobuf.Type);
            }
            catch (err) {
                failures.push(`${service.fullName}.${methodName}: ${err instanceof Error ? err.message : String(err)}`);
            }
        }
    }
    strict_1.default.equal(methods, 47);
    strict_1.default.deepEqual(failures, []);
});
//# sourceMappingURL=registry-coverage.test.js.map