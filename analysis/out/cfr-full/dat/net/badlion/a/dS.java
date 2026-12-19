/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.aBP;

public enum dS {
    NONE(LC.cW("None")),
    BOTTOM_RIGHT(LC.cW("Bottom Right")),
    BOTTOM_LEFT(LC.cW("Bottom Left")),
    TOP_RIGHT(LC.cW("Top Right")),
    TOP_LEFT(LC.cW("Top Left"));

    @aBP
    private final String message;

    private dS(String string2) {
        this.message = string2;
    }

    public String toString() {
        return LC.translate(this.message, new Object[0]);
    }
}

