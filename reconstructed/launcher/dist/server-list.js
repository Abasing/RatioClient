"use strict";
// Server-list and single-player discovery handlers (round 4), reconstructed
// from app/background.js:
//
// - get-server-list-file (1409-1457): reads <path>/servers.dat, parses it
//   with the NBT reader (src/nbt.ts, replacing the bundle's prismarine-nbt
//   2.5.0 dependency at background.js:15) and sends the WHOLE parsed tree
//   to the main window as server-list-received; the renderer reads
//   value.servers.value.value[i].{ip,name}.value (reconstructed/renderer/
//   src/server-list.js:404-416, bundle main.a563641a.js byte 1964092).
//   Every failure branch sends its recovered verbatim string as
//   server-list-error (1418, 1424, 1435, 1445, 1451, 1456).
// - readPngFile (1466-1480): world icon bytes as a base64 data URL (no PNG
//   validation in the bundle; any file converts).
// - readLevelFile (1483-1516): reads <folder>/level.dat, resolves
//   'SKIP_FOLDER' on ENOENT, rejects with the recovered wording otherwise;
//   the bundle has no return after its resolve/reject on read errors, so
//   the corrupt-payload log still fires before the flow returns — mirrored
//   here, including the promise settling before that log runs.
// - processFoldersInDirectory (1518-1589): walks <path>/saves with
//   withFileTypes, skips dotted folders (".DS_STORE" comment) and files,
//   sends one {levelInfo, image, index, folderName} world object per world
//   as single-player-list-received (icon path 1564-1574, no-icon path
//   1575-1584), clears badlion_quick_launch_worlds_v2.json to '{[]}' when
//   the saves folder is empty (1529-1540); per-folder and readdir errors
//   send the 'Error reading directory <path>: <err>' string (1585-1589,
//   1575-1578 outer).
// - get-single-player-list-file (1591-1621): path guard (1608-1615),
//   saves-folder guard clearing the quick-launch file (1610-1621), the
//   no-main-window log (1619).
//
// The bundle reads the file system through fs/promises with live
// `mainWindow?.webContents.send` lookups; the deps indirection keeps that
// liveness (getMainWindow re-read on every send) and stays offline-testable.
Object.defineProperty(exports, "__esModule", { value: true });
exports.handleGetSinglePlayerListFile = exports.processFoldersInDirectory = exports.readLevelFile = exports.readPngFile = exports.handleGetServerListFile = void 0;
const path_1 = require("path");
const single_player_1 = require("./single-player");
// lodash isObjectLike (used at 1420/1494): non-null object, Buffer included.
const isObjectLike = (value) => typeof value === 'object' && value !== null;
// Live main-window send mirroring the bundle's `mainWindow?.webContents.send`.
function sendToMain(deps, channel, payload) {
    const win = deps.getMainWindow();
    if (win && win.webContents) {
        win.webContents.send(channel, payload);
    }
}
const hasMainChannel = (win) => Boolean(win && !win.isDestroyed() && win.webContents);
// get-server-list-file (1409-1457).
function handleGetServerListFile(deps, channel) {
    const minecraftPath = channel;
    if (hasMainChannel(deps.getMainWindow())) {
        if (minecraftPath !== undefined) {
            const file = (0, path_1.join)(minecraftPath, 'servers.dat');
            if (deps.fs.existsSync(file)) {
                deps.fs.readFile(file, (err, data) => {
                    if (!data || err || !isObjectLike(data)) {
                        // String concatenation with the Error object, verbatim (1420-1421).
                        const result = 'Error parsing servers.dat' + err;
                        deps.logger.error(result);
                        sendToMain(deps, 'server-list-error', result);
                        return;
                    }
                    if (data.length === 0) {
                        const result = 'servers.dat file is empty';
                        deps.logger.error(result);
                        sendToMain(deps, 'server-list-error', result);
                        return;
                    }
                    // Parse servers.dat with nbt lib (1426).
                    try {
                        deps.parseNbt(data, (error, nbtData) => {
                            if (!nbtData ||
                                nbtData.type !== 'compound' ||
                                !nbtData.value?.servers) {
                                const result = 'servers.dat file is corrupt or empty';
                                deps.logger.error(result);
                                sendToMain(deps, 'server-list-error', result);
                                return;
                            }
                            // No error, all good we can parse the file. (1437)
                            sendToMain(deps, 'server-list-received', nbtData);
                        });
                    }
                    catch (parseError) {
                        const result = 'Error getting servers.dat to import default servers.';
                        deps.logger.error(result);
                        sendToMain(deps, 'server-list-error', result);
                    }
                });
            }
            else {
                const result = `Your servers.dat file isn't set correctly or missing.`;
                sendToMain(deps, 'server-list-error', result);
                return;
            }
        }
        else {
            const result = `Your minecraft path isn't set correctly or missing.`;
            sendToMain(deps, 'server-list-error', result);
            return;
        }
    }
    else {
        deps.logger.error('No main window during get-server-list-file call.');
    }
}
exports.handleGetServerListFile = handleGetServerListFile;
// readPngFile (1466-1480): icon bytes as a base64 data URL.
function readPngFile(deps, filePath) {
    return new Promise((resolve, reject) => {
        deps.fs.readFile(filePath, (err, data) => {
            if (err) {
                reject(err);
                return;
            }
            // Convert binary data to base64-encoded string (1473). The bundle
            // would throw on missing data, rejecting the promise the same way.
            const base64Data = Buffer.from(data).toString('base64');
            resolve(`data:image/png;base64,${base64Data}`);
        });
    });
}
exports.readPngFile = readPngFile;
// readLevelFile (1483-1516). The bundle settles the promise (resolve on
// ENOENT, reject otherwise) and then still runs the corrupt-payload log
// before returning — no return statement after the error branch — mirrored
// exactly, including the settled-promise no-op semantics.
function readLevelFile(deps, filePath) {
    return new Promise((resolve, reject) => {
        deps.fs.readFile((0, path_1.join)(`${filePath}`, 'level.dat'), (err, data) => {
            if (err) {
                if (err.code === 'ENOENT')
                    resolve('SKIP_FOLDER'); // level.dat does not exist in this folder
                reject(`Error parsing level.dat ${filePath}: ${err.message}`);
            }
            // Data object is wrong (1494).
            if (!data || !isObjectLike(data)) {
                const result = 'One or more level.dat files are corrupt or empty. Path: ' + filePath;
                deps.logger.error(result);
                return;
            }
            // Parse level.dat with nbt lib (1501).
            try {
                deps.parseNbt(data, (_error, nbtData) => {
                    if (!nbtData || nbtData.type !== 'compound') {
                        const result = 'File is corrupt or empty';
                        deps.logger.error(result);
                        sendToMain(deps, 'single-player-list-error', result);
                        return;
                    }
                    // Successful data read, pass the file contents through (1512).
                    resolve(nbtData);
                });
            }
            catch (parseError) {
                reject(`Error parsing level.dat ${filePath}: ${parseError.message}`);
            }
        });
    });
}
exports.readLevelFile = readLevelFile;
// Clears badlion_quick_launch_worlds_v2.json and reports the '{[]}' payload
// (1529-1540 empty-saves branch, 1613-1620 no-saves branch).
function writeEmptyQuickLaunch(deps, minecraftPath) {
    deps.fs.writeFile((0, path_1.join)(minecraftPath, single_player_1.QUICK_LAUNCH_WORLDS_FILE), single_player_1.EMPTY_QUICK_LAUNCH_PAYLOAD, () => {
        try {
            sendToMain(deps, 'get-single-player-json-received', single_player_1.EMPTY_QUICK_LAUNCH_PAYLOAD);
        }
        catch (sendError) {
            deps.logger.silly(`launcher quick launch worlds create failure. Error: ${sendError}`);
        }
    });
}
// processFoldersInDirectory (1518-1589).
async function processFoldersInDirectory(deps, minecraftPath) {
    let index = 0;
    try {
        const folders = await deps.fs.promises.readdir(`${minecraftPath}/saves`, { withFileTypes: true });
        if (folders.length === 0) {
            // Saves folder is empty, clear their quick launch json file. (1530)
            writeEmptyQuickLaunch(deps, minecraftPath);
            return;
        }
        for (const folder of folders) {
            const worldObject = { levelInfo: {}, image: '', index, folderName: '' };
            const folderPath = (0, path_1.join)(`${minecraftPath}/saves`, folder.name);
            const filePath = (0, path_1.join)(folderPath, 'icon.png');
            if (folder.name[0] === '.')
                continue; // Ignore folders that start with a period, like .DS_STORE
            if (!folder.isDirectory())
                continue; // Ignore files
            try {
                // Read level.dat for filename (1549).
                if (folderPath) {
                    const levelFileObject = await readLevelFile(deps, folderPath);
                    if (levelFileObject === 'SKIP_FOLDER')
                        continue; // level.dat does not exist in this folder
                    worldObject.levelInfo = levelFileObject;
                    // Look for icon.png, if nothing that's fine. (1554)
                    if (deps.fs.existsSync(filePath)) {
                        const pngDataString = await readPngFile(deps, filePath);
                        worldObject.image = pngDataString;
                        worldObject.folderName = folder.name;
                        // Built the object, send it out to app. (1566)
                        sendToMain(deps, 'single-player-list-received', worldObject);
                        index += 1; // Next folder in /saves directory
                    }
                    else {
                        worldObject.image = '';
                        worldObject.folderName = folder.name;
                        // Built the object, send it out to app. (1579)
                        sendToMain(deps, 'single-player-list-received', worldObject);
                        index += 1; // Next folder in /saves directory
                    }
                }
            }
            catch (folderError) {
                const result = `Error reading directory ${folderPath}: ${folderError}`;
                deps.logger.error(result);
                sendToMain(deps, 'single-player-list-error', result);
            }
        }
    }
    catch (readError) {
        const result = `Error reading directory ${minecraftPath}/saves: ${readError}`;
        deps.logger.error(result);
        sendToMain(deps, 'single-player-list-error', result);
    }
}
exports.processFoldersInDirectory = processFoldersInDirectory;
// get-single-player-list-file (1591-1621).
function handleGetSinglePlayerListFile(deps, channel) {
    const minecraftPath = channel;
    if (hasMainChannel(deps.getMainWindow())) {
        if (minecraftPath !== undefined) {
            if (deps.fs.existsSync(`${minecraftPath}/saves`)) {
                void processFoldersInDirectory(deps, `${minecraftPath}`);
            }
            else {
                // No saves folder, clear their quick launch json file. (1612)
                writeEmptyQuickLaunch(deps, minecraftPath);
            }
        }
        else {
            sendToMain(deps, 'single-player-list-error', single_player_1.MISSING_PATH_ERROR);
            return;
        }
    }
    else {
        deps.logger.error('No main window during get-single-player-list-file call.');
    }
}
exports.handleGetSinglePlayerListFile = handleGetSinglePlayerListFile;
//# sourceMappingURL=server-list.js.map