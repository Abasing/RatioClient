/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.akA;

public class akD {
    private final akA btj;
    private final String btk;
    private final String value;

    public akD(akA akA2) {
        this(akA2, "\u24ff", "0");
    }

    public akD(akA akA2, String string, String string2) {
        this.btj = akA2;
        this.btk = string;
        this.value = string2;
    }

    public String getLevel() {
        return this.btk;
    }

    public akA aJD() {
        return this.btj;
    }

    public String getValue() {
        return this.value;
    }
}

