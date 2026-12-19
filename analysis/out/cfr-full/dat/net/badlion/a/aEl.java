/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;

public class ael {
    private short[] data;
    private int len;

    public ael() {
        this(8);
    }

    public ael(int n2) {
        this.data = new short[n2];
    }

    public void a(int n2, short s2) {
        if (n2 >= this.data.length) {
            this.resize(Math.max(Math.max(n2, this.data.length << 1), 8));
        }
        this.data[n2] = s2;
        if (n2 + 1 > this.len) {
            this.len = n2 + 1;
        }
    }

    public void c(short s2) {
        this.a(this.len, s2);
    }

    public int size() {
        return this.len;
    }

    private void resize(int n2) {
        this.data = Arrays.copyOf(this.data, n2);
    }

    public short get(int n2) {
        return this.data[n2];
    }
}

