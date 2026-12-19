/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;

public enum nd {
    SLIDEOUT_SQUARE(LC.cW("Sidebar Menu")),
    SLIDEOUT(LC.cW("Sidebar List Menu")),
    CENTER(LC.cW("Center Menu"));

    private final String niceName;

    private nd(String string2) {
        this.niceName = string2;
    }

    public String getNiceName() {
        return LC.translate(this.niceName, new Object[0]);
    }

    public static nd[] getTypes() {
        return new nd[]{SLIDEOUT_SQUARE, CENTER};
    }
}

