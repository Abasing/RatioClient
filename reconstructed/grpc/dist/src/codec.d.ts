import { ProtoRegistry } from './loader';
export interface Codec<T> {
    /** Fully qualified protobuf type name, e.g. "mcauth.AuthRequest". */
    readonly typeName: string;
    /** Encodes a typed message into protobuf wire bytes. */
    encode(value: T): Uint8Array;
    /**
     * Decodes protobuf wire bytes into a plain typed object. Unset optional
     * fields are omitted (undefined; protobufjs represents proto3 optional
     * presence via synthetic oneofs); bytes fields decode to plain Uint8Array.
     */
    decode(bytes: Uint8Array): T;
}
export declare function makeCodec<T>(registry: ProtoRegistry, typeName: string): Codec<T>;
