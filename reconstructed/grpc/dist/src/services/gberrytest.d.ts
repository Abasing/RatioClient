import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const GBERRY_SERVICE = "gberrytest.GberryTestService";
export interface GberryTestMessage {
}
export interface GberrytestCodecs {
    GberryTestMessage: Codec<GberryTestMessage>;
}
export declare function makeGberrytestCodecs(registry: ProtoRegistry): GberrytestCodecs;
export interface GberryTestServiceClient {
    gberryTest(request: GberryTestMessage): Promise<GberryTestMessage>;
}
export declare function createGberryTestServiceClient(rpc: RpcCaller, codecs: GberrytestCodecs): GberryTestServiceClient;
