/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum apo {
    ROUGH("Rough"),
    FLAWED("Flawed"),
    FINE("Fine"),
    FLAWLESS("Flawless"),
    PERFECT("Perfect");

    private final String name;

    private apo(String string2) {
        this.name = string2;
    }

    public String getName() {
        return this.name;
    }
}

