/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.UI;
import net.badlion.a.dF;
import net.badlion.a.db;

public final class aq {
    public static double aj(UI uI2) {
        dF dF2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        if (uI2.Wz()) {
            return dF2.getPlayerRenderDistanceMultiplier().doubleValue();
        }
        if (uI2.WC()) {
            return dF2.getHostileRenderDistanceMultiplier().doubleValue();
        }
        if (uI2.WA()) {
            return dF2.getPassiveRenderDistanceMultiplier().doubleValue();
        }
        return dF2.getMiscRenderDistanceMultiplier().doubleValue();
    }

    public static float ad(float f2, float f3) {
        float f4 = f2 - f3;
        if (f4 < -180.0f) {
            f3 -= 360.0f * (float)Math.abs(Math.round(f4 / 360.0f));
        }
        if ((f4 = f2 - f3) >= 180.0f) {
            f3 += 360.0f * (float)Math.abs(Math.round(f4 / 360.0f));
        }
        return f3;
    }
}

