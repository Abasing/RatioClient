/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;

public enum tx {
    ENVIRONMENT(LC.cW("Environment")),
    VISUAL(LC.cW("Visual")),
    PLAYER(LC.cW("Player"));

    private final String niceName;

    private tx(String string2) {
        this.niceName = string2;
    }

    public String toString() {
        return LC.translate(this.niceName, new Object[0]);
    }
}

