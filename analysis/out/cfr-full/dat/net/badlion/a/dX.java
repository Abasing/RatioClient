/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.util.j;

public final class dx {
    private final int[] mQ;
    private final j.a hL;

    public dx(int[] nArray, j.a a2) {
        this.mQ = nArray;
        this.hL = a2;
    }

    public int P(int n2) {
        int[] nArray;
        block3: {
            block2: {
                if (n2 < 0) break block2;
                nArray = this.mQ;
                if (n2 < this.mQ.length) break block3;
            }
            return -1;
        }
        return nArray[n2];
    }

    public int[] gx() {
        return this.mQ;
    }

    public j.a eK() {
        return this.hL;
    }
}

