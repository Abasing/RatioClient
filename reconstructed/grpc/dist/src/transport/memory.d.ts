import { Channel, ChannelRequest, ChannelResponse } from './channel';
export type InMemoryHandler = (request: ChannelRequest) => ChannelResponse | Promise<ChannelResponse>;
export declare class InMemoryChannel implements Channel {
    private handlers;
    private connected;
    constructor(handlers: Record<string, InMemoryHandler>);
    connect(): Promise<void>;
    send(request: ChannelRequest): Promise<ChannelResponse>;
    close(): Promise<void>;
}
