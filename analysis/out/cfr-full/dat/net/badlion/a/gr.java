/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBN;

@aBN
@Deprecated
public class gr
implements Cloneable {
    private int xBox;
    private int yBox;
    private double xOffset;
    private double yOffset;

    public gr(double d2, double d3) {
        this.xBox = (int)Math.floor(d2);
        this.xOffset = d2 - (double)this.xBox;
        this.yBox = (int)Math.floor(d3);
        this.yOffset = d3 - (double)this.yBox;
    }

    public gr(gr gr2) {
        this.xBox = gr2.xBox;
        this.yBox = gr2.yBox;
        this.xOffset = gr2.xOffset;
        this.yOffset = gr2.yOffset;
    }

    public gr(int n2, int n3, double d2, double d3) {
        this.xBox = n2;
        this.yBox = n3;
        this.xOffset = d2;
        this.yOffset = d3;
    }

    public double e(double d2) {
        return (double)this.xBox * d2 + d2 * this.xOffset;
    }

    public double f(double d2) {
        return (double)this.yBox * d2 + d2 * this.yOffset;
    }

    public gr mE() {
        return new gr(this);
    }

    public /* synthetic */ Object clone() {
        return this.mE();
    }
}

