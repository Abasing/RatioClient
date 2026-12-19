/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public class aS {
    private final String hash;
    private final int index;

    public aS(String string, int n2) {
        this.hash = string;
        this.index = n2;
    }

    public String getHash() {
        if (this.hash == null) {
            throw new NullPointerException("Hash cannot be null");
        }
        return this.hash;
    }

    public int getIndex() {
        return this.index;
    }
}

