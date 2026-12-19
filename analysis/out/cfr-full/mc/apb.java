/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class apb
extends aot {
    @Override
    public boolean b(adm adm2, Random random, cj cj22) {
        int cfr_renamed_0;
        int n2;
        while (adm2.d(cj22) && cj22.o() > 2) {
            cj22 = cj22.b();
        }
        if (adm2.p(cj22).c() != afi.aJ) {
            return false;
        }
        cj22 = cj22.b(random.nextInt(4));
        int n3 = random.nextInt(4) + 7;
        cfr_renamed_1 = n3 / 4 + random.nextInt(2);
        if (cfr_renamed_1 > 1 && random.nextInt(60) == 0) {
            cj cj22 = cj22.b(10 + random.nextInt(30));
        }
        for (n2 = 0; n2 < n3; ++n2) {
            float f2 = (1.0f - (float)n2 / (float)n3) * (float)cfr_renamed_1;
            cfr_renamed_0 = ns.f(f2);
            for (int i2 = -cfr_renamed_0; i2 <= cfr_renamed_0; ++i2) {
                float f3 = (float)ns.a(i2) - 0.25f;
                for (int i3 = -cfr_renamed_0; i3 <= cfr_renamed_0; ++i3) {
                    float f4 = (float)ns.a(i3) - 0.25f;
                    if ((i2 != 0 || i3 != 0) && f3 * f3 + f4 * f4 > f2 * f2 || (i2 == -cfr_renamed_0 || i2 == cfr_renamed_0 || i3 == -cfr_renamed_0 || i3 == cfr_renamed_0) && random.nextFloat() > 0.75f) continue;
                    afh cfr_renamed_2 = adm2.p(cj22.a(i2, n2, i3)).c();
                    if (cfr_renamed_2.t() == arm.a || cfr_renamed_2 == afi.d || cfr_renamed_2 == afi.aJ || cfr_renamed_2 == afi.aI) {
                        this.a(adm2, cj22.a(i2, n2, i3), afi.cB.Q());
                    }
                    if (n2 == 0 || cfr_renamed_0 <= 1 || (cfr_renamed_2 = adm2.p(cj22.a(i2, -n2, i3)).c()).t() != arm.a && cfr_renamed_2 != afi.d && cfr_renamed_2 != afi.aJ && cfr_renamed_2 != afi.aI) continue;
                    this.a(adm2, cj22.a(i2, -n2, i3), afi.cB.Q());
                }
            }
        }
        n2 = cfr_renamed_1 - 1;
        if (n2 < 0) {
            n2 = 0;
        } else if (n2 > 1) {
            n2 = 1;
        }
        for (cfr_renamed_1 = -n2; cfr_renamed_1 <= n2; ++cfr_renamed_1) {
            for (cfr_renamed_0 = -n2; cfr_renamed_0 <= n2; ++cfr_renamed_0) {
                cj cj3 = cj22.a(cfr_renamed_1, -1, cfr_renamed_0);
                int cfr_renamed_4 = 50;
                if (Math.abs(cfr_renamed_1) == 1 && Math.abs(cfr_renamed_0) == 1) {
                    cfr_renamed_4 = random.nextInt(5);
                }
                while (cj3.o() > 50 && ((cfr_renamed_1 = adm2.p(cj3).c()).t() == arm.a || cfr_renamed_1 == afi.d || cfr_renamed_1 == afi.aJ || cfr_renamed_1 == afi.aI || cfr_renamed_1 == afi.cB)) {
                    this.a(adm2, cj3, afi.cB.Q());
                    cj3 = cj3.b();
                    if (--cfr_renamed_4 > 0) continue;
                    cj3 = cj3.c(random.nextInt(5) + 1);
                    cfr_renamed_4 = random.nextInt(5);
                }
            }
        }
        return true;
    }
}

