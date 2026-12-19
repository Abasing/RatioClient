import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const MCAUTH_SERVICE = "mcauth.MinecraftAuth";
export interface AuthRequest {
    message?: Uint8Array | null;
}
export interface AuthResponse {
    message?: Uint8Array | null;
}
export interface McauthCodecs {
    AuthRequest: Codec<AuthRequest>;
    AuthResponse: Codec<AuthResponse>;
}
export declare function makeMcauthCodecs(registry: ProtoRegistry): McauthCodecs;
export interface MinecraftAuthClient {
    start(request: AuthRequest): Promise<AuthResponse>;
    auth(request: AuthRequest): Promise<AuthResponse>;
}
export declare function createMinecraftAuthClient(rpc: RpcCaller, codecs: McauthCodecs): MinecraftAuthClient;
