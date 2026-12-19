import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const STORE_PRODUCTS_SERVICE = "store.Products";
export declare const STORE_RANKS_SERVICE = "store.Ranks";
export interface ProductsGetReq {
    uuid?: string | null;
    store_id?: number[] | null;
}
export interface ProductsGetClientRes {
    json?: string | null;
}
export interface StoreByteMessage {
    message?: Uint8Array | null;
}
export interface StoreCodecs {
    ProductsGetReq: Codec<ProductsGetReq>;
    ProductsGetClientRes: Codec<ProductsGetClientRes>;
    StoreByteMessage: Codec<StoreByteMessage>;
}
export declare function makeStoreCodecs(registry: ProtoRegistry): StoreCodecs;
export interface ProductsClient {
    getClient(request: ProductsGetReq): Promise<ProductsGetClientRes>;
}
export interface RanksClient {
    getClient(request: StoreByteMessage): Promise<StoreByteMessage>;
}
export declare function createProductsClient(rpc: RpcCaller, codecs: StoreCodecs): ProductsClient;
export declare function createRanksClient(rpc: RpcCaller, codecs: StoreCodecs): RanksClient;
