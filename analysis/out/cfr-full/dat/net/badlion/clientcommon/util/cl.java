/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.bx;

public final class cl {
    public String input;
    public int startIndex;
    public int endIndex;

    public cl(String string, int n2, int n3) {
        this.input = string;
        this.startIndex = n2;
        this.endIndex = n3;
    }

    public cl(String string) {
        this(string, 0, string.length());
    }

    public cl() {
    }

    public int parseInt() {
        return bx.parseInt(this.input, this.startIndex, this.endIndex);
    }

    public float bDg() {
        return bx.i(this.input, this.startIndex, this.endIndex);
    }

    public String toString() {
        return this.input.substring(this.startIndex, this.endIndex);
    }

    public cl mG(String string) {
        this.input = string;
        this.startIndex = 0;
        this.endIndex = string.length();
        return this;
    }

    public cl bDh() {
        return new cl(this.input, this.startIndex, this.endIndex);
    }
}

