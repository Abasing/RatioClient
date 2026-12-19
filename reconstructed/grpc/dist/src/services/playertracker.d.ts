import { Codec } from '../codec';
import { ProtoRegistry } from '../loader';
import { RpcCaller } from '../transport/rpc';
export declare const PLAYERTRACKER_SERVICE = "playertracker.PlayerTracker";
export interface TrackerByteMessage {
    message?: Uint8Array | null;
}
export interface PlayertrackerCodecs {
    TrackerByteMessage: Codec<TrackerByteMessage>;
}
export declare function makePlayertrackerCodecs(registry: ProtoRegistry): PlayertrackerCodecs;
export interface PlayerTrackerClient {
    track(request: TrackerByteMessage): Promise<TrackerByteMessage>;
}
export declare function createPlayerTrackerClient(rpc: RpcCaller, codecs: PlayertrackerCodecs): PlayerTrackerClient;
