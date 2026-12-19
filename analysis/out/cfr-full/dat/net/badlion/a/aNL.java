/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Vg;
import net.badlion.a.WY;

public enum anl {
    EMPTY,
    UNKNOWN,
    FOSSIL;


    public static anl from(Vg vg2) {
        if (vg2 == null) {
            return UNKNOWN;
        }
        if (vg2.isEmpty()) {
            return EMPTY;
        }
        if (vg2.aaG()) {
            String string = WY.getTextWithoutFormattingCodes(vg2.getDisplayName());
            if (string.startsWith("Dirt")) {
                return UNKNOWN;
            }
            if (string.startsWith("Fossil") && !string.contains("Dust") && !string.contains("Fish")) {
                return FOSSIL;
            }
            return EMPTY;
        }
        return UNKNOWN;
    }
}

