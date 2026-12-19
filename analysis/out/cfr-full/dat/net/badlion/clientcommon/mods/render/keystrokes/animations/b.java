/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.keystrokes.animations;

import net.badlion.a.LC;

public enum b {
    SYNCED(LC.cW("Synced")),
    STACKED(LC.cW("Stacked"));

    private final String name;

    private b(String string2) {
        this.name = string2;
    }

    public String getName() {
        return LC.translate(this.name, new Object[0]);
    }
}

