"use strict";
// Main-direction messageBroker consumer: registration, parse/forward
// pipeline, and the recovered nativeEventHandler consumers.
//
// Evidence (reference/asar/app/background.js):
// - nativeEventHandler is CustomEventEmitter, a plain EventEmitter subclass
//   (143-144).
// - registerMessageBroker 145-168: launchApp.messageBroker((data) => {...},
//   () => { }) — TWO callback arguments; the second is the recovered no-op
//   end callback (its trigger semantics are not statically recoverable).
//   The data callback JSON.parses the message; an `event` field makes it
//   forward THE WHOLE STRING verbatim to the renderer
//   (window.webContents.send(obj.event, data), 153-156) and to the
//   main-process fan-out (nativeEventHandler.emit(obj.event, data),
//   157-158); unparseable data and missing `event` are logged silly and
//   dropped (159-163); handler exceptions are caught and never propagate
//   (164-166). The bundle passes mainWindow as the forward window (916,
//   927) and guards every send with the same `if (window)` check.
// - Main-direction consumers: the bundle registers EXACTLY three
//   nativeEventHandler.on handlers (snapshot-tested against the bundle):
//   * copy-image 1884-1908: JSON.parse, destructure {path}; a missing path
//     logs 'received bad image data' and returns BEFORE any ack; a
//     non-empty image is copied to the clipboard, then
//     launchApp.sendScreenshot(true, cb) fires (cb logs 'successfully
//     copied image'); an empty image logs 'Received invalid image' then
//     sendScreenshot(false, cb) fires (cb does nothing). The
//     `if (launchApp)` guard wraps every sendScreenshot call. JSON.parse
//     failures propagate out of the handler and are caught by the broker
//     onData try/catch (164-166).
//   * open-microsoft-prompt 1910-1913 and close-microsoft-prompt
//     1914-1921: the Microsoft prompt window lifecycle
//     (src/oauth-window.ts).
// - Renderer-direction catalog events (check-auth, sanity-error,
//   launcher-error, minecraft_start, minecraft_stop, restart_machine) have
//   NO main-process handler; the forward at 153-156 is their only delivery
//   path (BROKER_EVENT_CATALOG in reconstructed/native-core/src/broker.ts).
//   Their consumers are renderer-side and are another lane's work; this
//   module only relays them.
//
// sendScreenshot / microsoftOAuth / newMicrosoftOAuth / cancelMicrosoftOAuth
// all go through the launchApp RPC surface (src/native-client.ts
// NativeClient.call); the native-side implementations live in
// reconstructed/native-core. sendScreenshot stays a native-core stub: the
// registration + ack SHAPE here is recovered, the native ack semantics are
// not.
Object.defineProperty(exports, "__esModule", { value: true });
exports.registerMicrosoftPromptHandlers = exports.registerCopyImageHandler = exports.registerMessageBroker = exports.handleBrokerData = exports.NativeEventHandler = void 0;
const events_1 = require("events");
/** CustomEventEmitter (background.js:143-144): plain EventEmitter subclass. */
class NativeEventHandler extends events_1.EventEmitter {
}
exports.NativeEventHandler = NativeEventHandler;
/**
 * One broker data callback invocation (background.js:148-166). Parses,
 * forwards the original string verbatim on obj.event, fans out to the
 * main-process handlers, and never throws.
 */
function handleBrokerData(data, nativeEvents, deps) {
    deps.logger?.silly('messagebroker received data', data);
    try {
        const obj = JSON.parse(data);
        if (obj.event) {
            // Send to renderer (153-156): the whole string, verbatim.
            const window = deps.getWindow();
            if (window) {
                window.webContents.send(obj.event, data);
            }
            // Send to background (157-158)
            nativeEvents.emit(obj.event, data);
        }
        else {
            deps.logger?.silly(`Invalid event JSON string: ${data}`);
        }
    }
    catch (ex) {
        deps.logger?.silly('Event manager caught exception', ex);
    }
}
exports.handleBrokerData = handleBrokerData;
/**
 * Registers the broker on the launchApp surface with the recovered TWO
 * callback shape (background.js:145-168). The registration promise is not
 * awaited (the bundle calls it fire-and-forget); a rejected registration is
 * logged instead of surfacing as an unhandled rejection.
 */
function registerMessageBroker(launchApp, nativeEvents, deps) {
    const result = launchApp.messageBroker((data) => handleBrokerData(data, nativeEvents, deps), () => {
        // Recovered no-op end callback (background.js:167).
    });
    Promise.resolve(result).catch((error) => {
        deps.logger?.error('messageBroker registration failed', error);
    });
}
exports.registerMessageBroker = registerMessageBroker;
/**
 * nativeEventHandler.on('copy-image') (background.js:1884-1908). JSON.parse
 * failures are deliberately not caught here — they surface through the
 * broker onData try/catch exactly like the bundle.
 */
function registerCopyImageHandler(nativeEvents, deps) {
    nativeEvents.on('copy-image', (...args) => {
        const data = String(args[0]);
        deps.logger?.silly('copy-image received', data);
        const json = JSON.parse(data);
        const { path } = json;
        if (!path) {
            deps.logger?.error('received bad image data', data);
            return;
        }
        const img = deps.nativeImage.createFromPath(path);
        if (!img.isEmpty()) {
            deps.clipboard.writeImage(img);
            if (deps.sendScreenshot) {
                deps.sendScreenshot(true, () => {
                    deps.logger?.info('successfully copied image', path);
                });
            }
        }
        else {
            deps.logger?.error('Received invalid image', path);
            if (deps.sendScreenshot) {
                deps.sendScreenshot(false, () => {
                    // Do nothing
                });
            }
        }
    });
}
exports.registerCopyImageHandler = registerCopyImageHandler;
/**
 * Registers the two Microsoft prompt nativeEventHandler consumers
 * (background.js:1910-1921). The copy-image registration above completes
 * the bundle's full main-direction handler set (exactly three .on sites).
 */
function registerMicrosoftPromptHandlers(nativeEvents, handlers) {
    nativeEvents.on('open-microsoft-prompt', () => handlers.onOpen());
    nativeEvents.on('close-microsoft-prompt', () => handlers.onClose());
}
exports.registerMicrosoftPromptHandlers = registerMicrosoftPromptHandlers;
//# sourceMappingURL=broker-consumer.js.map