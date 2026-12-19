/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.UI;
import net.badlion.a.Vw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;

public class r {
    public static aF.a a(UI uI2, boolean bl2, boolean bl3, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        float f11;
        aF.a a2 = r.a(uI2, f2, f3, f4);
        if (bl2) {
            a2.M(0.0f, 0.2f, 0.0f);
        }
        if (bl3) {
            f11 = 2.0f;
            float f12 = 1.4f;
            a2.L(f12 / f11, f12 / f11, f12 / f11);
            a2.M(0.0f, 1.0f, 0.0f);
        }
        r.a(a2, f5, f6, f7, f8, f9, f10);
        a2.M(0.0f, -0.25f, 0.0f);
        a2.F(180.0f, 0.0f, 1.0f, 0.0f);
        f11 = 0.625f;
        a2.L(f11, -f11, -f11);
        a2.M(-0.5f, -0.5f, -0.5f);
        return a2;
    }

    private static float I(float f2, float f3, float f4) {
        float f5;
        for (f5 = f3 - f2; f5 < -180.0f; f5 += 360.0f) {
        }
        while (f5 >= 180.0f) {
            f5 -= 360.0f;
        }
        return f2 + f4 * f5;
    }

    public static aF.a a(UI uI2, boolean bl2, boolean bl3, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, boolean bl4) {
        float f11;
        aF.a a2 = r.a(uI2, f2, f3, f4);
        if (bl3) {
            f11 = 0.5f;
            a2.M(0.0f, 0.625f, 0.0f);
            a2.F(-20.0f, -1.0f, 0.0f, 0.0f);
            a2.L(f11, f11, f11);
        }
        r.a(a2, f5, f6, f7, f8, f9, f10);
        a2.M(-0.0625f, 0.4375f, 0.0625f);
        if (bl4) {
            a2.M(0.0f, 0.1875f, -0.3125f);
            a2.F(20.0f, 1.0f, 0.0f, 0.0f);
            a2.F(45.0f, 0.0f, 1.0f, 0.0f);
            f11 = 0.375f;
            a2.L(-f11, -f11, f11);
        }
        if (bl2) {
            a2.M(0.0f, 0.203125f, 0.0f);
        }
        return a2;
    }

    private static aF.a a(UI uI2, float f2, float f3, float f4) {
        aF.a a2 = new aF.a();
        Vw vw2 = db.minecraft.getRenderManager();
        double d2 = uI2.Xu() + (uI2.lO() - uI2.Xu()) * (double)f4 - vw2.acs();
        double d3 = uI2.Xv() + (uI2.lP() - uI2.Xv()) * (double)f4 - vw2.act();
        double d4 = uI2.Xw() + (uI2.lQ() - uI2.Xw()) * (double)f4 - vw2.acu();
        a2.M((float)d2, (float)d3, (float)d4);
        float f5 = r.I(f2, f3, f4);
        a2.F(180.0f - f5, 0.0f, 1.0f, 0.0f);
        a2.L(-1.0f, -1.0f, 1.0f);
        if (uI2.Wz()) {
            float f6 = 0.9375f;
            a2.L(f6, f6, f6);
        }
        a2.M(0.0f, -1.5078125f, 0.0f);
        return a2;
    }

    private static void a(aF.a a2, float f2, float f3, float f4, float f5, float f6, float f7) {
        if (f5 == 0.0f && f6 == 0.0f && f7 == 0.0f) {
            if (f2 != 0.0f || f3 != 0.0f || f4 != 0.0f) {
                a2.M(f2 * 0.0625f, f3 * 0.0625f, f4 * 0.0625f);
            }
        } else {
            a2.M(f2 * 0.0625f, f3 * 0.0625f, f4 * 0.0625f);
            if (f7 != 0.0f) {
                a2.F(f7 * 57.295776f, 0.0f, 0.0f, 1.0f);
            }
            if (f6 != 0.0f) {
                a2.F(f6 * 57.295776f, 0.0f, 1.0f, 0.0f);
            }
            if (f5 != 0.0f) {
                a2.F(f5 * 57.295776f, 1.0f, 0.0f, 0.0f);
            }
        }
    }

    public static void a(aF.a a2, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        a2.M(f2, f3, f4);
        a2.F(f6, 0.0f, 1.0f, 0.0f);
        a2.F(f5, 1.0f, 0.0f, 0.0f);
        a2.F(f7, 0.0f, 0.0f, 1.0f);
        a2.L(f8, f9, f10);
    }
}

