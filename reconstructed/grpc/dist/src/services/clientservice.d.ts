import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const CLIENTSERVICE_SERVICE = "clientservice.ClientService";
export interface ClientPlayerStatus {
    message?: Uint8Array | null;
}
export interface Empty {
}
export interface ClientServiceByteMessage {
    message?: Uint8Array | null;
}
export interface ClientserviceCodecs {
    ClientPlayerStatus: Codec<ClientPlayerStatus>;
    Empty: Codec<Empty>;
    ClientServiceByteMessage: Codec<ClientServiceByteMessage>;
}
export declare function makeClientserviceCodecs(registry: ProtoRegistry): ClientserviceCodecs;
export interface ClientServiceClient {
    clientPlayerStat(request: ClientPlayerStatus): Promise<Empty>;
    getPermsForUser(request: ClientServiceByteMessage): Promise<ClientServiceByteMessage>;
    getBacServerList(request: ClientServiceByteMessage): Promise<ClientServiceByteMessage>;
    verifyEncrypted(request: ClientServiceByteMessage): Promise<ClientServiceByteMessage>;
}
export declare function createClientServiceClient(rpc: RpcCaller, codecs: ClientserviceCodecs): ClientServiceClient;
