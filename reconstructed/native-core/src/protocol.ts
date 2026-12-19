// Wire protocol between the launcher main process and the native-core child.
//
// Recovered from the original 4.5.12 app/child-process.js (child side) and
// app/background.js (main side). The field names below follow the
// reconstruction skeleton (reconstructed/launcher/src/native-client.ts and
// src/child-process.ts), which is the transport this host must be
// message-for-message compatible with.
//
// Request shape: identical in the original and the skeleton:
//   { functionName, args, callbackId, functionsToSend }
// functionsToSend lists the argument indexes the main process replaced with
// `null` placeholders (JSON IPC cannot carry functions); the child rebuilds a
// callback shim at every listed index.
//
// Reply mapping, skeleton field names against the original child-process.js
// send sites (verified against reference/asar/app/background.js lines
// 2372-2405 and reference/asar/app/child-process.js):
//
//   skeleton { type: 'native_result',  callbackId, result }
//     <- original { type: 'node_child_process_return_value', callback_id, value }
//   skeleton { type: 'native_error',   callbackId, error }
//     <- original { type: 'node_child_process_error', callback_id, error }
//   skeleton { type: 'native_callback', callbackId, index, args }
//     <- original { type: 'node_child_process_callback', callback_id, callback_index, callback_args }
//   { type: 'node_child_process_load', status, error? } is identical in both.
//
// The original main-process handler rejects with the literal string
// 'native function not found' on node_child_process_error and ignores the
// error payload; the skeleton rejects with new Error(String(msg.error)) and
// forwards the payload. This host targets the skeleton behavior.

export interface NativeRpcRequest {
  functionName: string;
  args: unknown[];
  callbackId: number;
  functionsToSend: number[];
}

export type LoadStatus = 'loaded' | 'error';

export interface NodeChildProcessLoadMessage {
  type: 'node_child_process_load';
  status: LoadStatus;
  error?: unknown;
}

export interface NativeResultMessage {
  type: 'native_result';
  callbackId: number;
  result: unknown;
}

export interface NativeErrorMessage {
  type: 'native_error';
  callbackId: number;
  error: unknown;
}

export interface NativeCallbackMessage {
  type: 'native_callback';
  callbackId: number;
  index: number;
  args: unknown[];
}

export type NativeReply =
  | NodeChildProcessLoadMessage
  | NativeResultMessage
  | NativeErrorMessage
  | NativeCallbackMessage;

// Delivery sink for replies. The forked child binds this to process.send;
// tests bind it to a capture array.
export type ReplySender = (message: NativeReply) => void;

// ---------------------------------------------------------------------------
// Round 3 — callback payload schemas (recovered callback_args consumers)
//
// P1 of the native-callbacks lane: every recovered callback payload shape
// beyond the jar-update type/percent/bytesPerSec fields. Field names below
// are copied VERBATIM from the consumers (no paraphrasing); each catalog
// entry quotes its evidence file + byte/line offsets. Evidence base:
//
// - reference/asar/app/child-process.js:17-57 - every child send site; the
//   callback reply is { type: 'node_child_process_callback', callback_id,
//   callback_index, callback_args } (child-process.js:33-42) and the main
//   router spreads callback_args into the per-arg-index callback
//   (background.js:2388-2401).
// - reference/asar/app/background.js - the 10 direct launchApp call sites
//   (14 sites total, verified census) and the generic renderer dispatcher
//   ipcMain.handle('launch-app-invoke-method', ...) at background.js:1273-
//   1293, which rehydrates '__invokeLaunchAppMethod__callback__' argument
//   placeholders and replies on 'launch-app-invoke-callback-response' with
//   { index, callbackArgs } keyed by the renderer's invocationHash.
// - reference/asar/app/static/js/main.a563641a.js + main.ce9e20dd.js -
//   renderer callback consumers, cited by byte offset (minified bundles).
//
// Two payload kinds exist on the wire:
// - 'positional': callback_args is a tuple of scalars (e.g. [code, errString]).
// - 'json-string': callback_args[0] is a JSON string the consumer parses.
// Nested object fields are written as dotted paths (extra_data.fileName).
//
// Everything in this section is ADDITIVE: the wire message interfaces above
// are pinned by reconstructed/launcher (skeleton native-client.ts /
// child-process.ts) and the e2e suite; no existing field is renamed or
// removed. Entries with typed:false are EXPLICIT REJECTIONS - the consumer
// reads no fields (or forwards the payload verbatim), so no type is asserted.

export type CallbackPayloadKind = 'positional' | 'json-string' | 'object';

export interface CallbackSchemaEntry {
  /** Function name on the launchApp wire. */
  readonly functionName: string;
  /** Argument index carrying the callback (a functionsToSend entry). */
  readonly callbackIndex: number;
  readonly kind: CallbackPayloadKind;
  /** Exact fields consumed, verbatim (dotted paths for nested objects). */
  readonly fields: readonly string[];
  /** Documented literal values: integer codes / string enum members / state names. */
  readonly values: readonly string[];
  /** false = explicit rejection: payload recorded as opaque. */
  readonly typed: boolean;
  /** Evidence: file + byte/line offsets. */
  readonly evidence: string;
}

// --- Enumerations recovered with the bundle's own identifier names ----------

// registerAccount's second callback argument: dispatched only when the first
// argument (integer code) hits the renderer's default branch. 7 string values
// + default ("An unknown error occurred..."):
// main.a563641a.js @2095164 (registerAccount switch on r).
export const REGISTER_ACCOUNT_ERROR_STRINGS = [
  'INVALID_DATA',
  'INVALID_EMAIL',
  'BLOCKED_EMAIL',
  'EMAIL_ALREADY_IN_USE',
  'ALREADY_ACTIVATED',
  'EMAIL_SENDING_FAILED',
  'ALREADY_REGISTERED',
] as const;
export type RegisterAccountErrorString = (typeof REGISTER_ACCOUNT_ERROR_STRINGS)[number];

// launchClient's done-callback status code (callback index 6): the bundle's
// own numeric enum, module 51401 (main.a563641a.js @1639918). The renderer
// maps codes to UI actions in module 4236 (@1645100) - e.g.
// OPTIFINE_NOT_INSTALLED -> OPTIFINE_SCAN, PROFILE_PARSING_ERROR/MISSING_TOKEN
// -> SHOW_LOGIN_MODAL, NO_MAC_OS_X_BETA_ACCESS -> SHOW_BETA_ACCESS_BOX,
// JAVA_NOT_VERIFIED -> SHOW_RESTART_MODAL, NO_GRAPHICS_DRIVER -> DO_NOTHING.
export const LAUNCH_CLIENT_STATUS_CODES = {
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
} as const;
export type LaunchClientStatusCode = (typeof LAUNCH_CLIENT_STATUS_CODES)[keyof typeof LAUNCH_CLIENT_STATUS_CODES];

// launchClient progress callback (index 5): every `case"<state>"` label of
// module 63016's progress switch (main.a563641a.js @1651300 region), verbatim.
export const LAUNCH_CLIENT_PROGRESS_STATES = [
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
] as const;
export type LaunchClientProgressState = (typeof LAUNCH_CLIENT_PROGRESS_STATES)[number];

// installOptifine progress callback (index 4): the case labels of the switch
// consuming its JSON progress payload (main.a563641a.js @1652732 region).
export const INSTALL_OPTIFINE_PROGRESS_STATES = [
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
] as const;
export type InstallOptifineProgressState = (typeof INSTALL_OPTIFINE_PROGRESS_STATES)[number];

// checkForJavaVersion progress callback (index 1): the state names of the
// renderer's updatedMessage handler (main.ce9e20dd.js @1959104 region; the
// handler reads type, percent and extra_data.java with values
// "backup" | "alpha" | "alpha21").
export const CHECK_FOR_JAVA_VERSION_PROGRESS_STATES = [
  'checkingJavaFiles',
  'creatingPath',
  'installingJava',
  'verifyingJava',
  'buildCache',
] as const;
export type CheckForJavaVersionProgressState = (typeof CHECK_FOR_JAVA_VERSION_PROGRESS_STATES)[number];

// --- Typed payload surfaces (non-opaque entries) -----------------------------

// Positional callback_args tuples (element names = consumed field names).
export type GetAuthStatusCallbackArgs = [statusCode: number];
export type ValidateSessionCallbackArgs = [code: number];
export type RegisterAccountCallbackArgs = [code: number, errString: RegisterAccountErrorString];
export type SubmitLogsCallbackArgs = [code: number, link: string];
export type SetJavaDirCallbackArgs = [code: number];
export type CloseClientCallbackArgs = [code: number];
export type DoneCodeCallbackArgs = [code: number];

// json-string payload interfaces. Field presence mirrors the consumer: fields
// the renderer reads are declared; everything else stays passthrough.
export interface GetAltsPayload {
  profiles?: unknown[];
  activeProfile?: unknown;
  /** -3 => not authenticated (renderer opens mc-auth-modal), else parse-failure path. */
  error?: number;
}

// saveActiveAlt (@1757039) and removeAlt (@1759577): `t.success && !t.error`
// gates the success path; both fields are read only for truthiness.
export interface AltMutationPayload {
  success?: boolean;
  error?: unknown;
}

export interface CustomJarVersionPayload {
  err?: number;
}

export interface AvailableVersionsPayload {
  // Renderer destructure at main.a563641a.js @1995741 region:
  // `const{buildType:o,latest:a,displayName:i}=t` — only `version` is
  // string-typed with confidence; the other three stay loosely typed.
  versions?: { version?: string; buildType?: unknown; latest?: unknown; displayName?: unknown }[];
}

// getOperatingSystemInfo promise resolution; consumed by the
// SET_OPERATING_SYSTEM reducer (module 80344, @2166060): operating_system is
// substring-matched against "Windows" / "Mac OS"; the key "64bit" is literal
// (quoted key in the bundle's own default object {"64bit":!1,operating_system:""}).
export interface OperatingSystemInfoPayload {
  '64bit'?: boolean;
  operating_system?: string;
}

export interface PathSelectorPayload {
  /** 0 ok, 1 invalid characters (javaPath overrides), 2 cancelled; falsy object = cancel. */
  errorcode?: number;
  path?: string;
  javaPath?: string;
}

export interface DesktopDimensionsPayload {
  width?: number;
  height?: number;
}

export interface JavaVersionProgressPayload {
  type?: CheckForJavaVersionProgressState;
  percent?: number;
  extra_data?: { java?: 'backup' | 'alpha' | 'alpha21' };
}

// installOptifine progress payload (percent/bytesPerSec read per state).
export interface InstallOptifineProgressPayload {
  type?: InstallOptifineProgressState;
  percent?: number;
  bytesPerSec?: number;
}

// launchClient progress payload (same shape family as the jar-update events).
export interface LaunchClientProgressPayload {
  type?: LaunchClientProgressState;
  percent?: number;
  name?: string;
  bytesPerSec?: number;
}

// --- Catalog -----------------------------------------------------------------

// The 54 jar-update state names, re-listed here so the catalog stays a
// self-contained pinning surface; sourced from jar-update.ts JAR_UPDATE_STATES
// (test/callback-schemas.test.ts pins both lists as equal).
const JAR_UPDATE_STATE_NAMES_FOR_CATALOG: readonly string[] = [
  'baseCheck',
  'cancellingBackgroundPatching',
  'hashMojangJarHashProgress',
  'jarHashProgress',
  'checkTargetJarHashProgress',
  'contactingPatchingServer',
  'readingPatchData',
  'checkingJSON',
  'creatingDirectory',
  'creatingPatchingDirectory',
  'writingJsonFile',
  'scanningBadlionAssets',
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
  'downloadBadlionAssetsZipDownloadReceiveRate',
  'downloadBadlionAssetsZipDownloadPercentComplete',
  'downloadBadlionAssetPatch',
  'downloadBadlionAssetPatchDownloadReceiveRate',
  'downloadBadlionAssetPatchDownloadPercentComplete',
  'patchBadlionAssetFile',
  'unzipBadlionAssetsPercentComplete',
  'deletingBadlionAssetsZipFile',
  'downloadIndividualBadlionAssets',
  'buildingCache',
  'buildCache',
  'writingCache',
  'parsingDependencies',
  'dependencyDownloadReceiveRate',
  'dependencyDownloadPercentComplete',
  'checkNativeDependency',
  'assetsDownloadReceiveRate',
  'assetsDownloadPercentComplete',
  'parsingAssets',
  'checkAssets',
  'downloadAssets',
  'patchDownloadDownloadReceiveRate',
  'patchDownloadDownloadPercentComplete',
  'patchDataProgress',
  'loadOriginalJarProgress',
  'patchFilesProgress',
  'copyJarProgress',
  'addFilesProgress',
  'verifyJar',
  'writeJarPercentComplete',
  'updateDone',
];

/**
 * Every recovered callback payload consumer, main-side and renderer-side.
 * One entry per (functionName, callbackIndex). Opaque payloads are recorded
 * with typed:false and empty fields - explicit rejections, not omissions.
 */
export const CALL_PAYLOAD_SCHEMAS: readonly CallbackSchemaEntry[] = [
  // ---- background.js direct call sites (main-side consumers) ----
  {
    functionName: 'messageBroker',
    callbackIndex: 0,
    kind: 'json-string',
    fields: ['event'],
    values: [],
    typed: true,
    evidence:
      'background.js:148-166 (JSON.parse(data); obj.event gates renderer + nativeEventHandler forward; copy-image adds {path} at :1886-1887)',
  },
  {
    functionName: 'messageBroker',
    callbackIndex: 1,
    kind: 'positional',
    fields: [],
    values: [],
    typed: false,
    evidence: 'background.js:148-167 (literal empty lambda `() => { }`; end-callback args never observed)',
  },
  {
    functionName: 'setStreamsCallback',
    callbackIndex: 0,
    kind: 'json-string',
    fields: ['streamsMessageId'],
    values: [],
    typed: true,
    evidence:
      'background.js:198-218 (verbatim forward to receive-streams-message) + :236-253 (JSON.parse; response.streamsMessageId matched against uuid())',
  },
  {
    functionName: 'sendAnalyticStats',
    callbackIndex: 1,
    kind: 'positional',
    fields: [],
    values: [],
    typed: false,
    evidence: 'background.js:1063-1075 (callback body: "not doing anything atm"; outbound arg0 = JSON {"isVisible": boolean})',
  },
  {
    functionName: 'suicide',
    callbackIndex: 0,
    kind: 'positional',
    fields: [],
    values: [],
    typed: false,
    evidence: 'background.js:1198-1205 + :1802-1808 (args ignored; callback is a quit/install completion gate)',
  },
  {
    functionName: 'launchBLCOnBoot',
    callbackIndex: 1,
    kind: 'positional',
    fields: [],
    values: [],
    typed: false,
    evidence: 'background.js:1367-1376 + :1693-1704 (result logged only, :1700 gates app.quit()); arg0 = boot mode string (no|yes|minimized)',
  },
  {
    functionName: 'sendScreenshot',
    callbackIndex: 1,
    kind: 'positional',
    fields: [],
    values: [],
    typed: false,
    evidence: 'background.js:1896 (arg0 true after clipboard write) + :1904 (arg0 false on invalid image); callback args ignored',
  },
  {
    functionName: 'microsoftOAuth',
    callbackIndex: 1,
    kind: 'positional',
    fields: [],
    values: [],
    typed: false,
    evidence: 'background.js:1966-1972 (data forwarded VERBATIM to microsoft-oauth-flow-end, never parsed)',
  },
  {
    functionName: 'newMicrosoftOAuth',
    callbackIndex: 1,
    kind: 'positional',
    fields: [],
    values: [],
    typed: false,
    evidence: 'background.js:1994-2002 (data forwarded VERBATIM to microsoft-new-oauth-flow-end-with-info, never parsed)',
  },
  {
    functionName: 'cancelMicrosoftOAuth',
    callbackIndex: 0,
    kind: 'positional',
    fields: [],
    values: [],
    typed: false,
    evidence: 'background.js:2105 + :2214 (both callback bodies "Do nothing")',
  },

  // ---- renderer-reached names (launch-app-invoke-method path) ----
  {
    functionName: 'getAuthStatus',
    callbackIndex: 0,
    kind: 'positional',
    fields: ['statusCode'],
    values: ['0', '-11'],
    typed: true,
    evidence:
      'main.a563641a.js @1945619 (invokeLaunchAppMethod("getAuthStatus", cb) — single callback argument; switch: case 0 / case -11 no-op; default opens mc-auth-modal)',
  },
  {
    functionName: 'validateSession',
    callbackIndex: 1,
    kind: 'positional',
    fields: ['code'],
    values: ['0', '-5', '-1', '-2', '-11', '-107', '-108', '-200'],
    typed: true,
    evidence:
      'main.a563641a.js @2095074 (switch: 0 -> registerAccount, -5 -> firewall/vpn, -1/-2 -> ERR_CANT_PARSE, case-11:case-107 -> ERR_CANT_CONTACT_MOJANG, -108 -> session expired, -200 -> Microsoft auth, default -> generic)',
  },
  {
    functionName: 'registerAccount',
    callbackIndex: 2,
    kind: 'positional',
    fields: ['code', 'errString'],
    values: ['0', '-5', '-108', ...REGISTER_ACCOUNT_ERROR_STRINGS],
    typed: true,
    evidence:
      'main.a563641a.js @2095164 (switch on code t: 0 -> B(!0), -5, -108, default -> switch on errString r with the 7 string cases + default)',
  },
  {
    functionName: 'submitLogs',
    callbackIndex: 0,
    kind: 'positional',
    fields: ['code', 'link'],
    values: ['0'],
    typed: true,
    evidence: 'main.a563641a.js @1655683 (0 === t -> /bug-report?link=<link>, else plain /bug-report)',
  },
  {
    functionName: 'getAlts',
    callbackIndex: 0,
    kind: 'json-string',
    fields: ['profiles', 'activeProfile', 'error'],
    values: ['-3'],
    typed: true,
    evidence: 'main.a563641a.js @1812919 (JSON.parse; {profiles, activeProfile} destructure; -3 === t.error -> mc-auth-modal)',
  },
  {
    functionName: 'saveActiveAlt',
    callbackIndex: 2,
    kind: 'json-string',
    fields: ['success', 'error'],
    values: [],
    typed: true,
    evidence: 'main.a563641a.js @1757039 + @1816397 (t.success && !t.error gates success)',
  },
  {
    functionName: 'removeAlt',
    callbackIndex: 1,
    kind: 'json-string',
    fields: ['success', 'error'],
    values: [],
    typed: true,
    evidence: 'main.a563641a.js @1759577 + @1818058 (o.success && !o.error gates success)',
  },
  {
    functionName: 'setJavaDir',
    callbackIndex: 1,
    kind: 'positional',
    fields: ['code'],
    values: ['0', '-1', '-2', '-3', '-4'],
    typed: true,
    evidence:
      'main.a563641a.js @1691802 (0 ok; -1 no path; -2 path does not exist; -3 not Java 8+ with bin/java; -4 read but error UI deliberately suppressed)',
  },
  {
    functionName: 'closeClient',
    callbackIndex: 0,
    kind: 'positional',
    fields: ['code'],
    values: ['0', '-1', '-2', '-3'],
    typed: true,
    evidence:
      'main.a563641a.js @11215 (invokeLaunchAppMethod("closeClient", cb) — single callback argument; 0/-1/-2 return; -3 "Minecraft failed to force quit."; default unknown; the PROMISE value is also compared === 0)',
  },
  {
    functionName: 'customJarVersion',
    callbackIndex: 1,
    kind: 'json-string',
    fields: ['err'],
    values: [],
    typed: true,
    evidence: 'main.a563641a.js @1824527 (JSON.parse(e); t(n.err))',
  },
  {
    functionName: 'getAvailableVersions',
    callbackIndex: 0,
    kind: 'json-string',
    fields: ['versions'],
    values: [],
    typed: true,
    evidence:
      'main.a563641a.js @1994630 (JSON.parse(e).versions) + @1995741 region (per-entry destructure const{buildType,latest,displayName}; each version read as e.version)',
  },
  {
    functionName: 'isAnticheatInstalled',
    callbackIndex: 0,
    kind: 'positional',
    fields: ['code'],
    values: ['0'],
    typed: true,
    evidence:
      'main.a563641a.js @1732837 (invokeLaunchAppMethod("isAnticheatInstalled", cb) — single callback argument; 0 === e and no bac-uninstall-initiated flag -> bac-uninstallation-modal)',
  },
  {
    functionName: 'uninstallAnticheat',
    callbackIndex: 0,
    kind: 'positional',
    fields: ['code'],
    values: ['0', '1', '2', '-2'],
    typed: true,
    evidence:
      'main.a563641a.js @1734107 (single callback argument; 2 in-use; -2/1 pending machine restart; 0 done; default "Could not uninstall.")',
  },
  {
    functionName: 'hasOptifineInstalled',
    callbackIndex: 4,
    kind: 'positional',
    fields: ['code'],
    values: ['0'],
    typed: true,
    evidence: 'main.a563641a.js @1652230 (0 === o -> Optifine already installed, skip install path)',
  },
  {
    functionName: 'installOptifine',
    callbackIndex: 4,
    kind: 'json-string',
    fields: ['type', 'percent', 'bytesPerSec'],
    values: [...INSTALL_OPTIFINE_PROGRESS_STATES],
    typed: true,
    evidence:
      'main.a563641a.js @1652732 region (progress switch: PercentComplete states read t.percent, ReceiveRate states read t.bytesPerSec)',
  },
  {
    functionName: 'installOptifine',
    callbackIndex: 5,
    kind: 'positional',
    fields: ['code'],
    values: ['0'],
    typed: true,
    evidence: 'main.a563641a.js @1652732 region (done cb: 0 === o -> installed)',
  },
  {
    functionName: 'launchClient',
    callbackIndex: 5,
    kind: 'json-string',
    fields: ['type', 'percent', 'name', 'bytesPerSec'],
    values: [...LAUNCH_CLIENT_PROGRESS_STATES],
    typed: true,
    evidence:
      'main.a563641a.js @1644697 (invoke with cbs at indexes 5/6) + module 63016 progress switch @1651300 region (17 case labels, verbatim)',
  },
  {
    functionName: 'launchClient',
    callbackIndex: 6,
    kind: 'positional',
    fields: ['statusCode'],
    values: Object.values(LAUNCH_CLIENT_STATUS_CODES).map(String),
    typed: true,
    evidence: 'module 51401 enum @1639918 (SUCCESS:0 .. JS_COULDNT_CALL_C:-100); wrapper 24076 done cb @1643800',
  },
  {
    functionName: 'checkForJavaVersion',
    callbackIndex: 0,
    kind: 'json-string',
    fields: ['type', 'percent', 'extra_data.java'],
    values: [...CHECK_FOR_JAVA_VERSION_PROGRESS_STATES, 'backup', 'alpha', 'alpha21'],
    typed: true,
    evidence:
      'main.ce9e20dd.js @1947359 (invokeLaunchAppMethod("checkForJavaVersion", progressCb, doneCb) — two callbacks) + updatedMessage handler @1959104 region (JSON.parse; a.type if-chain; a.extra_data.java)',
  },
  {
    functionName: 'checkForJavaVersion',
    callbackIndex: 1,
    kind: 'positional',
    fields: ['code'],
    values: ['0', '-1'],
    typed: true,
    evidence: 'main.ce9e20dd.js @1947359 (second callback argument: 0 === e -> resolve false, -1 === e -> reject, else resolve true)',
  },
  {
    functionName: 'restartMachine',
    callbackIndex: 0,
    kind: 'positional',
    fields: [],
    values: [],
    typed: false,
    evidence: 'main.a563641a.js @1999098 (invokeLaunchAppMethod("restartMachine", cb) — renderer passes a literal noop `(()=>{})`)',
  },
  {
    functionName: 'checkForJarUpdates',
    callbackIndex: 7,
    kind: 'positional',
    fields: ['code'],
    values: ['0', '-9', '-13', '-23', '-25', '-26', '-27', '-29', '-31', '-32', '-33', '-34', '-36'],
    typed: true,
    evidence:
      'main.a563641a.js done-callback switch @27238 region (renders the "Update done."/updateDone phase BEFORE switching on the code; code meanings in jar-update.ts header, -27 dispatches the Minecraft-update countdown starter s.Qg — module 69448, NOT an assets error)',
  },
  {
    functionName: 'checkForBackgroundJarUpdates',
    callbackIndex: 4,
    kind: 'object',
    fields: [],
    values: ['0', '-36'],
    typed: true,
    evidence:
      'main.a563641a.js @20225 (done callback receives ONE OBJECT keyed by mcVersion; Object.keys/Object.values switch: 0 = done updating, -36 = silent skip, default = error line)',
  },

  // ---- jar-update machines (fully typed in jar-update.ts; cross-referenced) ----
  {
    functionName: 'checkForJarUpdates',
    callbackIndex: 6,
    kind: 'json-string',
    fields: ['type', 'percent', 'bytesPerSec', 'name', 'extra_data.fileName'],
    values: [...JAR_UPDATE_STATE_NAMES_FOR_CATALOG],
    typed: true,
    evidence: 'main.a563641a.js @20962/@21039 (call site) + @21100 region (data switch) - per-state field sets in jar-update.ts STATE_PAYLOAD_SHAPES',
  },
  {
    functionName: 'checkForBackgroundJarUpdates',
    callbackIndex: 3,
    kind: 'json-string',
    fields: ['type', 'percent', 'bytesPerSec', 'name', 'extra_data.fileName', 'mcVersion'],
    values: [...JAR_UPDATE_STATE_NAMES_FOR_CATALOG],
    typed: true,
    evidence:
      'main.a563641a.js @14037/@14060/@14152 (background data cb destructures {mcVersion}) - per-state field sets in jar-update.ts STATE_PAYLOAD_SHAPES',
  },
];

// --- Consumed return-value shapes -------------------------------------------
//
// The original child reports the synchronous return value as
// node_child_process_return_value (child-process.js:44-45). Only some
// consumers read it; the rest are floating promises with no recoverable
// schema (not catalogued).

export interface ReturnValueSchemaEntry {
  readonly functionName: string;
  readonly kind: 'integer' | 'boolean' | 'string' | 'number' | 'object' | 'opaque';
  /** Object shapes only; dotted paths for nested fields. */
  readonly fields: readonly string[];
  readonly evidence: string;
}

export const RETURN_VALUE_SHAPES: readonly ReturnValueSchemaEntry[] = [
  {
    functionName: 'setStreamsCallback',
    kind: 'integer',
    fields: [],
    evidence: 'background.js:198-218 (=== SUCCESS_CODE 0 registers; else error log) + :227-229 (requests blocked until registered)',
  },
  {
    functionName: 'sendStreamsMessage',
    kind: 'integer',
    fields: [],
    evidence: 'background.js:264-289 (0 / SEND_MESSAGE_ERROR_CODES -1..-6, UNKNOWN_ERROR fallback)',
  },
  {
    functionName: 'closeClient',
    kind: 'integer',
    fields: [],
    evidence: 'main.a563641a.js @11215 (promise value compared === 0 to dispatch client-open state)',
  },
  {
    functionName: 'getOperatingSystemInfo',
    kind: 'object',
    fields: ['64bit', 'operating_system'],
    evidence: 'main.a563641a.js module 80344 @2166060 ({"64bit":!1,operating_system:""} reducer shape; substring-matched)',
  },
  {
    functionName: 'openPathSelector',
    kind: 'object',
    fields: ['errorcode', 'path', 'javaPath'],
    evidence: 'main.a563641a.js @1690083 + @1690652 (e.errorcode 0/1/2; e.javaPath override; e.path)',
  },
  {
    functionName: 'getDesktopDimensions',
    kind: 'object',
    fields: ['width', 'height'],
    evidence: 'main.a563641a.js @2058651 (fallback {width:1200,height:1e3})',
  },
  {
    functionName: 'getMaxMemory',
    kind: 'number',
    fields: [],
    evidence: 'main.a563641a.js @2058107 (fallback ||9999)',
  },
  {
    functionName: 'getDefaultMemory',
    kind: 'number',
    fields: [],
    evidence: 'main.a563641a.js @2058107 region (fallback ||1024)',
  },
  {
    functionName: 'getMinecraftDir',
    kind: 'string',
    fields: [],
    evidence: 'main.a563641a.js @2058107 region (fallback || jsonStorage client_mc_path || "")',
  },
  {
    functionName: 'getJavaDir',
    kind: 'string',
    fields: [],
    evidence: 'main.a563641a.js @2058107 region (fallback || jsonStorage client_java_path || "")',
  },
  {
    functionName: 'getDefaultMinecraftDir',
    kind: 'string',
    fields: [],
    evidence: 'main.a563641a.js @2058107 region (fallback || "")',
  },
  {
    functionName: 'getDefaultJavaDir',
    kind: 'string',
    fields: [],
    evidence: 'main.a563641a.js @2058107 region (fallback || "")',
  },
  {
    functionName: 'isClientOpen',
    kind: 'boolean',
    fields: [],
    evidence: 'main.a563641a.js @1652043 region (awaited in if)',
  },
  {
    functionName: 'isBLCLaunchedOnBoot',
    kind: 'boolean',
    fields: [],
    evidence: 'main.a563641a.js @2059739 (fallback ||!1)',
  },
  {
    functionName: 'launchClient',
    kind: 'opaque',
    fields: [],
    evidence:
      'REJECTION: the promise resolution value is never consumed in the shipped renderer; the launch status code travels on the done callback (index 6). Do not type the promise value as the statusCode.',
  },
];
