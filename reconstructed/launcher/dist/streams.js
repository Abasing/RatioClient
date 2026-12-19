"use strict";
// Streams transport, reconstructed from app/background.js:177-290.
//
// registerStreamsMessageBroker (192-219) registers the send-streams-request
// ipc handler and pushes ONE streams callback to the native core
// (launchApp.setStreamsCallback, 198-209): every incoming native message is
// emitted on the main-process StreamsEventEmitter AND forwarded verbatim to
// the main window and the chat window as 'receive-streams-message'
// (203-208). The setter resolves a registration code; only 0 (SUCCESS_CODE)
// flips callbackHandlerRegistered, and requests are rejected until it did
// (227-229).
//
// streamsRequest (223-290): sends {service, streamsMessageId, data} through
// launchApp.sendStreamsMessage, resolves when a native message carrying the
// same streamsMessageId arrives (236-253), enforces RESPONSE_TIMEOUT (30s,
// 190) when awaitResponse, resolves {success, messageId} immediately for
// fire-and-forget sends (274-277), and maps failure codes through
// SEND_MESSAGE_ERROR_CODES (180-187) or UNKNOWN_ERROR (284-287).
//
// The native-side sendStreamsMessage/setStreamsCallback implementations live
// in reconstructed/native-core (README "Streams bridge"): the wire contract
// is recovered, the application-layer payload handling stays the documented
// not-reconstructed boundary there.
Object.defineProperty(exports, "__esModule", { value: true });
exports.streamsRequest = exports.registerStreamsMessageBroker = exports.StreamsEventEmitter = exports.RESPONSE_TIMEOUT = exports.RECEIVE_MESSAGE_EVENT_NAME = exports.SUCCESS_CODE = exports.SEND_MESSAGE_ERROR_CODES = void 0;
const events_1 = require("events");
exports.SEND_MESSAGE_ERROR_CODES = {
    '-1': 'INVALID_ARGUMENTS',
    '-2': 'NOT_LOGGED_IN',
    '-3': 'RATE_LIMITED',
    '-4': 'INVALID_REQUEST_JSON',
    '-5': 'PROTECTED_FIELDS_USED',
    '-6': 'INTERNAL_ERROR',
};
exports.SUCCESS_CODE = 0;
exports.RECEIVE_MESSAGE_EVENT_NAME = 'receiveMessage';
exports.RESPONSE_TIMEOUT = 30000; // 30 secs
/** StreamsEventEmitter (background.js:179): plain EventEmitter subclass. */
class StreamsEventEmitter extends events_1.EventEmitter {
}
exports.StreamsEventEmitter = StreamsEventEmitter;
/**
 * registerStreamsMessageBroker (background.js:192-219). Returns the broker
 * handle so tests (and the wiring) can inspect registration state; the
 * bundle keeps the flag module-local.
 */
function registerStreamsMessageBroker(deps) {
    const events = new StreamsEventEmitter();
    let callbackHandlerRegistered = false;
    const timers = deps.timers ?? {
        set: (handler, ms) => setTimeout(handler, ms),
        clear: (handle) => clearTimeout(handle),
    };
    deps.ipcMain.handle('send-streams-request', (_event, service, data, awaitResponse) => streamsRequest({
        launchApp: deps.launchApp,
        logger: deps.logger,
        service,
        data,
        awaitResponse: awaitResponse === undefined ? true : Boolean(awaitResponse),
        events,
        isRegistered: () => callbackHandlerRegistered,
        uuid: deps.uuid,
        timers,
    }));
    if (deps.launchApp) {
        deps.launchApp
            .setStreamsCallback((data) => {
            // Emit the event on main thread (201)
            events.emit(exports.RECEIVE_MESSAGE_EVENT_NAME, data);
            // Emit the event on the renderer thread (202-208)
            if (deps.mainWindow && !deps.mainWindow.isDestroyed() && deps.mainWindow.webContents) {
                deps.mainWindow.webContents.send('receive-streams-message', data);
            }
            if (deps.chatWindow && !deps.chatWindow.isDestroyed() && deps.chatWindow.webContents) {
                deps.chatWindow.webContents.send('receive-streams-message', data);
            }
        })
            .then((callbackSetterResponseCode) => {
            if (callbackSetterResponseCode === exports.SUCCESS_CODE) {
                callbackHandlerRegistered = true;
                deps.logger.info('Registered streams message broker.');
            }
            else {
                deps.logger.error(`Could not register streams callback. Received response code ${callbackSetterResponseCode}.`);
            }
        });
    }
    return {
        events,
        isCallbackHandlerRegistered: () => callbackHandlerRegistered,
        dispose: () => events.removeAllListeners(),
    };
}
exports.registerStreamsMessageBroker = registerStreamsMessageBroker;
function defaultUuid() {
    // The bundle uses the uuid package (background.js:231); the skeleton uses
    // the Node crypto equivalent — ids are opaque on this surface.
    // eslint-disable-next-line @typescript-eslint/no-var-requires
    const { randomUUID } = require('crypto');
    return randomUUID();
}
/**
 * streamsRequest (background.js:223-290). One request/response cycle over
 * the native streams service, matched by streamsMessageId.
 */
function streamsRequest(deps) {
    const timers = deps.timers ?? {
        set: (handler, ms) => setTimeout(handler, ms),
        clear: (handle) => clearTimeout(handle),
    };
    return new Promise((resolve, reject) => {
        if (!deps.launchApp) {
            return reject(new Error('Could not send stream request as launchApp was not available.'));
        }
        if (!deps.isRegistered()) {
            return reject(new Error('Could not send stream request as the callback handler was not registered.'));
        }
        const awaitResponse = deps.awaitResponse !== false;
        let requestTimeoutTimer = null;
        const streamsMessageId = (deps.uuid ?? defaultUuid)();
        const responseListener = (data) => {
            if (!data)
                return;
            try {
                const response = JSON.parse(data);
                if (response?.streamsMessageId === streamsMessageId) {
                    if (requestTimeoutTimer)
                        timers.clear(requestTimeoutTimer);
                    deps.events.removeListener(exports.RECEIVE_MESSAGE_EVENT_NAME, responseListener);
                    resolve(response);
                }
            }
            catch {
                // Malformed JSON from incoming message, but don't reject (248-252).
                // We don't know if the incoming message is the response to our request.
                deps.logger.error('Streams service received an invalid JSON payload:', data);
            }
        };
        if (awaitResponse) {
            // Get ready to listen for the response (254-257)
            deps.events.addListener(exports.RECEIVE_MESSAGE_EVENT_NAME, responseListener);
        }
        const payload = JSON.stringify({
            service: deps.service,
            streamsMessageId,
            data: deps.data,
        });
        // Send the request (263-264)
        deps.launchApp
            .sendStreamsMessage(payload)
            .then((requestResponseCode) => {
            if (requestResponseCode === exports.SUCCESS_CODE) {
                if (awaitResponse) {
                    // Set timeout timer (266-273)
                    requestTimeoutTimer = timers.set(() => {
                        deps.logger.error(`Streams request with ID ${streamsMessageId} timed out.`);
                        deps.events.removeListener(exports.RECEIVE_MESSAGE_EVENT_NAME, responseListener);
                        reject(new Error('Stream request timed out.'));
                    }, exports.RESPONSE_TIMEOUT);
                }
                else {
                    // Not awaiting a response for this request. Resolve immediately (274-277).
                    resolve({ success: true, messageId: streamsMessageId });
                }
            }
            else {
                // Request failed (279-288)
                if (awaitResponse) {
                    deps.events.removeListener(exports.RECEIVE_MESSAGE_EVENT_NAME, responseListener);
                }
                const errMessage = String(requestResponseCode) in exports.SEND_MESSAGE_ERROR_CODES
                    ? exports.SEND_MESSAGE_ERROR_CODES[String(requestResponseCode)]
                    : 'UNKNOWN_ERROR';
                reject(new Error(`Could not send streams request: ${errMessage} (${requestResponseCode})`));
            }
        });
    });
}
exports.streamsRequest = streamsRequest;
//# sourceMappingURL=streams.js.map