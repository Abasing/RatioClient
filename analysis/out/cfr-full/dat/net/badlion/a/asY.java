/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.UI;
import net.badlion.a.UZ;
import net.badlion.a.VF;
import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.db;
import org.joml.Vector3dc;

public class asy {
    private static final int bWZ = 4;
    private static final Map<UUID, Vector3dc> bXa = new HashMap<UUID, Vector3dc>();

    public static boolean c(Va va2) {
        if (!(va2 instanceof UZ)) {
            return false;
        }
        int n2 = ((UZ)va2).ZR() - 5;
        Vg vg2 = va2.cJ(n2);
        if (!vg2.isEmpty()) {
            if (vg2.kC().aar() && vg2.aaG() && WY.getTextWithoutFormattingCodes(vg2.getDisplayName()).equals("Sell Item")) {
                return true;
            }
            List<String> list = vg2.dB(false);
            for (String string : list) {
                if (!WY.getTextWithoutFormattingCodes(string).equals("Click to buyback!")) continue;
                return true;
            }
        }
        return false;
    }

    public static boolean Y(UI uI2) {
        for (Vector3dc vector3dc : bXa.values()) {
            if (!(asy.c(uI2, vector3dc.x(), vector3dc.y(), vector3dc.z()) <= 4.0)) continue;
            return true;
        }
        return false;
    }

    public static double c(UI uI2, double d2, double d3, double d4) {
        double d5 = uI2.lO() - d2;
        double d6 = uI2.lP() - d3;
        double d7 = uI2.lQ() - d4;
        return d5 * d5 + d6 * d6 + d7 * d7;
    }

    public static boolean Z(UI uI2) {
        if (!uI2.Wz() || uI2.lb()) {
            return false;
        }
        return uI2.WI().version() == 2 && uI2.Xs() == 20.0f && !uI2.Xt();
    }

    public static boolean aa(UI uI2) {
        if (!uI2.Wz() || uI2.lb()) {
            return false;
        }
        VF vF2 = db.minecraft.UY();
        if (vF2 == null) {
            return false;
        }
        UUID uUID = uI2.WI();
        return uUID.version() == 4 && vF2.o(uUID) != null;
    }

    public static boolean ab(UI uI2) {
        if (!uI2.Wz() || uI2.lb()) {
            return false;
        }
        return uI2.WI().version() == 2;
    }

    public static Map<UUID, Vector3dc> baS() {
        return bXa;
    }
}

