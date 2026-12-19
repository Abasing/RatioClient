import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const COMMUNICATOR_SERVICE = "clientcommunicatorstream.CommunicatorService";
export interface CommunicationRequest {
    command?: Uint8Array | null;
}
export interface CommunicationResponse {
    command?: Uint8Array | null;
}
export interface ClientcommunicatorstreamCodecs {
    CommunicationRequest: Codec<CommunicationRequest>;
    CommunicationResponse: Codec<CommunicationResponse>;
}
export declare function makeClientcommunicatorstreamCodecs(registry: ProtoRegistry): ClientcommunicatorstreamCodecs;
export interface CommunicatorServiceClient {
    communicate(request: CommunicationRequest): Promise<CommunicationResponse>;
    singleCall(request: CommunicationRequest): Promise<CommunicationResponse>;
}
export declare function createCommunicatorServiceClient(rpc: RpcCaller, codecs: ClientcommunicatorstreamCodecs): CommunicatorServiceClient;
