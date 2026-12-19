/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adc
 *  akz
 *  cj
 *  em
 *  im
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 */
package net.badlion.a;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import net.badlion.a.bb;

public class bc
extends bb {
    @Override
    public boolean a(wn wn2, adm adm2, cj cj2, adm adm3, cj cj3) {
        akw akw2 = adm2.s(cj2);
        akw akw3 = adm3.s(cj3);
        if (akw2 instanceof akz && akw3 instanceof akz) {
            adc adc2 = ((akz)akw2).b();
            adc adc3 = ((akz)akw3).b();
            if (!adc2.l().equals(adc3.l())) {
                em em2 = new em(Unpooled.buffer());
                em2.writeByte(adc3.i());
                adc3.a((ByteBuf)em2);
                em2.a(adc2.l());
                em2.writeBoolean(adc3.m());
                return this.c(new im("MC|AdvCmd", em2));
            }
        }
        return false;
    }
}

