/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.db;

public class go {
    protected int screenWidth;
    protected int screenHeight;
    public static final double rZ = 32.0;

    public void p(int n2, int n3) {
        this.screenWidth = n2;
        this.screenHeight = n3;
    }

    public int ab(int n2) {
        double d2 = (double)db.minecraft.UH() / 32.0;
        return (int)Math.floor((double)n2 / d2);
    }

    public int ac(int n2) {
        double d2 = (double)db.minecraft.UI() / 32.0;
        return (int)Math.floor((double)n2 / d2);
    }

    public double a(double d2, int n2) {
        double d3 = (double)db.minecraft.UH() / 32.0;
        return d2 - d3 * (double)n2;
    }

    public double b(double d2, int n2) {
        double d3 = (double)db.minecraft.UI() / 32.0;
        return d2 - d3 * (double)n2;
    }

    public double mw() {
        return (double)db.minecraft.UH() / 32.0;
    }

    public double mx() {
        return (double)db.minecraft.UI() / 32.0;
    }

    public double ad(int n2) {
        return (double)n2 / 32.0;
    }

    public double ae(int n2) {
        return (double)n2 / 32.0;
    }
}

