/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;

public enum og {
    SHOW_ALL(LC.cW("Show All")),
    BIN_ONLY(LC.cW("BIN Only")),
    AUCTION_ONLY(LC.cW("Auction Only"));

    private final String name;

    private og(String string2) {
        this.name = string2;
    }

    public String getName() {
        return LC.translate(this.name, new Object[0]);
    }
}

