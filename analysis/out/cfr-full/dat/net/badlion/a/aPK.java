/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.WP;
import net.badlion.a.aph;

public enum apk {
    TITLE,
    SUB_TITLE,
    TEXT,
    PLAYER;


    public static apk fromLine(String string) {
        String string2 = WP.ey(string);
        if (string2.startsWith(" ")) {
            return TEXT;
        }
        if (aph.iB(string2) != null) {
            return PLAYER;
        }
        return SUB_TITLE;
    }
}

