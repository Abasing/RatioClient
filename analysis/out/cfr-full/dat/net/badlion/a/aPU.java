/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;

public enum apu {
    UNKNOWN(LC.cW("Haven't Visited")),
    NOT_UNLOCKED(LC.cW("Not Unlocked")),
    IN_COMBAT(LC.cW("In Combat...")),
    UNLOCKED(null);

    private String message;

    private apu(String string2) {
        this.message = string2;
    }

    public String getMessage() {
        return LC.translate(this.message, new Object[0]);
    }
}

