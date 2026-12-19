/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;

public enum ok {
    HIGHEST_BID(LC.cW("Highest Bid")),
    LOWEST_BID(LC.cW("Lowest Bid")),
    ENDING_SOON(LC.cW("Ending Soon"));

    private final String name;

    private ok(String string2) {
        this.name = string2;
    }

    public String getName() {
        return LC.translate(this.name, new Object[0]);
    }
}

