/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.KJ;
import net.badlion.a.Ky;
import net.badlion.a.aiJ;
import net.badlion.a.d;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cb;

public final class bV {
    public static float a(float f2, aiJ aiJ2) {
        if (aiJ2 instanceof bF && ((bF)aiJ2).horizontalAlignment != null) {
            switch (((bF)aiJ2).horizontalAlignment) {
                default: {
                    return aiJ2.mz().getActualXPos(aiJ2.mz().getWidth());
                }
                case CENTER: {
                    return aiJ2.mz().getActualXPos(aiJ2.mz().getWidth()) + (aiJ2.mz().getWidth() - f2) / 2.0f;
                }
                case RIGHT: 
            }
            return aiJ2.mz().getActualXPos(aiJ2.mz().getWidth()) + aiJ2.mz().getWidth() - f2;
        }
        return aiJ2.mz().getActualXPos(f2);
    }

    public static float b(float f2, aiJ aiJ2) {
        if (aiJ2 instanceof bF && ((bF)aiJ2).verticalAlignment != null) {
            switch (((bF)aiJ2).verticalAlignment) {
                default: {
                    return aiJ2.mz().getActualYPos(aiJ2.mz().getHeight());
                }
                case MIDDLE: {
                    return aiJ2.mz().getActualYPos(aiJ2.mz().getHeight()) + (aiJ2.mz().getHeight() - f2) / 2.0f;
                }
                case BOTTOM: 
            }
            return aiJ2.mz().getActualYPos(aiJ2.mz().getHeight()) + aiJ2.mz().getHeight() - f2;
        }
        return aiJ2.mz().getActualYPos(f2);
    }

    public static double a(aiJ aiJ2) {
        if (aiJ2.mz() instanceof d) {
            return ((d)aiJ2.mz()).getScale();
        }
        if (aiJ2.aDS() != null && aiJ2.mz() != null) {
            return (double)aiJ2.mz().getWidth() / (double)aiJ2.aDS().getWidth();
        }
        return 1.0;
    }

    public static double b(aiJ aiJ2) {
        if (aiJ2.mz() instanceof d) {
            return ((d)aiJ2.mz()).getScale();
        }
        if (aiJ2.aDS() != null && aiJ2.mz() != null) {
            return (double)aiJ2.mz().getHeight() / (double)aiJ2.aDS().getHeight();
        }
        return 1.0;
    }

    public static void a(int n2, int n3, aiJ aiJ2) {
        bV.a(n2, n3, true, aiJ2);
    }

    public static void a(float f2, float f3, boolean bl2, aiJ aiJ2) {
        float f4;
        boolean bl3 = aiJ2.aDS() instanceof d;
        boolean bl4 = aiJ2.mz() instanceof d;
        if (bl3 && !bl4 && f2 != 0.0f) {
            bV.c(f2, aiJ2);
            bl4 = true;
        }
        if (bl4) {
            f4 = ((d)aiJ2.mz()).getScale();
            aiJ2.mz().setSize(f2 * f4, f3 * f4);
        }
        aF.glPushMatrix(bl2);
        if (aiJ2 instanceof bF && ((bF)aiJ2).ccN && !bl4) {
            double d2;
            double d3;
            bF bF2 = (bF)aiJ2;
            if (bF2.ccQ != -1.0f) {
                double d4 = (double)bF2.ayg() / (double)bF2.ayf();
                double d5 = (double)bF2.ccQ / d4;
                d3 = Math.max(0.1, (double)(bF2.ccQ / (float)bF2.ayg()));
                d2 = Math.max(0.1, d5 / (double)bF2.ayf());
            } else {
                double d6 = (double)bF2.ayf() / (double)bF2.ayg();
                double d7 = (double)bF2.ccR / d6;
                double d8 = bF2.ccR;
                if (d7 > (double)bF2.ccS) {
                    double d9 = (double)bF2.ccS / d7;
                    d7 = bF2.ccS;
                    d8 *= d9;
                }
                d3 = Math.max(0.1, d7 / (double)bF2.ayg());
                d2 = Math.max(0.1, d8 / (double)bF2.ayf());
            }
            aF.glScaled(d3, d2, 1.0, bl2);
            aF.glTranslatef((float)((double)bF2.ccO / d3), (float)((double)bF2.ccP / d2), 0.0f, bl2);
        } else {
            f4 = cb.bCT();
            aF.glScaled(1.0 / (double)f4, 1.0 / (double)f4, 1.0, bl2);
            double d10 = bV.a(aiJ2);
            double d11 = bV.b(aiJ2);
            aF.glTranslatef(bV.a((float)((double)f2 * d10), aiJ2), bV.b((float)((double)f3 * d11), aiJ2), 0.0f, bl2);
            aF.glScaled(d10, d11, 1.0, bl2);
        }
    }

    private static void c(float f2, aiJ aiJ2) {
        d d2 = new d(aiJ2.mz().getQuadrant(), aiJ2.mz().getXPercentage(), aiJ2.mz().getYPercentage(), f2 / aiJ2.mz().getWidth());
        d2.setIdentifier(aiJ2.getBoxId());
        db.getInstance().getActiveModProfile().removeBox(aiJ2.mz());
        db.getInstance().getActiveModProfile().unregisterBox(aiJ2.mz());
        aiJ2.g(d2);
        db.getInstance().getActiveModProfile().registerBox(d2);
    }

    public static void aDZ() {
        bV.fe(true);
    }

    public static void fe(boolean bl2) {
        aF.glPopMatrix(bl2);
    }

    public static void a(Ky ky2, aiJ aiJ2) {
        bV.a(ky2, false, aiJ2);
    }

    public static void a(Ky ky2, boolean bl2, aiJ aiJ2) {
        KJ.apP = aiJ2.Lk();
        ky2.clearCache();
        float f2 = ky2.getWidth();
        float f3 = ky2.getHeight();
        float f4 = Float.NEGATIVE_INFINITY;
        float f5 = Float.NEGATIVE_INFINITY;
        if (db.minecraft.US() != null && (db.minecraft.US().afU() || bl2 && db.minecraft.US().afR())) {
            f4 = (float)((double)((float)db.minecraft.kY() - aiJ2.mz().getActualXPos((float)((double)f2 * bV.a(aiJ2)))) / bV.a(aiJ2));
            f5 = (float)((double)((float)db.minecraft.UI() - (float)db.minecraft.kZ() - aiJ2.mz().getActualYPos((float)((double)f3 * bV.b(aiJ2)))) / bV.b(aiJ2));
        }
        bV.a((int)f2, (int)f3, aiJ2);
        ky2.r(0.0f, 0.0f, f4, f5);
        bV.aDZ();
    }

    public static boolean afy() {
        return db.minecraft.US() != null && db.minecraft.US().afU();
    }

    public static boolean bfG() {
        return !bV.afy();
    }
}

