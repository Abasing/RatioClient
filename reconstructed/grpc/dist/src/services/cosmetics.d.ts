import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const COSMETICS_SERVICE = "cosmetics.CosmeticsService";
export interface CosmeticsByteMessage {
    message?: Uint8Array | null;
}
export interface HasCosmeticBulkRequest {
    requests?: string | null;
}
export interface HasCosmeticBulkResponse {
    responses?: string | null;
}
export interface CosmeticsCodecs {
    CosmeticsByteMessage: Codec<CosmeticsByteMessage>;
    HasCosmeticBulkRequest: Codec<HasCosmeticBulkRequest>;
    HasCosmeticBulkResponse: Codec<HasCosmeticBulkResponse>;
}
export declare function makeCosmeticsCodecs(registry: ProtoRegistry): CosmeticsCodecs;
export interface CosmeticsServiceClient {
    disableCosmeticPlain(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
    enableCosmeticPlain(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
    availableCosmeticsPlain(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
    updateCosmeticDataPlain(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
    hasCosmeticBulk(request: HasCosmeticBulkRequest): Promise<HasCosmeticBulkResponse>;
    playCosmetic(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
    getPendingImageUploads(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
    enableCosmeticBulkPlain(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
    disableCosmeticBulkPlain(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
}
export declare function createCosmeticsServiceClient(rpc: RpcCaller, codecs: CosmeticsCodecs): CosmeticsServiceClient;
