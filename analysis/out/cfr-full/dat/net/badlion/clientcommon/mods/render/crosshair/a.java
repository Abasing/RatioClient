/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.crosshair;

import net.badlion.a.LC;

public enum a {
    CUSTOM(LC.cW("Custom")),
    PRESET(LC.cW("Preset")),
    CANVAS(LC.cW("Canvas"));

    final String niceName;

    private a(String string2) {
        this.niceName = string2;
    }

    public boolean isPreset() {
        return this == PRESET;
    }

    public String toString() {
        return LC.translate(this.niceName, new Object[0]);
    }
}

