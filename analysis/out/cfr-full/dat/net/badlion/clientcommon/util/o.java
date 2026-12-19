/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.concurrent.TimeUnit;

public class o {
    private long tL = -1L;
    private double cDd = 0.0;
    private long cDe;

    public void tick() {
        long l2 = this.cDe = System.nanoTime();
        if (this.tL == -1L) {
            this.tL = l2;
            return;
        }
        long l3 = l2 - this.tL;
        this.tL = l2;
        double d2 = (double)l3 / 1.0E9;
        this.cDd += d2;
    }

    public float ea(float f2) {
        double d2 = this.cDd * (double)f2;
        return (float)(d2 % 1.0);
    }

    public float eb(float f2) {
        double d2 = this.cDd * (double)f2;
        float f3 = (float)((d2 %= 2.0) <= 1.0 ? d2 : 2.0 - d2);
        f3 *= f3 * f3;
        return 1.0f - f3;
    }

    public double bAp() {
        return this.cDd;
    }

    public long bAq() {
        return TimeUnit.NANOSECONDS.toMillis(this.cDe);
    }
}

