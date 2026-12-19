/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.WY;
import net.badlion.a.db;

public class alf {
    public static void c(String string, double d2, double d3, double d4, a a2) {
        db.iW.aes();
        db.iW.y(d4, d4, 1.0);
        if (a2 == a.BORDER) {
            String string2 = WY.getTextWithoutFormattingCodes(string);
            db.minecraft.UO().c(string2, (float)(d2 / d4) - 1.0f, (float)(d3 / d4), -16777216, false);
            db.minecraft.UO().c(string2, (float)(d2 / d4) + 1.0f, (float)(d3 / d4), -16777216, false);
            db.minecraft.UO().c(string2, (float)(d2 / d4), (float)(d3 / d4) - 1.0f, -16777216, false);
            db.minecraft.UO().c(string2, (float)(d2 / d4), (float)(d3 / d4) + 1.0f, -16777216, false);
        }
        db.minecraft.UO().c(string, (float)(d2 / d4), (float)(d3 / d4), -1, a2 == a.SHADOW);
        db.iW.aet();
        db.iW.q(1.0f, 1.0f, 1.0f);
    }

    public static enum a {
        NORMAL,
        SHADOW,
        BORDER;

    }
}

