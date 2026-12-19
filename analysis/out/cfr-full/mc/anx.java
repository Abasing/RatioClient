/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 */
import com.google.common.base.Objects;
import java.util.Random;

public class anx
extends any {
    protected void a(long l2, int n2, int n3, ans ans2, double d2, double d3, double d4) {
        this.a(l2, n2, n3, ans2, d2, d3, d4, 1.0f + this.b.nextFloat() * 6.0f, 0.0f, 0.0f, -1, -1, 0.5);
    }

    protected void a(long l2, int n2, int n3, ans ans2, double d2, double d3, double d4, float f2, float f3, float cfr_renamed_18, int n4, int n5, double d5) {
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
        if (n4 == -1) {
            n4 = n5 / 2;
            n6 = 1;
        }
        cfr_renamed_1 = cfr_renamed_0.nextInt(n5 / 2) + n5 / 4;
        boolean bl2 = cfr_renamed_1 = cfr_renamed_0.nextInt(6) == 0;
        while (n4 < n5) {
            double d6 = 1.5 + (double)(ns.a((float)n4 * (float)Math.PI / (float)n5) * f2 * 1.0f);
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
            if (n6 == 0 && n4 == cfr_renamed_1 && f2 > 1.0f && n5 > 0) {
                this.a(cfr_renamed_0.nextLong(), n2, n3, ans2, d2, d3, d4, cfr_renamed_0.nextFloat() * 0.5f + 0.5f, f3 - 1.5707964f, cfr_renamed_18 / 3.0f, n4, n5, 1.0);
                this.a(cfr_renamed_0.nextLong(), n2, n3, ans2, d2, d3, d4, cfr_renamed_0.nextFloat() * 0.5f + 0.5f, f3 + 1.5707964f, cfr_renamed_18 / 3.0f, n4, n5, 1.0);
                return;
            }
            if (n6 != 0 || cfr_renamed_0.nextInt(4) != 0) {
                cfr_renamed_1 = d2 - cfr_renamed_1;
                cfr_renamed_1 = d4 - cfr_renamed_1;
                cfr_renamed_1 = n5 - n4;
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
                    if (cfr_renamed_1 > 248) {
                        cfr_renamed_1 = 248;
                    }
                    if (cfr_renamed_1 < 0) {
                        cfr_renamed_1 = 0;
                    }
                    if (cfr_renamed_1 > 16) {
                        cfr_renamed_1 = 16;
                    }
                    boolean cfr_renamed_6 = false;
                    for (cfr_renamed_1 = n7; !cfr_renamed_6 && cfr_renamed_1 < cfr_renamed_1; ++cfr_renamed_1) {
                        for (i2 = cfr_renamed_1; !cfr_renamed_6 && i2 < cfr_renamed_1; ++i2) {
                            for (cfr_renamed_7 = cfr_renamed_1 + 1; !cfr_renamed_6 && cfr_renamed_7 >= cfr_renamed_1 - 1; --cfr_renamed_7) {
                                if (cfr_renamed_7 < 0 || cfr_renamed_7 >= 256) continue;
                                alz alz2 = ans2.a(cfr_renamed_1, cfr_renamed_7, i2);
                                if (alz2.c() == afi.i || alz2.c() == afi.j) {
                                    cfr_renamed_6 = true;
                                }
                                if (cfr_renamed_7 == cfr_renamed_1 - 1 || cfr_renamed_1 == n7 || cfr_renamed_1 == cfr_renamed_1 - 1 || i2 == cfr_renamed_1 || i2 == cfr_renamed_1 - 1) continue;
                                int cfr_renamed_7 = cfr_renamed_1;
                            }
                        }
                    }
                    if (!cfr_renamed_6) {
                        cj.a a2 = new cj.a();
                        for (int i2 = n7; i2 < cfr_renamed_1; ++i2) {
                            double d7 = ((double)(i2 + n2 * 16) + 0.5 - d2) / d6;
                            for (int i3 = cfr_renamed_1; i3 < cfr_renamed_1; ++i3) {
                                double d8 = ((double)(i3 + n3 * 16) + 0.5 - d4) / d6;
                                boolean cfr_renamed_8 = false;
                                if (!(d7 * d7 + d8 * d8 < 1.0)) continue;
                                for (int i4 = cfr_renamed_1; i4 > cfr_renamed_1; --i4) {
                                    double d9 = ((double)(i4 - 1) + 0.5 - d3) / cfr_renamed_1;
                                    if (!(d9 > -0.7) || !(d7 * d7 + d9 * d9 + d8 * d8 < 1.0)) continue;
                                    alz cfr_renamed_9 = ans2.a(i2, i4, i3);
                                    alz cfr_renamed_10 = (alz)Objects.firstNonNull((Object)ans2.a(i2, i4 + 1, i3), (Object)afi.a.Q());
                                    if (cfr_renamed_9.c() == afi.c || cfr_renamed_9.c() == afi.bw) {
                                        cfr_renamed_8 = true;
                                    }
                                    if (!this.a(cfr_renamed_9, cfr_renamed_10)) continue;
                                    if (i4 - 1 < 10) {
                                        ans2.a(i2, i4, i3, afi.l.Q());
                                        continue;
                                    }
                                    ans2.a(i2, i4, i3, afi.a.Q());
                                    if (cfr_renamed_10.c() == afi.m) {
                                        ans2.a(i2, i4 + 1, i3, cfr_renamed_10.b(ajh.a) == ajh.a.b ? afi.cM.Q() : afi.A.Q());
                                    }
                                    if (!cfr_renamed_8 || ans2.a(i2, i4 - 1, i3).c() != afi.d) continue;
                                    a2.c(i2 + n2 * 16, 0, i3 + n3 * 16);
                                    ans2.a(i2, i4 - 1, i3, this.c.b((cj)a2).ak.c().Q());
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

    protected boolean a(alz alz2, alz alz3) {
        if (alz2.c() == afi.b) {
            return true;
        }
        if (alz2.c() == afi.d) {
            return true;
        }
        if (alz2.c() == afi.c) {
            return true;
        }
        if (alz2.c() == afi.cz) {
            return true;
        }
        if (alz2.c() == afi.cu) {
            return true;
        }
        if (alz2.c() == afi.A) {
            return true;
        }
        if (alz2.c() == afi.cM) {
            return true;
        }
        if (alz2.c() == afi.bw) {
            return true;
        }
        if (alz2.c() == afi.aH) {
            return true;
        }
        return (alz2.c() == afi.m || alz2.c() == afi.n) && alz3.c().t() != arm.h;
    }

    @Override
    protected void a(adm adm2, int n2, int n3, int n4, int n5, ans ans2) {
        int n6 = this.b.nextInt(this.b.nextInt(this.b.nextInt(15) + 1) + 1);
        if (this.b.nextInt(7) != 0) {
            n6 = 0;
        }
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n6; ++cfr_renamed_1) {
            double d2 = n2 * 16 + this.b.nextInt(16);
            cfr_renamed_1 = this.b.nextInt(this.b.nextInt(120) + 8);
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
                if (this.b.nextInt(10) == 0) {
                    cfr_renamed_1 *= this.b.nextFloat() * this.b.nextFloat() * 3.0f + 1.0f;
                }
                this.a(this.b.nextLong(), n4, n5, ans2, d2, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, f2, cfr_renamed_1, 0, 0, 1.0);
            }
        }
    }
}

