import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const STREAMS_SERVICE = "streams.StreamService";
export interface StreamsByteMessage {
    message?: Uint8Array | null;
}
export interface StreamsCodecs {
    StreamsByteMessage: Codec<StreamsByteMessage>;
}
export declare function makeStreamsCodecs(registry: ProtoRegistry): StreamsCodecs;
export interface StreamServiceClient {
    clientStream(request: StreamsByteMessage): Promise<StreamsByteMessage>;
}
export declare function createStreamServiceClient(rpc: RpcCaller, codecs: StreamsCodecs): StreamServiceClient;
