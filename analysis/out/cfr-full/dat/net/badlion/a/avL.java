/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.mods.render.keystrokes.animations.f;

public class avL
implements f {
    private final long duration;
    private long mu;
    private double ciO;
    private boolean qU;

    public avL(double d2) {
        this.duration = (long)(d2 * 1.0E9);
    }

    @Override
    public void bju() {
        this.ciO = this.bjs();
        this.qU = true;
        this.mu = System.nanoTime();
    }

    @Override
    public void bjv() {
        this.ciO = 1.0 + (double)(1.0f - this.bjs());
        this.qU = false;
        this.mu = System.nanoTime();
    }

    @Override
    public float bjs() {
        float f2 = this.bjt();
        if (f2 > 1.0f) {
            f2 = 2.0f - f2;
        }
        return f2;
    }

    @Override
    public float bjt() {
        long l2 = System.nanoTime() - this.mu;
        double d2 = (double)l2 / (double)this.duration;
        d2 *= 2.0;
        if ((d2 += this.ciO) > 1.0 && this.qU) {
            return 1.0f;
        }
        if (d2 > 2.0) {
            return 2.0f;
        }
        return (float)d2;
    }
}

