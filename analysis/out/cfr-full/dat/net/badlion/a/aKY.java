/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.WY;

public enum aky {
    PROTECTOR("Protector", WY.DARK_BLUE),
    OLD("Old", WY.GRAY),
    WISE("Wise", WY.BLUE),
    UNSTABLE("Unstable", WY.BLACK),
    YOUNG("Young", WY.WHITE),
    STRONG("Strong", WY.RED),
    SUPERIOR("Superior", WY.GOLD);

    private final String displayName;
    private final WY color;

    private aky(String string2, WY wY2) {
        this.displayName = string2;
        this.color = wY2;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public WY getColor() {
        return this.color;
    }

    public static aky fromName(String string) {
        for (aky aky2 : aky.values()) {
            if (!aky2.name().equals(string.toUpperCase(Locale.US))) continue;
            return aky2;
        }
        return null;
    }
}

