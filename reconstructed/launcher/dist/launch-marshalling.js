"use strict";
// Argument validation for the recovered launchApp wire shapes, applied in the
// main process after the preload's null+index callback rehydration and before
// a call crosses the child RPC boundary (NativeClient.call -> forked native
// host, see src/native-client.ts; PROGRESS.md "Next" item 2).
//
// Rules enforced here:
// - A method with a recovered shape must receive exactly the recovered
//   argument count, order and types; violations are rejected with an explicit
//   error naming the argument and the recovered evidence. No value is coerced
//   or guessed: the renderer producers already apply their own fallbacks
//   before the wire (verified per call site below).
// - A method without a recovered shape is forwarded unchanged. The launchApp
//   Proxy surface has more members than the shapes recovered so far
//   (src/native-bridge.ts, reconstructed/native-core/src/registry.ts), and
//   the recovered main-process contract is a verbatim pass-through.
//
// Evidence (module + offset in app/static/js/main.a563641a.js unless noted):
// - launchClient (module 73952, offset 1644720): 8 arguments — version ?? "",
//   optifine (nullish -> false), betaJar, testJar, blcVersionNumber ?? BLC4
//   (module 10194 enum {BLC2:2, BLC3:3, BLC4:4}), progress ?? noop,
//   callback ?? noop (functions, never null on the wire), quickLaunchServer ?? "".
// - setAdditionalArgs, four call sites: module 80434 (offset 6155, startup
//   push), module 89219 oe (offset 1692703, settings screen) and two
//   launch-time pushes (~1936841, ~1972737). 12 arguments in every site:
//   heap `-Xmx${memory}M` when client_memory is truthy else "" (digits-only:
//   the settings screen rejects non-integer memory, module 89219 ie);
//   resolution width/height numbers at three sites but forwarded raw from
//   jsonStorage (number | null | undefined) at ~1936841 — that site applies
//   no ?? fallback; show_servers/offline_mode/show_blc_in_discord/
//   enable_garbage_collector nullish -> true, debug_mode/backup_java
//   nullish -> false (always boolean on the wire); blc/mc log retention
//   ?? "forever" (string); download limit 1024 * (client_background_download_
//   speed ?? 100) (number).
// - setJavaDir (module 80434; settings screen module 89219 re): (path,
//   result) — string + function; result codes 0/-1/-2/-3/-4.
// - getJavaDir (module 44743 settings bootstrap, offset 2058107): zero
//   arguments, awaited string result.
// - setMinecraftDir (module 80434; settings screen): (path) — single string.
// - getMinecraftDir (module 44743 bootstrap plus the server-list and
//   single-player call sites): zero arguments, awaited string result.
// - checkForJavaVersion (main.ce9e20dd.js, offset 1947382): (data, result) —
//   two function callbacks; result 0 = up to date, -1 = error, other =
//   update needed.
// - closeClient (module 7643, offset ~11238): (result) — one function
//   callback; 0/-1/-2 quiet, -3 force-quit failure, default unknown error.
// - getMaxMemory / getDefaultMemory (module 44743) and getDefaultJavaDir
//   (settings bootstrap): zero arguments, awaited values.
// - getAvailableVersions (module 34380, offset 1994630): (callback) — one
//   function receiving the JSON version list.
Object.defineProperty(exports, "__esModule", { value: true });
exports.classifyCloseClientResult = exports.classifySetJavaDirResult = exports.validateLaunchMethodCall = exports.LAUNCH_METHOD_SHAPES = void 0;
const launch_pipeline_1 = require("./launch-pipeline");
const jvm_args_1 = require("./jvm-args");
const version_manifest_1 = require("./version-manifest");
// Produced by buildSetAdditionalArgsArgs and the four bundle call sites:
// `-Xmx${memory}M` for a truthy client_memory, else "".
const HEAP_ARG_PATTERN = /^-Xmx[0-9]+M$/;
exports.LAUNCH_METHOD_SHAPES = {
    launchClient: {
        evidence: 'module 73952 (main.a563641a.js offset 1644720): invokeLaunchAppMethod("launchClient", version ?? "", optifine, betaJar, testJar, blcVersionNumber ?? BLC4, progress ?? noop, callback ?? noop, quickLaunchServer ?? "")',
        args: [
            { name: 'version', type: 'string' },
            { name: 'optifine', type: 'boolean' },
            { name: 'betaJar', type: 'boolean' },
            { name: 'testJar', type: 'boolean' },
            { name: 'blcVersionNumber', type: 'number', constraint: 'blcVersionNumber' },
            { name: 'progress', type: 'function' },
            { name: 'callback', type: 'function' },
            { name: 'quickLaunchServer', type: 'string' },
        ],
    },
    setAdditionalArgs: {
        evidence: 'modules 80434 (offset 6155), 89219 oe (offset 1692703) and launch pushes ~1936841/~1972737: 12 arguments (see file header)',
        args: [
            { name: 'heapArg', type: 'string', constraint: 'heapPattern' },
            { name: 'resolutionWidth', type: 'numberOrNull' },
            { name: 'resolutionHeight', type: 'numberOrNull' },
            { name: 'showServers', type: 'boolean' },
            { name: 'debugMode', type: 'boolean' },
            { name: 'offlineMode', type: 'boolean' },
            { name: 'blcLogRetention', type: 'string' },
            { name: 'mcLogRetention', type: 'string' },
            { name: 'backupJava', type: 'boolean' },
            { name: 'showBlcInDiscord', type: 'boolean' },
            { name: 'enableGarbageCollector', type: 'boolean' },
            { name: 'downloadLimitBytes', type: 'number' },
        ],
    },
    setJavaDir: {
        evidence: 'module 80434 startup push + settings screen (module 89219 re): setJavaDir(path, result)',
        args: [
            { name: 'path', type: 'string' },
            { name: 'result', type: 'function' },
        ],
    },
    getJavaDir: {
        evidence: 'module 44743 settings bootstrap (offset 2058107): await invokeLaunchAppMethod("getJavaDir") — zero arguments',
        args: [],
    },
    setMinecraftDir: {
        evidence: 'module 80434 startup push + settings screen: setMinecraftDir(path)',
        args: [{ name: 'path', type: 'string' }],
    },
    getMinecraftDir: {
        evidence: 'module 44743 bootstrap + server-list/single-player call sites: await invokeLaunchAppMethod("getMinecraftDir") — zero arguments',
        args: [],
    },
    checkForJavaVersion: {
        evidence: 'main.ce9e20dd.js (offset 1947382): checkForJavaVersion(data, result) — two function callbacks',
        args: [
            { name: 'data', type: 'function' },
            { name: 'result', type: 'function' },
        ],
    },
    closeClient: {
        evidence: 'module 7643 (offset ~11238): closeClient(result) — one function callback',
        args: [{ name: 'result', type: 'function' }],
    },
    getMaxMemory: {
        evidence: 'module 44743: await invokeLaunchAppMethod("getMaxMemory") || 9999 — zero arguments',
        args: [],
    },
    getDefaultMemory: {
        evidence: 'module 44743: await invokeLaunchAppMethod("getDefaultMemory") || 1024 — zero arguments',
        args: [],
    },
    getDefaultJavaDir: {
        evidence: 'module 44743 settings bootstrap: await invokeLaunchAppMethod("getDefaultJavaDir") || "" — zero arguments',
        args: [],
    },
    getAvailableVersions: {
        evidence: 'module 34380 (offset 1994630): getAvailableVersions(callback) — one function receiving the JSON list',
        args: [{ name: 'callback', type: 'function' }],
    },
};
function describeValue(value) {
    if (value === null)
        return 'null';
    if (value === undefined)
        return 'undefined';
    return typeof value;
}
function reject(method, index, spec, value, detail) {
    return {
        ok: false,
        error: `${method} argument ${index} (${spec.name}) does not match the recovered wire shape (${detail}); received ${describeValue(value)}`,
    };
}
function validateArg(method, index, spec, value) {
    switch (spec.type) {
        case 'string':
            if (typeof value !== 'string')
                return reject(method, index, spec, value, 'expected string');
            break;
        case 'number':
            if (typeof value !== 'number' || !Number.isFinite(value)) {
                return reject(method, index, spec, value, 'expected a finite number');
            }
            break;
        case 'numberOrNull':
            if (value !== null && value !== undefined && (typeof value !== 'number' || !Number.isFinite(value))) {
                return reject(method, index, spec, value, 'expected a finite number, null or undefined');
            }
            break;
        case 'boolean':
            if (typeof value !== 'boolean')
                return reject(method, index, spec, value, 'expected boolean');
            break;
        case 'function':
            if (typeof value !== 'function')
                return reject(method, index, spec, value, 'expected a callback function');
            break;
    }
    if (spec.constraint === 'heapPattern') {
        const heapArg = value;
        if (heapArg !== '' && !HEAP_ARG_PATTERN.test(heapArg)) {
            return reject(method, index, spec, value, 'expected "" or "-Xmx<integer>M" (module 80434/89219 producers)');
        }
    }
    if (spec.constraint === 'blcVersionNumber') {
        const recovered = Object.values(version_manifest_1.BLC_VERSION_NUMBER);
        if (!recovered.includes(value)) {
            return reject(method, index, spec, value, `expected a recovered BLC version number (${recovered.join(', ')}, module 10194)`);
        }
    }
    return null;
}
// Validates a rebuilt call (functions already rehydrated from the preload's
// null + index marshalling). Unknown method names pass through unchanged.
function validateLaunchMethodCall(methodName, args) {
    const shape = exports.LAUNCH_METHOD_SHAPES[methodName];
    if (!shape) {
        // No recovered shape for this method: forward unchanged (see file header).
        return { ok: true };
    }
    if (args.length !== shape.args.length) {
        return {
            ok: false,
            error: `${methodName} expects exactly ${shape.args.length} argument(s) [${shape.args.map((arg) => arg.name).join(', ')}] (${shape.evidence}); received ${args.length}`,
        };
    }
    for (let index = 0; index < shape.args.length; index++) {
        const failure = validateArg(methodName, index, shape.args[index], args[index]);
        if (failure)
            return failure;
    }
    return { ok: true };
}
exports.validateLaunchMethodCall = validateLaunchMethodCall;
function classifySetJavaDirResult(code) {
    switch (code) {
        case jvm_args_1.SET_JAVA_DIR_RESULTS.OK:
            return 'ok';
        case jvm_args_1.SET_JAVA_DIR_RESULTS.NO_PATH:
            return 'no-path';
        case jvm_args_1.SET_JAVA_DIR_RESULTS.PATH_NOT_FOUND:
            return 'path-not-found';
        case jvm_args_1.SET_JAVA_DIR_RESULTS.INVALID_JAVA_DIR:
            return 'invalid-java-dir';
        case jvm_args_1.SET_JAVA_DIR_RESULTS.UNDOCUMENTED:
            return 'undocumented';
        default:
            return 'unknown';
    }
}
exports.classifySetJavaDirResult = classifySetJavaDirResult;
function classifyCloseClientResult(code) {
    if (code === launch_pipeline_1.CLOSE_CLIENT_RESULTS.OK || code === launch_pipeline_1.CLOSE_CLIENT_RESULTS.OK_VARIANT_1 || code === launch_pipeline_1.CLOSE_CLIENT_RESULTS.OK_VARIANT_2) {
        return 'ok';
    }
    if (code === launch_pipeline_1.CLOSE_CLIENT_RESULTS.FORCE_QUIT_FAILED) {
        return 'force-quit-failed';
    }
    return 'unknown';
}
exports.classifyCloseClientResult = classifyCloseClientResult;
//# sourceMappingURL=launch-marshalling.js.map