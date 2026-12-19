/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class aol {
    private final int capacity;
    private final long[] bDV;
    private final int[] data;

    public aol(int n2) {
        this.capacity = n2;
        this.bDV = new long[n2];
        this.data = new int[n2];
    }

    public void d(long l2, int n2) {
        int n3 = (Long.hashCode(l2) % this.capacity + this.capacity) % this.capacity;
        this.bDV[n3] = l2;
        this.data[n3] = n2;
    }

    public int get(long l2) {
        int n2 = (Long.hashCode(l2) % this.capacity + this.capacity) % this.capacity;
        if (this.bDV[n2] == l2) {
            return this.data[n2];
        }
        return Integer.MIN_VALUE;
    }
}

