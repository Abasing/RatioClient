/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing;

import net.badlion.a.LC;

public enum b {
    EXCLAMATION_MARK(LC.cW("Exclamation Marker")),
    NUMBERS(LC.cW("Distance Marker"));

    private final String name;

    private b(String string2) {
        this.name = string2;
    }

    public String getName() {
        return LC.translate(this.name, new Object[0]);
    }
}

