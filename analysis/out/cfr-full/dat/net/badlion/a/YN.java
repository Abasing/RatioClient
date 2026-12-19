/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;

public enum yn {
    ORIGINAL(LC.cW("Original Title Menu")),
    MINIMAL(LC.cW("Minimal Title Menu"));

    private final String niceName;

    private yn(String string2) {
        this.niceName = string2;
    }

    public String getNiceName() {
        return LC.translate(this.niceName, new Object[0]);
    }
}

