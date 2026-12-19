/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public enum at {
    FLOOR("floor"),
    WALL("wall"),
    CEILING("ceiling");

    private final String name;

    private at(String string2) {
        this.name = string2;
    }

    public String toString() {
        return this.name;
    }

    public String getName() {
        return this.name;
    }
}

