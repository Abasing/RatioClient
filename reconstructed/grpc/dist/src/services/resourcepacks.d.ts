import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const RESOURCEPACKS_SERVICE = "resourcepacks.ResourcePacksService";
export interface ResourcePackRequest {
    message?: Uint8Array | null;
}
export interface ResourcePackResponse {
    message?: Uint8Array | null;
}
export interface ResourcepacksCodecs {
    ResourcePackRequest: Codec<ResourcePackRequest>;
    ResourcePackResponse: Codec<ResourcePackResponse>;
}
export declare function makeResourcepacksCodecs(registry: ProtoRegistry): ResourcepacksCodecs;
export interface ResourcePacksServiceClient {
    resourcePacks(request: ResourcePackRequest): Promise<ResourcePackResponse>;
}
export declare function createResourcePacksServiceClient(rpc: RpcCaller, codecs: ResourcepacksCodecs): ResourcePacksServiceClient;
