/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.nio.ByteBuffer;

public enum aej {
    BYTE(1, 5121, -128),
    SHORT(2, 5123, Short.MIN_VALUE),
    INTEGER(4, 5125, Integer.MIN_VALUE);

    private static final aej[] VALUES;
    private final int bytes;
    private final int glType;
    private final int unsignedOffset;

    private aej(int n3, int n4, int n5) {
        this.bytes = n3;
        this.glType = n4;
        this.unsignedOffset = n5;
    }

    public static aej minContaining(int n2) {
        if (n2 <= 127 && n2 >= -128) {
            return BYTE;
        }
        if (n2 <= Short.MAX_VALUE && n2 >= Short.MIN_VALUE) {
            return SHORT;
        }
        return INTEGER;
    }

    public static aej minUnsignedContaining(int n2) {
        if (n2 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (n2 <= 255) {
            return BYTE;
        }
        if (n2 <= 65535) {
            return SHORT;
        }
        return INTEGER;
    }

    public static aej read(DataInputStream dataInputStream) {
        return VALUES[dataInputStream.readByte()];
    }

    public void write(DataOutputStream dataOutputStream) {
        dataOutputStream.writeByte(this.ordinal());
    }

    public void writeTo(int n2, DataOutputStream dataOutputStream) {
        switch (this) {
            case BYTE: {
                dataOutputStream.writeByte(n2);
                return;
            }
            case SHORT: {
                dataOutputStream.writeShort(n2);
                return;
            }
            case INTEGER: {
                dataOutputStream.writeInt(n2);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public int readFrom(DataInputStream dataInputStream) {
        switch (this) {
            case BYTE: {
                return dataInputStream.readByte();
            }
            case SHORT: {
                return dataInputStream.readShort();
            }
            case INTEGER: {
                return dataInputStream.readInt();
            }
        }
        throw new IllegalStateException();
    }

    public void writeToUnsigned(int n2, DataOutputStream dataOutputStream) {
        switch (this) {
            case BYTE: {
                dataOutputStream.writeByte(n2 + this.unsignedOffset);
                return;
            }
            case SHORT: {
                dataOutputStream.writeShort(n2 + this.unsignedOffset);
                return;
            }
            case INTEGER: {
                dataOutputStream.writeInt(n2 + this.unsignedOffset);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public int readFromUnsigned(DataInputStream dataInputStream) {
        switch (this) {
            case BYTE: {
                return dataInputStream.readByte() - this.unsignedOffset;
            }
            case SHORT: {
                return dataInputStream.readShort() - this.unsignedOffset;
            }
            case INTEGER: {
                return dataInputStream.readInt() - this.unsignedOffset;
            }
        }
        throw new IllegalStateException();
    }

    public int getBytes() {
        return this.bytes;
    }

    public void put(ByteBuffer byteBuffer, int n2) {
        switch (this) {
            case BYTE: {
                byteBuffer.put((byte)n2);
                return;
            }
            case SHORT: {
                byteBuffer.putShort((short)n2);
                return;
            }
            case INTEGER: {
                byteBuffer.putInt(n2);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public int get(ByteBuffer byteBuffer, int n2) {
        switch (this) {
            case BYTE: {
                return byteBuffer.get(n2);
            }
            case SHORT: {
                return byteBuffer.getShort(n2);
            }
            case INTEGER: {
                return byteBuffer.getInt(n2);
            }
        }
        throw new IllegalStateException();
    }

    public void putUnsigned(ByteBuffer byteBuffer, int n2) {
        switch (this) {
            case BYTE: {
                byteBuffer.put((byte)(n2 + this.unsignedOffset));
                return;
            }
            case SHORT: {
                byteBuffer.putShort((short)(n2 + this.unsignedOffset));
                return;
            }
            case INTEGER: {
                byteBuffer.putInt(n2);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public int getUnsigned(ByteBuffer byteBuffer, int n2) {
        switch (this) {
            case BYTE: {
                return byteBuffer.get(n2) - this.unsignedOffset;
            }
            case SHORT: {
                return byteBuffer.getShort(n2) - this.unsignedOffset;
            }
            case INTEGER: {
                return byteBuffer.getInt(n2);
            }
        }
        throw new IllegalStateException();
    }

    public int getGlType() {
        return this.glType;
    }

    public int unsignedOffset() {
        return this.unsignedOffset;
    }

    static {
        VALUES = aej.values();
    }
}

