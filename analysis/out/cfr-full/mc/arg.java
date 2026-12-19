/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class arg {
    private static int[][] e = new int[][]{{1, 1, 0}, {-1, 1, 0}, {1, -1, 0}, {-1, -1, 0}, {1, 0, 1}, {-1, 0, 1}, {1, 0, -1}, {-1, 0, -1}, {0, 1, 1}, {0, -1, 1}, {0, 1, -1}, {0, -1, -1}};
    public static final double a = Math.sqrt(3.0);
    private int[] f = new int[512];
    public double b;
    public double c;
    public double d;
    private static final double g = 0.5 * (a - 1.0);
    private static final double h = (3.0 - a) / 6.0;

    public arg() {
        this(new Random());
    }

    public arg(Random random) {
        int n2;
        this.b = random.nextDouble() * 256.0;
        this.c = random.nextDouble() * 256.0;
        this.d = random.nextDouble() * 256.0;
        for (n2 = 0; n2 < 256; ++n2) {
            this.f[n2] = n2;
        }
        for (n2 = 0; n2 < 256; ++n2) {
            cfr_renamed_1 = random.nextInt(256 - n2) + n2;
            cfr_renamed_1 = this.f[n2];
            this.f[n2] = this.f[cfr_renamed_1];
            this.f[cfr_renamed_1] = cfr_renamed_1;
            this.f[n2 + 256] = this.f[n2];
        }
    }

    private static int a(double d2) {
        return d2 > 0.0 ? (int)d2 : (int)d2 - 1;
    }

    private static double a(int[] nArray, double d2, double d3) {
        return (double)nArray[0] * d2 + (double)nArray[1] * d3;
    }

    public double a(double d2, double d3) {
        double cfr_renamed_9;
        cfr_renamed_1 = 0.5 * (a - 1.0);
        cfr_renamed_1 = (d2 + d3) * cfr_renamed_1;
        int n2 = arg.a(d2 + cfr_renamed_1);
        double cfr_renamed_0 = (double)n2 - (cfr_renamed_1 = (double)(n2 + (cfr_renamed_1 = arg.a(d3 + cfr_renamed_1))) * (cfr_renamed_1 = (3.0 - a) / 6.0));
        double cfr_renamed_2 = d2 - cfr_renamed_0;
        if (cfr_renamed_2 > (cfr_renamed_1 = d3 - (cfr_renamed_1 = (double)cfr_renamed_1 - cfr_renamed_1))) {
            cfr_renamed_1 = 1;
            cfr_renamed_1 = 0;
        } else {
            cfr_renamed_1 = 0;
            cfr_renamed_1 = 1;
        }
        double cfr_renamed_4 = cfr_renamed_2 - (double)cfr_renamed_1 + cfr_renamed_1;
        double cfr_renamed_5 = cfr_renamed_1 - (double)cfr_renamed_1 + cfr_renamed_1;
        double cfr_renamed_6 = cfr_renamed_2 - 1.0 + 2.0 * cfr_renamed_1;
        double cfr_renamed_7 = cfr_renamed_1 - 1.0 + 2.0 * cfr_renamed_1;
        cfr_renamed_1 = n2 & 0xFF;
        cfr_renamed_1 = cfr_renamed_1 & 0xFF;
        n3 = this.f[cfr_renamed_1 + this.f[cfr_renamed_1]] % 12;
        cfr_renamed_1 = this.f[cfr_renamed_1 + cfr_renamed_1 + this.f[cfr_renamed_1 + cfr_renamed_1]] % 12;
        cfr_renamed_1 = this.f[cfr_renamed_1 + 1 + this.f[cfr_renamed_1 + 1]] % 12;
        double cfr_renamed_8 = 0.5 - cfr_renamed_2 * cfr_renamed_2 - cfr_renamed_1 * cfr_renamed_1;
        if (cfr_renamed_8 < 0.0) {
            cfr_renamed_9 = 0.0;
        } else {
            int n3;
            cfr_renamed_8 *= cfr_renamed_8;
            cfr_renamed_9 = cfr_renamed_8 * cfr_renamed_8 * arg.a(e[n3], cfr_renamed_2, cfr_renamed_1);
        }
        double d4 = 0.5 - cfr_renamed_4 * cfr_renamed_4 - cfr_renamed_5 * cfr_renamed_5;
        if (d4 < 0.0) {
            cfr_renamed_1 = 0.0;
        } else {
            d4 *= d4;
            cfr_renamed_1 = d4 * d4 * arg.a(e[cfr_renamed_1], cfr_renamed_4, cfr_renamed_5);
        }
        cfr_renamed_1 = 0.5 - cfr_renamed_6 * cfr_renamed_6 - cfr_renamed_7 * cfr_renamed_7;
        if (cfr_renamed_1 < 0.0) {
            cfr_renamed_1 = 0.0;
        } else {
            cfr_renamed_1 *= cfr_renamed_1;
            cfr_renamed_1 = cfr_renamed_1 * cfr_renamed_1 * arg.a(e[cfr_renamed_1], cfr_renamed_6, cfr_renamed_7);
        }
        return 70.0 * (cfr_renamed_9 + cfr_renamed_1 + cfr_renamed_1);
    }

    public void a(double[] dArray, double d2, double d3, int n2, int n3, double d4, double d5, double d6) {
        int n4 = 0;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n3; ++cfr_renamed_1) {
            double d7 = (d3 + (double)cfr_renamed_1) * d5 + this.c;
            for (int i2 = 0; i2 < n2; ++i2) {
                double d8;
                int n5;
                double d9 = (d2 + (double)i2) * d4 + this.b;
                cfr_renamed_1 = (d9 + d7) * g;
                int cfr_renamed_0 = arg.a(d9 + cfr_renamed_1);
                cfr_renamed_1 = (double)cfr_renamed_0 - (cfr_renamed_1 = (double)(cfr_renamed_0 + (cfr_renamed_1 = arg.a(d7 + cfr_renamed_1))) * h);
                d8 = d9 - cfr_renamed_1;
                if (d8 > (cfr_renamed_1 = d7 - (cfr_renamed_1 = (double)cfr_renamed_1 - cfr_renamed_1))) {
                    n5 = 1;
                    cfr_renamed_1 = 0;
                } else {
                    n5 = 0;
                    cfr_renamed_1 = 1;
                }
                cfr_renamed_1 = d8 - (double)n5 + h;
                cfr_renamed_1 = cfr_renamed_1 - (double)cfr_renamed_1 + h;
                cfr_renamed_1 = d8 - 1.0 + 2.0 * h;
                cfr_renamed_1 = cfr_renamed_1 - 1.0 + 2.0 * h;
                int cfr_renamed_2 = cfr_renamed_0 & 0xFF;
                int cfr_renamed_4 = cfr_renamed_1 & 0xFF;
                int cfr_renamed_5 = this.f[cfr_renamed_2 + this.f[cfr_renamed_4]] % 12;
                int cfr_renamed_6 = this.f[cfr_renamed_2 + n5 + this.f[cfr_renamed_4 + cfr_renamed_1]] % 12;
                int cfr_renamed_7 = this.f[cfr_renamed_2 + 1 + this.f[cfr_renamed_4 + 1]] % 12;
                cfr_renamed_1 = 0.5 - d8 * d8 - cfr_renamed_1 * cfr_renamed_1;
                if (cfr_renamed_1 < 0.0) {
                    cfr_renamed_1 = 0.0;
                } else {
                    cfr_renamed_1 *= cfr_renamed_1;
                    cfr_renamed_1 = cfr_renamed_1 * cfr_renamed_1 * arg.a(e[cfr_renamed_5], d8, cfr_renamed_1);
                }
                cfr_renamed_1 = 0.5 - cfr_renamed_1 * cfr_renamed_1 - cfr_renamed_1 * cfr_renamed_1;
                if (cfr_renamed_1 < 0.0) {
                    cfr_renamed_1 = 0.0;
                } else {
                    cfr_renamed_1 *= cfr_renamed_1;
                    cfr_renamed_1 = cfr_renamed_1 * cfr_renamed_1 * arg.a(e[cfr_renamed_6], cfr_renamed_1, cfr_renamed_1);
                }
                cfr_renamed_1 = 0.5 - cfr_renamed_1 * cfr_renamed_1 - cfr_renamed_1 * cfr_renamed_1;
                if (cfr_renamed_1 < 0.0) {
                    cfr_renamed_1 = 0.0;
                } else {
                    cfr_renamed_1 *= cfr_renamed_1;
                    cfr_renamed_1 = cfr_renamed_1 * cfr_renamed_1 * arg.a(e[cfr_renamed_7], cfr_renamed_1, cfr_renamed_1);
                }
                int n6 = n4++;
                dArray[n6] = dArray[n6] + 70.0 * (cfr_renamed_1 + cfr_renamed_1 + cfr_renamed_1) * d6;
            }
        }
    }
}

