/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package net.badlion.clientcommon.hooks;

import net.badlion.a.WD;
import net.badlion.a.abW;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class d {
    public static boolean aoA = true;
    private static float aoB;
    private static float aoC;
    private static double aoD;
    private static double aoE;
    private static double aoF;
    private static long aoG;
    private static final Matrix4f aoH;
    private static int aoI;
    private static int aoJ;
    public static int SERVER_VIEW_DISTANCE;

    public static boolean a(double d2, double d3, double d4, float f2, float f3, boolean bl2, boolean bl3) {
        if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()) {
            return false;
        }
        abW abW2 = db.getInstance().getWrapper().getActiveModProfile().getZoom();
        WD wD2 = db.minecraft.getGameSettings().et("of.key.zoom");
        if (abW2 != null && (abW2.isPressed() || abW2.asC() && wD2 != null && wD2.aia() && db.minecraft.isKeyDown(wD2.getKeyCode()))) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        if (!aoA) {
            if (bl3 && (d.i(aoD) != d.i(d2) || d.i(aoE) != d.i(d3) || d.i(aoF) != d.i(d4))) {
                aoG = l2;
                aoB = f3;
                aoC = f2;
                aoD = d2;
                aoE = d3;
                aoF = d4;
                return false;
            }
            if (!aF.getMatrix(5889).equals((Object)aoH)) {
                if (l2 - aoG < 10L) {
                    return true;
                }
                aoH.set((Matrix4fc)aF.getMatrix(5889));
                aoG = l2;
                aoB = f3;
                aoC = f2;
                aoD = d2;
                aoE = d3;
                aoF = d4;
                aoA = false;
                return false;
            }
            aoH.set((Matrix4fc)aF.getMatrix(5889));
            float f4 = Math.abs(f3 - aoB);
            float f5 = Math.abs(f2 - aoC);
            double d5 = Math.abs(aoD - d2);
            double d6 = Math.abs(aoE - d3);
            double d7 = Math.abs(aoF - d4);
            if (f4 < 1.0f && f5 < 1.0f && d5 < 1.0 && d6 < 1.0 && d7 < 1.0) {
                if (bl2) {
                    aoG = l2;
                    aoB = f3;
                    aoC = f2;
                    aoD = d2;
                    aoE = d3;
                    aoF = d4;
                    return false;
                }
                return true;
            }
        }
        aoG = l2;
        aoB = f3;
        aoC = f2;
        aoD = d2;
        aoE = d3;
        aoF = d4;
        aoA = false;
        return false;
    }

    private static int i(double d2) {
        int n2 = (int)d2;
        if (d2 < (double)n2) {
            --n2;
        }
        if (n2 < 0) {
            return -((-n2 - 1) / 16) - 1;
        }
        return n2 / 16;
    }

    public static boolean an(int n2, int n3) {
        if (n2 == aoI && n3 == aoJ) {
            return true;
        }
        aoI = n2;
        aoJ = n3;
        return false;
    }

    static {
        aoH = new Matrix4f();
        SERVER_VIEW_DISTANCE = -1;
    }
}

