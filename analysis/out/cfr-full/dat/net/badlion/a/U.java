/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jy
 */
package net.badlion.a;

public class u
extends beb {
    public static final jy cT = new jy("blc/textures/slideout/emotes/mc-particles.png");
    private int cU = 8;

    public u(adm adm2, double d2, double d3, double d4, double d5, double d6, double d7) {
        super(adm2, d2, d3, d4, d5, d6, d7);
        this.v = d5;
        this.w = d6;
        this.x = d7;
        this.h *= 0.75f;
        this.g = 60 + this.V.nextInt(12);
        this.b = 0;
        this.c = 11;
    }

    @Override
    public void a(bfd bfd2, pk pk2, float f2, float f3, float f4, float f5, float f6, float f7) {
        ave.A().P().a(cT);
        if (bfd2 != null) {
            super.a(bfd2, pk2, f2, f3, f4, f5, f6, f7);
        }
    }

    @Override
    public void t_() {
        super.t_();
        this.b = this.cU - 1 - this.f * this.cU / this.g;
    }

    @Override
    public int a() {
        return 2;
    }
}

