/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.JE;
import net.badlion.a.JG;
import net.badlion.a.JH;
import net.badlion.a.JK;
import net.badlion.a.Jg;
import net.badlion.a.Ji;
import net.badlion.a.Jk;
import net.badlion.a.Ka;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.gN;
import net.badlion.a.gP;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;

public class gI {
    public static boolean tb = false;
    public static float tc;
    public static Ka td;
    public static final JE te;
    public static boolean tf;

    public static void d(float f2, float f3, float f4, float f5) {
        float f6 = f2;
        float f7 = f3;
        float f8 = Math.round(f6 + f4);
        float f9 = Math.round(f7 + f5);
        f6 = Math.round(f6);
        f7 = Math.round(f7);
        db.iW.adZ();
        db.iW.aen();
        db.ja.a(7, Wf.a.POSITION);
        db.ja.A(f6, f9, 0.0).endVertex();
        db.ja.A(f8, f9, 0.0).endVertex();
        db.ja.A(f8, f7, 0.0).endVertex();
        db.ja.A(f6, f7, 0.0).endVertex();
        db.ja.RH();
        db.iW.aea();
        db.iW.aem();
    }

    public static void a(float f2, float f3, float f4, float f5, aCN aCN2) {
        JK jK2 = te.JN();
        if (jK2.JV()) {
            jK2.a(new JH(f2, f3, tc, f4, f5, 0.0f, 0.0f, 0.0f, 0.0f, aCN2, 0.0f));
            return;
        }
        if (aCN2.bqU() == aCN.a.CHROMA || aCN2.bqU() == aCN.a.GRADIENT) {
            float f6 = f2;
            float f7 = f3;
            float f8 = f6 + f4;
            float f9 = f7 + f5;
            int[] nArray = JH.a(aCN2, aCN2, aCN2, aCN2, f2, f3, f4, f5);
            int n2 = nArray[0];
            int n3 = nArray[1];
            int n4 = nArray[2];
            int n5 = nArray[3];
            db.iW.adZ();
            db.iW.aen();
            db.iW.aW(770, 771);
            db.iW.dg(7425);
            db.ja.a(7, Wf.a.POSITION_COLOR);
            db.ja.A(f6, f9, 0.0).dj(n3).endVertex();
            db.ja.A(f8, f9, 0.0).dj(n4).endVertex();
            db.ja.A(f8, f7, 0.0).dj(n5).endVertex();
            db.ja.A(f6, f7, 0.0).dj(n2).endVertex();
            db.ja.RH();
            db.iW.dg(7424);
            db.iW.aea();
            db.iW.aem();
        } else {
            gI.a(f2, f3, f4, f5, aCN2, aCN2, aCN2, aCN2);
        }
    }

    public static void a(float f2, float f3, float f4, float f5, aCN aCN2, aCN aCN3, aCN aCN4, aCN aCN5) {
        float f6 = f2;
        float f7 = f3;
        float f8 = f6 + f4;
        float f9 = f7 + f5;
        int n2 = aCN2.brc();
        float f10 = (float)(n2 >> 24 & 0xFF) / 255.0f;
        float f11 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f12 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f13 = (float)(n2 & 0xFF) / 255.0f;
        int n3 = aCN3.brc();
        float f14 = (float)(n3 >> 24 & 0xFF) / 255.0f;
        float f15 = (float)(n3 >> 16 & 0xFF) / 255.0f;
        float f16 = (float)(n3 >> 8 & 0xFF) / 255.0f;
        float f17 = (float)(n3 & 0xFF) / 255.0f;
        int n4 = aCN4.brc();
        float f18 = (float)(n4 >> 24 & 0xFF) / 255.0f;
        float f19 = (float)(n4 >> 16 & 0xFF) / 255.0f;
        float f20 = (float)(n4 >> 8 & 0xFF) / 255.0f;
        float f21 = (float)(n4 & 0xFF) / 255.0f;
        int n5 = aCN5.brc();
        float f22 = (float)(n5 >> 24 & 0xFF) / 255.0f;
        float f23 = (float)(n5 >> 16 & 0xFF) / 255.0f;
        float f24 = (float)(n5 >> 8 & 0xFF) / 255.0f;
        float f25 = (float)(n5 & 0xFF) / 255.0f;
        db.iW.adZ();
        db.iW.aen();
        db.iW.aW(770, 771);
        db.iW.dg(7425);
        db.ja.a(7, Wf.a.POSITION_COLOR);
        db.ja.A(f6, f9, 0.0).B(f11, f12, f13, f10).endVertex();
        db.ja.A(f8, f9, 0.0).B(f23, f24, f25, f22).endVertex();
        db.ja.A(f8, f7, 0.0).B(f19, f20, f21, f18).endVertex();
        db.ja.A(f6, f7, 0.0).B(f15, f16, f17, f14).endVertex();
        db.ja.RH();
        db.iW.dg(7424);
        db.iW.aem();
        db.iW.aea();
    }

    public static void b(float f2, float f3, float f4, float f5, float f6, float f7) {
        gI.a(f2, f3, f4, f5, f6, f7, f6, f7);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10 = 1.0f / f8;
        float f11 = 1.0f / f9;
        db.ja.a(7, Wf.a.POSITION_TEX);
        db.ja.A(f2, f3 + f7, 0.0).b(f4 * f10, (f5 + f7) * f11).endVertex();
        db.ja.A(f2 + f6, f3 + f7, 0.0).b((f4 + f6) * f10, (f5 + f7) * f11).endVertex();
        db.ja.A(f2 + f6, f3, 0.0).b((f4 + f6) * f10, f5 * f11).endVertex();
        db.ja.A(f2, f3, 0.0).b(f4 * f10, f5 * f11).endVertex();
        db.ja.RH();
    }

    public static void b(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        db.ja.a(7, Wf.a.POSITION_TEX);
        db.ja.A(f2, f3 + f5, 0.0).b(f6, f9).endVertex();
        db.ja.A(f2 + f4, f3 + f5, 0.0).b(f8, f9).endVertex();
        db.ja.A(f2 + f4, f3, 0.0).b(f8, f7).endVertex();
        db.ja.A(f2, f3, 0.0).b(f6, f7).endVertex();
        db.ja.RH();
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        float f14 = 1.0f / f8;
        float f15 = 1.0f / f9;
        gI.e(f10, f11, f12, f13);
        double d2 = tf ? 0.01 : 0.0;
        db.ja.a(7, Wf.a.POSITION_TEX);
        db.ja.A(f2, f3 + f7, d2).b(f4 * f14, (f5 + f7) * f15).endVertex();
        db.ja.A(f2 + f6, f3 + f7, d2).b((f4 + f6) * f14, (f5 + f7) * f15).endVertex();
        db.ja.A(f2 + f6, f3, d2).b((f4 + f6) * f14, f5 * f15).endVertex();
        db.ja.A(f2, f3, d2).b(f4 * f14, f5 * f15).endVertex();
        db.ja.RH();
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, aCN aCN2) {
        if (aCN2.brj()) {
            gI.b(f2, f3, f4, f5, f6, f7, aCN2);
            return;
        }
        float f8 = aCN2.bqZ();
        float f9 = aCN2.bra();
        float f10 = aCN2.brb();
        float f11 = aCN2.getAlpha();
        float f12 = 1.0f / f6;
        float f13 = 1.0f / f7;
        db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
        db.ja.A(f2, f3 + f7, 0.0).b(f4 * f12, (f5 + f7) * f13).B(f8, f9, f10, f11).endVertex();
        db.ja.A(f2 + f6, f3 + f7, 0.0).b((f4 + f6) * f12, (f5 + f7) * f13).B(f8, f9, f10, f11).endVertex();
        db.ja.A(f2 + f6, f3, 0.0).b((f4 + f6) * f12, f5 * f13).B(f8, f9, f10, f11).endVertex();
        db.ja.A(f2, f3, 0.0).b(f4 * f12, f5 * f13).B(f8, f9, f10, f11).endVertex();
        db.ja.RH();
    }

    public static void b(float f2, float f3, float f4, float f5, float f6, float f7, aCN aCN2) {
        gI.a(f2, f3, f4, f5, f6, f7, f6, f7, aCN2);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, aCN aCN2) {
        float f10 = 1.0f / f8;
        float f11 = 1.0f / f9;
        db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
        gI.a(f2, f3 + f7, 0.0f, f4 * f10, (f5 + f7) * f11, aCN2);
        gI.a(f2 + f6, f3 + f7, 0.0f, (f4 + f6) * f10, (f5 + f7) * f11, aCN2);
        gI.a(f2 + f6, f3, 0.0f, (f4 + f6) * f10, f5 * f11, aCN2);
        gI.a(f2, f3, 0.0f, f4 * f10, f5 * f11, aCN2);
        db.ja.RH();
    }

    private static void a(float f2, float f3, float f4, float f5, float f6, aCN aCN2) {
        int n2 = W.getChromaColor(aCN2.brd(), f2, f3, f4, W.O(aCN2));
        db.ja.A(f2, f3, f4).b(f5, f6).p(W.getRed(n2), W.getGreen(n2), W.getBlue(n2), W.getAlpha(n2)).endVertex();
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, int n2) {
        double d2;
        float f14 = 1.0f / f8;
        float f15 = 1.0f / f9;
        double d3 = d2 = tf ? 0.01 : 0.0;
        if (n2 != -1) {
            db.ja.A(f2, f3 + f7, d2).b(f4 * f14, (f5 + f7) * f15).B(f10, f11, f12, f13).dk(n2).endVertex();
            db.ja.A(f2 + f6, f3 + f7, d2).b((f4 + f6) * f14, (f5 + f7) * f15).B(f10, f11, f12, f13).dk(n2).endVertex();
            db.ja.A(f2 + f6, f3, d2).b((f4 + f6) * f14, f5 * f15).B(f10, f11, f12, f13).dk(n2).endVertex();
            db.ja.A(f2, f3, d2).b(f4 * f14, f5 * f15).B(f10, f11, f12, f13).dk(n2).endVertex();
        } else {
            db.ja.A(f2, f3 + f7, d2).b(f4 * f14, (f5 + f7) * f15).B(f10, f11, f12, f13).endVertex();
            db.ja.A(f2 + f6, f3 + f7, d2).b((f4 + f6) * f14, (f5 + f7) * f15).B(f10, f11, f12, f13).endVertex();
            db.ja.A(f2 + f6, f3, d2).b((f4 + f6) * f14, f5 * f15).B(f10, f11, f12, f13).endVertex();
            db.ja.A(f2, f3, d2).b(f4 * f14, f5 * f15).B(f10, f11, f12, f13).endVertex();
        }
    }

    public static void a(float f2, float f3, float f4, float f5, WJ wJ2) {
        gI.a(f2, f3, f4, f5, aCN.afV, wJ2);
    }

    public static void a(float f2, float f3, float f4, float f5, String string) {
        gI.a(f2, f3, f4, f5, aCN.afV, string);
    }

    public static void a(float f2, float f3, float f4, float f5, gN gN2) {
        gI.a(f2, f3, f4, f5, gN2.nz());
    }

    public static void a(float f2, float f3, float f4, float f5, aCN aCN2, WJ wJ2) {
        gI.a(f2, f3, f4, f5, 0.0f, 0.0f, 0.0f, 0.0f, aCN2, true, wJ2);
    }

    public static void a(float f2, float f3, float f4, float f5, aCN aCN2, String string) {
        gI.a(f2, f3, f4, f5, 0.0f, 0.0f, 0.0f, 0.0f, aCN2, true, string);
    }

    public static void a(float f2, float f3, float f4, float f5, aCN aCN2, gN gN2) {
        gI.a(f2, f3, f4, f5, aCN2, gN2.nz());
    }

    public static void a(float f2, float f3, float f4, float f5, float f6) {
        gI.b(f2, f3, f4, f5, f6, aCN.afV);
    }

    public static void b(float f2, float f3, float f4, float f5, float f6, aCN aCN2) {
        gI.c(f2, f3, f4, f5, f6, f6, f6, f6, aCN2);
    }

    public static void a(float f2, float f3, float f4, float f5, Ji ji2, aCN aCN2) {
        gI.c(f2, f3, f4, f5, ji2.IG(), ji2.II(), ji2.IH(), ji2.IJ(), aCN2);
    }

    public static void b(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, aCN aCN2) {
        gI.a(f2, f3, f4 - f2, f5 - f3, f6, f7, f8, f9, aCN2, false, (String)null);
    }

    public static void c(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, aCN aCN2) {
        gI.a(f2, f3, f4, f5, f6, f7, f8, f9, aCN2, false, (String)null);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, aCN aCN2, boolean bl2, String string) {
        gI.a(f2, f3, f4, f5, f6, f7, f8, f9, aCN2, bl2, null, string, 0.0f, 0.0f, 1.0f, 1.0f);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, aCN aCN2, boolean bl2, WJ wJ2) {
        gI.a(f2, f3, f4, f5, f6, f7, f8, f9, aCN2, bl2, wJ2, null, 0.0f, 0.0f, 1.0f, 1.0f);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, aCN aCN2, boolean bl2, WJ wJ2, String string, float f10, float f11, float f12, float f13) {
        gI.a(f2, f3, f4, f5, f6, f7, f8, f9, aCN2, bl2, false, wJ2, string, f10, f11, f12, f13);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, aCN aCN2, boolean bl2, boolean bl3, WJ wJ2, String string, float f10, float f11, float f12, float f13) {
        gI.a(f2, f3, f4, f5, f6, f7, f8, f9, aCN2, aCN2, aCN2, aCN2, bl2, bl3, wJ2, string, f10, f11, f12, f13);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, aCN aCN2, aCN aCN3, aCN aCN4, aCN aCN5, boolean bl2, boolean bl3, WJ wJ2, String string, float f10, float f11, float f12, float f13) {
        int n2;
        JK jK2 = te.JN();
        if (jK2.JV()) {
            jK2.a(new JH(f2, f3, tc, f4, f5, f6, f7, f9, f8, aCN2, aCN3, aCN4, aCN5, 0.0f, bl2, wJ2, string, f10, f11, f12, f13));
            return;
        }
        if (aCN2.bqU() == aCN.a.CHROMA) {
            n2 = W.a(aCN2.brd(), (double)(f2 + f4 / 2.0f), (double)(f3 + f5 / 2.0f));
            n2 = W.o(n2, aCN2.getAlpha());
        } else {
            n2 = aCN2.brc();
        }
        float f14 = (float)(n2 >> 24 & 0xFF) / 255.0f;
        float f15 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f16 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f17 = (float)(n2 & 0xFF) / 255.0f;
        gI.e(f15, f16, f17, f14);
        if (bl2) {
            db.iW.aem();
            if (string != null) {
                db.jl.lZ(string);
            } else if (wJ2 != null) {
                if (bl3) {
                    db.minecraft.UM().q(wJ2);
                } else {
                    db.jl.a(wJ2);
                }
            }
            gI.b(f2, f3, f4, f5, f10, f11, f12, f13);
            return;
        }
        float f18 = f2;
        float f19 = f3;
        int n3 = (int)f6;
        int n4 = (int)f7;
        int n5 = (int)f8;
        int n6 = (int)f9;
        float f20 = f18 + f4;
        float f21 = f19 + f5;
        db.iW.aej();
        db.iW.aen();
        db.iW.adZ();
        db.iW.aW(770, 771);
        db.ja.a(7, Wf.a.POSITION);
        db.ja.A(f18 + (float)n3, f19, 0.0).endVertex();
        db.ja.A(f20 - (float)n5, f19, 0.0).endVertex();
        db.ja.A(f20 - (float)n5, f19 + (float)n5, 0.0).endVertex();
        db.ja.A(f18 + (float)n3, f19 + (float)n3, 0.0).endVertex();
        db.ja.A(f20 - (float)n5, f19 + (float)n5, 0.0).endVertex();
        db.ja.A(f20, f19 + (float)n5, 0.0).endVertex();
        db.ja.A(f20, f21 - (float)n6, 0.0).endVertex();
        db.ja.A(f20 - (float)n6, f21 - (float)n6, 0.0).endVertex();
        db.ja.A(f18 + (float)n4, f21 - (float)n4, 0.0).endVertex();
        db.ja.A(f20 - (float)n6, f21 - (float)n6, 0.0).endVertex();
        db.ja.A(f20 - (float)n6, f21, 0.0).endVertex();
        db.ja.A(f18 + (float)n4, f21, 0.0).endVertex();
        db.ja.A(f18, f19 + (float)n3, 0.0).endVertex();
        db.ja.A(f18 + (float)n3, f19 + (float)n3, 0.0).endVertex();
        db.ja.A(f18 + (float)n4, f21 - (float)n4, 0.0).endVertex();
        db.ja.A(f18, f21 - (float)n4, 0.0).endVertex();
        db.ja.A(f18 + (float)n3, f19 + (float)n3, 0.0).endVertex();
        db.ja.A(f20 - (float)n5, f19 + (float)n5, 0.0).endVertex();
        db.ja.A(f20 - (float)n6, f21 - (float)n6, 0.0).endVertex();
        db.ja.A(f18 + (float)n4, f21 - (float)n4, 0.0).endVertex();
        db.ja.RH();
        db.iW.aes();
        db.iW.aem();
        if (n3 > 0) {
            db.jl.c(gP.uw);
            gI.b(f18, f19, 0.0f, 0.0f, (float)n3, (float)n3);
        }
        if (n4 > 0) {
            db.jl.c(gP.ux);
            gI.b(f18, f21 - (float)n4, 0.0f, 0.0f, (float)n4, (float)n4);
        }
        if (n6 > 0) {
            db.jl.c(gP.uy);
            gI.b(f20 - (float)n6, f21 - (float)n6, 0.0f, 0.0f, (float)n6, (float)n6);
        }
        if (n5 > 0) {
            db.jl.c(gP.uz);
            gI.b(f20 - (float)n5, f19, 0.0f, 0.0f, (float)n5, (float)n5);
        }
        db.iW.aet();
    }

    public static void c(float f2, float f3, float f4, float f5, float f6, aCN aCN2) {
        db.iW.aen();
        int n2 = aCN2.brc();
        float f7 = (float)(n2 >> 24 & 0xFF) / 255.0f;
        float f8 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f9 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f10 = (float)(n2 & 0xFF) / 255.0f;
        gI.e(f8, f9, f10, f7);
        db.ja.a(7, Wf.a.POSITION);
        db.ja.A(f2, f3 - f6, 0.0).endVertex();
        db.ja.A(f2 - f6, f3 - f6, 0.0).endVertex();
        db.ja.A(f2 - f6, f3 + f5 + f6, 0.0).endVertex();
        db.ja.A(f2, f3 + f5 + f6, 0.0).endVertex();
        db.ja.RH();
        db.ja.a(7, Wf.a.POSITION);
        db.ja.A(f2 + f4, f3 - f6, 0.0).endVertex();
        db.ja.A(f2 + f4, f3 + f5 + f6, 0.0).endVertex();
        db.ja.A(f2 + f4 + f6, f3 + f5 + f6, 0.0).endVertex();
        db.ja.A(f2 + f4 + f6, f3 - f6, 0.0).endVertex();
        db.ja.RH();
        db.ja.a(7, Wf.a.POSITION);
        db.ja.A(f2, f3, 0.0).endVertex();
        db.ja.A(f2 + f4, f3, 0.0).endVertex();
        db.ja.A(f2 + f4, f3 - f6, 0.0).endVertex();
        db.ja.A(f2, f3 - f6, 0.0).endVertex();
        db.ja.RH();
        db.ja.a(7, Wf.a.POSITION);
        db.ja.A(f2, f3 + f5, 0.0).endVertex();
        db.ja.A(f2, f3 + f5 + f6, 0.0).endVertex();
        db.ja.A(f2 + f4, f3 + f5 + f6, 0.0).endVertex();
        db.ja.A(f2 + f4, f3 + f5, 0.0).endVertex();
        db.ja.RH();
        db.iW.aem();
    }

    public static void c(float f2, float f3, float f4, float f5, float f6, float f7, aCN aCN2) {
        gI.a(f2, f3, f4, f5, f6, f6, f6, f6, f7, aCN2);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, aCN aCN2) {
        gI.a(f2, f3, f4, f5, f6, f7, f8, f9, f10, aCN2, aCN2, aCN2, aCN2);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, aCN aCN2, aCN aCN3, aCN aCN4, aCN aCN5) {
        double d2;
        double d3;
        float f11;
        int n2;
        float f12 = f2 + f4;
        float f13 = f3 + f5;
        db.iW.aej();
        db.iW.aen();
        db.iW.adZ();
        db.iW.aW(770, 771);
        int n3 = 18;
        float f14 = 90.0f / (float)n3;
        U u2 = new U(aCN3.Ay());
        u2.setAlpha(Math.min(u2.getAlpha() + 25, 255));
        U u3 = new U(aCN2.Ay());
        u3.setAlpha(Math.min(u3.getAlpha() + 25, 255));
        U u4 = new U(aCN4.Ay());
        u4.setAlpha(Math.min(u4.getAlpha() + 25, 255));
        U u5 = new U(aCN5.Ay());
        u5.setAlpha(Math.min(u5.getAlpha() + 25, 255));
        db.ja.a(8, Wf.a.POSITION);
        gI.a(u3);
        db.ja.A(f2 + f6, f3 + f10, 0.0).endVertex();
        db.ja.A(f2 + f6, f3 - f10, 0.0).endVertex();
        db.ja.A(f12 - f8, f3 + f10, 0.0).endVertex();
        db.ja.A(f12 - f8, f3 - f10, 0.0).endVertex();
        gI.a(u3);
        float f15 = f12 - f8;
        float f16 = f3 + f8;
        for (n2 = 0; n2 < n3; ++n2) {
            f11 = 90.0f - (float)n2 * f14;
            d3 = Math.cos(Math.toRadians(f11));
            d2 = Math.sin(Math.toRadians(f11));
            db.ja.A((float)((double)f15 + (double)(f8 + f10) * d3), (float)((double)f16 - (double)(f8 + f10) * d2), 0.0).endVertex();
            db.ja.A((float)((double)f15 + (double)(f8 - f10) * d3), (float)((double)f16 - (double)(f8 - f10) * d2), 0.0).endVertex();
        }
        gI.a(u5);
        db.ja.A(f12 + f10, f13 - f9, 0.0).endVertex();
        db.ja.A(f12 - f10, f13 - f9, 0.0).endVertex();
        gI.a(u5);
        f15 = f12 - f9;
        f16 = f13 - f9;
        for (n2 = n3; n2 >= 0; --n2) {
            f11 = (float)n2 * f14 + 270.0f;
            d3 = Math.cos(Math.toRadians(f11));
            d2 = Math.sin(Math.toRadians(f11));
            db.ja.A((float)((double)f15 + (double)(f9 + f10) * d3), (float)((double)f16 - (double)(f9 + f10) * d2), 0.0).endVertex();
            db.ja.A((float)((double)f15 + (double)(f9 - f10) * d3), (float)((double)f16 - (double)(f9 - f10) * d2), 0.0).endVertex();
        }
        gI.a(u2);
        db.ja.A(f2 + f7, f13 + f10, 0.0).endVertex();
        db.ja.A(f2 + f7, f13 - f10, 0.0).endVertex();
        gI.a(u2);
        f15 = f2 + f7;
        f16 = f13 - f7;
        for (n2 = n3; n2 >= 0; --n2) {
            f11 = (float)n2 * f14 + 180.0f;
            d3 = Math.cos(Math.toRadians(f11));
            d2 = Math.sin(Math.toRadians(f11));
            db.ja.A((float)((double)f15 + (double)(f7 + f10) * d3), (float)((double)f16 - (double)(f7 + f10) * d2), 0.0).endVertex();
            db.ja.A((float)((double)f15 + (double)(f7 - f10) * d3), (float)((double)f16 - (double)(f7 - f10) * d2), 0.0).endVertex();
        }
        gI.a(u4);
        db.ja.A(f2 - f10, f3 + f6, 0.0).endVertex();
        db.ja.A(f2 + f10, f3 + f6, 0.0).endVertex();
        gI.a(u4);
        f15 = f2 + f6;
        f16 = f3 + f6;
        for (n2 = n3; n2 >= 0; --n2) {
            f11 = (float)n2 * f14 + 90.0f;
            d3 = Math.cos(Math.toRadians(f11));
            d2 = Math.sin(Math.toRadians(f11));
            db.ja.A((float)((double)f15 + (double)(f6 + f10) * d3), (float)((double)f16 - (double)(f6 + f10) * d2), 0.0).endVertex();
            db.ja.A((float)((double)f15 + (double)(f6 - f10) * d3), (float)((double)f16 - (double)(f6 - f10) * d2), 0.0).endVertex();
        }
        db.ja.RH();
        db.iW.aem();
        db.iW.aei();
        db.iW.aea();
    }

    public static void a(float f2, float f3, float f4, float f5, Jg jg2) {
        if (!jg2.Iu()) {
            return;
        }
        f2 -= jg2.Ik();
        f3 -= jg2.Ik();
        f4 += jg2.Ik() * 2.0f;
        f5 += jg2.Ik() * 2.0f;
        if (tb) {
            float f6;
            float f7 = f6 = jg2.Ij();
            float f8 = f6;
            float f9 = f6 * 2.0f;
            float f10 = f6 * 2.0f;
            if (jg2.Io().zM() && !jg2.Il().zM()) {
                f7 = 0.0f;
                f9 -= f6;
            }
            if (jg2.Im().zM() && !jg2.Il().zM()) {
                f9 -= f6;
            }
            boolean bl2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue();
            te.JO().a(new JG(f2, f3, tc + (float)(!bl2 ? 1 : 0), f4, f5, jg2.Ip(), jg2.Is(), jg2.Ir(), jg2.Iq(), jg2.Il(), jg2.In(), jg2.Io(), jg2.Im(), f6));
            return;
        }
        gI.a(f2, f3, f4, f5, jg2.Ip(), jg2.Is(), jg2.Iq(), jg2.Ir(), jg2.Ij(), jg2.Il(), jg2.In(), jg2.Io(), jg2.Im());
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9 = f8 / f6;
        db.ja.a(7, Wf.a.POSITION_TEX);
        db.ja.A(f2, f3, 0.0).b(0.0, 0.0).endVertex();
        db.ja.A(f2 + f8, f3, 0.0).b(f9, 0.0).endVertex();
        db.ja.A(f2, f3 + f5, 0.0).b(0.0, 1.0).endVertex();
        db.ja.A(f2 + f8, f3 + f5, 0.0).b(f9, 1.0).endVertex();
        db.ja.RH();
        db.ja.a(7, Wf.a.POSITION_TEX);
        db.ja.A(f2 + f8, f3, 0.0).b(f9, 0.0).endVertex();
        db.ja.A(f2 + f4 - f8, f3, 0.0).b(1.0f - f9, 0.0).endVertex();
        db.ja.A(f2 + f8, f3 + f5, 0.0).b(f9, 1.0).endVertex();
        db.ja.A(f2 + f4 - f8, f3 + f5, 0.0).b(1.0f - f9, 1.0).endVertex();
        db.ja.RH();
        db.ja.a(7, Wf.a.POSITION_TEX);
        db.ja.A(f2 + f4 - f8, f3, 0.0).b(1.0f - f8, 0.0).endVertex();
        db.ja.A(f2 + f4, f3, 0.0).b(1.0, 0.0).endVertex();
        db.ja.A(f2 + f4 - f8, f3 + f5, 0.0).b(1.0f - f8, 1.0).endVertex();
        db.ja.A(f2 + f4, f3 + f5, 0.0).b(1.0, 1.0).endVertex();
        db.ja.RH();
    }

    public static void b(float f2, float f3, float f4, float f5, float f6) {
        gI.a(f2, f3, f4, f5, aCN.afV, new aCN(-16777216), f6);
    }

    public static void a(float f2, float f3, float f4, float f5, aCN aCN2, float f6) {
        gI.a(f2, f3, f4, f5, aCN2, new aCN(-16777216), f6);
    }

    public static void a(float f2, float f3, float f4, float f5, aCN aCN2, aCN aCN3, float f6) {
        int n2 = aCN3.brc();
        gI.a(f2, f3, f4, f5, aCN2);
        gI.e((float)W.getRed(n2) / 255.0f, (float)W.getGreen(n2) / 255.0f, (float)W.getBlue(n2) / 255.0f, (float)W.getAlpha(n2) / 255.0f);
        gI.c(f2, f3, f4, f5, f6, new aCN(-16777216));
    }

    public static void b(float f2, float f3, float f4, float f5, aCN aCN2, aCN aCN3, aCN aCN4, aCN aCN5) {
        db.iW.dg(7425);
        db.ja.a(7, Wf.a.POSITION_COLOR);
        db.ja.A(f2, f3, 0.0).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(f2, f3 + f5, 0.0).B(aCN3.bqZ(), aCN3.bra(), aCN3.brb(), aCN3.getAlpha()).endVertex();
        db.ja.A(f2 + f4, f3 + f5, 0.0).B(aCN4.bqZ(), aCN4.bra(), aCN4.brb(), aCN4.getAlpha()).endVertex();
        db.ja.A(f2 + f4, f3, 0.0).B(aCN5.bqZ(), aCN5.bra(), aCN5.brb(), aCN5.getAlpha()).endVertex();
        db.ja.RH();
        db.iW.dg(7424);
    }

    public static void a(float f2, float f3, float f4, float f5, Jk jk2) {
        float f6 = jk2.IU();
        float f7 = jk2.IV();
        float f8 = jk2.IX();
        aCN aCN2 = jk2.IW();
        float f9 = jk2.IY();
        float f10 = jk2.IZ();
        gI.b(f2 + f6 - f8 - f9 / 2.0f, f3 + f7 - f8 - f10 / 2.0f, f4 + f8 * 2.0f + f9, f5 + f8 * 2.0f + f10, aCN2, f8 * 2.0f);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, aCN aCN2) {
        gI.b(f2 + f6, f3 + f7, f4, f5, aCN2, f8);
    }

    public static void b(float f2, float f3, float f4, float f5, aCN aCN2, float f6) {
        float f7;
        int n2;
        JK jK2 = te.JN();
        if (jK2.JV()) {
            jK2.a(new JH(f2, f3, tc, f4, f5, 0.0f, 0.0f, 0.0f, 0.0f, aCN2, f6));
            return;
        }
        db.iW.adT();
        db.iW.adZ();
        db.iW.aW(770, 771);
        db.iW.i(516, 0.0f);
        db.iW.aen();
        db.iW.aej();
        int n3 = aCN2.brc();
        float f8 = (float)W.getRed(n3) / 255.0f;
        float f9 = (float)W.getGreen(n3) / 255.0f;
        float f10 = (float)W.getBlue(n3) / 255.0f;
        float f11 = (float)W.getAlpha(n3) / 255.0f;
        db.iW.dg(7425);
        gI.e(f8, f9, f10, f11);
        db.ja.a(7, Wf.a.POSITION);
        db.ja.A(f2, f3, 0.0).endVertex();
        db.ja.A(f2, f3 + f5, 0.0).endVertex();
        db.ja.A(f2 + f4, f3 + f5, 0.0).endVertex();
        db.ja.A(f2 + f4, f3, 0.0).endVertex();
        db.ja.RH();
        db.ja.a(7, Wf.a.POSITION_COLOR);
        db.ja.A(f2 - f6, f3, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        db.ja.A(f2 - f6, f3 + f5, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        db.ja.A(f2, f3 + f5, 0.0).B(f8, f9, f10, f11).endVertex();
        db.ja.A(f2, f3, 0.0).B(f8, f9, f10, f11).endVertex();
        db.ja.RH();
        db.ja.a(7, Wf.a.POSITION_COLOR);
        db.ja.A(f2 + f4, f3, 0.0).B(f8, f9, f10, f11).endVertex();
        db.ja.A(f2 + f4, f3 + f5, 0.0).B(f8, f9, f10, f11).endVertex();
        db.ja.A(f2 + f4 + f6, f3 + f5, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        db.ja.A(f2 + f4 + f6, f3, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        db.ja.RH();
        db.ja.a(7, Wf.a.POSITION_COLOR);
        db.ja.A(f2, f3 + f5, 0.0).B(f8, f9, f10, f11).endVertex();
        db.ja.A(f2, f3 + f5 + f6, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        db.ja.A(f2 + f4, f3 + f5 + f6, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        db.ja.A(f2 + f4, f3 + f5, 0.0).B(f8, f9, f10, f11).endVertex();
        db.ja.RH();
        db.ja.a(7, Wf.a.POSITION_COLOR);
        db.ja.A(f2, f3 - f6, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        db.ja.A(f2, f3, 0.0).B(f8, f9, f10, f11).endVertex();
        db.ja.A(f2 + f4, f3, 0.0).B(f8, f9, f10, f11).endVertex();
        db.ja.A(f2 + f4, f3 - f6, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        db.ja.RH();
        float f12 = f2 + f4;
        float f13 = f3 + f5;
        int n4 = 18;
        float f14 = 90.0f / (float)n4;
        db.ja.a(6, Wf.a.POSITION_COLOR);
        float f15 = f12;
        float f16 = f3;
        db.ja.A(f15, f16, 0.0).B(f8, f9, f10, f11).endVertex();
        for (n2 = 0; n2 <= n4; ++n2) {
            f7 = (float)n2 * f14;
            db.ja.A((float)((double)f15 + (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f16 - (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).B(f8, f9, f10, 0.0f).endVertex();
        }
        db.ja.RH();
        db.ja.a(6, Wf.a.POSITION_COLOR);
        f15 = f2;
        f16 = f3;
        db.ja.A(f15, f16, 0.0).B(f8, f9, f10, f11).endVertex();
        for (n2 = 0; n2 <= n4; ++n2) {
            f7 = (float)n2 * f14;
            db.ja.A((float)((double)f15 - (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f16 - (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).B(f8, f9, f10, 0.0f).endVertex();
        }
        db.ja.RH();
        db.ja.a(6, Wf.a.POSITION_COLOR);
        f15 = f2;
        f16 = f13;
        db.ja.A(f15, f16, 0.0).B(f8, f9, f10, f11).endVertex();
        for (n2 = 0; n2 <= n4; ++n2) {
            f7 = (float)n2 * f14;
            db.ja.A((float)((double)f15 - (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f16 + (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).B(f8, f9, f10, 0.0f).endVertex();
        }
        db.ja.RH();
        db.ja.a(6, Wf.a.POSITION_COLOR);
        f15 = f12;
        f16 = f13;
        db.ja.A(f15, f16, 0.0).B(f8, f9, f10, f11).endVertex();
        for (n2 = 0; n2 <= n4; ++n2) {
            f7 = (float)n2 * f14;
            db.ja.A((float)((double)f15 + (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f16 + (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).B(f8, f9, f10, 0.0f).endVertex();
        }
        db.ja.RH();
        db.iW.aem();
        db.iW.aea();
    }

    public static void a(float f2, float f3, float f4, float f5, boolean bl2, aCN aCN2) {
        db.iW.adZ();
        db.iW.aW(770, 771);
        db.iW.aen();
        gI.a(aCN2.Ay());
        db.ja.a(4, Wf.a.POSITION);
        if (bl2) {
            db.ja.A(f2, f3, 0.0).endVertex();
            db.ja.A(f2, f3 + f5, 0.0).endVertex();
            db.ja.A(f2 + f4, f3 + f5 / 2.0f, 0.0).endVertex();
        } else {
            db.ja.A(f2 + f4, f3 + f5, 0.0).endVertex();
            db.ja.A(f2 + f4, f3, 0.0).endVertex();
            db.ja.A(f2, f3 + f5 / 2.0f, 0.0).endVertex();
        }
        db.ja.RH();
        db.iW.aei();
        db.iW.aem();
        db.iW.aea();
        db.iW.dg(7424);
    }

    public static void c(float f2, float f3, float f4, float f5, float f6) {
        float f7;
        int n2;
        float f8 = f2 + f4;
        float f9 = f3 + f5;
        int n3 = 18;
        float f10 = 90.0f / (float)n3;
        db.iW.aej();
        db.iW.adZ();
        db.iW.aW(770, 771);
        gI.e(1.0f, 1.0f, 1.0f, 1.0f);
        float f11 = f6 / f4;
        db.ja.a(7, Wf.a.POSITION_TEX);
        db.ja.A(f2 + f6, f3, 0.0).b(f11, 0.0).endVertex();
        db.ja.A(f8 - f6, f3, 0.0).b(1.0f - f11, 0.0).endVertex();
        db.ja.A(f8 - f6, f9, 0.0).b(1.0f - f11, 1.0).endVertex();
        db.ja.A(f2 + f6, f9, 0.0).b(f11, 1.0).endVertex();
        db.ja.RH();
        db.ja.a(7, Wf.a.POSITION_TEX);
        db.ja.A(f2, f3 + f6, 0.0).b(0.0, f11).endVertex();
        db.ja.A(f2 + f6, f3 + f6, 0.0).b(f11, f11).endVertex();
        db.ja.A(f2 + f6, f9 - f6, 0.0).b(f11, 1.0f - f11).endVertex();
        db.ja.A(f2, f9 - f6, 0.0).b(0.0, 1.0f - f11).endVertex();
        db.ja.RH();
        db.ja.a(7, Wf.a.POSITION_TEX);
        db.ja.A(f8, f3 + f6, 0.0).b(1.0, f11).endVertex();
        db.ja.A(f8 - f6, f3 + f6, 0.0).b(1.0f - f11, f11).endVertex();
        db.ja.A(f8 - f6, f9 - f6, 0.0).b(1.0f - f11, 1.0f - f11).endVertex();
        db.ja.A(f8, f9 - f6, 0.0).b(1.0, 1.0f - f11).endVertex();
        db.ja.RH();
        db.ja.a(6, Wf.a.POSITION_TEX);
        float f12 = f8 - f6;
        float f13 = f3 + f6;
        db.ja.A(f12, f13, 0.0).b(1.0f - f11, f11).endVertex();
        for (n2 = 0; n2 <= n3; ++n2) {
            f7 = (float)n2 * f10;
            db.ja.A((float)((double)f12 + (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f13 - (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).b(1.0f - f11, f11).endVertex();
        }
        db.ja.RH();
        db.ja.a(6, Wf.a.POSITION_TEX);
        f12 = f2 + f6;
        f13 = f3 + f6;
        db.ja.A(f12, f13, 0.0).b(f11, f11).endVertex();
        for (n2 = 0; n2 <= n3; ++n2) {
            f7 = (float)n2 * f10;
            db.ja.A((float)((double)f12 - (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f13 - (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).b(f11, f11).endVertex();
        }
        db.ja.RH();
        db.ja.a(6, Wf.a.POSITION_TEX);
        f12 = f2 + f6;
        f13 = f9 - f6;
        db.ja.A(f12, f13, 0.0).b(f11, 1.0f - f11).endVertex();
        for (n2 = 0; n2 <= n3; ++n2) {
            f7 = (float)n2 * f10;
            db.ja.A((float)((double)f12 - (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f13 + (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).b(f11, 1.0f - f11).endVertex();
        }
        db.ja.RH();
        db.ja.a(6, Wf.a.POSITION_TEX);
        f12 = f8 - f6;
        f13 = f9 - f6;
        db.ja.A(f12, f13, 0.0).b(1.0f - f11, 1.0f - f11).endVertex();
        for (n2 = 0; n2 <= n3; ++n2) {
            f7 = (float)n2 * f10;
            db.ja.A((float)((double)f12 + (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f13 + (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).b(1.0f - f11, 1.0f - f11).endVertex();
        }
        db.ja.RH();
        db.iW.aei();
        db.iW.aea();
    }

    public static void ny() {
        te.JM();
    }

    public static void d(float f2, float f3, float f4, float f5, float f6, aCN aCN2) {
        gI.d(f2, f3, f4, f5, f6, f6, aCN2);
    }

    public static void d(float f2, float f3, float f4, float f5, float f6, float f7, aCN aCN2) {
        gI.a(aCN2.Ay());
        db.iW.adZ();
        db.iW.aen();
        db.iW.aW(770, 771);
        int n2 = (int)f2;
        int n3 = (int)f3;
        int n4 = (int)Math.floor(f4);
        int n5 = (int)Math.floor(f5);
        int n6 = (int)f6;
        int n7 = (int)f7;
        int n8 = n2 + (n4 >= 0 ? n6 : -n6);
        int n9 = n3 + (n5 >= 0 ? n7 : -n7);
        db.ja.a(7, Wf.a.POSITION);
        db.ja.A(n2, n9, 0.0).endVertex();
        db.ja.A(n2 + n4, n9, 0.0).endVertex();
        db.ja.A(n2 + n4, n3, 0.0).endVertex();
        db.ja.A(n2, n3, 0.0).endVertex();
        db.ja.RH();
        db.ja.a(7, Wf.a.POSITION);
        db.ja.A(n8, n9, 0.0).endVertex();
        db.ja.A(n2, n9, 0.0).endVertex();
        db.ja.A(n2, n3 + n5, 0.0).endVertex();
        db.ja.A(n8, n3 + n5, 0.0).endVertex();
        db.ja.RH();
        db.iW.aea();
        db.iW.aem();
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, aCN aCN2, aCN aCN3) {
        db.iW.aen();
        W.a(aCN2.Ay());
        db.ja.a(7, Wf.a.POSITION);
        db.ja.A(f2, f3 - f6, 0.0).endVertex();
        db.ja.A(f2 - f6, f3 - f6, 0.0).endVertex();
        db.ja.A(f2 - f6, f3 + f5 + f6, 0.0).endVertex();
        db.ja.A(f2, f3 + f5 + f6, 0.0).endVertex();
        db.ja.RH();
        W.a(aCN3.Ay());
        db.ja.a(7, Wf.a.POSITION);
        db.ja.A(f2 + f4, f3 - f6, 0.0).endVertex();
        db.ja.A(f2 + f4, f3 + f5 + f6, 0.0).endVertex();
        db.ja.A(f2 + f4 + f6, f3 + f5 + f6, 0.0).endVertex();
        db.ja.A(f2 + f4 + f6, f3 - f6, 0.0).endVertex();
        db.ja.RH();
        W.a(aCN2.Ay());
        db.ja.a(7, Wf.a.POSITION);
        db.ja.A(f2, f3, 0.0).endVertex();
        db.ja.A(f2 + f4, f3, 0.0).endVertex();
        db.ja.A(f2 + f4, f3 - f6, 0.0).endVertex();
        db.ja.A(f2, f3 - f6, 0.0).endVertex();
        db.ja.RH();
        W.a(aCN3.Ay());
        db.ja.a(7, Wf.a.POSITION);
        db.ja.A(f2, f3 + f5, 0.0).endVertex();
        db.ja.A(f2, f3 + f5 + f6, 0.0).endVertex();
        db.ja.A(f2 + f4, f3 + f5 + f6, 0.0).endVertex();
        db.ja.A(f2 + f4, f3 + f5, 0.0).endVertex();
        db.ja.RH();
        db.iW.aem();
    }

    public static void e(float f2, float f3, float f4, float f5) {
        db.iW.aeq();
        db.iW.color(f2, f3, f4, f5);
    }

    public static void a(U u2) {
        db.iW.aeq();
        db.iW.color((float)u2.getRed() * 0.003921569f, (float)u2.getGreen() * 0.003921569f, (float)u2.getBlue() * 0.003921569f, (float)u2.getAlpha() * 0.003921569f);
    }

    public static void bindHexColorRGBA(int n2) {
        float f2 = (float)(n2 >> 16 & 0xFF) * 0.003921569f;
        float f3 = (float)(n2 >> 8 & 0xFF) * 0.003921569f;
        float f4 = (float)(n2 & 0xFF) * 0.003921569f;
        float f5 = (float)(n2 >> 24 & 0xFF) * 0.003921569f;
        db.iW.aeq();
        db.iW.color(f2, f3, f4, f5);
    }

    public static void e(float f2, float f3, float f4, float f5, float f6, float f7, aCN aCN2) {
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aen();
        db.iW.adZ();
        float f8 = aCN2.bqZ();
        float f9 = aCN2.bra();
        float f10 = aCN2.brb();
        float f11 = aCN2.getAlpha();
        Wf wf2 = db.ja;
        wf2.a(4, Wf.a.POSITION_COLOR);
        wf2.A(f2, f3, 0.0).B(f8, f9, f10, f11).endVertex();
        wf2.A(f4, f5, 0.0).B(f8, f9, f10, f11).endVertex();
        wf2.A(f6, f7, 0.0).B(f8, f9, f10, f11).endVertex();
        wf2.RH();
        db.iW.aem();
    }

    static {
        td = null;
        te = new JE();
        tf = false;
    }
}

