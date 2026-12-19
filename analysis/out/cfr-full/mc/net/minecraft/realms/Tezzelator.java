/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.realms.RealmsBufferBuilder;
import net.minecraft.realms.RealmsVertexFormat;

public class Tezzelator {
    public static bfx t = bfx.a();
    public static final Tezzelator instance = new Tezzelator();

    public void end() {
        t.b();
    }

    public Tezzelator vertex(double d2, double d3, double d4) {
        t.c().b(d2, d3, d4);
        return this;
    }

    public void color(float f2, float f3, float f4, float f5) {
        t.c().a(f2, f3, f4, f5);
    }

    public void tex2(short s2, short s3) {
        t.c().a((int)s2, s3);
    }

    public void normal(float f2, float f3, float f4) {
        t.c().c(f2, f3, f4);
    }

    public void begin(int n2, RealmsVertexFormat realmsVertexFormat) {
        t.c().a(n2, realmsVertexFormat.getVertexFormat());
    }

    public void endVertex() {
        t.c().d();
    }

    public void offset(double d2, double d3, double d4) {
        t.c().c(d2, d3, d4);
    }

    public RealmsBufferBuilder color(int n2, int n3, int n4, int n5) {
        return new RealmsBufferBuilder(t.c().b(n2, n3, n4, n5));
    }

    public Tezzelator tex(double d2, double d3) {
        t.c().a(d2, d3);
        return this;
    }
}

