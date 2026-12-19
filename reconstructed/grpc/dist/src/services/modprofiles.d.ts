import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const MODPROFILES_SERVICE = "modprofileservice.ModProfilesService";
export interface ModProfileRequest {
    message?: Uint8Array | null;
}
export interface ModProfileResponse {
    message?: Uint8Array | null;
}
export interface ModprofilesCodecs {
    ModProfileRequest: Codec<ModProfileRequest>;
    ModProfileResponse: Codec<ModProfileResponse>;
}
export declare function makeModprofilesCodecs(registry: ProtoRegistry): ModprofilesCodecs;
export interface ModProfilesServiceClient {
    createOrUpdateModProfile(request: ModProfileRequest): Promise<ModProfileResponse>;
    getModProfiles(request: ModProfileRequest): Promise<ModProfileResponse>;
    browseModProfiles(request: ModProfileRequest): Promise<ModProfileResponse>;
    trackModProfileDownload(request: ModProfileRequest): Promise<ModProfileResponse>;
}
export declare function createModProfilesServiceClient(rpc: RpcCaller, codecs: ModprofilesCodecs): ModProfilesServiceClient;
