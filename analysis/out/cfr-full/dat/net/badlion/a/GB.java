/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;

public enum gb {
    GRAPHICS(LC.cW("Fancy")),
    TEXT(LC.cW("Simple"));

    private final String niceName;

    private gb(String string2) {
        this.niceName = string2;
    }

    public String getNiceName() {
        return LC.translate(this.niceName, new Object[0]);
    }
}

