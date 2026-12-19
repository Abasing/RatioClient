/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Kj;
import net.badlion.a.Kw;
import net.badlion.a.gH;

public class Ku
implements Kw {
    private final float aow;

    public Ku(float f2) {
        this.aow = f2;
    }

    @Override
    public float a(gH<?> gH2, float f2, Kj.a a2) {
        return this.aow;
    }

    @Override
    public String KA() {
        return (int)this.aow + "px Fixed";
    }
}

