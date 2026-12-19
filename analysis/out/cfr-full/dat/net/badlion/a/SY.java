/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Uj;

public class SY
implements Uj {
    private final int x;
    private final int y;

    public SY(int n2, int n3) {
        this.x = n2;
        this.y = n3;
    }

    @Override
    public int aL(int n2, int n3) {
        return n3 / 2 + this.x;
    }

    @Override
    public int aM(int n2, int n3) {
        return n3 / 6 + this.y;
    }
}

