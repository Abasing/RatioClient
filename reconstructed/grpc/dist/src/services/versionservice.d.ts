import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const VERSIONSERVICE_SERVICE = "versionservice.MinecraftPatcherService";
export interface CheckForUpdateRequest {
    message?: Uint8Array | null;
}
export interface CheckForUpdateResponse {
    message?: Uint8Array | null;
}
export interface FileHashInfoRequest {
    message?: Uint8Array | null;
}
export interface FileHashInfoResponse {
    message?: Uint8Array | null;
}
export interface GetMinecraftClientVersionsRequest {
    version?: number | null;
    message?: Uint8Array | null;
}
export interface UpdateRequest {
    version?: number | null;
    message?: Uint8Array | null;
}
export interface UpdateResponse {
    version?: number | null;
    message?: Uint8Array | null;
}
export interface AnalyticsRequest {
    version?: number | null;
    message?: Uint8Array | null;
}
export interface AnalyticsResponse {
    version?: number | null;
    message?: Uint8Array | null;
}
export interface VersionserviceCodecs {
    CheckForUpdateRequest: Codec<CheckForUpdateRequest>;
    CheckForUpdateResponse: Codec<CheckForUpdateResponse>;
    FileHashInfoRequest: Codec<FileHashInfoRequest>;
    FileHashInfoResponse: Codec<FileHashInfoResponse>;
    GetMinecraftClientVersionsRequest: Codec<GetMinecraftClientVersionsRequest>;
    UpdateRequest: Codec<UpdateRequest>;
    UpdateResponse: Codec<UpdateResponse>;
    AnalyticsRequest: Codec<AnalyticsRequest>;
    AnalyticsResponse: Codec<AnalyticsResponse>;
}
export declare function makeVersionserviceCodecs(registry: ProtoRegistry): VersionserviceCodecs;
export interface MinecraftPatcherServiceClient {
    checkForUpdate(request: CheckForUpdateRequest): Promise<CheckForUpdateResponse>;
    checkForJarAssetsUpdate(request: CheckForUpdateRequest): Promise<CheckForUpdateResponse>;
    checkForBundleUpdate(request: CheckForUpdateRequest): Promise<CheckForUpdateResponse>;
    checkForBundleUpdateV4(request: CheckForUpdateRequest): Promise<CheckForUpdateResponse>;
    checkForBulkBundleUpdateV4(request: CheckForUpdateRequest): Promise<CheckForUpdateResponse>;
    checkForLauncherUpdate(request: CheckForUpdateRequest): Promise<CheckForUpdateResponse>;
    fileHashUpdate(request: FileHashInfoRequest): Promise<FileHashInfoResponse>;
    getMinecraftClientVersions(request: GetMinecraftClientVersionsRequest): Promise<CheckForUpdateResponse>;
    getUpdates(request: UpdateRequest): Promise<UpdateResponse>;
    analytics(request: AnalyticsRequest): Promise<AnalyticsResponse>;
}
export declare function createMinecraftPatcherServiceClient(rpc: RpcCaller, codecs: VersionserviceCodecs): MinecraftPatcherServiceClient;
