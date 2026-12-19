/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class anz
extends any {
    protected void a(long l2, int n2, int n3, ans ans2, double d2, double d3, double d4) {
        this.a(l2, n2, n3, ans2, d2, d3, d4, 1.0f + this.b.nextFloat() * 6.0f, 0.0f, 0.0f, -1, -1, 0.5);
    }

    protected void a(long l2, int n2, int n3, ans ans2, double d2, double d3, double d4, float f2, float f3, float cfr_renamed_18, int n42, int n5, double d5) {
        int n6;
        cfr_renamed_1 = n2 * 16 + 8;
        cfr_renamed_1 = n3 * 16 + 8;
        float f4 = 0.0f;
        cfr_renamed_1 = 0.0f;
        Random cfr_renamed_0 = new Random(l2);
        if (n5 <= 0) {
            n6 = this.a * 16 - 16;
            n5 = n6 - cfr_renamed_0.nextInt(n6 / 4);
        }
        n6 = 0;
        if (n42 == -1) {
            n42 = n5 / 2;
            n6 = 1;
        }
        cfr_renamed_1 = cfr_renamed_0.nextInt(n5 / 2) + n5 / 4;
        boolean bl2 = cfr_renamed_1 = cfr_renamed_0.nextInt(6) == 0;
        while (n42 < n5) {
            int n42;
            double d6 = 1.5 + (double)(ns.a((float)n42 * (float)Math.PI / (float)n5) * f2 * 1.0f);
            cfr_renamed_1 = d6 * d5;
            float cfr_renamed_2 = ns.b(cfr_renamed_18);
            float cfr_renamed_4 = ns.a(cfr_renamed_18);
            d2 += (double)(ns.b(f3) * cfr_renamed_2);
            d3 += (double)cfr_renamed_4;
            d4 += (double)(ns.a(f3) * cfr_renamed_2);
            float cfr_renamed_18 = cfr_renamed_1 ? (cfr_renamed_18 *= 0.92f) : (cfr_renamed_18 *= 0.7f);
            cfr_renamed_18 += cfr_renamed_1 * 0.1f;
            f3 += f4 * 0.1f;
            cfr_renamed_1 *= 0.9f;
            f4 *= 0.75f;
            cfr_renamed_1 += (cfr_renamed_0.nextFloat() - cfr_renamed_0.nextFloat()) * cfr_renamed_0.nextFloat() * 2.0f;
            f4 += (cfr_renamed_0.nextFloat() - cfr_renamed_0.nextFloat()) * cfr_renamed_0.nextFloat() * 4.0f;
            if (n6 == 0 && n42 == cfr_renamed_1 && f2 > 1.0f) {
                this.a(cfr_renamed_0.nextLong(), n2, n3, ans2, d2, d3, d4, cfr_renamed_0.nextFloat() * 0.5f + 0.5f, f3 - 1.5707964f, cfr_renamed_18 / 3.0f, n42, n5, 1.0);
                this.a(cfr_renamed_0.nextLong(), n2, n3, ans2, d2, d3, d4, cfr_renamed_0.nextFloat() * 0.5f + 0.5f, f3 + 1.5707964f, cfr_renamed_18 / 3.0f, n42, n5, 1.0);
                return;
            }
            if (n6 != 0 || cfr_renamed_0.nextInt(4) != 0) {
                cfr_renamed_1 = d2 - cfr_renamed_1;
                cfr_renamed_1 = d4 - cfr_renamed_1;
                cfr_renamed_1 = n5 - n42;
                cfr_renamed_1 = f2 + 2.0f + 16.0f;
                if (cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 - cfr_renamed_1 * cfr_renamed_1 > cfr_renamed_1 * cfr_renamed_1) {
                    return;
                }
                if (!(d2 < cfr_renamed_1 - 16.0 - d6 * 2.0 || d4 < cfr_renamed_1 - 16.0 - d6 * 2.0 || d2 > cfr_renamed_1 + 16.0 + d6 * 2.0 || d4 > cfr_renamed_1 + 16.0 + d6 * 2.0)) {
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
                    if (cfr_renamed_1 > 120) {
                        cfr_renamed_1 = 120;
                    }
                    if (cfr_renamed_1 < 0) {
                        cfr_renamed_1 = 0;
                    }
                    if (cfr_renamed_1 > 16) {
                        cfr_renamed_1 = 16;
                    }
                    boolean cfr_renamed_6 = false;
                    for (i2 = n7; !cfr_renamed_6 && i2 < cfr_renamed_1; ++i2) {
                        for (cfr_renamed_1 = cfr_renamed_1; !cfr_renamed_6 && cfr_renamed_1 < cfr_renamed_1; ++cfr_renamed_1) {
                            for (cfr_renamed_7 = cfr_renamed_1 + 1; !cfr_renamed_6 && cfr_renamed_7 >= cfr_renamed_1 - 1; --cfr_renamed_7) {
                                if (cfr_renamed_7 < 0 || cfr_renamed_7 >= 128) continue;
                                alz alz2 = ans2.a(i2, cfr_renamed_7, cfr_renamed_1);
                                if (alz2.c() == afi.k || alz2.c() == afi.l) {
                                    cfr_renamed_6 = true;
                                }
                                if (cfr_renamed_7 == cfr_renamed_1 - 1 || i2 == n7 || i2 == cfr_renamed_1 - 1 || cfr_renamed_1 == cfr_renamed_1 || cfr_renamed_1 == cfr_renamed_1 - 1) continue;
                                int cfr_renamed_7 = cfr_renamed_1;
                            }
                        }
                    }
                    if (!cfr_renamed_6) {
                        for (int i2 = n7; i2 < cfr_renamed_1; ++i2) {
                            double d7 = ((double)(i2 + n2 * 16) + 0.5 - d2) / d6;
                            for (int i3 = cfr_renamed_1; i3 < cfr_renamed_1; ++i3) {
                                double d8 = ((double)(i3 + n3 * 16) + 0.5 - d4) / d6;
                                for (int i4 = cfr_renamed_1; i4 > cfr_renamed_1; --i4) {
                                    double d9 = ((double)(i4 - 1) + 0.5 - d3) / cfr_renamed_1;
                                    if (!(d9 > -0.7) || !(d7 * d7 + d9 * d9 + d8 * d8 < 1.0) || (cfr_renamed_1 = ans2.a(i2, i4, i3)).c() != afi.aV && cfr_renamed_1.c() != afi.d && cfr_renamed_1.c() != afi.c) continue;
                                    ans2.a(i2, i4, i3, afi.a.Q());
                                }
                            }
                        }
                        if (n6 != 0) break;
                    }
                }
            }
            ++n42;
        }
    }

    @Override
    protected void a(adm adm2, int n2, int n3, int n4, int n5, ans ans2) {
        int n6 = this.b.nextInt(this.b.nextInt(this.b.nextInt(10) + 1) + 1);
        if (this.b.nextInt(5) != 0) {
            n6 = 0;
        }
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n6; ++cfr_renamed_1) {
            double d2 = n2 * 16 + this.b.nextInt(16);
            cfr_renamed_1 = this.b.nextInt(128);
            cfr_renamed_1 = n3 * 16 + this.b.nextInt(16);
            int cfr_renamed_0 = 1;
            if (this.b.nextInt(4) == 0) {
                this.a(this.b.nextLong(), n4, n5, ans2, d2, cfr_renamed_1, cfr_renamed_1);
                cfr_renamed_0 += this.b.nextInt(4);
            }
            for (int i2 = 0; i2 < cfr_renamed_0; ++i2) {
                float f2 = this.b.nextFloat() * (float)Math.PI * 2.0f;
                cfr_renamed_1 = (this.b.nextFloat() - 0.5f) * 2.0f / 8.0f;
                cfr_renamed_1 = this.b.nextFloat() * 2.0f + this.b.nextFloat();
                this.a(this.b.nextLong(), n4, n5, ans2, d2, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1 * 2.0f, f2, cfr_renamed_1, 0, 0, 0.5);
            }
        }
    }
}

