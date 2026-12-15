// checkForJarUpdates reconstruction.
//
// Recovered sources:
// - reference/asar/app/static/js/main.a563641a.js webpack module 34205: the
//   raw patcher state -> UI phase map. Object key order is the recovered
//   machine order; `a = Object.keys(o)` sliced into 9 phases
//   (2+3+6+24+4+5+2+7+1 = 54, matches reconnaissance/RENDERER.md).
// - The renderer call site: invokeLaunchAppMethod('checkForJarUpdates',
//   uuid, v1, v2, v3, v4, v5, onData, onDone) — six value arguments followed
//   by two callbacks. onData receives a JSON string parsed by the renderer as
//   { type, extra_data }; onDone receives an integer completion code.
// - The renderer's data-callback switch, which fixes which extra_data fields
//   each state carries (percent / bytesPerSec / name / fileName).
//
// NOT-RECONSTRUCTED (deliberately absent; do not add without evidence):
// - patching-server contact, download pipelines, jar/asset file layout and
//   hash logic (the contactingPatchingServer / hashing / zip / patch states
//   are emitted as progress events only),
// - the semantics of the six value arguments beyond arg 0 being a uuid string
//   passed through by the renderer (the call site sends `e || ""` there),
// - the native return value of checkForJarUpdates and the real callback
//   timing. This host returns undefined immediately and streams the state
//   walk on the event loop; completion is reported through the recovered
//   done-callback protocol only.

import { LaunchAppFunction } from './registry';

// Raw patcher state in recovered order (module 34205 key order) with its UI
// phase identifier. `updateDone` maps to the `completed` phase.
export interface JarUpdateState {
  readonly name: string;
  readonly phase: string;
}

export const JAR_UPDATE_STATES: readonly JarUpdateState[] = [
  { name: 'baseCheck', phase: 'baseCheck' },
  { name: 'cancellingBackgroundPatching', phase: 'baseCheck' },
  { name: 'hashMojangJarHashProgress', phase: 'checkingVersion' },
  { name: 'jarHashProgress', phase: 'checkingVersion' },
  { name: 'checkTargetJarHashProgress', phase: 'checkingVersion' },
  { name: 'contactingPatchingServer', phase: 'prepareForUpdate' },
  { name: 'readingPatchData', phase: 'prepareForUpdate' },
  { name: 'checkingJSON', phase: 'prepareForUpdate' },
  { name: 'creatingDirectory', phase: 'prepareForUpdate' },
  { name: 'creatingPatchingDirectory', phase: 'prepareForUpdate' },
  { name: 'writingJsonFile', phase: 'prepareForUpdate' },
  { name: 'scanningBadlionAssets', phase: 'badlionAssets' },
  { name: 'readingBadlionAssetsJson', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetsJson', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetsJsonDownloadReceiveRate', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetsJsonDownloadPercentComplete', phase: 'badlionAssets' },
  { name: 'readingCache', phase: 'badlionAssets' },
  { name: 'loadingCache', phase: 'badlionAssets' },
  { name: 'cleanupOldFiles', phase: 'badlionAssets' },
  { name: 'checkingCache', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssets', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetsDownloadReceiveRate', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetsDownloadPercentComplete', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetsZipDownloadReceiveRate', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetsZipDownloadPercentComplete', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetPatch', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetPatchDownloadReceiveRate', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetPatchDownloadPercentComplete', phase: 'badlionAssets' },
  { name: 'patchBadlionAssetFile', phase: 'badlionAssets' },
  { name: 'unzipBadlionAssetsPercentComplete', phase: 'badlionAssets' },
  { name: 'deletingBadlionAssetsZipFile', phase: 'badlionAssets' },
  { name: 'downloadIndividualBadlionAssets', phase: 'badlionAssets' },
  { name: 'buildingCache', phase: 'badlionAssets' },
  { name: 'buildCache', phase: 'badlionAssets' },
  { name: 'writingCache', phase: 'badlionAssets' },
  { name: 'parsingDependencies', phase: 'downloadMcDependencies' },
  { name: 'dependencyDownloadReceiveRate', phase: 'downloadMcDependencies' },
  { name: 'dependencyDownloadPercentComplete', phase: 'downloadMcDependencies' },
  { name: 'checkNativeDependency', phase: 'downloadMcDependencies' },
  { name: 'assetsDownloadReceiveRate', phase: 'downloadGameAssets' },
  { name: 'assetsDownloadPercentComplete', phase: 'downloadGameAssets' },
  { name: 'parsingAssets', phase: 'downloadGameAssets' },
  { name: 'checkAssets', phase: 'downloadGameAssets' },
  { name: 'downloadAssets', phase: 'downloadGameAssets' },
  { name: 'patchDownloadDownloadReceiveRate', phase: 'downloadPatch' },
  { name: 'patchDownloadDownloadPercentComplete', phase: 'downloadPatch' },
  { name: 'patchDataProgress', phase: 'patchFiles' },
  { name: 'loadOriginalJarProgress', phase: 'patchFiles' },
  { name: 'patchFilesProgress', phase: 'patchFiles' },
  { name: 'copyJarProgress', phase: 'patchFiles' },
  { name: 'addFilesProgress', phase: 'patchFiles' },
  { name: 'verifyJar', phase: 'patchFiles' },
  { name: 'writeJarPercentComplete', phase: 'patchFiles' },
  { name: 'updateDone', phase: 'completed' },
];

// Progress event the renderer handles before the patcher states: opens the
// jar-patcher panel and drives the patch-preparation UI
// (reconnaissance/RENDERER.md, jar-update callback protocol).
export const JAR_UPDATE_FOUND_EVENT = 'updateFound';
// Observed by the renderer (`case 'assetsUpdateFound'`); its trigger
// conditions are not statically recoverable, so it is not emitted.
export const JAR_UPDATE_ASSETS_FOUND_EVENT = 'assetsUpdateFound';

// Completion code protocol: 0 is success. Nonzero codes route to distinct
// renderer error modals. Statically observed in the renderer done-callback
// switch (main.a563641a.js, module 50188 strings):
//   -9, -13, -26 -> connection/firewall error
//   -23           -> Minecraft version not available anymore
//   -25           -> version still in development
//   -27           -> assets-error dispatch
//   -29           -> assets update failure (.minecraft/assets/blclient)
//   -31           -> beta-access modal
//   -32           -> offline-mode modal with retry
//   -33           -> client already open
//   -34           -> unlabeled error string
//   -36           -> silent return
//   default       -> generic "Error updating jar." with the code appended
// This reconstruction always completes successfully.
export const JAR_UPDATE_SUCCESS_CODE = 0;

// extra_data field shapes, recovered from the renderer data-callback switch.
// Values are placeholders: the real numbers and file names are produced by the
// native patcher and are not statically recoverable. `fileName` uses the
// renderer's own fallback constant for a missing extra_data.fileName.
export type JarUpdateExtraDataShape =
  | 'none'
  | 'percent'
  | 'percentBytesPerSec'
  | 'namePercentBytesPerSec'
  | 'name'
  | 'fileNamePercent'
  | 'fileName';

export interface JarUpdateExtraData {
  fileName?: string;
  percent?: number;
  name?: string;
  bytesPerSec?: number;
}

const PLACEHOLDER_FILE_NAME = 'BLClient.jar';
const PLACEHOLDER_ASSET_NAME = '';
const PLACEHOLDER_BYTES_PER_SEC = 0;

const EXTRA_DATA_SHAPES: Record<string, JarUpdateExtraDataShape> = {
  hashMojangJarHashProgress: 'percent',
  jarHashProgress: 'percent',
  checkTargetJarHashProgress: 'percent',
  checkingCache: 'percent',
  downloadIndividualBadlionAssets: 'percent',
  checkAssets: 'percent',
  downloadAssets: 'percent',
  buildCache: 'percent',
  unzipBadlionAssetsPercentComplete: 'percent',
  downloadBadlionAssetsJson: 'percentBytesPerSec',
  downloadBadlionAssetsJsonDownloadReceiveRate: 'percentBytesPerSec',
  downloadBadlionAssetsJsonDownloadPercentComplete: 'percentBytesPerSec',
  downloadBadlionAssetsZipDownloadReceiveRate: 'percentBytesPerSec',
  downloadBadlionAssetsZipDownloadPercentComplete: 'percentBytesPerSec',
  patchDownloadDownloadReceiveRate: 'percentBytesPerSec',
  patchDownloadDownloadPercentComplete: 'percentBytesPerSec',
  dependencyDownloadReceiveRate: 'namePercentBytesPerSec',
  dependencyDownloadPercentComplete: 'namePercentBytesPerSec',
  assetsDownloadReceiveRate: 'namePercentBytesPerSec',
  assetsDownloadPercentComplete: 'namePercentBytesPerSec',
  downloadBadlionAssets: 'namePercentBytesPerSec',
  downloadBadlionAssetsDownloadReceiveRate: 'namePercentBytesPerSec',
  downloadBadlionAssetsDownloadPercentComplete: 'namePercentBytesPerSec',
  downloadBadlionAssetPatch: 'namePercentBytesPerSec',
  downloadBadlionAssetPatchDownloadReceiveRate: 'namePercentBytesPerSec',
  downloadBadlionAssetPatchDownloadPercentComplete: 'namePercentBytesPerSec',
  checkNativeDependency: 'name',
  patchBadlionAssetFile: 'name',
  patchDataProgress: 'fileNamePercent',
  loadOriginalJarProgress: 'fileNamePercent',
  patchFilesProgress: 'fileNamePercent',
  copyJarProgress: 'fileNamePercent',
  addFilesProgress: 'fileNamePercent',
  writeJarPercentComplete: 'fileNamePercent',
  verifyJar: 'fileName',
};

// Call layout: six value arguments, then the data callback, then the done
// callback. The value-argument semantics are not reconstructed; they are
// validated defensively (present, not a function; uuid is a string because
// the renderer sends `e || ""` there) and otherwise passed through untouched.
export const CHECK_FOR_JAR_UPDATES_VALUE_ARGS = 6;
export const CHECK_FOR_JAR_UPDATES_DATA_CALLBACK_INDEX = 6;
export const CHECK_FOR_JAR_UPDATES_DONE_CALLBACK_INDEX = 7;

export type JarUpdateDataCallback = (payload: string) => void;
export type JarUpdateDoneCallback = (code: number) => void;

interface ValidatedJarUpdateArgs {
  valueArgs: unknown[];
  onData: JarUpdateDataCallback;
  onDone: JarUpdateDoneCallback;
}

function validateCheckForJarUpdatesArgs(args: unknown[]): ValidatedJarUpdateArgs {
  const expected = CHECK_FOR_JAR_UPDATES_DONE_CALLBACK_INDEX + 1;
  if (args.length !== expected) {
    throw new Error(
      `checkForJarUpdates: expected ${expected} arguments (6 value arguments + data callback + done callback), received ${args.length}`,
    );
  }
  if (typeof args[0] !== 'string') {
    throw new Error('checkForJarUpdates: argument 0 (uuid) must be a string');
  }
  for (let index = 1; index < CHECK_FOR_JAR_UPDATES_VALUE_ARGS; index += 1) {
    const value = args[index];
    if (value === undefined || typeof value === 'function') {
      throw new Error(
        `checkForJarUpdates: argument ${index} must be a value argument (semantics not reconstructed; shape validated only)`,
      );
    }
  }
  if (typeof args[CHECK_FOR_JAR_UPDATES_DATA_CALLBACK_INDEX] !== 'function') {
    throw new Error('checkForJarUpdates: argument 6 must be the progress data callback');
  }
  if (typeof args[CHECK_FOR_JAR_UPDATES_DONE_CALLBACK_INDEX] !== 'function') {
    throw new Error('checkForJarUpdates: argument 7 must be the completion code callback');
  }
  return {
    valueArgs: args.slice(0, CHECK_FOR_JAR_UPDATES_VALUE_ARGS),
    onData: args[CHECK_FOR_JAR_UPDATES_DATA_CALLBACK_INDEX] as JarUpdateDataCallback,
    onDone: args[CHECK_FOR_JAR_UPDATES_DONE_CALLBACK_INDEX] as JarUpdateDoneCallback,
  };
}

// Placeholder percent: a monotonic whole-run progression. The real per-state
// percentages come from the native patcher (not statically recoverable).
function placeholderPercent(stateIndex: number): number {
  return Math.round(((stateIndex + 1) / JAR_UPDATE_STATES.length) * 100);
}

function buildExtraData(state: JarUpdateState, stateIndex: number): JarUpdateExtraData {
  const shape = EXTRA_DATA_SHAPES[state.name] ?? 'none';
  const percent = placeholderPercent(stateIndex);
  switch (shape) {
    case 'percent':
      return { percent };
    case 'percentBytesPerSec':
      return { percent, bytesPerSec: PLACEHOLDER_BYTES_PER_SEC };
    case 'namePercentBytesPerSec':
      return { name: PLACEHOLDER_ASSET_NAME, percent, bytesPerSec: PLACEHOLDER_BYTES_PER_SEC };
    case 'name':
      return { name: PLACEHOLDER_ASSET_NAME };
    case 'fileNamePercent':
      return { fileName: PLACEHOLDER_FILE_NAME, percent };
    case 'fileName':
      return { fileName: PLACEHOLDER_FILE_NAME };
    default:
      return {};
  }
}

// Runs the recovered state machine: emits updateFound (synchronously, as the
// native call would invoke its callback during execution), then walks the 54
// raw states in recovered order on the event loop, then reports the completion
// code through the done callback. Event-loop scheduling is a host artifact;
// the real pacing comes from the native patcher and is not reconstructed.
function runJarUpdateWalk(onData: JarUpdateDataCallback, onDone: JarUpdateDoneCallback): void {
  onData(JSON.stringify({ type: JAR_UPDATE_FOUND_EVENT, extra_data: { fileName: PLACEHOLDER_FILE_NAME } }));

  const walkState = (stateIndex: number): void => {
    if (stateIndex >= JAR_UPDATE_STATES.length) {
      onDone(JAR_UPDATE_SUCCESS_CODE);
      return;
    }
    const state = JAR_UPDATE_STATES[stateIndex];
    onData(JSON.stringify({ type: state.name, extra_data: buildExtraData(state, stateIndex) }));
    setImmediate(() => walkState(stateIndex + 1));
  };
  setImmediate(() => walkState(0));
}

export function reconstructCheckForJarUpdates(): LaunchAppFunction {
  return (...args: unknown[]) => {
    const { onData, onDone } = validateCheckForJarUpdatesArgs(args);
    runJarUpdateWalk(onData, onDone);
    // Native return value not statically recoverable; the renderer consumes
    // the done callback, not the invoke response.
    return undefined;
  };
}
