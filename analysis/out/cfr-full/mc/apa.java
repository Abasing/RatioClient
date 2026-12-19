/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class apa
extends aot {
    private afh a = afi.cB;
    private int b;

    public apa(int n2) {
        this.b = n2;
    }

    @Override
    public boolean b(adm adm2, Random random, cj cj2) {
        while (adm2.d(cj2) && cj2.o() > 2) {
            cj2 = cj2.b();
        }
        if (adm2.p(cj2).c() != afi.aJ) {
            return false;
        }
        int n2 = random.nextInt(this.b - 2) + 2;
        cfr_renamed_1 = 1;
        for (cfr_renamed_1 = cj2.n() - n2; cfr_renamed_1 <= cj2.n() + n2; ++cfr_renamed_1) {
            for (cfr_renamed_1 = cj2.p() - n2; cfr_renamed_1 <= cj2.p() + n2; ++cfr_renamed_1) {
                cfr_renamed_1 = cfr_renamed_1 - cj2.n();
                if (cfr_renamed_1 * cfr_renamed_1 + (cfr_renamed_1 = cfr_renamed_1 - cj2.p()) * cfr_renamed_1 > n2 * n2) continue;
                for (cfr_renamed_1 = cj2.o() - cfr_renamed_1; cfr_renamed_1 <= cj2.o() + cfr_renamed_1; ++cfr_renamed_1) {
                    cj cj3 = new cj(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
                    afh cfr_renamed_0 = adm2.p(cj3).c();
                    if (cfr_renamed_0 != afi.d && cfr_renamed_0 != afi.aJ && cfr_renamed_0 != afi.aI) continue;
                    adm2.a(cj3, this.a.Q(), 2);
                }
            }
        }
        return true;
    }
}

