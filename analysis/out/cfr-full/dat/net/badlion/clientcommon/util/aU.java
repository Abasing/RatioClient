/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public enum au {
    TOP("top"),
    BOTTOM("bottom"),
    DOUBLE("double");

    private final String name;

    private au(String string2) {
        this.name = string2;
    }

    public String toString() {
        return this.name;
    }

    public String getName() {
        return this.name;
    }
}

