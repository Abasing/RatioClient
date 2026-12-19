/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 */
package net.badlion.a;

import org.joml.Vector2i;

public enum ank {
    A(false, false, false),
    B(true, false, false),
    C(false, true, false),
    D(true, true, false),
    E(false, false, true),
    F(true, false, true),
    G(false, true, true),
    H(true, true, true);

    private final boolean swapXY;
    private final boolean flipX;
    private final boolean flipY;

    private ank(boolean bl2, boolean bl3, boolean bl4) {
        this.swapXY = bl2;
        this.flipX = bl3;
        this.flipY = bl4;
    }

    public boolean isSwapXY() {
        return this.swapXY;
    }

    public Vector2i transform(int n2, int n3, int n4, int n5) {
        --n4;
        --n5;
        if (this.swapXY) {
            int n6 = n3;
            n3 = n2;
            n2 = n6;
        }
        if (this.flipX) {
            n2 = n4 - n2;
        }
        if (this.flipY) {
            n3 = n5 - n3;
        }
        return new Vector2i(n2, n3);
    }
}

