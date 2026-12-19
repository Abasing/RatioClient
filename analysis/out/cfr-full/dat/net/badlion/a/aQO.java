/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class aqo {
    public final int x;
    public final int y;
    public final int button;

    public aqo(int n2, int n3, int n4) {
        this.x = n2;
        this.y = n3;
        this.button = n4;
    }

    public boolean E(int n2, int n3, int n4, int n5) {
        return this.x >= n2 && this.x <= n2 + n4 && this.y >= n3 && this.y <= n3 + n5;
    }

    public int getButton() {
        return this.button;
    }
}

