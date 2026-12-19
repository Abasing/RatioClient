/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import java.util.regex.Pattern;
import net.badlion.a.Vg;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.clientcommon.util.bZ;

public class asv {
    private static final Pattern bWY = Pattern.compile(":");
    private static String CU = "";

    public static String baP() {
        return CU;
    }

    public static void baQ() {
        CU = "";
    }

    public static boolean baR() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.guiSearch.isTrue() && asw.isOnSkyblock();
    }

    public static void a(String string, Vg vg2, int n2, int n3) {
        if (vg2 == null || vg2.isEmpty() || !asv.baR()) {
            return;
        }
        CU = string;
        if ((string = string.toLowerCase(Locale.ROOT)).isEmpty()) {
            return;
        }
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        aCN aCN2 = ais2.guiSearchColor;
        if (!string.contains(":")) {
            if (vg2.getDisplayName().toLowerCase(Locale.ROOT).contains(string)) {
                gI.c(n2, n3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, aCN2);
            }
            return;
        }
        boolean bl2 = false;
        String[] stringArray = bWY.split(string);
        if (stringArray.length < 2) {
            return;
        }
        String string2 = stringArray[0];
        String string3 = stringArray[1].trim();
        if (string3.isEmpty()) {
            return;
        }
        if (string2.equals("lore")) {
            for (String string4 : vg2.dB(false)) {
                if (!(string4 = bZ.parseString(string4.toUpperCase(Locale.ROOT)).toLowerCase(Locale.ROOT)).contains(string3)) continue;
                bl2 = true;
                break;
            }
        }
        if (bl2) {
            gI.c(n2, n3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, aCN2);
        }
    }
}

