import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const REGISTER_SERVICE = "registering.Register";
export interface RegisterRequest {
    message?: Uint8Array | null;
}
export interface RegisterResponse {
    message?: Uint8Array | null;
}
export interface RegisteringCodecs {
    RegisterRequest: Codec<RegisterRequest>;
    RegisterResponse: Codec<RegisterResponse>;
}
export declare function makeRegisteringCodecs(registry: ProtoRegistry): RegisteringCodecs;
export interface RegisterClient {
    register(request: RegisterRequest): Promise<RegisterResponse>;
}
export declare function createRegisterClient(rpc: RpcCaller, codecs: RegisteringCodecs): RegisterClient;
