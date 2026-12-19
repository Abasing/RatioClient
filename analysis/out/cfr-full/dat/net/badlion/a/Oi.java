/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;

public enum oi {
    ALL(LC.cW("All Items")),
    ANY_DUNGEON(LC.cW("Any Dungeon")),
    STAR_1("\u00a76\u272a\u00a77\u272a\u272a\u272a\u272a"),
    STAR_2("\u00a76\u272a\u272a\u00a77\u272a\u272a\u272a"),
    STAR_3("\u00a76\u272a\u272a\u272a\u00a77\u272a\u272a"),
    STAR_4("\u00a76\u272a\u272a\u272a\u272a\u00a77\u272a"),
    STAR_5("\u00a76\u272a\u272a\u272a\u272a\u272a"),
    MASTER_STAR_1("\u00a7c\u272a\u00a76\u272a\u272a\u272a\u272a"),
    MASTER_STAR_2("\u00a7c\u272a\u272a\u00a76\u272a\u272a\u272a"),
    MASTER_STAR_3("\u00a7c\u272a\u272a\u272a\u00a76\u272a\u272a"),
    MASTER_STAR_4("\u00a7c\u272a\u272a\u272a\u272a\u00a76\u272a"),
    MASTER_STAR_5("\u00a7c\u272a\u272a\u272a\u272a\u272a");

    private final String name;

    private oi(String string2) {
        this.name = string2;
    }

    public String getName() {
        return LC.translate(this.name, new Object[0]);
    }
}

