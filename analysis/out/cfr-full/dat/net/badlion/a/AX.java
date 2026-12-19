/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afi
 *  bms
 *  javax.annotation.Nonnull
 *  jy
 */
package net.badlion.a;

import javax.annotation.Nonnull;
import net.badlion.a.aCN;

public class aX
extends beb {
    private static final jy fp = new jy("blc/textures/particles/blood.png");
    private final aCN modColor;

    public aX(adm adm2, double d2, double d3, double d4, double d5, double d6, double d7, aCN aCN2) {
        super(adm2, d2, d3, d4, d5, d6, d7);
        this.modColor = aCN2;
        this.i = afi.cn.I;
        this.h /= 2.0f;
        this.d /= 6.0f;
        this.e /= 6.0f;
    }

    @Override
    public void a(@Nonnull bfd bfd2, @Nonnull pk pk2, float f2, float f3, float f4, float f5, float f6, float f7) {
        ave.A().P().a(fp);
        this.ar = this.modColor.bqZ();
        this.as = this.modColor.bra();
        this.at = this.modColor.brb();
        this.au = this.modColor.getAlpha();
        float f8 = this.d;
        float f9 = f8 + 0.5f;
        float f10 = this.e;
        float f11 = f10 + 0.5f;
        float f12 = 0.1f * this.h;
        float f13 = (float)(this.p + (this.s - this.p) * (double)f2 - beb.aw);
        float f14 = (float)(this.q + (this.t - this.q) * (double)f2 - beb.ax);
        float f15 = (float)(this.r + (this.u - this.r) * (double)f2 - beb.ay);
        int n2 = this.b(f2);
        int n3 = n2 >> 16 & 0xFFFF;
        int n4 = n2 & 0xFFFF;
        bfd2.b((double)(f13 - f3 * f12 - f6 * f12), (double)(f14 - f4 * f12), (double)(f15 - f5 * f12 - f7 * f12)).a(f8, f11).a(this.ar, this.as, this.at, this.au).a(n3, n4).d();
        bfd2.b((double)(f13 - f3 * f12 + f6 * f12), (double)(f14 + f4 * f12), (double)(f15 - f5 * f12 + f7 * f12)).a(f8, f10).a(this.ar, this.as, this.at, this.au).a(n3, n4).d();
        bfd2.b((double)(f13 + f3 * f12 + f6 * f12), (double)(f14 + f4 * f12), (double)(f15 + f5 * f12 + f7 * f12)).a(f9, f10).a(this.ar, this.as, this.at, this.au).a(n3, n4).d();
        bfd2.b((double)(f13 + f3 * f12 - f6 * f12), (double)(f14 - f4 * f12), (double)(f15 + f5 * f12 - f7 * f12)).a(f9, f11).a(this.ar, this.as, this.at, this.au).a(n3, n4).d();
        bfx.a().b();
        bfd2.a(7, bms.d);
    }

    @Override
    public int a() {
        return 2;
    }
}

