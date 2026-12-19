/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.HashMap;
import java.util.Map;

public class cy {
    private static final Map<String, Map<String, Boolean>> cJy = new HashMap<String, Map<String, Boolean>>();

    public static boolean ag(String string, String string2) {
        Boolean bl2;
        Map<String, Boolean> map = cJy.get(string2);
        if (map == null) {
            map = new HashMap<String, Boolean>();
            cJy.put(string2, map);
        }
        if ((bl2 = map.get(string)) == null) {
            bl2 = cy.ah(string, string2);
            map.put(string, bl2);
        }
        return bl2;
    }

    private static boolean ah(String string, String string2) {
        try {
            String[] stringArray = string.split("\\.");
            String[] stringArray2 = string2.split("\\.");
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                if (i2 >= stringArray2.length) {
                    return false;
                }
                int n2 = Integer.parseInt(stringArray[i2]);
                int n3 = Integer.parseInt(stringArray2[i2]);
                if (n3 <= n2) continue;
                return true;
            }
            return stringArray2.length > stringArray.length;
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
    }
}

