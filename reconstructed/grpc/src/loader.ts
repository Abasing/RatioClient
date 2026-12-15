// Loader for the recovered protobuf definitions.
//
// recovered/proto/*.proto are read-only recovered artifacts: serialized
// FileDescriptorProto blobs extracted from the 4.5.12 native modules by
// scripts/recover_protos.py. This module parses every file with protobufjs
// and records per-file results so a failing file is reported verbatim
// instead of aborting the remaining definitions.

import * as fs from 'fs';
import * as path from 'path';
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

// Field names are kept as recovered (snake_case) instead of protobufjs'
// default camelCase conversion, so wrapper interfaces match the .proto files.
const PARSE_OPTIONS: protobuf.IParseOptions = { keepCase: true };

/** Marker used to locate the repository's recovered/proto directory. */
const MARKER_FILE = 'versionservice.proto';

/**
 * Walks up from startDir until a directory containing recovered/proto is
 * found. Works for both the TS sources and the compiled dist/ layout.
 */
export function resolveProtoDir(startDir: string = __dirname): string {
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

/**
 * Parses every *.proto file in protoDir into one registry. A file that fails
 * to parse is recorded with its verbatim error and does not block the others.
 */
export function loadProtoRegistry(protoDir: string = resolveProtoDir()): ProtoRegistry {
  const root = new protobuf.Root();
  const results: ProtoFileResult[] = [];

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
      results.push({ file, package: parsed.package, parsed: true });
    } catch (err) {
      results.push({
        file,
        parsed: false,
        error: err instanceof Error ? err.message : String(err),
      });
    }
  }

  const failures = results.filter((result) => !result.parsed);

  return {
    results,
    failures,
    parsedCount: results.length - failures.length,
    root,
    lookupType: (fullName: string) => root.lookupType(fullName),
    lookupService: (fullName: string) => root.lookupService(fullName),
  };
}
