export interface ChannelRequest {
    /** gRPC method path in the "/package.Service/Method" form. */
    path: string;
    /** Encoded request message bytes. */
    payload: Uint8Array;
}
export interface ChannelResponse {
    /** Encoded response message bytes. */
    payload: Uint8Array;
}
/**
 * Message transport used by the typed service clients. connect() must be
 * awaited before send(), close() releases the transport. Implementations
 * report failures by rejecting send().
 */
export interface Channel {
    connect(): Promise<void>;
    send(request: ChannelRequest): Promise<ChannelResponse>;
    close(): Promise<void>;
}
