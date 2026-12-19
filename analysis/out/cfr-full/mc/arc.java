/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class arc
extends arh {
    private arb[] a;
    private int b;

    public arc(Random random, int n2) {
        this.b = n2;
        this.a = new arb[n2];
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
            this.a[cfr_renamed_1] = new arb(random);
        }
    }

    public double[] a(double[] dArray2, int n2, int n3, int n4, int n5, int n6, int n7, double d2, double d3, double d4) {
        if (dArray2 == null) {
            double[] dArray2 = new double[n5 * n6 * n7];
        } else {
            for (int i2 = 0; i2 < dArray2.length; ++i2) {
                dArray2[i2] = 0.0;
            }
        }
        double d5 = 1.0;
        for (int i3 = 0; i3 < this.b; ++i3) {
            double d6 = (double)n2 * d5 * d2;
            cfr_renamed_1 = (double)n3 * d5 * d3;
            cfr_renamed_1 = (double)n4 * d5 * d4;
            long cfr_renamed_0 = ns.d(d6);
            long cfr_renamed_2 = ns.d(cfr_renamed_1);
            d6 -= (double)cfr_renamed_0;
            cfr_renamed_1 -= (double)cfr_renamed_2;
            this.a[i3].a(dArray2, d6 += (double)(cfr_renamed_0 %= 0x1000000L), cfr_renamed_1, cfr_renamed_1 += (double)(cfr_renamed_2 %= 0x1000000L), n5, n6, n7, d2 * d5, d3 * d5, d4 * d5, d5);
            d5 /= 2.0;
        }
        return dArray2;
    }

    public double[] a(double[] dArray, int n2, int n3, int n4, int n5, double d2, double d3, double d4) {
        return this.a(dArray, n2, 10, n3, n4, 1, n5, d2, 1.0, d3);
    }
}

