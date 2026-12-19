/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;

public enum ayx {
    NORMAL(LC.cW("Normal")),
    ORDERED_LINES(LC.cW("Ordered"));

    private final String prettyName;

    private ayx(String string2) {
        this.prettyName = string2;
    }

    public String prettyName() {
        return LC.translate(this.prettyName, new Object[0]);
    }
}

