"use strict";
// Binding between typed codecs and a Channel.
Object.defineProperty(exports, "__esModule", { value: true });
exports.fullMethod = exports.createRpcCaller = void 0;
/** Binds typed codecs to a Channel. */
function createRpcCaller(channel) {
    return {
        async call(path, requestCodec, responseCodec, request) {
            const response = await channel.send({
                path,
                payload: requestCodec.encode(request),
            });
            return responseCodec.decode(response.payload);
        },
    };
}
exports.createRpcCaller = createRpcCaller;
/** Builds the "/package.Service/Method" path for a recovered RPC. */
function fullMethod(service, method) {
    return `/${service}/${method}`;
}
exports.fullMethod = fullMethod;
//# sourceMappingURL=rpc.js.map