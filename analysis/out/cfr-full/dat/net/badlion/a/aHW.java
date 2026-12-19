/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.ahA;
import net.badlion.a.ahL;
import net.badlion.a.ahx;
import net.badlion.a.ahy;

public class ahw
extends ahA {
    public ahw() {
        super(3);
    }

    @Override
    protected void a(double[][] dArray, double[] dArray2, double[] dArray3, int n2, ahx ahx2) {
        double d2;
        int n3 = 0;
        if (ahx2 != null) {
            dArray3[0] = ahx2.getValue();
            d2 = dArray2[0];
            dArray[n3][0] = 3.0 * d2 * d2;
            dArray[n3][1] = 2.0 * d2;
            dArray[n3][2] = 1.0;
            dArray[n3][n2 * 4] = ahx2.aBr();
            dArray[++n3][0] = 6.0 * d2;
            dArray[n3][1] = 2.0;
            dArray[n3][n2 * 4] = ahx2.aBs();
            ++n3;
        } else {
            dArray[n3][0] = 6.0 * dArray2[0];
            dArray[n3][1] = 2.0;
            dArray[++n3][(n2 - 1) * 4] = 6.0 * dArray2[dArray2.length - 1];
            dArray[n3][(n2 - 1) * 4 + 1] = 2.0;
            ++n3;
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            d2 = dArray2[i2];
            dArray[n3][i2 * 4] = d2 * d2 * d2;
            dArray[n3][i2 * 4 + 1] = d2 * d2;
            dArray[n3][i2 * 4 + 2] = d2;
            dArray[n3][i2 * 4 + 3] = 1.0;
            dArray[n3][n2 * 4] = dArray3[i2];
            d2 = dArray2[i2 + 1];
            dArray[++n3][i2 * 4] = d2 * d2 * d2;
            dArray[n3][i2 * 4 + 1] = d2 * d2;
            dArray[n3][i2 * 4 + 2] = d2;
            dArray[n3][i2 * 4 + 3] = 1.0;
            dArray[n3][n2 * 4] = dArray3[i2 + 1];
            ++n3;
            if (i2 < n2 - 1) {
                d2 = dArray2[i2 + 1];
                double d3 = 3.0 * d2 * d2;
                dArray[n3][i2 * 4 + 4] = d3;
                dArray[n3][i2 * 4] = -d3;
                double d4 = 2.0 * d2;
                dArray[n3][i2 * 4 + 5] = d4;
                dArray[n3][i2 * 4 + 1] = -d4;
                dArray[n3][i2 * 4 + 6] = 1.0;
                dArray[n3][i2 * 4 + 2] = -1.0;
                ++n3;
            }
            if (i2 >= n2 - 1) continue;
            d2 = dArray2[i2 + 1];
            double d5 = 6.0 * d2;
            dArray[n3][i2 * 4 + 4] = d5;
            dArray[n3][i2 * 4] = -d5;
            dArray[n3][i2 * 4 + 5] = 2.0;
            dArray[n3][i2 * 4 + 1] = -2.0;
            ++n3;
        }
    }

    @Override
    public ahy aBq() {
        ahw ahw2 = new ahw();
        for (ahL ahL2 : this.aBn()) {
            ahw2.f(ahL2);
        }
        return ahw2;
    }

    public boolean equals(Object object) {
        return object instanceof ahw && this.c((ahy)object);
    }
}

