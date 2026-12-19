/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Uw;

public class Uy {
    private final Uw aLd;
    public double x;
    public double y;
    public double z;

    public Uy(Uw uw2, double d2, double d3, double d4) {
        this.aLd = uw2;
        this.x = d2;
        this.y = d3;
        this.z = d4;
    }

    public void c(Uw uw2) {
        Uw uw3 = this.aLd;
        this.x = uw2.a(uw3, this.x);
        this.y = uw2.b(uw3, this.y);
        this.z = uw2.c(uw3, this.z);
    }
}

