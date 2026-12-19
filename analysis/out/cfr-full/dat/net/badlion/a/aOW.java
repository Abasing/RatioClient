/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aCN;
import net.badlion.clientcommon.util.ci;

public class aow {
    private final String apiName;
    private final String ingameName;
    private final int x;
    private final int y;
    private final int z;
    private final String bEg;
    private final int bEh;
    private final int bEi;
    private final int bEj;
    private a bEk = a.UNKNOWN;

    public aow(String string, String string2, int n2, int n3, int n4) {
        this.apiName = string;
        this.ingameName = string2;
        this.x = n2;
        this.y = n3;
        this.z = n4;
        this.bEg = null;
        this.bEh = 0;
        this.bEi = 0;
        this.bEj = 0;
    }

    public aow(String string, String string2, int n2, int n3, int n4, String string3, int n5, int n6, int n7) {
        this.apiName = string;
        this.ingameName = string2;
        this.x = n2;
        this.y = n3;
        this.z = n4;
        this.bEg = string3;
        this.bEh = n5;
        this.bEi = n6;
        this.bEj = n7;
    }

    public void a(float f2, aCN aCN2) {
        if (this.bEk == a.COLLECTED) {
            return;
        }
        aCN aCN3 = aCN2.brk().dL(0.39215687f);
        ci.a((double)this.x, (double)this.y, (double)this.z, 1.0, 1.0, 1.0, aCN2, false, 3.0f, false, f2);
        ci.a((double)this.x, (double)this.y, (double)this.z, 1.0, 1.0, 1.0, aCN3, true, 1.0f, false, f2);
        if (this.bEg != null) {
            ci.a((double)this.bEh + 0.5, (double)this.bEi + 0.5, (double)this.bEj + 0.5, this.bEg, false, true, false, f2);
        }
    }

    public String getApiName() {
        return this.apiName;
    }

    public String getIngameName() {
        return this.ingameName;
    }

    public a aRt() {
        return this.bEk;
    }

    public void a(a a2) {
        this.bEk = a2;
    }

    public double R(double d2, double d3, double d4) {
        return Math.pow(d2 - (double)this.x, 2.0) + Math.pow(d3 - (double)this.y, 2.0) + Math.pow(d4 - (double)this.z, 2.0);
    }

    public static enum a {
        NOT_COLLECTED,
        UNKNOWN,
        COLLECTED;

    }
}

