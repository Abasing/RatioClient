"use strict";
// Loader for the recovered protobuf definitions.
//
// recovered/proto/*.proto are read-only recovered artifacts: serialized
// FileDescriptorProto blobs extracted from the 4.5.12 native modules by
// scripts/recover_protos.py. This module parses every file with protobufjs
// and records per-file results so a failing file is reported verbatim
// instead of aborting the remaining definitions.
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
exports.loadProtoRegistry = exports.resolveProtoDir = void 0;
const fs = __importStar(require("fs"));
const path = __importStar(require("path"));
const protobuf = __importStar(require("protobufjs"));
// Field names are kept as recovered (snake_case) instead of protobufjs'
// default camelCase conversion, so wrapper interfaces match the .proto files.
const PARSE_OPTIONS = { keepCase: true };
// Field types that pack for repeated fields under proto3 defaults. Mirrors
// protobufjs' types.packed table; repeated enum fields would need a
// resolved-type check but no recovered file declares one.
const PACKABLE_FIELD_TYPES = new Set([
    'double',
    'float',
    'int32',
    'uint32',
    'sint32',
    'fixed32',
    'sfixed32',
    'int64',
    'uint64',
    'sint64',
    'fixed64',
    'sfixed64',
    'bool',
]);
function fieldFeatures(field) {
    return field._features;
}
/**
 * Applies the proto3 implicit packed encoding to repeated numeric fields.
 *
 * The recovered files carry no packed option, and proto3 packs repeated
 * numerics by default. protobufjs derives that default from each file's
 * syntax, which the per-file JSON merge drops, so merged fields would
 * otherwise resolve with expanded (unpacked) encoding and the encoder would
 * emit one tag per element instead of the canonical packed form.
 *
 * Field#resolve replaces the _features object, so the flag is written into
 * each field's live features only after resolving its type: PACKED unless the
 * field declares [packed = false] explicitly. Decoders accept both wire forms
 * either way, so reading legacy unpacked data stays interoperable.
 */
function normalizeProto3PackedEncoding(root, proto3Packages) {
    const visit = (namespace) => {
        for (const nested of namespace.nestedArray) {
            if (nested instanceof protobuf.Type) {
                nested.resolve();
                // Package-level proto3 semantics apply to nested types too. The
                // merged root contributes an empty path segment to fullName (".pkg.
                // Type"), so the leading dot is stripped before deriving the package.
                const fullName = nested.fullName.replace(/^\./, '');
                const firstDot = fullName.indexOf('.');
                const pkg = firstDot === -1 ? '' : fullName.slice(0, firstDot);
                if (proto3Packages.has(pkg)) {
                    for (const field of nested.fieldsArray) {
                        if (!field.repeated || !PACKABLE_FIELD_TYPES.has(field.type)) {
                            continue;
                        }
                        const explicit = field.options ? field.options.packed : undefined;
                        fieldFeatures(field).repeated_field_encoding =
                            explicit === false ? 'EXPANDED' : 'PACKED';
                    }
                }
            }
            if (nested instanceof protobuf.Namespace) {
                visit(nested);
            }
        }
    };
    visit(root);
}
/** Marker used to locate the repository's recovered/proto directory. */
const MARKER_FILE = 'versionservice.proto';
/**
 * Walks up from startDir until a directory containing recovered/proto is
 * found. Works for both the TS sources and the compiled dist/ layout.
 */
function resolveProtoDir(startDir = __dirname) {
    let dir = path.resolve(startDir);
    for (;;) {
        const candidate = path.join(dir, 'recovered', 'proto');
        if (fs.existsSync(path.join(candidate, MARKER_FILE))) {
            return candidate;
        }
        const parent = path.dirname(dir);
        if (parent === dir) {
            throw new Error(`could not locate recovered/proto above ${startDir}`);
        }
        dir = parent;
    }
}
exports.resolveProtoDir = resolveProtoDir;
/**
 * Parses every *.proto file in protoDir into one registry. A file that fails
 * to parse is recorded with its verbatim error and does not block the others.
 */
function loadProtoRegistry(protoDir = resolveProtoDir()) {
    const root = new protobuf.Root();
    const results = [];
    // Packages declared by files with "syntax = "proto3"; drives the packed
    // encoding normalization after the merge.
    const proto3Packages = new Set();
    const files = fs
        .readdirSync(protoDir)
        .filter((name) => name.endsWith('.proto'))
        .sort();
    for (const file of files) {
        try {
            const source = fs.readFileSync(path.join(protoDir, file), 'utf8');
            const parsed = protobuf.parse(source, PARSE_OPTIONS);
            const json = parsed.root.toJSON();
            root.addJSON(json.nested ?? {});
            if (/^\s*syntax\s*=\s*"proto3"\s*;/m.test(source)) {
                proto3Packages.add(parsed.package ?? '');
            }
            results.push({ file, package: parsed.package, parsed: true });
        }
        catch (err) {
            results.push({
                file,
                parsed: false,
                error: err instanceof Error ? err.message : String(err),
            });
        }
    }
    normalizeProto3PackedEncoding(root, proto3Packages);
    const failures = results.filter((result) => !result.parsed);
    return {
        results,
        failures,
        parsedCount: results.length - failures.length,
        root,
        lookupType: (fullName) => root.lookupType(fullName),
        lookupService: (fullName) => root.lookupService(fullName),
    };
}
exports.loadProtoRegistry = loadProtoRegistry;
//# sourceMappingURL=loader.js.map