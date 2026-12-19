/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;

public class awc {
    private static final int[] cjw = new int[2304];
    public static final awc cjx;
    private final int[] cjy;

    public awc(int[] nArray) {
        this.cjy = nArray;
    }

    public int[] bjN() {
        return this.cjy;
    }

    static {
        Arrays.fill(cjw, 0);
        cjx = new awc(cjw);
    }
}

