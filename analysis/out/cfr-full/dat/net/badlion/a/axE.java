/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBN;

@aBN
public enum axe {
    ANY("Any%");

    private final String name;

    private axe(String string2) {
        this.name = string2;
    }

    public String toString() {
        return this.name;
    }
}

