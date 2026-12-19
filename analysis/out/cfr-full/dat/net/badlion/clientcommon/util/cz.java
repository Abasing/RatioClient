/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.WJ;
import net.badlion.a.dF;
import net.badlion.a.db;

public class cz {
    public static final WJ cJz = db.jd.dY("blc/textures/menu/home/bl-client-logo.png");

    public static void m(int n2, int n3, int n4, int n5, int n6, int n7) {
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.getInstance().getWrapper().getActiveModProfile().getShowProtection().render(n6, n7);
        db.iW.adZ();
        db.iW.adT();
        db.jl.a(cJz);
        dF.h h2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getWatermarkLocation();
        if (h2 == dF.h.ABOVE_INVENTORY && n3 - 27 - 2 < 0) {
            h2 = dF.h.BOTTOM_RIGHT;
        } else if (h2 == dF.h.UNDER_INVENTORY && n3 + n5 + 2 + 27 > n7) {
            h2 = dF.h.BOTTOM_RIGHT;
        }
        switch (h2) {
            case ABOVE_INVENTORY: {
                db.iY.b(n2 + n4 / 2 - 53, n3 - 27 - 2, 0.0f, 0.0f, 106, 24, 106.0f, 24.0f);
                break;
            }
            case UNDER_INVENTORY: {
                db.iY.b(n2 + (n4 - 106), n3 + n5 + 2, 0.0f, 0.0f, 106, 24, 106.0f, 24.0f);
                break;
            }
            case BOTTOM_RIGHT: {
                db.iY.b(n6 - 106 - 5, n7 - 27 - 2, 0.0f, 0.0f, 106, 24, 106.0f, 24.0f);
            }
        }
        db.iW.aea();
    }
}

