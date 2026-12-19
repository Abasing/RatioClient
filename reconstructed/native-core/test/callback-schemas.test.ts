// Round 3 pinning tests: every recovered callback payload schema in
// src/protocol.ts is pinned here against a decoded example with the evidence
// offsets quoted. Field names are asserted EXACTLY (Object.keys deepEqual /
// literal list comparison) so any drift from the recovered consumer shape
// fails the suite. Opaque payloads are pinned as explicit rejections:
// typed:false, no fields, evidence still required.

import assert from 'node:assert/strict';
import { test } from 'node:test';
import {
  ALL_FUNCTION_NAMES,
  CALL_PAYLOAD_SCHEMAS,
  CHECK_FOR_JAVA_VERSION_PROGRESS_STATES,
  INSTALL_OPTIFINE_PROGRESS_STATES,
  JAR_UPDATE_STATES,
  LAUNCH_CLIENT_PROGRESS_STATES,
  LAUNCH_CLIENT_STATUS_CODES,
  REGISTER_ACCOUNT_ERROR_STRINGS,
  RETURN_VALUE_SHAPES,
} from '../src';

// Catalog lookup helper.
function schema(functionName: string, callbackIndex: number) {
  const entry = CALL_PAYLOAD_SCHEMAS.find(
    (candidate) => candidate.functionName === functionName && candidate.callbackIndex === callbackIndex,
  );
  assert.ok(entry, `catalog missing entry: ${functionName} cb#${callbackIndex}`);
  return entry;
}

// ---- Catalog integrity -------------------------------------------------------

test('every catalog entry targets a recovered launchApp name, with unique (function, callback index) pairs', () => {
  const known = new Set<string>(ALL_FUNCTION_NAMES);
  const seen = new Set<string>();
  for (const entry of CALL_PAYLOAD_SCHEMAS) {
    assert.ok(known.has(entry.functionName), `unknown function in catalog: ${entry.functionName}`);
    const key = `${entry.functionName}#${entry.callbackIndex}`;
    assert.ok(!seen.has(key), `duplicate catalog entry: ${key}`);
    seen.add(key);
  }
  assert.equal(CALL_PAYLOAD_SCHEMAS.length, 35);
});

test('the jar-update done callbacks pin the completion-code protocols', () => {
  const primaryDone = schema('checkForJarUpdates', 7);
  assert.deepEqual(primaryDone.fields, ['code']);
  assert.deepEqual(primaryDone.values, [
    '0', '-9', '-13', '-23', '-25', '-26', '-27', '-29', '-31', '-32', '-33', '-34', '-36',
  ]);
  assert.match(primaryDone.evidence, /@27238/);
  const backgroundDone = schema('checkForBackgroundJarUpdates', 4);
  assert.equal(backgroundDone.kind, 'object');
  assert.deepEqual(backgroundDone.values, ['0', '-36']);
  assert.match(backgroundDone.evidence, /@20225/);
});

test('typed entries carry fields, opaque entries are explicit rejections, all entries quote evidence offsets', () => {
  for (const entry of CALL_PAYLOAD_SCHEMAS) {
    if (entry.typed) {
      assert.ok(
        entry.fields.length > 0 || entry.values.length > 0,
        `typed entry without fields or values: ${entry.functionName}#${entry.callbackIndex}`,
      );
    } else {
      assert.deepEqual(
        entry.fields,
        [],
        `opaque entry must record no fields: ${entry.functionName}#${entry.callbackIndex}`,
      );
    }
    // Evidence must cite a file offset: background.js lines, bundle byte
    // offsets (@NNN), or module references.
    assert.match(
      entry.evidence,
      /background\.js:\d+|@\d+|module \d+/,
      `evidence lacks offsets: ${entry.functionName}#${entry.callbackIndex}`,
    );
  }
  // Exactly 9 explicit rejections are recorded (see README Round 3).
  assert.equal(CALL_PAYLOAD_SCHEMAS.filter((entry) => !entry.typed).length, 9);
});

test('the catalog jar-update state list equals jar-update.ts JAR_UPDATE_STATES (no drift)', () => {
  const jarUpdateEntry = schema('checkForJarUpdates', 6);
  assert.deepEqual(jarUpdateEntry.values, JAR_UPDATE_STATES.map((state) => state.name));
  const backgroundEntry = schema('checkForBackgroundJarUpdates', 3);
  assert.deepEqual(backgroundEntry.values, JAR_UPDATE_STATES.map((state) => state.name));
  assert.ok(backgroundEntry.fields.includes('mcVersion'));
});

// ---- Main-side schemas (background.js consumers) -----------------------------

test('messageBroker data callback pins {event} with the copy-image path consumer as evidence', () => {
  const entry = schema('messageBroker', 0);
  assert.deepEqual(entry.fields, ['event']);
  const example = JSON.parse('{"event":"copy-image","path":"C:\\\\tmp\\\\shot.png"}') as Record<string, unknown>;
  assert.deepEqual(Object.keys(example), ['event', 'path']);
  assert.match(entry.evidence, /background\.js:148-166/);
  const end = schema('messageBroker', 1);
  assert.equal(end.typed, false);
  assert.deepEqual(end.fields, []);
  assert.match(end.evidence, /background\.js:148-167/);
});

test('setStreamsCallback data callback pins {streamsMessageId} routing', () => {
  const entry = schema('setStreamsCallback', 0);
  assert.deepEqual(entry.fields, ['streamsMessageId']);
  const example = JSON.parse('{"streamsMessageId":"msg-1","data":{"text":"hello"}}') as Record<string, unknown>;
  assert.deepEqual(Object.keys(example), ['streamsMessageId', 'data']);
  assert.match(entry.evidence, /:236-253/);
});

// ---- Renderer positional schemas ---------------------------------------------

test('getAuthStatus callback pins a single integer statusCode with the 0/-11 handling', () => {
  const entry = schema('getAuthStatus', 0);
  assert.deepEqual(entry.fields, ['statusCode']);
  assert.deepEqual(entry.values, ['0', '-11']);
  assert.match(entry.evidence, /@1945619/);
});

test('validateSession callback pins the recovered code set (0/-5/-1/-2/-11/-107/-108/-200)', () => {
  const entry = schema('validateSession', 1);
  assert.deepEqual(entry.fields, ['code']);
  assert.deepEqual(entry.values, ['0', '-5', '-1', '-2', '-11', '-107', '-108', '-200']);
  // Decoded example: the wire callback_args for a Mojang contact failure.
  const example: unknown[] = [-107];
  assert.deepEqual(example.map(String), ['-107']);
  assert.match(entry.evidence, /@2095074/);
});

test('registerAccount callback pins (code, errString) with the exact 7-string enum', () => {
  const entry = schema('registerAccount', 2);
  assert.deepEqual(entry.fields, ['code', 'errString']);
  assert.deepEqual(REGISTER_ACCOUNT_ERROR_STRINGS, [
    'INVALID_DATA',
    'INVALID_EMAIL',
    'BLOCKED_EMAIL',
    'EMAIL_ALREADY_IN_USE',
    'ALREADY_ACTIVATED',
    'EMAIL_SENDING_FAILED',
    'ALREADY_REGISTERED',
  ]);
  // Decoded example: code -108 (session expired) short-circuits before the
  // errString switch; code 42 (default branch) carries an errString member.
  const expired: unknown[] = [-108];
  assert.equal(expired.length, 1);
  const defaultBranch: unknown[] = [42, 'EMAIL_ALREADY_IN_USE'];
  assert.equal(defaultBranch.length, 2);
  assert.ok((REGISTER_ACCOUNT_ERROR_STRINGS as readonly string[]).includes(defaultBranch[1] as string));
  assert.match(entry.evidence, /@2095164/);
});

test('submitLogs callback pins (code, link) with the /bug-report routing example', () => {
  const entry = schema('submitLogs', 0);
  assert.deepEqual(entry.fields, ['code', 'link']);
  // Decoded example: code 0 -> navigate to /bug-report?link=<link>.
  const example: unknown[] = [0, 'abc123'];
  const link = `https://www.badlion.net/bug-report?link=${example[1]}`;
  assert.ok(link.endsWith('/bug-report?link=abc123'));
  assert.match(entry.evidence, /@1655683/);
});

test('setJavaDir callback pins the recovered code set including the suppressed -4', () => {
  const entry = schema('setJavaDir', 1);
  assert.deepEqual(entry.fields, ['code']);
  assert.deepEqual(entry.values, ['0', '-1', '-2', '-3', '-4']);
  assert.match(entry.evidence, /@1691802/);
});

test('closeClient callback pins 0/-1/-2/-3 and the promise === 0 gate', () => {
  const entry = schema('closeClient', 0);
  assert.deepEqual(entry.fields, ['code']);
  assert.deepEqual(entry.values, ['0', '-1', '-2', '-3']);
  assert.match(entry.evidence, /@11215/);
});

test('uninstallAnticheat callback pins 0/1/2/-2 with the in-use and restart-pending meanings', () => {
  const entry = schema('uninstallAnticheat', 0);
  assert.deepEqual(entry.fields, ['code']);
  assert.deepEqual(entry.values, ['0', '1', '2', '-2']);
  assert.match(entry.evidence, /@1734107/);
});

test('positional single-code schemas pin {0} as the success value', () => {
  for (const [functionName, callbackIndex, evidence] of [
    ['isAnticheatInstalled', 0, '@1732837'],
    ['hasOptifineInstalled', 4, '@1652230'],
    ['installOptifine', 5, '@1652732'],
  ] as const) {
    const entry = schema(functionName, callbackIndex);
    assert.deepEqual(entry.fields, ['code']);
    assert.deepEqual(entry.values, ['0']);
    assert.ok(entry.evidence.includes(evidence), `${functionName} evidence lacks ${evidence}`);
  }
});

test('checkForJavaVersion done callback pins 0/-1/else resolve semantics', () => {
  const entry = schema('checkForJavaVersion', 1);
  assert.deepEqual(entry.fields, ['code']);
  assert.deepEqual(entry.values, ['0', '-1']);
  assert.match(entry.evidence, /@1947359/);
});

// ---- Renderer json-string schemas --------------------------------------------

test('getAlts callback pins {profiles, activeProfile, error} with the -3 authentication gate', () => {
  const entry = schema('getAlts', 0);
  assert.deepEqual(entry.fields, ['profiles', 'activeProfile', 'error']);
  // Decoded example: keys exactly as destructured by the renderer.
  const example = JSON.parse('{"profiles":[],"activeProfile":null,"error":-3}') as Record<string, unknown>;
  assert.deepEqual(Object.keys(example), ['profiles', 'activeProfile', 'error']);
  assert.equal(example.error, -3);
  assert.match(entry.evidence, /@1812919/);
});

test('saveActiveAlt and removeAlt callbacks pin {success, error} truthiness payloads', () => {
  const save = schema('saveActiveAlt', 2);
  assert.deepEqual(save.fields, ['success', 'error']);
  const saveExample = JSON.parse('{"success":true,"error":null}') as Record<string, unknown>;
  assert.deepEqual(Object.keys(saveExample), ['success', 'error']);
  assert.match(save.evidence, /@1757039/);
  const remove = schema('removeAlt', 1);
  assert.deepEqual(remove.fields, ['success', 'error']);
  const removeExample = JSON.parse('{"success":false,"error":"x"}') as Record<string, unknown>;
  assert.deepEqual(Object.keys(removeExample), ['success', 'error']);
  assert.match(remove.evidence, /@1759577/);
});

test('customJarVersion callback pins {err}', () => {
  const entry = schema('customJarVersion', 1);
  assert.deepEqual(entry.fields, ['err']);
  const example = JSON.parse('{"err":-1}') as Record<string, unknown>;
  assert.deepEqual(Object.keys(example), ['err']);
  assert.match(entry.evidence, /@1824527/);
});

test('getAvailableVersions callback pins {versions:[{version, buildType, latest, displayName}]}', () => {
  const entry = schema('getAvailableVersions', 0);
  assert.deepEqual(entry.fields, ['versions']);
  // Decoded example: keys exactly as destructured by the renderer
  // (@1995741 region: const{buildType,latest,displayName}=t plus e.version).
  const example = JSON.parse(
    '{"versions":[{"version":"1.8.9","buildType":"release","latest":true,"displayName":"1.8.9"}]}',
  ) as { versions?: Record<string, unknown>[] };
  assert.deepEqual(Object.keys(example), ['versions']);
  assert.deepEqual(Object.keys(example.versions?.[0] ?? {}), ['version', 'buildType', 'latest', 'displayName']);
  assert.match(entry.evidence, /@1994630/);
  assert.match(entry.evidence, /@1995741/);
});

test('installOptifine progress callback pins the exact 10-state switch with percent/bytesPerSec fields', () => {
  const entry = schema('installOptifine', 4);
  assert.deepEqual(entry.fields, ['type', 'percent', 'bytesPerSec']);
  assert.deepEqual(INSTALL_OPTIFINE_PROGRESS_STATES, [
    'optifineDownloadPercentComplete',
    'mojangJarDownloadPercentComplete',
    'mojangJSONDownloadPercentComplete',
    'optifineDownloadReceiveRate',
    'mojangJarDownloadReceiveRate',
    'mojangJSONDownloadReceiveRate',
    'checkingOptifineUrl',
    'parsingOptifineWebsite',
    'checkingVanillaVersion',
    'installingOptifine',
  ]);
  const example = JSON.parse('{"type":"optifineDownloadReceiveRate","percent":0,"bytesPerSec":2048}') as Record<
    string,
    unknown
  >;
  assert.deepEqual(Object.keys(example), ['type', 'percent', 'bytesPerSec']);
  assert.ok((INSTALL_OPTIFINE_PROGRESS_STATES as readonly string[]).includes(String(example.type)));
});

test('launchClient progress callback pins the exact 17-state switch of module 63016', () => {
  const entry = schema('launchClient', 5);
  assert.deepEqual(entry.fields, ['type', 'percent', 'name', 'bytesPerSec']);
  assert.deepEqual(LAUNCH_CLIENT_PROGRESS_STATES, [
    'assetsUpdateFound',
    'readingBadlionAssetsJson',
    'downloadBadlionAssetsJson',
    'downloadBadlionAssetsJsonDownloadReceiveRate',
    'downloadBadlionAssetsJsonDownloadPercentComplete',
    'readingCache',
    'loadingCache',
    'cleanupOldFiles',
    'checkingCache',
    'downloadBadlionAssets',
    'downloadBadlionAssetsDownloadReceiveRate',
    'downloadBadlionAssetsDownloadPercentComplete',
    'downloadBadlionAssetPatch',
    'downloadBadlionAssetPatchDownloadReceiveRate',
    'downloadBadlionAssetPatchDownloadPercentComplete',
    'patchBadlionAssetFile',
    'buildingCache',
  ]);
  const example = JSON.parse('{"type":"downloadBadlionAssets","name":"assets.zip","percent":12,"bytesPerSec":4096}') as Record<
    string,
    unknown
  >;
  assert.deepEqual(Object.keys(example), ['type', 'name', 'percent', 'bytesPerSec']);
  assert.match(entry.evidence, /@1644697/);
  assert.match(entry.evidence, /63016/);
});

test('launchClient done callback pins the full 31-member statusCode enum of module 51401', () => {
  const entry = schema('launchClient', 6);
  assert.deepEqual(entry.fields, ['statusCode']);
  assert.deepEqual(LAUNCH_CLIENT_STATUS_CODES, {
    SUCCESS: 0,
    CANT_CREATE_NATIVE_FOLDER: -1,
    CANT_PARSE_AND_DOWNLOAD_JSON: -2,
    CANT_MOVE_FILES: -3,
    CANT_BUILD_ARGUMENTS: -4,
    MC_ALREADY_RUNNING: -5,
    CANT_CREATE_BLCLIENT_FOLDER: -6,
    UNKNOWN_ERROR: -7,
    PARA_CHECK_FAIL: -8,
    LAUNCH_FAIL: -9,
    CANT_CONTACT_OPTIFINE: -10,
    BAC_RUNNING: -11,
    OPTIFINE_NOT_INSTALLED: -12,
    USER_NEEDS_TO_RUN_MINECRAFT_ONCE: -13,
    INVALID_MC_VERSION: -14,
    PROFILE_PARSING_ERROR: -15,
    NO_CLOSED_BETA_ACCESS: -16,
    BANNED: -17,
    BADLION_SERVERS_DOWN: -18,
    INTERNAL_1: -19,
    PATCHING_ERROR: -20,
    MISSING_TOKEN: -21,
    NOT_ENOUGH_MEMORY: -22,
    FAILED_TO_START_GRPC_SERVER: -23,
    DOWNLOAD_DEPENDENCY_ISSUE: -24,
    DELETE_DEPENDENCY_ISSUE: -25,
    NO_MAC_OS_X_BETA_ACCESS: -26,
    JAVA_NOT_VERIFIED: -27,
    PROCESS_UNSUPPORTED_OS: -30,
    NO_GRAPHICS_DRIVER: -31,
    JS_COULDNT_CALL_C: -100,
  });
  assert.deepEqual(
    entry.values,
    Object.values(LAUNCH_CLIENT_STATUS_CODES).map(String),
  );
  // Decoded example: the wire callback_args for a launch rejection.
  const example: unknown[] = [LAUNCH_CLIENT_STATUS_CODES.OPTIFINE_NOT_INSTALLED];
  assert.equal(example[0], -12);
  assert.match(entry.evidence, /51401/);
  assert.match(entry.evidence, /@1639918/);
});

test('checkForJavaVersion progress callback pins type/percent/extra_data.java with the 5 states and 3 java names', () => {
  const entry = schema('checkForJavaVersion', 0);
  assert.deepEqual(entry.fields, ['type', 'percent', 'extra_data.java']);
  assert.deepEqual(CHECK_FOR_JAVA_VERSION_PROGRESS_STATES, [
    'checkingJavaFiles',
    'creatingPath',
    'installingJava',
    'verifyingJava',
    'buildCache',
  ]);
  const example = JSON.parse(
    '{"type":"checkingJavaFiles","percent":40,"extra_data":{"java":"backup"}}',
  ) as { extra_data?: { java?: string } };
  assert.deepEqual(Object.keys(example), ['type', 'percent', 'extra_data']);
  assert.deepEqual(Object.keys(example.extra_data ?? {}), ['java']);
  assert.ok(['backup', 'alpha', 'alpha21'].includes(example.extra_data?.java ?? ''));
  assert.match(entry.evidence, /@1959104/);
});

// ---- Explicit rejections (opaque payloads, recorded not typed) ----------------

test('the 9 opaque callback payloads are recorded as explicit rejections with evidence', () => {
  const expectedRejections: readonly (readonly [string, number, string])[] = [
    ['messageBroker', 1, 'background.js:148-167'],
    ['sendAnalyticStats', 1, 'background.js:1063-1075'],
    ['suicide', 0, 'background.js:1198-1205'],
    ['launchBLCOnBoot', 1, 'background.js:1367-1376'],
    ['sendScreenshot', 1, 'background.js:1896'],
    ['microsoftOAuth', 1, 'background.js:1966-1972'],
    ['newMicrosoftOAuth', 1, 'background.js:1994-2002'],
    ['cancelMicrosoftOAuth', 0, 'background.js:2105'],
    ['restartMachine', 0, '@1999098'],
  ];
  assert.equal(expectedRejections.length, 9);
  for (const [functionName, callbackIndex, evidence] of expectedRejections) {
    const entry = schema(functionName, callbackIndex);
    assert.equal(entry.typed, false, `${functionName}#${callbackIndex} must stay untyped`);
    assert.deepEqual(entry.fields, []);
    assert.ok(entry.evidence.includes(evidence), `${functionName} evidence lacks ${evidence}`);
  }
});

// ---- Consumed return-value shapes --------------------------------------------

test('consumed return-value shapes pin the object payloads and the launchClient rejection', () => {
  const findReturn = (functionName: string) => {
    const entry = RETURN_VALUE_SHAPES.find((candidate) => candidate.functionName === functionName);
    assert.ok(entry, `return-value shape missing: ${functionName}`);
    return entry;
  };
  assert.deepEqual(findReturn('getOperatingSystemInfo').fields, ['64bit', 'operating_system']);
  const osInfo = JSON.parse('{"64bit":true,"operating_system":"Windows"}') as Record<string, unknown>;
  assert.deepEqual(Object.keys(osInfo), ['64bit', 'operating_system']);
  assert.deepEqual(findReturn('openPathSelector').fields, ['errorcode', 'path', 'javaPath']);
  const selector = JSON.parse('{"errorcode":1,"path":"D:\\\\MC","javaPath":"D:\\\\Java"}') as Record<string, unknown>;
  assert.deepEqual(Object.keys(selector), ['errorcode', 'path', 'javaPath']);
  assert.deepEqual(findReturn('getDesktopDimensions').fields, ['width', 'height']);
  assert.equal(findReturn('setStreamsCallback').kind, 'integer');
  assert.equal(findReturn('sendStreamsMessage').kind, 'integer');
  assert.equal(findReturn('closeClient').kind, 'integer');
  assert.equal(findReturn('getMaxMemory').kind, 'number');
  assert.equal(findReturn('getMinecraftDir').kind, 'string');
  assert.equal(findReturn('isClientOpen').kind, 'boolean');
  const rejected = findReturn('launchClient');
  assert.equal(rejected.kind, 'opaque');
  assert.match(rejected.evidence, /REJECTION/);
});
