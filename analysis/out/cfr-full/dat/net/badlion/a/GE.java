/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.f;

public class gE {
    private final f box;
    private final double sO;
    private final double sP;
    private final double sQ;
    private final double sR;

    public gE(f f2) {
        this.box = f2;
        this.sO = f2.getX();
        this.sP = f2.getY();
        this.sQ = f2.getWidth();
        this.sR = f2.getHeight();
    }

    public f mz() {
        return this.box;
    }

    public double ne() {
        return this.sO;
    }

    public double nf() {
        return this.sP;
    }

    public double ng() {
        return this.sQ;
    }

    public double nh() {
        return this.sR;
    }
}

