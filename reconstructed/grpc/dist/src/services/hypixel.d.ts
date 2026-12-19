import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const HYPIXEL_SERVICE = "hypixel.HypixelService";
export interface HypixelMessage {
    bytes?: Uint8Array | null;
}
export interface HypixelCodecs {
    HypixelMessage: Codec<HypixelMessage>;
}
export declare function makeHypixelCodecs(registry: ProtoRegistry): HypixelCodecs;
export interface HypixelServiceClient {
    getLevelHeadPlain(request: HypixelMessage): Promise<HypixelMessage>;
    getHypixelData(request: HypixelMessage): Promise<HypixelMessage>;
}
export declare function createHypixelServiceClient(rpc: RpcCaller, codecs: HypixelCodecs): HypixelServiceClient;
