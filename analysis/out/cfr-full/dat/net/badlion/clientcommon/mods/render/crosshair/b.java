/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.crosshair;

import net.badlion.a.LC;

public enum b {
    AUTO(LC.cW("Auto")),
    SMALL(LC.cW("Small")),
    MEDIUM(LC.cW("Medium")),
    LARGE(LC.cW("Large"));

    final String niceName;

    private b(String string2) {
        this.niceName = string2;
    }

    public String toString() {
        return LC.translate(this.niceName, new Object[0]);
    }
}

