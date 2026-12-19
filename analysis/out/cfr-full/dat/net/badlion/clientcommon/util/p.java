/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.XG;

public class p {
    private final a cDf;
    private double value;
    private long cDg = 0L;
    private double cDh = 0.0;
    private long cDi = 0L;
    private boolean animationEnabled = true;

    public p(double d2, a a2) {
        this.value = d2;
        this.cDf = a2;
    }

    public void hk(boolean bl2) {
        this.animationEnabled = bl2;
    }

    public double getValue() {
        long l2 = System.currentTimeMillis();
        if (!this.animationEnabled || l2 >= this.cDg) {
            return this.value;
        }
        double d2 = 1.0 - ((double)this.cDg - (double)l2) / (double)this.cDi;
        switch (this.cDf) {
            case LINEAR: {
                break;
            }
            case SIN_OUT: {
                d2 = XG.sin(1.5707963267948966 * d2);
                break;
            }
            case SIN_IN: {
                d2 = XG.sin(1.5707963267948966 * d2 - 1.5707963267948966) + 1.0;
                break;
            }
            case SIN_IN_OUT: {
                d2 = (XG.sin(Math.PI * d2 - 1.5707963267948966) + 1.0) / 2.0;
                break;
            }
            default: {
                throw new IllegalStateException();
            }
        }
        return this.cDh + d2 * (this.value - this.cDh);
    }

    public void d(double d2, long l2) {
        if (this.value == d2) {
            return;
        }
        this.a(this.getValue(), d2, l2);
    }

    public void a(double d2, double d3, long l2) {
        this.cDh = d2;
        this.cDi = l2;
        this.cDg = System.currentTimeMillis() + l2;
        this.value = d3;
    }

    public boolean zE() {
        long l2 = System.currentTimeMillis();
        return l2 < this.cDg;
    }

    public static enum a {
        SIN_IN_OUT,
        SIN_IN,
        SIN_OUT,
        LINEAR;

    }
}

