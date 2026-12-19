import * as protobuf from 'protobufjs';
export interface ProtoFileResult {
    /** File name relative to the proto directory, e.g. "auth.proto". */
    file: string;
    /** Protobuf package declared in the file, when parsed. */
    package?: string;
    /** True when protobufjs parsed the file without error. */
    parsed: boolean;
    /** Verbatim protobufjs error message when parsed is false. */
    error?: string;
}
export interface ProtoRegistry {
    /** One result per .proto file found in the proto directory, sorted by name. */
    results: ProtoFileResult[];
    /** Subset of results with parsed === false. */
    failures: ProtoFileResult[];
    parsedCount: number;
    /** Combined root with every parsed file's definitions. */
    root: protobuf.Root;
    /** Resolves a fully qualified message or enum name, e.g. "mcauth.AuthRequest". */
    lookupType(fullName: string): protobuf.Type;
    /** Resolves a fully qualified service name, e.g. "mcauth.MinecraftAuth". */
    lookupService(fullName: string): protobuf.Service;
}
/**
 * Walks up from startDir until a directory containing recovered/proto is
 * found. Works for both the TS sources and the compiled dist/ layout.
 */
export declare function resolveProtoDir(startDir?: string): string;
/**
 * Parses every *.proto file in protoDir into one registry. A file that fails
 * to parse is recorded with its verbatim error and does not block the others.
 */
export declare function loadProtoRegistry(protoDir?: string): ProtoRegistry;
