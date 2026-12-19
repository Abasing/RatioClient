"use strict";
// electron-updater wiring, reconstructed from the 4.5.12 main bundle
// (app/background.js; line numbers cited from the extracted file):
// - autoInstallOnAppQuit = false, autoDownload = false (1158-1163, 1242:
//   "disable autodownload...we trigger it instead")
// - every updater event is forwarded through queueUpdaterMessage (1121-1154):
//   while the updater component is not mounted, each message type holds a
//   500ms setInterval retry (timers map 683-690); a new event of the same
//   type replaces the pending timer, so events coalesce per type with the
//   latest args winning. 'updater-mounted' (1393-1396) only flips the flag;
//   the pending timers pick it up on their next tick.
// - payload fidelity (1182-1207): only download-progress carries data;
//   checking-for-update, update-available, update-not-available,
//   update-downloaded and error are forwarded without arguments.
// - update-downloaded install path (1182-1208): when the active window is
//   the updater window (getActiveWindow() === updaterWindow, 842-848),
//   ensureSafeQuitAndInstall (1108-1120) removes the app 'window-all-closed'
//   listener and every window's close/closed listeners, then: on macOS
//   setImmediate -> quitAndInstall(true, true); on Windows setTimeout 1000ms
//   -> native suicide() callback -> quitAndInstall(true, true) ->
//   handleShutdown() -> app.exit(). "This sequence must remain unchanged or
//   the bloody processes do not terminate and so the install fails".
// - startup check (1245-1262): checkForUpdates().then(token ->
//   downloadUpdate(token)) with a classified catch that queues 'error'.
//   downloadUpdate (1223-1237) classifies its own failure the same way.
// - the 'check-for-updates' IPC handler (1390-1392) is a BARE, not-awaited
//   autoUpdater.checkForUpdates(): no download trigger and no catch.
// - isNetworkError (1215-1221) compares error.message EXACTLY against six
//   Chromium network codes (electron-builder issue 2398).
// - errors are forwarded as a bare 'error' event (1209-1213); the app keeps
//   running.
Object.defineProperty(exports, "__esModule", { value: true });
exports.UpdaterController = exports.isNetworkError = void 0;
const updater_config_1 = require("./updater-config");
// Every message type the updater forwards to the updater window (timers map,
// background.js 683-690). Order is the recovered declaration order.
const UPDATE_MESSAGE_KEYS = [
    'checking-for-update',
    'update-available',
    'update-not-available',
    'download-progress',
    'update-downloaded',
    'error',
];
// isNetworkError (background.js 1215-1221): exact message equality, not a
// substring match. Six codes, recovered verbatim.
const NETWORK_ERROR_MESSAGES = [
    'net::ERR_INTERNET_DISCONNECTED',
    'net::ERR_PROXY_CONNECTION_FAILED',
    'net::ERR_CONNECTION_RESET',
    'net::ERR_CONNECTION_CLOSE',
    'net::ERR_NAME_NOT_RESOLVED',
    'net::ERR_CONNECTION_TIMED_OUT',
];
function isNetworkError(errorObject) {
    const message = errorObject instanceof Error ? errorObject.message : String(errorObject);
    return NETWORK_ERROR_MESSAGES.some((code) => message === code);
}
exports.isNetworkError = isNetworkError;
const defaultTimers = {
    setInterval: (handler, ms) => setInterval(handler, ms),
    clearInterval: (handle) => clearInterval(handle),
};
class UpdaterController {
    constructor(autoUpdater, log, forward, hooks, timers = defaultTimers) {
        this.autoUpdater = autoUpdater;
        this.log = log;
        this.forward = forward;
        this.mounted = false;
        this.hooks = hooks;
        this.timers = timers;
        this.queueTimers = {
            'checking-for-update': null,
            'update-available': null,
            'update-not-available': null,
            'download-progress': null,
            'update-downloaded': null,
            error: null,
        };
    }
    // queueUpdaterMessage (1121-1154): send immediately once mounted; while
    // unmounted, poll every 500ms per message type until the mount flag lands.
    queueUpdateMessage(message, ...args) {
        const sendMessage = () => {
            this.log.info(`Updater is mounted. Sending "${message}"...`);
            this.forward(message, ...args);
        };
        if (this.mounted) {
            sendMessage();
            return;
        }
        this.log.info(`Updater: Did not send "${message}" message as the updater component was not yet mounted.`);
        const oldTimer = this.queueTimers[message];
        if (oldTimer) {
            this.timers.clearInterval(oldTimer);
        }
        this.queueTimers[message] = this.timers.setInterval(() => {
            if (this.mounted) {
                const pending = this.queueTimers[message];
                if (pending) {
                    this.timers.clearInterval(pending);
                    this.queueTimers[message] = null;
                }
                sendMessage();
            }
            else {
                this.log.info(`Updater has not yet mounted. Message "${message}" queued...`);
            }
        }, 500);
    }
    init() {
        this.log.info('initializing autoupdater.');
        // Force installs to only happen when the client is being opened (1158).
        this.autoUpdater.autoInstallOnAppQuit = updater_config_1.AUTO_INSTALL_ON_APP_QUIT;
        // disable autodownload...we trigger it instead (1242).
        this.autoUpdater.autoDownload = updater_config_1.AUTO_DOWNLOAD;
        this.autoUpdater.logger = this.log;
        this.autoUpdater.channel = updater_config_1.UPDATE_CHANNEL;
        this.autoUpdater.setFeedURL(updater_config_1.UPDATE_FEED_URL);
        this.autoUpdater.on('checking-for-update', () => this.queueUpdateMessage('checking-for-update'));
        // 1189-1191: the original forwards no payload with update-available.
        this.autoUpdater.on('update-available', () => this.queueUpdateMessage('update-available'));
        // 1192-1194: no payload with update-not-available either.
        this.autoUpdater.on('update-not-available', () => this.queueUpdateMessage('update-not-available'));
        this.autoUpdater.on('download-progress', (data) => this.queueUpdateMessage('download-progress', data));
        this.autoUpdater.on('update-downloaded', () => {
            // 1182-1187: forwarded WITHOUT the update info payload.
            this.queueUpdateMessage('update-downloaded');
            if (this.hooks.isUpdaterWindowActive()) {
                this.log.verbose?.('updater is the active window, quitting and installing.');
                // Prevent hanging on macOS in newer versions (1191-1193).
                this.hooks.removeShutdownListeners();
                this.log.info('calling quitAndInstall');
                if (this.hooks.platform === 'darwin') {
                    this.hooks.scheduleImmediate(() => {
                        this.autoUpdater.quitAndInstall(true, true);
                        this.log.info('mac app quit & install was called');
                    });
                }
                else {
                    // This sequence must remain unchanged or the bloody processes do
                    // not terminate and so the install fails... (1194-1204)
                    this.hooks.scheduleTimeout(() => {
                        this.hooks.suicide(() => {
                            this.autoUpdater.quitAndInstall(true, true);
                            this.log.info('app quit & install was called');
                            this.hooks.handleShutdown();
                            this.hooks.exit();
                        });
                    }, 1000);
                }
            }
        });
        this.autoUpdater.on('error', (e) => {
            this.log.verbose?.('autoUpdater error received', e);
            this.log.verbose?.('sending error to active window.');
            // 1209-1213: bare 'error', no payload.
            this.queueUpdateMessage('error');
        });
    }
    // Startup check (1245-1262): check, download when the result carries a
    // cancellation token, and classify failures with a queued 'error'.
    async checkForUpdates() {
        this.log.info('check for updates');
        try {
            const info = await this.autoUpdater.checkForUpdates();
            this.log.info('finish check for updates', info);
            // If we have a cancellation token, that means we have something to download.
            if (info?.cancellationToken) {
                this.downloadUpdate(info.cancellationToken);
            }
            else {
                this.log.info('no update available at this time');
            }
        }
        catch (error) {
            this.logUpdateFailure(true, error);
            this.queueUpdateMessage('error');
        }
    }
    // The 'check-for-updates' IPC handler (1390-1392): a bare, not-awaited
    // check with no download trigger and no catch. Kept separate from the
    // startup path on purpose.
    bareCheckForUpdates() {
        void this.autoUpdater.checkForUpdates();
    }
    // downloadUpdate (1223-1237): log the target file; classify failures with
    // the same six-code table and queue 'error'.
    downloadUpdate(cancellationToken) {
        this.autoUpdater
            .downloadUpdate(cancellationToken)
            .then((file) => {
            // Do nothing, let the other handlers deal with it.
            this.log.info('update downloaded to', file);
        })
            .catch((error) => {
            this.logUpdateFailure(false, error);
            this.queueUpdateMessage('error');
        });
    }
    // Shared classification logging (1248-1257, 1230-1236): network errors get
    // the dedicated message, everything else logs "Unknown Error" plus the
    // stack. The recovered wording is verbatim, including the bundle's own
    // "when checking downloading update" quirk in the download path.
    logUpdateFailure(checking, error) {
        if (isNetworkError(error)) {
            this.log.error(checking ? 'Network Error when checking for updates' : 'Network Error when checking downloading update', error);
        }
        else {
            this.log.error(checking ? 'Unknown Error when checking for updates' : 'Unknown Error when checking downloading update');
            this.log.error(error == null ? 'unknown' : (error instanceof Error ? error.stack || error.toString() : String(error)));
        }
    }
    // Renderer reported that the updater UI mounted (1393-1396): flip the flag
    // only. Pending per-type timers pick it up on their next tick; there is no
    // explicit flush in the original.
    onMounted() {
        this.mounted = true;
    }
}
exports.UpdaterController = UpdaterController;
//# sourceMappingURL=updater.js.map