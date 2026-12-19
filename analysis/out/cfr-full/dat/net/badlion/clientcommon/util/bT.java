/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
package net.badlion.clientcommon.util;

import io.netty.buffer.ByteBuf;

public class bt {
    public static int b(ByteBuf byteBuf) {
        int n2 = 0;
        int n3 = Math.min(5, byteBuf.readableBytes());
        for (int i2 = 0; i2 < n3; ++i2) {
            byte by2 = byteBuf.readByte();
            n2 |= (by2 & 0x7F) << i2 * 7;
            if ((by2 & 0x80) == 128) continue;
            return n2;
        }
        throw new RuntimeException("VarInt too big");
    }
}

