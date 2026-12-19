/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;

public enum aui {
    VERTICAL(LC.cW("Vertical")),
    HORIZONTAL(LC.cW("Horizontal"));

    private String niceName;

    private aui(String string2) {
        this.niceName = string2;
    }

    public String toString() {
        return LC.translate(this.niceName, new Object[0]);
    }
}

