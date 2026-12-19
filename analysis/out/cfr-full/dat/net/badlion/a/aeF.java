/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;

public class aef {
    private byte[] data;
    private int len;

    public aef() {
        this(8);
    }

    public aef(int n2) {
        this.data = new byte[n2];
    }

    public void put(int n2, byte by2) {
        if (n2 >= this.data.length) {
            this.resize(Math.max(Math.max(n2, this.data.length << 1), 8));
        }
        this.data[n2] = by2;
        if (n2 + 1 > this.len) {
            this.len = n2 + 1;
        }
    }

    public void c(byte by2) {
        this.put(this.len, by2);
    }

    public int size() {
        return this.len;
    }

    private void resize(int n2) {
        this.data = Arrays.copyOf(this.data, n2);
    }

    public byte get(int n2) {
        return this.data[n2];
    }
}

