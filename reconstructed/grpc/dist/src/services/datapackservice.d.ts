import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const DATAPACKS_SERVICE = "datapackservice.DataPackService";
export interface DataPackByteMessage {
    message?: Uint8Array | null;
}
export interface DatapackserviceCodecs {
    DataPackByteMessage: Codec<DataPackByteMessage>;
}
export declare function makeDatapackserviceCodecs(registry: ProtoRegistry): DatapackserviceCodecs;
export interface DataPackServiceClient {
    searchDataPacks(request: DataPackByteMessage): Promise<DataPackByteMessage>;
    incrementPackStat(request: DataPackByteMessage): Promise<DataPackByteMessage>;
}
export declare function createDataPackServiceClient(rpc: RpcCaller, codecs: DatapackserviceCodecs): DataPackServiceClient;
