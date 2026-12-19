/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class apc
extends aot {
    private afh a;

    public apc(afh afh2) {
        this.a = afh2;
    }

    @Override
    public boolean b(adm adm2, Random random, cj cj2) {
        Object object;
        int n2;
        cj2 = cj2.a(-8, 0, -8);
        while (cj2.o() > 5 && adm2.d(cj2)) {
            cj2 = cj2.b();
        }
        if (cj2.o() <= 4) {
            return false;
        }
        cj2 = cj2.c(4);
        boolean[] blArray = new boolean[2048];
        int cfr_renamed_0 = random.nextInt(4) + 4;
        for (n2 = 0; n2 < cfr_renamed_0; ++n2) {
            double d2 = random.nextDouble() * 6.0 + 3.0;
            cfr_renamed_1 = random.nextDouble() * 4.0 + 2.0;
            cfr_renamed_1 = random.nextDouble() * 6.0 + 3.0;
            cfr_renamed_1 = random.nextDouble() * (16.0 - d2 - 2.0) + 1.0 + d2 / 2.0;
            cfr_renamed_1 = random.nextDouble() * (8.0 - cfr_renamed_1 - 4.0) + 2.0 + cfr_renamed_1 / 2.0;
            cfr_renamed_1 = random.nextDouble() * (16.0 - cfr_renamed_1 - 2.0) + 1.0 + cfr_renamed_1 / 2.0;
            for (int i2 = 1; i2 < 15; ++i2) {
                for (cfr_renamed_1 = 1; cfr_renamed_1 < 15; ++cfr_renamed_1) {
                    for (cfr_renamed_1 = 1; cfr_renamed_1 < 7; ++cfr_renamed_1) {
                        double d3 = ((double)i2 - cfr_renamed_1) / (d2 / 2.0);
                        cfr_renamed_1 = ((double)cfr_renamed_1 - cfr_renamed_1) / (cfr_renamed_1 / 2.0);
                        cfr_renamed_1 = ((double)cfr_renamed_1 - cfr_renamed_1) / (cfr_renamed_1 / 2.0);
                        cfr_renamed_1 = d3 * d3 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1;
                        if (!(cfr_renamed_1 < 1.0)) continue;
                        blArray[(i2 * 16 + cfr_renamed_1) * 8 + cfr_renamed_1] = true;
                    }
                }
            }
        }
        for (n2 = 0; n2 < 16; ++n2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 16; ++cfr_renamed_1) {
                for (cfr_renamed_1 = 0; cfr_renamed_1 < 8; ++cfr_renamed_1) {
                    boolean bl2 = cfr_renamed_1 = !blArray[(n2 * 16 + cfr_renamed_1) * 8 + cfr_renamed_1] && (n2 < 15 && blArray[((n2 + 1) * 16 + cfr_renamed_1) * 8 + cfr_renamed_1] || n2 > 0 && blArray[((n2 - 1) * 16 + cfr_renamed_1) * 8 + cfr_renamed_1] || cfr_renamed_1 < 15 && blArray[(n2 * 16 + (cfr_renamed_1 + 1)) * 8 + cfr_renamed_1] || cfr_renamed_1 > 0 && blArray[(n2 * 16 + (cfr_renamed_1 - 1)) * 8 + cfr_renamed_1] || cfr_renamed_1 < 7 && blArray[(n2 * 16 + cfr_renamed_1) * 8 + (cfr_renamed_1 + 1)] || cfr_renamed_1 > 0 && blArray[(n2 * 16 + cfr_renamed_1) * 8 + (cfr_renamed_1 - 1)]);
                    if (!cfr_renamed_1) continue;
                    object = adm2.p(cj2.a(n2, cfr_renamed_1, cfr_renamed_1)).c().t();
                    if (cfr_renamed_1 >= 4 && ((arm)object).d()) {
                        return false;
                    }
                    if (cfr_renamed_1 >= 4 || ((arm)object).a() || adm2.p(cj2.a(n2, cfr_renamed_1, cfr_renamed_1)).c() == this.a) continue;
                    return false;
                }
            }
        }
        for (n2 = 0; n2 < 16; ++n2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 16; ++cfr_renamed_1) {
                for (cfr_renamed_1 = 0; cfr_renamed_1 < 8; ++cfr_renamed_1) {
                    if (!blArray[(n2 * 16 + cfr_renamed_1) * 8 + cfr_renamed_1]) continue;
                    adm2.a(cj2.a(n2, cfr_renamed_1, cfr_renamed_1), cfr_renamed_1 >= 4 ? afi.a.Q() : this.a.Q(), 2);
                }
            }
        }
        for (n2 = 0; n2 < 16; ++n2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 16; ++cfr_renamed_1) {
                for (cfr_renamed_1 = 4; cfr_renamed_1 < 8; ++cfr_renamed_1) {
                    if (!blArray[(n2 * 16 + cfr_renamed_1) * 8 + cfr_renamed_1] || adm2.p(cfr_renamed_1 = cj2.a(n2, cfr_renamed_1 - 1, cfr_renamed_1)).c() != afi.d || adm2.b(ads.a, cj2.a(n2, cfr_renamed_1, cfr_renamed_1)) <= 0) continue;
                    object = adm2.b(cfr_renamed_1);
                    if (((ady)object).ak.c() == afi.bw) {
                        adm2.a(cfr_renamed_1, afi.bw.Q(), 2);
                        continue;
                    }
                    adm2.a(cfr_renamed_1, afi.c.Q(), 2);
                }
            }
        }
        if (this.a.t() == arm.i) {
            for (n2 = 0; n2 < 16; ++n2) {
                for (cfr_renamed_1 = 0; cfr_renamed_1 < 16; ++cfr_renamed_1) {
                    for (cfr_renamed_1 = 0; cfr_renamed_1 < 8; ++cfr_renamed_1) {
                        boolean bl3 = cfr_renamed_1 = !blArray[(n2 * 16 + cfr_renamed_1) * 8 + cfr_renamed_1] && (n2 < 15 && blArray[((n2 + 1) * 16 + cfr_renamed_1) * 8 + cfr_renamed_1] || n2 > 0 && blArray[((n2 - 1) * 16 + cfr_renamed_1) * 8 + cfr_renamed_1] || cfr_renamed_1 < 15 && blArray[(n2 * 16 + (cfr_renamed_1 + 1)) * 8 + cfr_renamed_1] || cfr_renamed_1 > 0 && blArray[(n2 * 16 + (cfr_renamed_1 - 1)) * 8 + cfr_renamed_1] || cfr_renamed_1 < 7 && blArray[(n2 * 16 + cfr_renamed_1) * 8 + (cfr_renamed_1 + 1)] || cfr_renamed_1 > 0 && blArray[(n2 * 16 + cfr_renamed_1) * 8 + (cfr_renamed_1 - 1)]);
                        if (!cfr_renamed_1 || cfr_renamed_1 >= 4 && random.nextInt(2) == 0 || !adm2.p(cj2.a(n2, cfr_renamed_1, cfr_renamed_1)).c().t().a()) continue;
                        adm2.a(cj2.a(n2, cfr_renamed_1, cfr_renamed_1), afi.b.Q(), 2);
                    }
                }
            }
        }
        if (this.a.t() == arm.h) {
            for (n2 = 0; n2 < 16; ++n2) {
                for (cfr_renamed_1 = 0; cfr_renamed_1 < 16; ++cfr_renamed_1) {
                    cfr_renamed_1 = 4;
                    if (!adm2.v(cj2.a(n2, cfr_renamed_1, cfr_renamed_1))) continue;
                    adm2.a(cj2.a(n2, cfr_renamed_1, cfr_renamed_1), afi.aI.Q(), 2);
                }
            }
        }
        return true;
    }
}

