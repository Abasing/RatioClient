/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.Wp;
import net.badlion.a.aBi;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.bp;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class Wl {
    private final aBi aMx = new aBi();
    private bp aMy;

    public final aBi afo() {
        return this.aMx;
    }

    public abstract WJ afp();

    public Wp dm(int n2) {
        return null;
    }

    public Wp afq() {
        return null;
    }

    public Wp afr() {
        return null;
    }

    public abstract void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, MutableBoolean var8);

    public abstract void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, MutableBoolean var8, List<String> var9);

    public abstract void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9);

    public abstract void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, List<String> var10);

    public abstract void b(int var1, int var2, float var3, float var4, int var5, int var6, float var7, float var8);

    public abstract void f(int var1, int var2, int var3, int var4, int var5);

    public abstract void a(int var1, int var2, int var3, int var4, aCN var5);

    public abstract void b(int var1, int var2, float var3, float var4, int var5, int var6, int var7, int var8, float var9, float var10);

    public abstract void drawScaledCustomSizeModalRect(double var1, double var3, float var5, float var6, double var7, double var9, double var11, double var13, float var15, float var16);

    public void b(int n2, int n3, int n4, int n5, aCN aCN2) {
        if (aCN2.isEnabled()) {
            this.a(n2, n3, n4, n3 + 1, aCN2);
            this.a(n2, n3, n2 + 1, n5, aCN2);
            this.a(n2, n5 - 1, n4, n5, aCN2);
            this.a(n4 - 1, n3, n4, n5, aCN2);
        }
    }

    public void e(float f2, float f3, float f4, float f5, float f6, aCN aCN2) {
        if (aCN2.isEnabled()) {
            this.a((double)(f2 + 1.0f), (double)(f3 - f6), (double)(f4 - 1.0f), (double)(f3 + 1.0f), aCN2);
            this.a((double)(f2 - f6), (double)(f3 - f6), (double)(f2 + 1.0f), (double)(f5 + f6), aCN2);
            this.a((double)(f2 + 1.0f), (double)(f5 - 1.0f), (double)(f4 - 1.0f), (double)(f5 + f6), aCN2);
            this.a((double)(f4 - 1.0f), (double)(f3 - f6), (double)(f4 + f6), (double)(f5 + f6), aCN2);
        }
    }

    public void h(int n2, int n3, int n4, int n5, int n6, int n7) {
        float f2 = (float)(n6 >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n6 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n6 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n6 & 0xFF) / 255.0f;
        float f6 = (float)(n7 >> 24 & 0xFF) / 255.0f;
        float f7 = (float)(n7 >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n7 >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n7 & 0xFF) / 255.0f;
        db.iW.aen();
        db.iW.adZ();
        db.iW.adS();
        db.iW.n(770, 771, 1, 0);
        db.iW.dg(7425);
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_COLOR);
        wf2.A(n4, n3, 0.0).B(f7, f8, f9, f6).endVertex();
        wf2.A(n2, n3, 0.0).B(f3, f4, f5, f2).endVertex();
        wf2.A(n2, n5, 0.0).B(f3, f4, f5, f2).endVertex();
        wf2.A(n4, n5, 0.0).B(f7, f8, f9, f6).endVertex();
        wf2.RH();
        db.iW.dg(7424);
        db.iW.aea();
        db.iW.adT();
        db.iW.aem();
    }

    public void i(int n2, int n3, int n4, int n5, int n6, int n7) {
        float f2 = (float)(n6 >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n6 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n6 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n6 & 0xFF) / 255.0f;
        float f6 = (float)(n7 >> 24 & 0xFF) / 255.0f;
        float f7 = (float)(n7 >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n7 >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n7 & 0xFF) / 255.0f;
        db.iW.aen();
        db.iW.adZ();
        db.iW.adS();
        db.iW.n(770, 771, 1, 0);
        db.iW.dg(7425);
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_COLOR);
        wf2.A(n4, n3, 0.0).B(f3, f4, f5, f2).endVertex();
        wf2.A(n2, n3, 0.0).B(f3, f4, f5, f2).endVertex();
        wf2.A(n2, n5, 0.0).B(f7, f8, f9, f6).endVertex();
        wf2.A(n4, n5, 0.0).B(f7, f8, f9, f6).endVertex();
        wf2.RH();
        db.iW.dg(7424);
        db.iW.aea();
        db.iW.adT();
        db.iW.aem();
    }

    public void j(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.a(n2, n3, n4, n5, n6, n7, n6, n7);
    }

    public void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        db.iW.aen();
        db.iW.adZ();
        db.iW.adS();
        db.iW.n(770, 771, 1, 0);
        db.iW.dg(7425);
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_COLOR);
        wf2.A(n4, n3, 0.0).B((float)(n7 >> 16 & 0xFF) / 255.0f, (float)(n7 >> 8 & 0xFF) / 255.0f, (float)(n7 & 0xFF) / 255.0f, (float)(n7 >> 24 & 0xFF) / 255.0f).endVertex();
        wf2.A(n2, n3, 0.0).B((float)(n6 >> 16 & 0xFF) / 255.0f, (float)(n6 >> 8 & 0xFF) / 255.0f, (float)(n6 & 0xFF) / 255.0f, (float)(n6 >> 24 & 0xFF) / 255.0f).endVertex();
        wf2.A(n2, n5, 0.0).B((float)(n8 >> 16 & 0xFF) / 255.0f, (float)(n8 >> 8 & 0xFF) / 255.0f, (float)(n8 & 0xFF) / 255.0f, (float)(n8 >> 24 & 0xFF) / 255.0f).endVertex();
        wf2.A(n4, n5, 0.0).B((float)(n9 >> 16 & 0xFF) / 255.0f, (float)(n9 >> 8 & 0xFF) / 255.0f, (float)(n9 & 0xFF) / 255.0f, (float)(n9 >> 24 & 0xFF) / 255.0f).endVertex();
        wf2.RH();
        db.iW.dg(7424);
        db.iW.aea();
        db.iW.adT();
        db.iW.aem();
    }

    public void a(double d2, double d3, float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = 1.0f / f6;
        float f9 = 1.0f / f7;
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_TEX);
        wf2.A(d2, d3 + (double)f5, 0.0).b(f2 * f8, (f3 + f5) * f9).endVertex();
        wf2.A(d2 + (double)f4, d3 + (double)f5, 0.0).b((f2 + f4) * f8, (f3 + f5) * f9).endVertex();
        wf2.A(d2 + (double)f4, d3, 0.0).b((f2 + f4) * f8, f3 * f9).endVertex();
        wf2.A(d2, d3, 0.0).b(f2 * f8, f3 * f9).endVertex();
        wf2.RH();
    }

    public void a(double d2, double d3, float f2, float f3, float f4, float f5, float f6, float f7, aCN aCN2, int n2) {
        float f8 = 1.0f / f6;
        float f9 = 1.0f / f7;
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_TEX_COLOR_LIGHTMAP);
        Wl.a(d2, d3 + (double)f5, 0.0, f2 * f8, (f3 + f5) * f9, aCN2, n2);
        Wl.a(d2 + (double)f4, d3 + (double)f5, 0.0, (f2 + f4) * f8, (f3 + f5) * f9, aCN2, n2);
        Wl.a(d2 + (double)f4, d3, 0.0, (f2 + f4) * f8, f3 * f9, aCN2, n2);
        Wl.a(d2, d3, 0.0, f2 * f8, f3 * f9, aCN2, n2);
        wf2.RH();
    }

    private static void a(double d2, double d3, double d4, double d5, double d6, aCN aCN2, int n2) {
        int n3 = aCN2.Ay().getAlpha();
        int n4 = W.getChromaColor(aCN2.brd(), d2, d3, d4, W.O(aCN2));
        db.ja.A(d2, d3, d4).b(d5, d6).p(W.getRed(n4), W.getGreen(n4), W.getBlue(n4), n3).dk(n2).endVertex();
    }

    public void a(double d2, double d3, float f2, float f3, float f4, float f5, float f6, float f7, int n2, int n3) {
        int n4 = W.getRed(n3);
        int n5 = W.getGreen(n3);
        int n6 = W.getBlue(n3);
        int n7 = W.getAlpha(n3);
        float f8 = 1.0f / f6;
        float f9 = 1.0f / f7;
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_TEX_COLOR_LIGHTMAP);
        wf2.A(d2, d3 + (double)f5, 0.0).b(f2 * f8, (f3 + f5) * f9).p(n4, n5, n6, n7).dk(n2).endVertex();
        wf2.A(d2 + (double)f4, d3 + (double)f5, 0.0).b((f2 + f4) * f8, (f3 + f5) * f9).p(n4, n5, n6, n7).dk(n2).endVertex();
        wf2.A(d2 + (double)f4, d3, 0.0).b((f2 + f4) * f8, f3 * f9).p(n4, n5, n6, n7).dk(n2).endVertex();
        wf2.A(d2, d3, 0.0).b(f2 * f8, f3 * f9).p(n4, n5, n6, n7).dk(n2).endVertex();
        wf2.RH();
    }

    public void c(int n2, int n3, float f2, float f3, int n4, int n5, float f4, float f5) {
        float f6 = 1.0f / f4;
        float f7 = 1.0f / f5;
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_TEX);
        wf2.A(n2, n3 + n5, 0.0).b(f2 * f6, (f3 + (float)n5) * f7).endVertex();
        wf2.A(n2 + n4, n3 + n5, 0.0).b((f2 + (float)n4) * f6, (f3 + (float)n5) * f7).endVertex();
        wf2.A(n2 + n4, n3, 0.0).b((f2 + (float)n4) * f6, f3 * f7).endVertex();
        wf2.A(n2, n3, 0.0).b(f2 * f6, f3 * f7).endVertex();
        wf2.RH();
    }

    public void c(int n2, int n3, float f2, float f3, int n4, int n5, int n6, int n7, float f4, float f5) {
        float f6 = 1.0f / f4;
        float f7 = 1.0f / f5;
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_TEX);
        wf2.A(n2, n3 + n7, 0.0).b(f2 * f6, (double)n5 * (double)f7).endVertex();
        wf2.A(n2 + n6, n3 + n7, 0.0).b((float)n4 * f6, (float)n5 * f7).endVertex();
        wf2.A(n2 + n6, n3, 0.0).b((float)n4 * f6, f3 * f7).endVertex();
        wf2.A(n2, n3, 0.0).b(f2 * f6, f3 * f7).endVertex();
        wf2.RH();
    }

    public void a(double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        double d10 = 1.0 / d8;
        double d11 = 1.0 / d9;
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_TEX);
        wf2.A(d2, d3 + d7, 0.0).b(d4 * d10, (d5 + d7) * d11).endVertex();
        wf2.A(d2 + d6, d3 + d7, 0.0).b((d4 + d6) * d10, (d5 + d7) * d11).endVertex();
        wf2.A(d2 + d6, d3, 0.0).b((d4 + d6) * d10, d5 * d11).endVertex();
        wf2.A(d2, d3, 0.0).b(d4 * d10, d5 * d11).endVertex();
        wf2.RH();
    }

    public void a(double d2, double d3, double d4, double d5, int n2) {
        double d6;
        if (d2 < d4) {
            d6 = d2;
            d2 = d4;
            d4 = d6;
        }
        if (d3 < d5) {
            d6 = d3;
            d3 = d5;
            d5 = d6;
        }
        float f2 = (float)(n2 >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n2 & 0xFF) / 255.0f;
        Wf wf2 = db.ja;
        db.iW.adZ();
        db.iW.aen();
        db.iW.n(770, 771, 1, 0);
        wf2.a(7, Wf.a.POSITION_COLOR);
        wf2.A(d2, d5, 0.0).B(f3, f4, f5, f2).endVertex();
        wf2.A(d4, d5, 0.0).B(f3, f4, f5, f2).endVertex();
        wf2.A(d4, d3, 0.0).B(f3, f4, f5, f2).endVertex();
        wf2.A(d2, d3, 0.0).B(f3, f4, f5, f2).endVertex();
        wf2.RH();
        db.iW.aem();
        db.iW.aea();
    }

    public void a(double d2, double d3, double d4, double d5, aCN aCN2) {
        int n2;
        int n3;
        int n4;
        int n5;
        double d6;
        if (aCN2.bqU() != aCN.a.CHROMA && aCN2.bqU() != aCN.a.GRADIENT) {
            this.a(d2, d3, d4, d5, aCN2.brc());
            return;
        }
        if (d2 < d4) {
            d6 = d2;
            d2 = d4;
            d4 = d6;
        }
        if (d3 < d5) {
            d6 = d3;
            d3 = d5;
            d5 = d6;
        }
        if (aCN2.bqU() == aCN.a.GRADIENT) {
            n5 = aCN2.a(aCN.b.TOP_LEFT, (float)d2, (float)d3, (float)d4 - (float)d2, (float)d5 - (float)d3);
            n4 = aCN2.a(aCN.b.TOP_RIGHT, (float)d2, (float)d3, (float)d4 - (float)d2, (float)d5 - (float)d3);
            n3 = aCN2.a(aCN.b.BOTTOM_RIGHT, (float)d2, (float)d3, (float)d4 - (float)d2, (float)d5 - (float)d3);
            n2 = aCN2.a(aCN.b.BOTTOM_LEFT, (float)d2, (float)d3, (float)d4 - (float)d2, (float)d5 - (float)d3);
        } else {
            n5 = W.a(aCN2.brd(), d2, d3);
            n4 = W.a(aCN2.brd(), d4, d3);
            n3 = W.a(aCN2.brd(), d4, d5);
            n2 = W.a(aCN2.brd(), d2, d5);
        }
        float f2 = (float)(n5 >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n5 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n5 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n5 & 0xFF) / 255.0f;
        float f6 = (float)(n4 >> 24 & 0xFF) / 255.0f;
        float f7 = (float)(n4 >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n4 >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n4 & 0xFF) / 255.0f;
        float f10 = (float)(n3 >> 24 & 0xFF) / 255.0f;
        float f11 = (float)(n3 >> 16 & 0xFF) / 255.0f;
        float f12 = (float)(n3 >> 8 & 0xFF) / 255.0f;
        float f13 = (float)(n3 & 0xFF) / 255.0f;
        float f14 = (float)(n2 >> 24 & 0xFF) / 255.0f;
        float f15 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f16 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f17 = (float)(n2 & 0xFF) / 255.0f;
        db.iW.aen();
        db.iW.adZ();
        db.iW.n(770, 771, 1, 0);
        db.iW.dg(7425);
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_COLOR);
        wf2.A(d4, d3, 0.0).B(f7, f8, f9, f6).endVertex();
        wf2.A(d2, d3, 0.0).B(f3, f4, f5, f2).endVertex();
        wf2.A(d2, d5, 0.0).B(f15, f16, f17, f14).endVertex();
        wf2.A(d4, d5, 0.0).B(f11, f12, f13, f10).endVertex();
        wf2.RH();
        db.iW.dg(7424);
        db.iW.aea();
        db.iW.aem();
    }

    public bp afs() {
        if (this.aMy == null) {
            this.aMy = new bp();
        }
        return this.aMy;
    }
}

