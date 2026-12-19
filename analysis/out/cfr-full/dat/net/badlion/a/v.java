/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  avc
 */
package net.badlion.a;

import net.badlion.a.w;
import net.badlion.a.x;

public class v
extends beb {
    public static bct cV;
    public static bct cW;
    public static bct cX;
    protected int color;

    public v(adm adm2, double d2, double d3, double d4, double d5) {
        super(adm2, d2, d3, d4);
        this.i = 0.5f;
        this.g = 20 + this.V.nextInt(10);
        this.v = this.V.nextFloat() * 0.05f;
        this.x = this.V.nextFloat() * 0.05f;
        double d6 = this.w = d5 == 0.0 ? d5 : this.V.nextDouble() * (double)0.1f + d5;
        if (cV == null) {
            w w2 = new w(this);
            w2.t = 64;
            w2.u = 64;
            cV = new bct(w2, 0, 2);
            cV.a(-0.5f, -0.5f, 0.5f, 1, 1, 1);
            cW = new bct(w2, 0, 4);
            cW.a(-0.5f, -0.5f, 0.5f, 1, 1, 1);
            cX = new bct(w2, 0, 6);
            cX.a(-0.5f, -0.5f, 0.5f, 1, 1, 1);
        }
        this.color = this.V.nextInt(2);
    }

    @Override
    public void a(bfd bfd2, pk pk2, float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = (float)(this.p + (this.s - this.p) * (double)f2 - beb.aw);
        float f9 = (float)(this.q + (this.t - this.q) * (double)f2 - beb.ax);
        float f10 = (float)(this.r + (this.u - this.r) * (double)f2 - beb.ay);
        int n2 = this.g - this.f;
        float f11 = 0.75f * (n2 < 5 ? (float)n2 / 5.0f : 1.0f);
        bct bct2 = cV;
        if (this.color == 1) {
            bct2 = cW;
        } else if (this.color == 2) {
            bct2 = cX;
        }
        ave.A().P().a(net.badlion.a.x.cZ);
        int n3 = pk2.b(f2);
        if (pk2.at()) {
            n3 = 0xF000F0;
        }
        int n4 = n3 % 65536;
        int n5 = n3 / 65536;
        bfl.g(bqs.r);
        bqs.a(bqs.r, n4, (float)n5);
        bfl.g(bqs.q);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.E();
        bfl.b(f8, f9, f10);
        bfl.a(f11, f11, f11);
        avc.b();
        bct2.a(0.0625f);
        avc.a();
        bfl.F();
    }

    @Override
    public int a() {
        return 3;
    }
}

