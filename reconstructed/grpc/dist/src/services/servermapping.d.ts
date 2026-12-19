import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const SERVERMAPPING_SERVICE = "servermapping.ServerMappingService";
export interface GetServerInfoRequest {
    ip?: string | null;
}
export interface GetServerInfoResponse {
    server_id?: string | null;
    server_name?: string | null;
    server_icon_url?: string | null;
}
export interface ServermappingCodecs {
    GetServerInfoRequest: Codec<GetServerInfoRequest>;
    GetServerInfoResponse: Codec<GetServerInfoResponse>;
}
export declare function makeServermappingCodecs(registry: ProtoRegistry): ServermappingCodecs;
export interface ServerMappingServiceClient {
    getServerInfo(request: GetServerInfoRequest): Promise<GetServerInfoResponse>;
}
export declare function createServerMappingServiceClient(rpc: RpcCaller, codecs: ServermappingCodecs): ServerMappingServiceClient;
