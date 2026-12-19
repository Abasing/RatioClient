import { Codec } from '../codec';
import { Channel } from './channel';
export interface RpcCaller {
    call<Req, Res>(path: string, requestCodec: Codec<Req>, responseCodec: Codec<Res>, request: Req): Promise<Res>;
}
/** Binds typed codecs to a Channel. */
export declare function createRpcCaller(channel: Channel): RpcCaller;
/** Builds the "/package.Service/Method" path for a recovered RPC. */
export declare function fullMethod(service: string, method: string): string;
