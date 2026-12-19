"use strict";
// Window-state persistence factory, reconstructed from app/background.js
// 44-134 (module-scope `createWindow`). The bundle persists per-window
// bounds through fs-jetpack (background.js:11, "fs-jetpack" dependency):
// `window-state-<name>.json` inside the Electron userData directory, read
// on creation and saved atomically on every 'close'. This module replaces
// the jetpack calls with the equivalent fs contract (read JSON or
// undefined on missing/corrupt; atomic write via temp file + rename) so no
// new npm dependency enters the reconstruction.
//
// Call sites: `createWindow('main', windowSettings)` (888) and
// `createWindow('chat', chatWindowSettings)` (2346). The Microsoft OAuth
// windows are created directly and are NOT state-persisted.
//
// Recovered quirks preserved verbatim:
// - windowWithinBounds (87-98) requires ALL of x/y/width/height to be
//   TRUTHY — a window resting at x=0 or y=0 fails the check and is reset
//   to centered defaults on the next launch.
// - saveState (123-131) skips the position update while minimized or
//   maximized, but still writes the file.
// - The disabled non-resizable default-size block (76-78) is kept as a
//   comment, as in the bundle.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createWindow = void 0;
const path_1 = require("path");
function createWindow(deps, name, options) {
    // const userDataDir = jetpack.cwd(electron.app.getPath('userData')) (45)
    const stateStoreFile = 'window-state-' + name + '.json';
    const stateStorePath = (0, path_1.join)(deps.userDataPath, stateStoreFile);
    const defaultSize = {
        width: options.width,
        height: options.height,
    };
    let state = {};
    let win;
    const restore = () => {
        let restoredState;
        try {
            // jetpack.read(stateStoreFile, 'json'): undefined for a missing file;
            // corrupt JSON surfaces here and falls into the bundle's catch.
            const parsed = JSON.parse(deps.fs.readFileSync(stateStorePath, 'utf8'));
            if (parsed) {
                const candidate = parsed;
                restoredState = candidate;
                // In case they are under our requirements (59-67)
                if (candidate.width && options.minWidth && candidate.width < options.minWidth) {
                    candidate.width = options.minWidth;
                }
                if (candidate.height && options.minHeight && candidate.height < options.minHeight) {
                    candidate.height = options.minHeight;
                }
            }
        }
        catch {
            // For some reason json can't be read (might be corrupted).
            // No worries, we have defaults.
        }
        // if (!options.resizable) {
        //   restoredState = Object.assign({}, restoredState, defaultSize);
        // }
        if (restoredState) {
            return Object.assign({}, defaultSize, restoredState);
        }
        else {
            return {};
        }
    };
    const getCurrentPosition = () => {
        const position = win.getPosition();
        const size = win.getSize();
        return {
            x: position[0],
            y: position[1],
            width: size[0],
            height: size[1],
        };
    };
    const windowWithinBounds = (windowState, bounds) => {
        if (windowState.x && windowState.y && windowState.width && windowState.height) {
            return (windowState.x >= bounds.x &&
                windowState.y >= bounds.y &&
                windowState.x + windowState.width <= bounds.x + bounds.width &&
                windowState.y + windowState.height <= bounds.y + bounds.height);
        }
        else {
            return false;
        }
    };
    const resetToDefaults = () => {
        const bounds = deps.screen.getPrimaryDisplay().bounds;
        if (defaultSize && defaultSize.width && defaultSize.height) {
            return Object.assign({}, defaultSize, {
                x: (bounds.width - defaultSize.width) / 2,
                y: (bounds.height - defaultSize.height) / 2,
            });
        }
        else {
            return {};
        }
    };
    const ensureVisibleOnSomeDisplay = (windowState) => {
        const visible = deps.screen.getAllDisplays().some((display) => {
            return windowWithinBounds(windowState, display.bounds);
        });
        if (!visible) {
            // Window is partially or fully not visible now.
            // Reset it to safe defaults.
            return resetToDefaults();
        }
        return windowState;
    };
    const saveState = () => {
        if (!win.isMinimized() && !win.isMaximized()) {
            state = Object.assign(state, getCurrentPosition());
        }
        try {
            // jetpack.write(stateStoreFile, state, { atomic: true }): serialize to
            // JSON and replace the file atomically (temp file + rename).
            const tempPath = stateStorePath + '.tmp';
            deps.fs.writeFileSync(tempPath, JSON.stringify(state));
            deps.fs.renameSync(tempPath, stateStorePath);
        }
        catch (e) {
            deps.logger.error('failed to save state', e);
        }
    };
    state = ensureVisibleOnSomeDisplay(restore());
    win = new deps.BrowserWindow(Object.assign({}, options, state));
    win.on('close', saveState);
    return win;
}
exports.createWindow = createWindow;
//# sourceMappingURL=window-state.js.map