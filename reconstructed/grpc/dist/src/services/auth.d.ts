import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const AUTH_SERVICE = "auth.Auth";
export interface AuthByteMessage {
    message?: Uint8Array | null;
}
export interface AuthCodecs {
    AuthByteMessage: Codec<AuthByteMessage>;
}
export declare function makeAuthCodecs(registry: ProtoRegistry): AuthCodecs;
export interface AuthClient {
    verifyEncryptedJWT(request: AuthByteMessage): Promise<AuthByteMessage>;
    getEncryptedPermissions(request: AuthByteMessage): Promise<AuthByteMessage>;
}
export declare function createAuthClient(rpc: RpcCaller, codecs: AuthCodecs): AuthClient;
