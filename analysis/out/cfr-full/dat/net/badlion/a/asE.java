/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.Ji;
import net.badlion.a.Vg;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.asF;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.clientcommon.util.W;

public class asE {
    public static boolean bXo = false;

    public static void b(float f2, float f3, Vg vg2) {
        asE.a(f2, f3, 16.0f, 16.0f, vg2, (asF)null, null);
    }

    public static void a(float f2, float f3, float f4, float f5, Vg vg2, String string, Ji ji2) {
        asF asF2 = asF.COMMON;
        try {
            asF2 = asF.valueOf(string.toUpperCase(Locale.ROOT));
        }
        catch (Exception exception) {
            // empty catch block
        }
        asE.a(f2, f3, f4, f5, vg2, asF2, ji2);
    }

    public static void a(float f2, float f3, float f4, float f5, Vg vg2, asF asF2, Ji ji2) {
        if (vg2 != null) {
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (asw.isOnSkyblock() && ais2.isEnabled() && ais2.itemRarityShowcase.booleanValue()) {
                int n2 = Integer.MAX_VALUE;
                if (asF2 == null) {
                    asF asF3 = asF.fromItem(vg2);
                    if (asF3 != null) {
                        n2 = asF3.getColorCode().getColor();
                    }
                } else {
                    n2 = asF2.getColorCode().getColor();
                }
                if (n2 != Integer.MAX_VALUE) {
                    db.iW.adW();
                    if (ais2.itemRarityShowcaseRounded.booleanValue()) {
                        gI.b(f2, f3, f4, f5, f4 / 2.0f, new aCN(n2 | 0x50000000));
                    } else if (ji2 != null && ji2.IA()) {
                        gI.c(f2, f3, f4, f5, ji2.IC() ? ji2.IG() : 0.0f, ji2.IE() ? ji2.II() : 0.0f, ji2.ID() ? ji2.IH() : 0.0f, ji2.IF() ? ji2.IJ() : 0.0f, new aCN(n2 | 0x50000000));
                    } else {
                        gI.c(f2, f3, f4, f5, 0.0f, 0.0f, 0.0f, 0.0f, new aCN(n2 | 0x50000000));
                    }
                    W.bindHexColorRGBA(-1);
                    db.iW.adV();
                    if (bXo) {
                        db.iW.aex();
                    }
                }
            }
        }
    }

    public static boolean ak(Vg vg2) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return vg2 != null && asw.isOnSkyblock() && ais2.isEnabled() && ais2.itemRarityShowcase.booleanValue();
    }
}

