/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class bjk
extends biv<uv> {
    public bjk(biu biu2) {
        super(biu2);
    }

    @Override
    public void a(uv uv2, double d2, double d3, double d4, float f2, float f3) {
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        bfl.x();
        bfl.f();
        bfl.l();
        bfl.b(770, 1);
        double[] cfr_renamed_2 = new double[8];
        double[] cfr_renamed_4 = new double[8];
        double cfr_renamed_5 = 0.0;
        double cfr_renamed_6 = 0.0;
        Random cfr_renamed_7 = new Random(uv2.a);
        for (int i2 = 7; i2 >= 0; --i2) {
            cfr_renamed_2[i2] = cfr_renamed_5;
            cfr_renamed_4[i2] = cfr_renamed_6;
            cfr_renamed_5 += (double)(cfr_renamed_7.nextInt(11) - 5);
            cfr_renamed_6 += (double)(cfr_renamed_7.nextInt(11) - 5);
        }
        for (int i3 = 0; i3 < 4; ++i3) {
            Random random = new Random(uv2.a);
            for (int i4 = 0; i4 < 3; ++i4) {
                cfr_renamed_1 = 7;
                cfr_renamed_1 = 0;
                if (i4 > 0) {
                    cfr_renamed_1 = 7 - i4;
                }
                if (i4 > 0) {
                    cfr_renamed_1 = cfr_renamed_1 - 2;
                }
                double d5 = cfr_renamed_2[cfr_renamed_1] - cfr_renamed_5;
                cfr_renamed_1 = cfr_renamed_4[cfr_renamed_1] - cfr_renamed_6;
                for (int i5 = cfr_renamed_1; i5 >= cfr_renamed_1; --i5) {
                    double d6 = d5;
                    cfr_renamed_1 = cfr_renamed_1;
                    if (i4 == 0) {
                        d5 += (double)(random.nextInt(11) - 5);
                        cfr_renamed_1 += (double)(random.nextInt(11) - 5);
                    } else {
                        d5 += (double)(random.nextInt(31) - 15);
                        cfr_renamed_1 += (double)(random.nextInt(31) - 15);
                    }
                    cfr_renamed_0.a(5, bms.f);
                    float cfr_renamed_8 = 0.5f;
                    float cfr_renamed_9 = 0.45f;
                    float cfr_renamed_10 = 0.45f;
                    float cfr_renamed_11 = 0.5f;
                    cfr_renamed_1 = 0.1 + (double)i3 * 0.2;
                    if (i4 == 0) {
                        cfr_renamed_1 *= (double)i5 * 0.1 + 1.0;
                    }
                    cfr_renamed_1 = 0.1 + (double)i3 * 0.2;
                    if (i4 == 0) {
                        cfr_renamed_1 *= (double)(i5 - 1) * 0.1 + 1.0;
                    }
                    for (int i6 = 0; i6 < 5; ++i6) {
                        double d7 = d2 + 0.5 - cfr_renamed_1;
                        cfr_renamed_1 = d4 + 0.5 - cfr_renamed_1;
                        if (i6 == 1 || i6 == 2) {
                            d7 += cfr_renamed_1 * 2.0;
                        }
                        if (i6 == 2 || i6 == 3) {
                            cfr_renamed_1 += cfr_renamed_1 * 2.0;
                        }
                        cfr_renamed_1 = d2 + 0.5 - cfr_renamed_1;
                        cfr_renamed_1 = d4 + 0.5 - cfr_renamed_1;
                        if (i6 == 1 || i6 == 2) {
                            cfr_renamed_1 += cfr_renamed_1 * 2.0;
                        }
                        if (i6 == 2 || i6 == 3) {
                            cfr_renamed_1 += cfr_renamed_1 * 2.0;
                        }
                        cfr_renamed_0.b(cfr_renamed_1 + d5, d3 + (double)(i5 * 16), cfr_renamed_1 + cfr_renamed_1).a(0.45f, 0.45f, 0.5f, 0.3f).d();
                        cfr_renamed_0.b(d7 + d6, d3 + (double)((i5 + 1) * 16), cfr_renamed_1 + cfr_renamed_1).a(0.45f, 0.45f, 0.5f, 0.3f).d();
                    }
                    bfx2.b();
                }
            }
        }
        bfl.k();
        bfl.e();
        bfl.w();
    }

    @Override
    protected jy a(uv uv2) {
        return null;
    }
}

