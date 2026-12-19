"use strict";
// Typed wrappers for the store services recovered from badlion_electron.dll
// (recovered/proto/store.proto): store.Products and store.Ranks.
//
// Products.GetClient takes a plaintext request (uuid plus store ids) and
// returns the product catalog as a JSON string. Ranks.GetClient carries the
// ByteMessage pattern: an opaque `bytes message = 1` payload.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createRanksClient = exports.createProductsClient = exports.makeStoreCodecs = exports.STORE_RANKS_SERVICE = exports.STORE_PRODUCTS_SERVICE = void 0;
const codec_1 = require("../codec");
const rpc_1 = require("../transport/rpc");
exports.STORE_PRODUCTS_SERVICE = 'store.Products';
exports.STORE_RANKS_SERVICE = 'store.Ranks';
function makeStoreCodecs(registry) {
    return {
        ProductsGetReq: (0, codec_1.makeCodec)(registry, 'store.ProductsGetReq'),
        ProductsGetClientRes: (0, codec_1.makeCodec)(registry, 'store.ProductsGetClientRes'),
        StoreByteMessage: (0, codec_1.makeCodec)(registry, 'store.StoreByteMessage'),
    };
}
exports.makeStoreCodecs = makeStoreCodecs;
function createProductsClient(rpc, codecs) {
    return {
        getClient: (request) => rpc.call((0, rpc_1.fullMethod)(exports.STORE_PRODUCTS_SERVICE, 'GetClient'), codecs.ProductsGetReq, codecs.ProductsGetClientRes, request),
    };
}
exports.createProductsClient = createProductsClient;
function createRanksClient(rpc, codecs) {
    return {
        getClient: (request) => rpc.call((0, rpc_1.fullMethod)(exports.STORE_RANKS_SERVICE, 'GetClient'), codecs.StoreByteMessage, codecs.StoreByteMessage, request),
    };
}
exports.createRanksClient = createRanksClient;
//# sourceMappingURL=store.js.map