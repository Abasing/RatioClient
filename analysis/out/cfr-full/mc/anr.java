/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class anr
extends any {
    private float[] d = new float[1024];

    protected void a(long l2, int n2, int n3, ans ans2, double d2, double d3, double d4, float f2, float f3, float f4, int n4, int n5, double d5) {
        int n6;
        Random random = new Random(l2);
        double cfr_renamed_0 = n2 * 16 + 8;
        double cfr_renamed_2 = n3 * 16 + 8;
        float cfr_renamed_4 = 0.0f;
        float cfr_renamed_5 = 0.0f;
        if (n5 <= 0) {
            n6 = this.a * 16 - 16;
            n5 = n6 - random.nextInt(n6 / 4);
        }
        n6 = 0;
        if (n4 == -1) {
            n4 = n5 / 2;
            n6 = 1;
        }
        float cfr_renamed_6 = 1.0f;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 256; ++cfr_renamed_1) {
            if (cfr_renamed_1 == 0 || random.nextInt(3) == 0) {
                cfr_renamed_6 = 1.0f + random.nextFloat() * random.nextFloat() * 1.0f;
            }
            this.d[cfr_renamed_1] = cfr_renamed_6 * cfr_renamed_6;
        }
        while (n4 < n5) {
            double d6 = 1.5 + (double)(ns.a((float)n4 * (float)Math.PI / (float)n5) * f2 * 1.0f);
            cfr_renamed_1 = d6 * d5;
            d6 *= (double)random.nextFloat() * 0.25 + 0.75;
            cfr_renamed_1 *= (double)random.nextFloat() * 0.25 + 0.75;
            float cfr_renamed_7 = ns.b(f4);
            float cfr_renamed_8 = ns.a(f4);
            d2 += (double)(ns.b(f3) * cfr_renamed_7);
            d3 += (double)cfr_renamed_8;
            d4 += (double)(ns.a(f3) * cfr_renamed_7);
            f4 *= 0.7f;
            f4 += cfr_renamed_5 * 0.05f;
            f3 += cfr_renamed_4 * 0.05f;
            cfr_renamed_5 *= 0.8f;
            cfr_renamed_4 *= 0.5f;
            cfr_renamed_5 += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 2.0f;
            cfr_renamed_4 += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 4.0f;
            if (n6 != 0 || random.nextInt(4) != 0) {
                cfr_renamed_1 = d2 - cfr_renamed_0;
                cfr_renamed_1 = d4 - cfr_renamed_2;
                cfr_renamed_1 = n5 - n4;
                cfr_renamed_1 = f2 + 2.0f + 16.0f;
                if (cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 - cfr_renamed_1 * cfr_renamed_1 > cfr_renamed_1 * cfr_renamed_1) {
                    return;
                }
                if (!(d2 < cfr_renamed_0 - 16.0 - d6 * 2.0 || d4 < cfr_renamed_2 - 16.0 - d6 * 2.0 || d2 > cfr_renamed_0 + 16.0 + d6 * 2.0 || d4 > cfr_renamed_2 + 16.0 + d6 * 2.0)) {
                    int n7 = ns.c(d2 - d6) - n2 * 16 - 1;
                    cfr_renamed_1 = ns.c(d2 + d6) - n2 * 16 + 1;
                    cfr_renamed_1 = ns.c(d3 - cfr_renamed_1) - 1;
                    cfr_renamed_1 = ns.c(d3 + cfr_renamed_1) + 1;
                    cfr_renamed_1 = ns.c(d4 - d6) - n3 * 16 - 1;
                    cfr_renamed_1 = ns.c(d4 + d6) - n3 * 16 + 1;
                    if (n7 < 0) {
                        n7 = 0;
                    }
                    if (cfr_renamed_1 > 16) {
                        cfr_renamed_1 = 16;
                    }
                    if (cfr_renamed_1 < 1) {
                        cfr_renamed_1 = 1;
                    }
                    if (cfr_renamed_1 > 248) {
                        cfr_renamed_1 = 248;
                    }
                    if (cfr_renamed_1 < 0) {
                        cfr_renamed_1 = 0;
                    }
                    if (cfr_renamed_1 > 16) {
                        cfr_renamed_1 = 16;
                    }
                    boolean cfr_renamed_9 = false;
                    for (cfr_renamed_1 = n7; !cfr_renamed_9 && cfr_renamed_1 < cfr_renamed_1; ++cfr_renamed_1) {
                        for (i2 = cfr_renamed_1; !cfr_renamed_9 && i2 < cfr_renamed_1; ++i2) {
                            for (cfr_renamed_10 = cfr_renamed_1 + 1; !cfr_renamed_9 && cfr_renamed_10 >= cfr_renamed_1 - 1; --cfr_renamed_10) {
                                if (cfr_renamed_10 < 0 || cfr_renamed_10 >= 256) continue;
                                alz alz2 = ans2.a(cfr_renamed_1, cfr_renamed_10, i2);
                                if (alz2.c() == afi.i || alz2.c() == afi.j) {
                                    cfr_renamed_9 = true;
                                }
                                if (cfr_renamed_10 == cfr_renamed_1 - 1 || cfr_renamed_1 == n7 || cfr_renamed_1 == cfr_renamed_1 - 1 || i2 == cfr_renamed_1 || i2 == cfr_renamed_1 - 1) continue;
                                int cfr_renamed_10 = cfr_renamed_1;
                            }
                        }
                    }
                    if (!cfr_renamed_9) {
                        cj.a a2 = new cj.a();
                        for (int i2 = n7; i2 < cfr_renamed_1; ++i2) {
                            double d7 = ((double)(i2 + n2 * 16) + 0.5 - d2) / d6;
                            for (int i3 = cfr_renamed_1; i3 < cfr_renamed_1; ++i3) {
                                double d8 = ((double)(i3 + n3 * 16) + 0.5 - d4) / d6;
                                boolean cfr_renamed_11 = false;
                                if (!(d7 * d7 + d8 * d8 < 1.0)) continue;
                                for (int i4 = cfr_renamed_1; i4 > cfr_renamed_1; --i4) {
                                    double d9 = ((double)(i4 - 1) + 0.5 - d3) / cfr_renamed_1;
                                    if (!((d7 * d7 + d8 * d8) * (double)this.d[i4 - 1] + d9 * d9 / 6.0 < 1.0)) continue;
                                    alz cfr_renamed_12 = ans2.a(i2, i4, i3);
                                    if (cfr_renamed_12.c() == afi.c) {
                                        cfr_renamed_11 = true;
                                    }
                                    if (cfr_renamed_12.c() != afi.b && cfr_renamed_12.c() != afi.d && cfr_renamed_12.c() != afi.c) continue;
                                    if (i4 - 1 < 10) {
                                        ans2.a(i2, i4, i3, afi.k.Q());
                                        continue;
                                    }
                                    ans2.a(i2, i4, i3, afi.a.Q());
                                    if (!cfr_renamed_11 || ans2.a(i2, i4 - 1, i3).c() != afi.d) continue;
                                    a2.c(i2 + n2 * 16, 0, i3 + n3 * 16);
                                    ans2.a(i2, i4 - 1, i3, this.c.b((cj)a2).ak);
                                }
                            }
                        }
                        if (n6 != 0) break;
                    }
                }
            }
            ++n4;
        }
    }

    @Override
    protected void a(adm adm2, int n2, int n3, int n4, int n5, ans ans2) {
        if (this.b.nextInt(50) != 0) {
            return;
        }
        double d2 = n2 * 16 + this.b.nextInt(16);
        cfr_renamed_1 = this.b.nextInt(this.b.nextInt(40) + 8) + 20;
        cfr_renamed_1 = n3 * 16 + this.b.nextInt(16);
        int cfr_renamed_0 = 1;
        for (int i2 = 0; i2 < cfr_renamed_0; ++i2) {
            float f2 = this.b.nextFloat() * (float)Math.PI * 2.0f;
            cfr_renamed_1 = (this.b.nextFloat() - 0.5f) * 2.0f / 8.0f;
            cfr_renamed_1 = (this.b.nextFloat() * 2.0f + this.b.nextFloat()) * 2.0f;
            this.a(this.b.nextLong(), n4, n5, ans2, d2, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, f2, cfr_renamed_1, 0, 0, 3.0);
        }
    }
}

