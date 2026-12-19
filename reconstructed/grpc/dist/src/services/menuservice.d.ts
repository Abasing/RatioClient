import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const MENUSERVICE_SERVICE = "menuservice.MenuService";
export interface FetchMenuOptionsRequest {
}
export interface FetchMenuOptionsResponse {
    json?: string | null;
}
export interface MenuserviceCodecs {
    FetchMenuOptionsRequest: Codec<FetchMenuOptionsRequest>;
    FetchMenuOptionsResponse: Codec<FetchMenuOptionsResponse>;
}
export declare function makeMenuserviceCodecs(registry: ProtoRegistry): MenuserviceCodecs;
export interface MenuServiceClient {
    fetchMenuOptions(request: FetchMenuOptionsRequest): Promise<FetchMenuOptionsResponse>;
}
export declare function createMenuServiceClient(rpc: RpcCaller, codecs: MenuserviceCodecs): MenuServiceClient;
