/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.redirect;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;

public enum a {
    BYTE(0),
    SHORT(1),
    INT(2),
    FLOAT(2);

    public final int leftShiftMultiplier;
    public static final a[] VALUES;

    private a(int n3) {
        this.leftShiftMultiplier = n3;
    }

    public static a getBufferType(Buffer buffer) {
        if (buffer instanceof ByteBuffer) {
            return BYTE;
        }
        if (buffer instanceof ShortBuffer) {
            return SHORT;
        }
        if (buffer instanceof IntBuffer) {
            return INT;
        }
        if (buffer instanceof FloatBuffer) {
            return FLOAT;
        }
        throw new RuntimeException("Unsupported buffer type: " + buffer.getClass());
    }

    static {
        VALUES = a.values();
    }
}

