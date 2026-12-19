/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;

public class aei {
    private int[] data;
    private int len;

    public aei() {
        this(8);
    }

    public aei(int n2) {
        this.data = new int[n2];
    }

    public void put(int n2, int n3) {
        if (n2 >= this.data.length) {
            this.resize(Math.max(Math.max(n2, this.data.length << 1), 8));
        }
        this.data[n2] = n3;
        if (n2 + 1 > this.len) {
            this.len = n2 + 1;
        }
    }

    public void push(int n2) {
        this.put(this.len, n2);
    }

    public int size() {
        return this.len;
    }

    private void resize(int n2) {
        this.data = Arrays.copyOf(this.data, n2);
    }

    public int get(int n2) {
        return this.data[n2];
    }
}

