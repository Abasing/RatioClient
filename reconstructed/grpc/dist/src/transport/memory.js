"use strict";
// In-process Channel implementation for tests.
//
// Handlers are registered per full method path; no network is involved and
// no endpoints are modeled. Useful to exercise the typed codecs and client
// plumbing end to end without the native transport.
Object.defineProperty(exports, "__esModule", { value: true });
exports.InMemoryChannel = void 0;
class InMemoryChannel {
    constructor(handlers) {
        this.connected = false;
        this.handlers = new Map(Object.entries(handlers));
    }
    async connect() {
        this.connected = true;
    }
    async send(request) {
        if (!this.connected) {
            throw new Error('channel is not connected');
        }
        const handler = this.handlers.get(request.path);
        if (!handler) {
            throw new Error(`no in-memory handler registered for ${request.path}`);
        }
        return await handler(request);
    }
    async close() {
        this.connected = false;
    }
}
exports.InMemoryChannel = InMemoryChannel;
//# sourceMappingURL=memory.js.map