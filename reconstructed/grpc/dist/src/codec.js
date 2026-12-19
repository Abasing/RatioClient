"use strict";
// Typed codec helpers over protobufjs runtime types.
//
// Each priority service module declares plain interfaces for its recovered
// messages and builds a Codec per message from the shared ProtoRegistry.
// Decoded values are plain objects: bytes fields are normalized to plain
// Uint8Array and unset proto3 optional fields decode to null (explicit
// presence semantics from the recovered definitions).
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
Object.defineProperty(exports, "__esModule", { value: true });
exports.makeCodec = void 0;
const protobuf = __importStar(require("protobufjs"));
/** Converts protobufjs runtime values (Buffer) to plain Uint8Array recursively. */
function normalizeBytes(value) {
    // Must run before the generic object branch: protobufjs returns plain
    // Uint8Array (not Buffer) for bytes fields decoded from the wire.
    if (value instanceof Uint8Array) {
        return Buffer.isBuffer(value) ? new Uint8Array(value) : value;
    }
    if (Array.isArray(value)) {
        return value.map(normalizeBytes);
    }
    if (value !== null && typeof value === 'object') {
        const out = {};
        for (const [key, item] of Object.entries(value)) {
            out[key] = normalizeBytes(item);
        }
        return out;
    }
    return value;
}
function makeCodec(registry, typeName) {
    const type = registry.lookupType(typeName);
    return {
        typeName,
        encode(value) {
            const error = type.verify(value);
            if (error !== null) {
                throw new Error(`cannot encode ${typeName}: ${error}`);
            }
            const writer = new protobuf.Writer();
            type.encode(value, writer);
            return writer.finish();
        },
        decode(bytes) {
            let object;
            try {
                const message = type.decode(bytes);
                object = type.toObject(message, { defaults: true, arrays: true });
            }
            catch (err) {
                // Surface the recovered type name with the failure instead of a bare
                // protobufjs RangeError ("index out of range") from deep call stacks.
                const reason = err instanceof Error ? err.message : String(err);
                throw new Error(`cannot decode ${typeName}: ${reason}`);
            }
            return normalizeBytes(object);
        },
    };
}
exports.makeCodec = makeCodec;
//# sourceMappingURL=codec.js.map