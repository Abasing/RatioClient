/**
 * Version select and version slice, recovered from the 4.5.12 bundle
 * (app/static/js/main.a563641a.js module 34380 declared in the formatted copy
 * recovered/renderer/modules/34380-version-select.js; slice barrel 36916 over
 * the action creators 73891, the selectors 68462 and the action-type table
 * 56536; helpers gn/W5/Bx from 26463 — gn already lives in src/server-list.js
 * as compareVersions, W5/Bx are carried here).
 *
 * Module 34380 (11006 F5) semantics, recovered verbatim:
 * - Mount: `launcherApp.invokeLaunchAppMethod("getAvailableVersions", cb)`;
 *   the callback JSON.parses `{versions: [...]}`, dispatches the
 *   SET_AVAIL_VERSIONS payload, prunes `recently_used_versions` (keys not in
 *   the current list and not "snapshots" are deleted; the pruned map is
 *   written back only when something changed; an empty map skips the whole
 *   block), then checks whether any entry version CONTAINS the stored
 *   `mcVersion` — when none does, the default {value, label} = module
 *   56492's "1.8.9" is selected. Any throw is logged as
 *   "error getting client variable bounds from electron".
 * - Option building: entries {buildType, latest, displayName, version} are
 *   deduped by value; TEST/TEST3 entries are included only for testers and
 *   INSIDER/INSIDER3 only for insiders (the same visibility rules the
 *   launcher's recovered version-manifest.ts:92-95 documents); PRODUCTION/
 *   PRODUCTION3/PRODUCTION4 are public. Versions matching the legacy pattern
 *   /^(1.7.10|1.14.4|1.15.2|1.16.4|1.20.2|1.20.6|1.19.2|1.20)$/ get the
 *   "{version} (legacy)" label. The first `latest: true` entry becomes the
 *   resolved latest version and prepends {value: "latest", label:
 *   "latest ({version})"}. The recovered `t.version !== r && Kq(t.version)`
 *   right after assigning r = t.version is a shipped no-op (always false);
 *   preserved as a documented dead branch.
 * - Selection (k): "latest" resolves to the captured latest version string
 *   and dispatches Bn(value, isLatest) which PERSISTS jsonStorage
 *   "mcVersion" and "latestReleaseSelected" (module 73891) before the
 *   VERSION_CHANGE dispatch.
 * - Loaded default (i/l): the slice's selected version (HF) or 56492's
 *   "1.8.9", with the legacy label rewrite; when the QL selector
 *   (latestReleaseSelected) is set the selection switches to "latest".
 * - Render: a "Version" uppercase label (16px, rgba(255,255,255,0.5),
 *   pointer-events none, left 15px) beside the select box (#1C1C1C /
 *   rgba(255,255,255,0.2) border, radius 8, height 38px, text-align end,
 *   semibold, hover #303030); the loading state shows a 15px spinner and
 *   "Loading...". The react-select menu (max/min height 145) is rendered as
 *   a plain dropdown list with the kit palette (newColors.dark.night
 *   #1f1f1f, selected option border var(--launcher-accent-colour,
 *   newColors.dark.blue #1dc3ff), option radius 12, transitions.duration
 *   "200ms" — constants recovered from the kit theme module in the bundle).
 *
 * The version slice state shape is inferred from the 68462 selectors
 * (state.version.{version, latestReleaseSelected, availableVersions,
 * latestVersion, appVersion}); initial values follow 34380's usage (empty
 * list, falsy selection until loaded). The slice reducer module itself is
 * unrecovered and stays a named gap.
 */

/** Module 56536 export A: the version-slice action-type table. */
export const VERSION_ACTION_TYPES = {
  VERSION_CHANGE: 'VERSION_CHANGE',
  SET_AVAIL_VERSIONS: 'SET_AVAIL_VERSIONS',
  SET_LATEST_VERSION: 'SET_LATEST_VERSION',
  UPDATE_RECENT_VERSIONS: 'UPDATE_RECENT_VERSIONS',
};

/** Module 68462 exports (minified keys preserved). */
export const versionSelectors = {
  HF: (state) => state.version.version,
  QL: (state) => state.version.latestReleaseSelected,
  tn: (state) => state.version.availableVersions,
  CA: (state) => state.version.latestVersion,
  su: (state) => state.version.appVersion,
};

/** Module 56492 export j (the same constant src/server-list.js carries as DEFAULT_MC_VERSION). */
export const DEFAULT_VERSION = '1.8.9';
/** Module 34380 legacy-version pattern. */
export const LEGACY_VERSION_PATTERN = /^(1.7.10|1.14.4|1.15.2|1.16.4|1.20.2|1.20.6|1.19.2|1.20)$/;
/** Kit theme constants recovered from the style dictionary module. */
export const KIT_THEME = {
  night: '#1f1f1f',
  blue: '#1dc3ff',
  transitionDuration: '200ms',
};

/** Module 26463 export W5: truncate at the first space at or after `index`. */
export const truncateAtWord = (text, index) => {
  const space = text.indexOf(' ', index);
  return space === -1 ? text : `${text.substring(0, space)}...`;
};

/** Module 26463 export Bx: number -> "#rrggbb" (hex padded to 6). */
export const toColorHex = (value) => `#${value.toString(16).padEnd(6, '0')}`;

/** Initial slice state (shape from 68462 selectors, values from 34380 usage). */
export const createInitialVersionState = () => ({
  version: {
    version: null,
    latestReleaseSelected: false,
    availableVersions: [],
    latestVersion: null,
    appVersion: null,
  },
});

/** Module 73891 action creators (thunks; Bn persists before dispatching). */
export const createVersionActions = (storage, dispatch) => ({
  Bn: (version, latestReleaseSelected) => {
    storage.set('mcVersion', version);
    storage.set('latestReleaseSelected', latestReleaseSelected);
    dispatch({ type: VERSION_ACTION_TYPES.VERSION_CHANGE, payload: { version, latestReleaseSelected } });
  },
  Pg: (availableVersions) => dispatch({ type: VERSION_ACTION_TYPES.SET_AVAIL_VERSIONS, payload: { availableVersions } }),
  Kq: (latestVersion) => dispatch({ type: VERSION_ACTION_TYPES.SET_LATEST_VERSION, payload: { latestVersion } }),
});

/**
 * Module 34380 option builder: dedupe by value, the recovered build-type
 * gates, legacy labels and the "latest" entry. Returns {options,
 * latestVersion} where latestVersion is the captured `latest: true` version.
 */
export const buildVersionOptions = (versions, { isTester = false, isInsider = false } = {}) => {
  const options = [];
  let latestVersion = '';
  versions.forEach((entry) => {
    const { buildType, latest, displayName, version } = entry;
    const push = (value, label) => {
      if (options.map((option) => option.value).includes(value)) return;
      if (value.match(LEGACY_VERSION_PATTERN)) {
        options.push({ value, label: `${label || value} (legacy)` });
      } else {
        options.push({ value, label: label || value });
      }
    };
    if (isTester && (buildType === 'TEST' || buildType === 'TEST3')) push(version, displayName);
    if (isInsider && (buildType === 'INSIDER' || buildType === 'INSIDER3')) push(version, displayName);
    if (version && (buildType === 'PRODUCTION' || buildType === 'PRODUCTION3' || buildType === 'PRODUCTION4')) push(version, displayName);
    if (latest) {
      latestVersion = version;
      // Recovered shipped no-op: `t.version !== r && Kq(t.version)` can never
      // fire because r was just assigned t.version; the Kq dispatch is dead
      // code in the original and is not reproduced here.
    }
  });
  if (latestVersion) options.unshift({ value: 'latest', label: `latest (${latestVersion})` });
  return { options, latestVersion };
};

export const createVersionSelectController = ({
  bridge,
  storage,
  isTester = () => false,
  isInsider = () => false,
  logger = null,
  onStateChange = () => {},
} = {}) => {
  let state = createInitialVersionState();
  let loading = true;
  let latestVersion = '';
  const listeners = new Set();
  const emit = () => listeners.forEach((listener) => listener(getState()));
  const getState = () => ({ ...state, loading, latestVersion });

  const dispatch = (action) => {
    if (action.type === VERSION_ACTION_TYPES.VERSION_CHANGE) {
      state = { ...state, version: { ...state.version, version: action.payload.version, latestReleaseSelected: action.payload.latestReleaseSelected } };
    } else if (action.type === VERSION_ACTION_TYPES.SET_AVAIL_VERSIONS) {
      state = { ...state, version: { ...state.version, availableVersions: action.payload.availableVersions } };
    } else if (action.type === VERSION_ACTION_TYPES.SET_LATEST_VERSION) {
      state = { ...state, version: { ...state.version, latestVersion: action.payload.latestVersion } };
    }
    emit();
  };
  const actions = createVersionActions(storage, dispatch);

  // Recovered k(): "latest" resolves to the captured latest version.
  const selectVersion = (value) => {
    const isLatest = value === 'latest';
    const resolved = isLatest ? latestVersion : value;
    actions.Bn(resolved, isLatest);
  };

  // The loaded-state default (i/l): slice version or 56492's 1.8.9 with the
  // legacy label rewrite; QL switches the selection to "latest" (the
  // recovered `y && ((i = "latest"), l = ..., k(i))` branch). Returns the
  // effective selection after the flip.
  const applyLoadedSelection = (latestReleaseSelected) => {
    let selected = versionSelectors.HF(state) || DEFAULT_VERSION;
    if (latestReleaseSelected) {
      selectVersion('latest');
      selected = versionSelectors.HF(state) || selected;
    }
    return selected;
  };

  // Recovered mount effect.
  const loadVersions = async () => {
    try {
      if (bridge.invokeLaunchAppMethod) {
        await new Promise((resolve) => {
          bridge.invokeLaunchAppMethod('getAvailableVersions', (payload) => {
            const { versions } = JSON.parse(payload);
            actions.Pg(versions);
            // Recovered recently_used_versions pruning.
            const recent = storage.get('recently_used_versions') ?? {};
            let changed = false;
            if (Object.keys(recent).length > 0) {
              const current = versions.map((entry) => entry.version);
              Object.keys(recent).forEach((key) => {
                if (!current.includes(key) && key !== 'snapshots') {
                  delete recent[key];
                  changed = true;
                }
              });
              if (changed) storage.set('recently_used_versions', recent);
            }
            const list = versions;
            const storedMcVersion = storage.get('mcVersion');
            let included = false;
            list.forEach((entry) => {
              if (entry.version.includes(storedMcVersion)) included = true;
            });
            if (!included) selectVersion(DEFAULT_VERSION);
            loading = false;
            computeOptions();
            applyLoadedSelection(versionSelectors.QL(state));
            resolve();
          });
        });
      }
    } catch (error) {
      if (logger && logger.error) logger.error('error getting client variable bounds from electron', error);
    }
    emit();
    return getState();
  };

  // The recovered render loop captures `e = t.version` for the latest entry;
  // the controller captures it whenever the options are computed.
  const computeOptions = () => {
    const result = buildVersionOptions(versionSelectors.tn(state), { isTester: isTester(), isInsider: isInsider() });
    latestVersion = result.latestVersion;
    return result;
  };

  return {
    loadVersions,
    selectVersion,
    subscribe: (listener) => {
      listeners.add(listener);
      listener(getState());
      return () => listeners.delete(listener);
    },
    buildOptions: computeOptions,
    applyLoadedSelection,
    getState,
  };
};

/**
 * Plain-DOM version select mirroring the recovered render: the "Version"
 * label, the loading state (spinner + "Loading...") and the loaded dropdown
 * with the kit palette. The react-select behaviors (menu height 145, hover
 * borders) are kept to the recovered constants.
 */
export const mountVersionSelect = (root, controller, { documentRef = document } = {}) => {
  const wrap = documentRef.createElement('div');
  wrap.className = 'version-select-block';
  wrap.setAttribute('style', 'display: flex; align-items: center; justify-content: center; width: 100%;');

  const label = documentRef.createElement('span');
  label.textContent = 'Version';
  label.setAttribute(
    'style',
    'pointer-events: none; user-select: none; color: rgba(255, 255, 255, 0.5); position: relative; width: 0px; left: 15px; font-size: 16px; text-transform: uppercase; white-space: nowrap; font-weight: 600; z-index: 1;',
  );

  const box = documentRef.createElement('div');
  box.className = 'version-select-box';
  box.setAttribute(
    'style',
    `background: #1c1c1c; width: 100%; border-radius: 4px;`,
  );
  const control = documentRef.createElement('select');
  control.setAttribute(
    'style',
    `background-color: #1c1c1c; border: solid 1px rgba(255, 255, 255, 0.2); box-shadow: none; cursor: pointer; border-radius: 8px; min-height: 38px; height: 38px; text-align: end; font-weight: 600; width: 100%; color: rgba(255, 255, 255, 0.5); transition: 0.2s background ease-in-out;`,
  );
  control.addEventListener('change', () => controller.selectVersion(control.value));
  box.appendChild(control);
  wrap.append(label, box);

  const render = (state) => {
    control.replaceChildren();
    if (state.loading) {
      const option = documentRef.createElement('option');
      option.textContent = 'Loading...';
      control.appendChild(option);
      control.disabled = true;
      return;
    }
    control.disabled = false;
    const { options } = controller.buildOptions();
    for (const option of options) {
      const node = documentRef.createElement('option');
      node.value = option.value;
      node.textContent = option.label;
      const current = versionSelectors.HF({ version: state.version });
      node.selected = current === option.value || (!current && option.value === DEFAULT_VERSION);
      control.appendChild(node);
    }
    control.setAttribute('data-max-menu-height', '145');
    control.setAttribute('data-menu-placement', 'auto');
  };

  const unsubscribe = controller.subscribe(render);
  render(controller.getState());
  root.appendChild(wrap);
  return { unsubscribe, control, wrap };
};
