/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.f;

public class gs {
    private double sg;
    private double sh;
    private double si;
    private double sj;
    private double sk;
    private double sl;

    public gs(double d2, double d3, double d4, double d5) {
        this.sg = d2;
        this.si = d3;
        this.sh = d2 + d4;
        this.sj = d3 + d5;
        this.sl = d2 + d4 / 2.0;
        this.sk = d3 + d5 / 2.0;
    }

    public gs(f f2) {
        this.sg = f2.getX();
        this.si = f2.getY();
        this.sh = f2.getX() + f2.getWidth();
        this.sj = f2.getY() + f2.getHeight();
        this.sl = (double)f2.getX() + (double)f2.getWidth() / 2.0;
        this.sk = (double)f2.getY() + (double)f2.getHeight() / 2.0;
    }

    public boolean a(gs gs2) {
        double d2 = this.sh - this.sg;
        double d3 = this.sj - this.si;
        double d4 = gs2.sh - gs2.sg;
        double d5 = gs2.sj - gs2.si;
        if (d4 <= 0.0 || d5 <= 0.0 || d2 <= 0.0 || d3 <= 0.0) {
            return false;
        }
        double d6 = this.sg;
        double d7 = this.si;
        double d8 = gs2.sg;
        double d9 = gs2.si;
        return ((d4 += d8) < d8 || d4 > d6) && ((d5 += d9) < d9 || d5 > d7) && ((d2 += d6) < d6 || d2 > d8) && ((d3 += d7) < d7 || d3 > d9);
    }

    public double mF() {
        return this.sj;
    }

    public double mG() {
        return this.sg;
    }

    public double mH() {
        return this.si;
    }

    public double mI() {
        return this.sh;
    }

    public double getCenterX() {
        return this.sl;
    }

    public double getCenterY() {
        return this.sk;
    }
}

