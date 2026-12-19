import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const CRASHREPORTER_SERVICE = "crashreporter.CrashService";
export interface CrashMessage {
    message?: Uint8Array | null;
}
export interface Empty {
}
export interface CrashreporterCodecs {
    CrashMessage: Codec<CrashMessage>;
    Empty: Codec<Empty>;
}
export declare function makeCrashreporterCodecs(registry: ProtoRegistry): CrashreporterCodecs;
export interface CrashServiceClient {
    clientCrashData(request: CrashMessage): Promise<Empty>;
}
export declare function createCrashServiceClient(rpc: RpcCaller, codecs: CrashreporterCodecs): CrashServiceClient;
