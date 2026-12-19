/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class arb
extends arh {
    private int[] d = new int[512];
    public double a;
    public double b;
    public double c;
    private static final double[] e = new double[]{1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, -1.0, 0.0};
    private static final double[] f = new double[]{1.0, 1.0, -1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0};
    private static final double[] g = new double[]{0.0, 0.0, 0.0, 0.0, 1.0, 1.0, -1.0, -1.0, 1.0, 1.0, -1.0, -1.0, 0.0, 1.0, 0.0, -1.0};
    private static final double[] h = new double[]{1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, -1.0, 0.0};
    private static final double[] i = new double[]{0.0, 0.0, 0.0, 0.0, 1.0, 1.0, -1.0, -1.0, 1.0, 1.0, -1.0, -1.0, 0.0, 1.0, 0.0, -1.0};

    public arb() {
        this(new Random());
    }

    public arb(Random random) {
        int n2;
        this.a = random.nextDouble() * 256.0;
        this.b = random.nextDouble() * 256.0;
        this.c = random.nextDouble() * 256.0;
        for (n2 = 0; n2 < 256; ++n2) {
            this.d[n2] = n2;
        }
        for (n2 = 0; n2 < 256; ++n2) {
            cfr_renamed_1 = random.nextInt(256 - n2) + n2;
            cfr_renamed_1 = this.d[n2];
            this.d[n2] = this.d[cfr_renamed_1];
            this.d[cfr_renamed_1] = cfr_renamed_1;
            this.d[n2 + 256] = this.d[n2];
        }
    }

    public final double b(double d2, double d3, double d4) {
        return d3 + d2 * (d4 - d3);
    }

    public final double a(int n2, double d2, double d3) {
        int n3 = n2 & 0xF;
        return h[n3] * d2 + i[n3] * d3;
    }

    public final double a(int n2, double d2, double d3, double d4) {
        int n3 = n2 & 0xF;
        return e[n3] * d2 + f[n3] * d3 + g[n3] * d4;
    }

    public void a(double[] dArray, double d2, double d3, double d4, int n2, int n3, int n4, double d5, double d6, double d7, double d8) {
        if (n3 == 1) {
            int cfr_renamed_9 = 0;
            cfr_renamed_10 = 0;
            cfr_renamed_11 = 0;
            cfr_renamed_12 = 0;
            double cfr_renamed_0 = 0.0;
            double cfr_renamed_2 = 0.0;
            cfr_renamed_1 = 0;
            double cfr_renamed_4 = 1.0 / d8;
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
                double d9 = d2 + (double)cfr_renamed_1 * d5 + this.a;
                int cfr_renamed_5 = (int)d9;
                if (d9 < (double)cfr_renamed_5) {
                    --cfr_renamed_5;
                }
                int cfr_renamed_6 = cfr_renamed_5 & 0xFF;
                cfr_renamed_1 = (d9 -= (double)cfr_renamed_5) * d9 * d9 * (d9 * (d9 * 6.0 - 15.0) + 10.0);
                for (int i2 = 0; i2 < n4; ++i2) {
                    double d10 = d4 + (double)i2 * d7 + this.c;
                    int cfr_renamed_7 = (int)d10;
                    if (d10 < (double)cfr_renamed_7) {
                        --cfr_renamed_7;
                    }
                    int cfr_renamed_8 = cfr_renamed_7 & 0xFF;
                    cfr_renamed_1 = (d10 -= (double)cfr_renamed_7) * d10 * d10 * (d10 * (d10 * 6.0 - 15.0) + 10.0);
                    cfr_renamed_9 = this.d[cfr_renamed_6] + 0;
                    int cfr_renamed_10 = this.d[cfr_renamed_9] + cfr_renamed_8;
                    int cfr_renamed_11 = this.d[cfr_renamed_6 + 1] + 0;
                    int cfr_renamed_12 = this.d[cfr_renamed_11] + cfr_renamed_8;
                    cfr_renamed_0 = this.b(cfr_renamed_1, this.a(this.d[cfr_renamed_10], d9, d10), this.a(this.d[cfr_renamed_12], d9 - 1.0, 0.0, d10));
                    cfr_renamed_2 = this.b(cfr_renamed_1, this.a(this.d[cfr_renamed_10 + 1], d9, 0.0, d10 - 1.0), this.a(this.d[cfr_renamed_12 + 1], d9 - 1.0, 0.0, d10 - 1.0));
                    cfr_renamed_1 = this.b(cfr_renamed_1, cfr_renamed_0, cfr_renamed_2);
                    int n5 = cfr_renamed_1++;
                    dArray[n5] = dArray[n5] + cfr_renamed_1 * cfr_renamed_4;
                }
            }
            return;
        }
        int n6 = 0;
        double cfr_renamed_3 = 1.0 / d8;
        n7 = -1;
        cfr_renamed_1 = 0;
        cfr_renamed_1 = 0;
        cfr_renamed_1 = 0;
        cfr_renamed_1 = 0;
        cfr_renamed_1 = 0;
        cfr_renamed_1 = 0;
        double cfr_renamed_13 = 0.0;
        double cfr_renamed_14 = 0.0;
        double cfr_renamed_15 = 0.0;
        double cfr_renamed_21 = 0.0;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
            double d11 = d2 + (double)cfr_renamed_1 * d5 + this.a;
            int cfr_renamed_22 = (int)d11;
            if (d11 < (double)cfr_renamed_22) {
                --cfr_renamed_22;
            }
            int cfr_renamed_23 = cfr_renamed_22 & 0xFF;
            cfr_renamed_1 = (d11 -= (double)cfr_renamed_22) * d11 * d11 * (d11 * (d11 * 6.0 - 15.0) + 10.0);
            for (int i3 = 0; i3 < n4; ++i3) {
                double d12 = d4 + (double)i3 * d7 + this.c;
                int cfr_renamed_24 = (int)d12;
                if (d12 < (double)cfr_renamed_24) {
                    --cfr_renamed_24;
                }
                int cfr_renamed_25 = cfr_renamed_24 & 0xFF;
                cfr_renamed_1 = (d12 -= (double)cfr_renamed_24) * d12 * d12 * (d12 * (d12 * 6.0 - 15.0) + 10.0);
                for (int i4 = 0; i4 < n3; ++i4) {
                    double d13;
                    double d14 = d3 + (double)i4 * d6 + this.b;
                    int cfr_renamed_17 = (int)d14;
                    if (d14 < (double)cfr_renamed_17) {
                        --cfr_renamed_17;
                    }
                    int cfr_renamed_26 = cfr_renamed_17 & 0xFF;
                    d13 = (d14 -= (double)cfr_renamed_17) * d14 * d14 * (d14 * (d14 * 6.0 - 15.0) + 10.0);
                    if (i4 == 0 || cfr_renamed_26 != n7) {
                        int n7 = cfr_renamed_26;
                        cfr_renamed_1 = this.d[cfr_renamed_23] + cfr_renamed_26;
                        cfr_renamed_1 = this.d[cfr_renamed_1] + cfr_renamed_25;
                        cfr_renamed_1 = this.d[cfr_renamed_1 + 1] + cfr_renamed_25;
                        cfr_renamed_1 = this.d[cfr_renamed_23 + 1] + cfr_renamed_26;
                        cfr_renamed_1 = this.d[cfr_renamed_1] + cfr_renamed_25;
                        cfr_renamed_1 = this.d[cfr_renamed_1 + 1] + cfr_renamed_25;
                        cfr_renamed_13 = this.b(cfr_renamed_1, this.a(this.d[cfr_renamed_1], d11, d14, d12), this.a(this.d[cfr_renamed_1], d11 - 1.0, d14, d12));
                        cfr_renamed_14 = this.b(cfr_renamed_1, this.a(this.d[cfr_renamed_1], d11, d14 - 1.0, d12), this.a(this.d[cfr_renamed_1], d11 - 1.0, d14 - 1.0, d12));
                        cfr_renamed_15 = this.b(cfr_renamed_1, this.a(this.d[cfr_renamed_1 + 1], d11, d14, d12 - 1.0), this.a(this.d[cfr_renamed_1 + 1], d11 - 1.0, d14, d12 - 1.0));
                        cfr_renamed_21 = this.b(cfr_renamed_1, this.a(this.d[cfr_renamed_1 + 1], d11, d14 - 1.0, d12 - 1.0), this.a(this.d[cfr_renamed_1 + 1], d11 - 1.0, d14 - 1.0, d12 - 1.0));
                    }
                    cfr_renamed_1 = this.b(d13, cfr_renamed_13, cfr_renamed_14);
                    cfr_renamed_1 = this.b(d13, cfr_renamed_15, cfr_renamed_21);
                    cfr_renamed_1 = this.b(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
                    int n8 = n6++;
                    dArray[n8] = dArray[n8] + cfr_renamed_1 * cfr_renamed_3;
                }
            }
        }
    }
}

