/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import net.badlion.a.Uu;
import net.badlion.a.WJ;
import net.badlion.a.XT;
import net.badlion.a.Yc;
import net.badlion.a.aLN;
import net.badlion.a.db;

public class j {
    public static final WJ aoO = db.jd.dY("blc/textures/white.png");
    public static boolean aoP = true;
    public static boolean aoQ = false;

    private j() {
    }

    public static boolean a(Yc yc2, float f2, Uu uu2, boolean bl2, float f3, float f4) {
        aLN[] aLNArray = db.jU.bFY();
        if (yc2 == null || aLNArray == null) {
            return false;
        }
        int n2 = j.b(yc2.ani());
        int n3 = n2 - db.jU.bFZ();
        if (n3 >= 0 && n3 < aLNArray.length) {
            aLN aLN2 = aLNArray[n3];
            if (aLN2 == null) {
                return false;
            }
            return aLN2.a(yc2, f2, uu2, bl2, f3, f4);
        }
        return false;
    }

    private static int b(XT xT2) {
        int n2 = xT2.getId();
        if (n2 == Integer.MIN_VALUE) {
            n2 = 0;
        }
        return n2;
    }
}

