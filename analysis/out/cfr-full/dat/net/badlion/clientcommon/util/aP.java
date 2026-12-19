/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.util;

import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.cb;
import org.lwjgl.opengl.GL11;

public class ap {
    public static int bBl() {
        return db.minecraft.UH() / (2 * cb.bCT());
    }

    public static void a(float f2, float f3, float f4, U u2, float f5, boolean bl2) {
        ap.e(f3, f2, f4, f2 + f5, u2, bl2);
    }

    public static void b(float f2, float f3, float f4, U u2, float f5, boolean bl2) {
        ap.e(f2, f3, f2 + f5, f4, u2, bl2);
    }

    public static void a(float f2, float f3, float f4, float f5, U u2, float f6, boolean bl2) {
        ap.a(f3, f2 + f6, f4 - f6 + 1.0f, u2, f6, bl2);
        ap.a(f5 - f6 + 1.0f, f2 + f6, f4 - f6 + 1.0f, u2, f6, bl2);
        ap.b(f2, f3, f5 + 1.0f, u2, f6, bl2);
        ap.b(f4 - f6 + 1.0f, f3, f5 + 1.0f, u2, f6, bl2);
    }

    public static void b(float f2, float f3, float f4, float f5, U u2, float f6, boolean bl2) {
        ap.a(f3 - f6 + 1.0f, f2 + 1.0f, f4, u2, f6, bl2);
        ap.a(f5, f2 + 1.0f, f4, u2, f6, bl2);
        ap.b(f2 - f6 + 1.0f, f3 - f6 + 1.0f, f5 + f6, u2, f6, bl2);
        ap.b(f4, f3 - f6 + 1.0f, f5 + f6, u2, f6, bl2);
    }

    public static void d(float f2, float f3, float f4, float f5, aCN aCN2) {
        ap.bBn();
        db.ja.a(7, Wf.a.POSITION_COLOR);
        aCN aCN3 = new aCN();
        aCN3.K(aCN2);
        float[] fArray = new float[3];
        aCN3.Ay().toHSB(fArray);
        db.ja.A(f2, f5, 0.0).B(aCN3.bqZ(), aCN3.bra(), aCN3.brb(), aCN3.getAlpha()).endVertex();
        aCN3.Ay().fromHSB(fArray[0] + 0.1f, 1.0f, 1.0f);
        db.ja.A(f4, f5, 0.0).B(aCN3.bqZ(), aCN3.bra(), aCN3.brb(), aCN3.getAlpha()).endVertex();
        aCN3.Ay().fromHSB(fArray[0], 1.0f, 1.0f);
        db.ja.A(f4, f3, 0.0).B(aCN3.bqZ(), aCN3.bra(), aCN3.brb(), aCN3.getAlpha()).endVertex();
        aCN3.Ay().fromHSB(fArray[0] + 0.2f, 1.0f, 1.0f);
        db.ja.A(f2, f3, 0.0).B(aCN3.bqZ(), aCN3.bra(), aCN3.brb(), aCN3.getAlpha()).endVertex();
        db.ja.RH();
        ap.bBo();
    }

    public static void e(float f2, float f3, float f4, float f5, U u2, boolean bl2) {
        float f6;
        db.iW.aes();
        if (f2 < f4) {
            f6 = f2;
            f2 = f4;
            f4 = f6;
        }
        if (f3 < f5) {
            f6 = f3;
            f3 = f5;
            f5 = f6;
        }
        db.iW.aen();
        if (!bl2) {
            db.iW.adZ();
            db.iW.o(770, 771, 1, 0);
        } else {
            db.iW.adZ();
            db.iW.o(775, 769, 1, 0);
        }
        db.iW.color((float)u2.getRed() / 255.0f, (float)u2.getGreen() / 255.0f, (float)u2.getBlue() / 255.0f, (float)u2.getAlpha() / 255.0f);
        db.ja.a(7, Wf.a.POSITION);
        db.ja.A(f2, f5, 0.0).endVertex();
        db.ja.A(f4, f5, 0.0).endVertex();
        db.ja.A(f4, f3, 0.0).endVertex();
        db.ja.A(f2, f3, 0.0).endVertex();
        db.ja.RH();
        db.iW.aem();
        db.iW.aea();
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aet();
        db.iW.o(770, 771, 1, 0);
    }

    public static void a(float[] fArray, float f2, U u2, boolean bl2, boolean bl3) {
        ap.a(fArray, f2, u2, bl2, bl3, true);
    }

    public static void a(float[] fArray, float f2, U u2, boolean bl2, boolean bl3, boolean bl4) {
        db.iW.aes();
        db.iW.aen();
        if (!bl3) {
            db.iW.aW(770, 771);
        }
        if (bl2) {
            GL11.glEnable((int)2848);
        } else {
            GL11.glDisable((int)2848);
        }
        db.iW.ci(f2);
        db.iW.color((float)u2.getRed() / 255.0f, (float)u2.getGreen() / 255.0f, (float)u2.getBlue() / 255.0f, (float)u2.getAlpha() / 255.0f);
        db.ja.a(bl4 ? 3 : 1, Wf.a.POSITION);
        for (int i2 = 0; i2 < fArray.length; i2 += 2) {
            db.ja.A(fArray[i2], fArray[i2 + 1], 0.0).endVertex();
        }
        db.ja.RH();
        db.iW.ci(1.0f);
        db.iW.aem();
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aet();
    }

    public static void a(float[] fArray, float f2, aCN aCN2) {
        ap.bBn();
        GL11.glEnable((int)2848);
        db.iW.ci(f2);
        aCN aCN3 = new aCN();
        aCN3.K(aCN2);
        float[] fArray2 = new float[3];
        aCN3.Ay().toHSB(fArray2);
        db.ja.a(1, Wf.a.POSITION_COLOR);
        for (int i2 = 0; i2 < fArray.length; i2 += 2) {
            db.ja.A(fArray[i2], fArray[i2 + 1], 0.0).B(aCN3.bqZ(), aCN3.bra(), aCN3.brb(), aCN3.getAlpha()).endVertex();
            aCN3.Ay().fromHSB(fArray2[0] + (float)i2 / 50.0f, 1.0f, 1.0f);
        }
        db.ja.RH();
        db.iW.ci(1.0f);
        GL11.glDisable((int)2848);
        ap.bBo();
    }

    public static void b(float[] fArray, float f2, aCN aCN2) {
        int n2;
        ap.bBn();
        GL11.glEnable((int)2848);
        db.iW.ci(f2);
        aCN aCN3 = new aCN();
        aCN3.K(aCN2);
        float[] fArray2 = new float[3];
        aCN3.Ay().toHSB(fArray2);
        db.ja.a(3, Wf.a.POSITION_COLOR);
        for (n2 = 0; n2 < fArray.length; n2 += 2) {
            db.ja.A(fArray[n2], fArray[n2 + 1], 0.0).B(aCN3.bqZ(), aCN3.bra(), aCN3.brb(), aCN3.getAlpha()).endVertex();
            aCN3.Ay().fromHSB(fArray2[0] + (float)n2 / 50.0f, 1.0f, 1.0f);
        }
        db.ja.RH();
        if (f2 - 1.0f > 0.0f) {
            if (!db.getInstance().fr().is1_17AndUp()) {
                GL11.glPointSize((float)f2);
                GL11.glEnable((int)2832);
                GL11.glHint((int)3153, (int)4354);
            }
            db.ja.a(0, Wf.a.POSITION_COLOR);
            for (n2 = 0; n2 < fArray.length; n2 += 2) {
                db.ja.A(fArray[n2], fArray[n2 + 1], 0.0).B(aCN3.bqZ(), aCN3.bra(), aCN3.brb(), aCN3.getAlpha()).endVertex();
                aCN3.Ay().fromHSB(fArray2[0] + (float)n2 / 50.0f, 1.0f, 1.0f);
            }
            db.ja.RH();
            if (!db.getInstance().fr().is1_17AndUp()) {
                GL11.glDisable((int)2832);
            }
        }
        db.iW.ci(1.0f);
        GL11.glDisable((int)2848);
        ap.bBo();
    }

    public static void b(float[] fArray, float f2, U u2, boolean bl2, boolean bl3) {
        db.iW.aes();
        db.iW.aen();
        if (!bl3) {
            db.iW.aW(770, 771);
        }
        if (bl2) {
            GL11.glEnable((int)2848);
        } else {
            GL11.glDisable((int)2848);
        }
        if (!db.getInstance().fr().is1_17AndUp()) {
            GL11.glPointSize((float)f2);
            GL11.glEnable((int)2832);
            GL11.glHint((int)3153, (int)4354);
        }
        db.iW.color((float)u2.getRed() / 255.0f, (float)u2.getGreen() / 255.0f, (float)u2.getBlue() / 255.0f, (float)u2.getAlpha() / 255.0f);
        for (int i2 = 0; i2 < fArray.length; i2 += 2) {
            db.ja.a(0, Wf.a.POSITION);
            db.ja.A(fArray[i2], fArray[i2 + 1], 0.0).endVertex();
            db.ja.RH();
        }
        db.iW.aem();
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aet();
        if (!db.getInstance().fr().is1_17AndUp()) {
            GL11.glDisable((int)2832);
        }
    }

    public static double[] bBm() {
        double[] dArray = new double[]{cb.bCV(), cb.bCX()};
        return dArray;
    }

    public static void f(float f2, float f3, float f4, float f5, U u2, boolean bl2) {
        db.iW.aen();
        if (!bl2) {
            db.iW.adZ();
            db.iW.o(770, 771, 1, 0);
        } else {
            db.iW.adZ();
            db.iW.o(774, 775, 1, 0);
        }
        db.iW.color((float)u2.getRed() / 255.0f, (float)u2.getGreen() / 255.0f, (float)u2.getBlue() / 255.0f, (float)u2.getAlpha() / 255.0f);
        db.ja.a(2, Wf.a.POSITION);
        db.ja.A(f2, f3, 0.0).endVertex();
        db.ja.A(f4, f5, 0.0).endVertex();
        db.ja.RH();
        db.iW.aem();
        db.iW.aea();
        db.iW.o(770, 771, 1, 0);
    }

    public static void a(float f2, float f3, float f4, float f5, U u2, boolean bl2, float f6) {
        db.iW.aen();
        if (!bl2) {
            db.iW.adZ();
            db.iW.o(770, 771, 1, 0);
        } else {
            db.iW.adZ();
            db.iW.o(774, 775, 1, 0);
        }
        db.iW.color((float)u2.getRed() / 255.0f, (float)u2.getGreen() / 255.0f, (float)u2.getBlue() / 255.0f, (float)u2.getAlpha() / 255.0f);
        db.ja.a(db.getInstance().fr().is1_17AndUp() ? 7 : 6, Wf.a.POSITION);
        float f7 = f6 / 2.0f;
        db.ja.A(f2, f3 + f7, 0.0).endVertex();
        db.ja.A(f4, f5 + f7, 0.0).endVertex();
        db.ja.A(f4, f5 - f7, 0.0).endVertex();
        db.ja.A(f2, f3 - f7, 0.0).endVertex();
        db.ja.RH();
        db.iW.aem();
        db.iW.aea();
        db.iW.o(770, 771, 1, 0);
    }

    public static void e(float f2, float f3, float f4, float f5, aCN aCN2) {
        ap.bBn();
        GL11.glEnable((int)2881);
        aCN aCN3 = new aCN();
        aCN3.K(aCN2);
        float[] fArray = new float[3];
        aCN3.Ay().toHSB(fArray);
        db.ja.a(8, Wf.a.POSITION_COLOR);
        for (int i2 = 0; i2 < 361; ++i2) {
            aCN3.Ay().fromHSB(fArray[0] + (float)i2 / 360.0f, 1.0f, 1.0f);
            db.ja.A(f2 + (float)XG.dV(i2) * f4, f3 + (float)XG.dU(i2) * f4, 0.0).B(aCN3.bqZ(), aCN3.bra(), aCN3.brb(), aCN3.getAlpha()).endVertex();
            db.ja.A(f2 + (float)XG.dV(i2) * (f4 - f5), f3 + (float)XG.dU(i2) * (f4 - f5), 0.0).B(aCN3.bqZ(), aCN3.bra(), aCN3.brb(), aCN3.getAlpha()).endVertex();
        }
        db.ja.RH();
        GL11.glDisable((int)2881);
        ap.bBo();
    }

    public static void b(float f2, float f3, float f4, float f5, U u2, boolean bl2, boolean bl3) {
        db.iW.aen();
        if (!bl3) {
            db.iW.adZ();
            db.iW.aW(770, 771);
        } else {
            db.iW.o(774, 775, 1, 0);
        }
        if (!bl3 && bl2) {
            GL11.glEnable((int)2848);
        } else {
            GL11.glDisable((int)2848);
        }
        GL11.glEnable((int)2848);
        db.iW.ci(f5);
        db.iW.color((float)u2.getRed() / 255.0f, (float)u2.getGreen() / 255.0f, (float)u2.getBlue() / 255.0f, (float)u2.getAlpha() / 255.0f);
        db.ja.a(2, Wf.a.POSITION);
        for (int i2 = 0; i2 < 360; ++i2) {
            db.ja.A(f2 + (float)XG.dV(i2) * f4, f3 + (float)XG.dU(i2) * f4, 0.0).endVertex();
        }
        db.ja.RH();
        if (!bl3) {
            db.iW.aea();
        }
        db.iW.aem();
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.ci(2.0f);
        db.iW.o(770, 771, 1, 0);
    }

    public static boolean l(int n2, int n3, int n4, int n5, int n6, int n7) {
        return n2 >= n4 && n2 < n4 + n6 && n3 >= n5 && n3 <= n5 + n7;
    }

    public static boolean b(int n2, int n3, double d2, double d3, double d4, double d5) {
        return (double)n2 > d2 && (double)n2 < d2 + d4 && (double)n3 > d3 && (double)n3 < d3 + d5;
    }

    public static void bBn() {
        db.iW.aen();
        db.iW.adZ();
        db.iW.dg(7425);
        db.iW.aW(770, 771);
    }

    public static void bBo() {
        db.iW.aem();
        db.iW.aea();
        db.iW.dg(7424);
    }
}

