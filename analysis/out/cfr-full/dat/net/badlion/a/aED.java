/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aee;

public class aed {
    protected aee aYi;
    protected aee aYj;
    protected aee aYk;
    protected aee aYl;
    protected aed aYm;
    protected aed aYn;
    protected aed aYo;
    protected aed aYp;
    protected boolean removed;
    protected boolean aYq;

    public aed(aee aee2, aee aee3, aee aee4, aee aee5) {
        this.aYi = aee2;
        this.aYj = aee3;
        this.aYk = aee4;
        this.aYl = aee5;
    }

    public boolean d(aed aed2) {
        if (aed2 == null || aed2.removed || aed2.aYq) {
            return false;
        }
        return this.a(aed2.aYk, aed2.aYj, this.aYk, this.aYj) && this.a(aed2.aYl, aed2.aYi, this.aYl, this.aYi);
    }

    public boolean e(aed aed2) {
        if (aed2 == null || aed2.removed || aed2.aYq) {
            return false;
        }
        return this.a(aed2.aYk, aed2.aYl, this.aYk, this.aYl) && this.a(aed2.aYj, aed2.aYi, this.aYj, this.aYi);
    }

    private boolean a(aee aee2, aee aee3, aee aee4, aee aee5) {
        return aee2.aYr == aee3.aYr && aee2.aYr == aee4.aYr && aee2.aYr == aee5.aYr && aee2.g == aee3.g && aee2.g == aee4.g && aee2.g == aee5.g && aee2.b == aee3.b && aee2.b == aee4.b && aee2.b == aee5.b && aee2.aYt == aee3.aYt && aee2.aYt == aee4.aYt && aee2.aYt == aee5.aYt;
    }
}

