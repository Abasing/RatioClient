/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class aqy {
    public final int x;
    public final int y;
    public final int w;
    public final int h;

    public aqy(int n2, int n3, int n4, int n5) {
        this.x = n2;
        this.y = n3;
        this.w = n4;
        this.h = n5;
    }

    public aqy a(aqy aqy2) {
        int n2 = Math.max(this.x, aqy2.x);
        int n3 = Math.max(this.y, aqy2.y);
        int n4 = Math.min(this.x + this.w, aqy2.x + aqy2.w);
        int n5 = Math.min(this.y + this.h, aqy2.y + aqy2.h);
        return new aqy(n2, n3, n4 - n2, n5 - n3);
    }

    public boolean contains(int n2, int n3) {
        return n2 >= this.x && n3 >= this.y && n2 <= this.x + this.w && n3 <= this.y + this.h;
    }
}

