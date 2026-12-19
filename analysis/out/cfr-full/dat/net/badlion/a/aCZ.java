/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.LC;

public enum acz {
    DEBUG(LC.cW("Debug")),
    SHOWN(LC.cW("Shown")),
    COMPACT(LC.cW("Compact")),
    HIDDEN(LC.cW("Hidden"));

    private final String format;

    private acz(String string2) {
        this.format = string2;
    }

    public static acz valueOfIgnoreCase(String string) {
        return acz.valueOf(string.toUpperCase(Locale.ROOT));
    }

    public acz next() {
        switch (this) {
            case DEBUG: {
                return SHOWN;
            }
            case SHOWN: {
                return COMPACT;
            }
            case COMPACT: {
                return HIDDEN;
            }
            case HIDDEN: {
                return SHOWN;
            }
        }
        return null;
    }

    public String toString() {
        return LC.b(this.format, new Object[0]);
    }
}

