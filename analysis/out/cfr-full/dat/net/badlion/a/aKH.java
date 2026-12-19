/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ve;

public class akh {
    private final Ve qC;
    private final String itemName;
    private final int bqU;
    private long bqV;

    public akh(Ve ve2, String string, int n2) {
        this.qC = ve2;
        this.itemName = string;
        this.bqU = n2 * 1000;
        this.bqV = System.currentTimeMillis();
    }

    public Ve kC() {
        return this.qC;
    }

    public String aaF() {
        return this.itemName;
    }

    public int aIi() {
        return this.bqU;
    }

    public void aIj() {
        this.bqV = System.currentTimeMillis();
    }

    public long aIk() {
        return this.bqV;
    }

    public double aIl() {
        double d2 = (double)(System.currentTimeMillis() - this.bqV) / (double)this.bqU;
        if (d2 > 1.0) {
            return 1.0;
        }
        return d2;
    }
}

