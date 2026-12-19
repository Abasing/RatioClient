/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class apq
extends aot {
    private afh a;

    public apq(afh afh2) {
        this.a = afh2;
    }

    @Override
    public boolean b(adm adm2, Random random, cj cj2) {
        if (!adm2.d(cj2) || adm2.p(cj2.b()).c() != this.a) {
            return false;
        }
        int n2 = random.nextInt(32) + 6;
        cfr_renamed_1 = random.nextInt(4) + 1;
        cj.a cfr_renamed_0 = new cj.a();
        for (cfr_renamed_1 = cj2.n() - cfr_renamed_1; cfr_renamed_1 <= cj2.n() + cfr_renamed_1; ++cfr_renamed_1) {
            for (cfr_renamed_1 = cj2.p() - cfr_renamed_1; cfr_renamed_1 <= cj2.p() + cfr_renamed_1; ++cfr_renamed_1) {
                cfr_renamed_1 = cfr_renamed_1 - cj2.n();
                if (cfr_renamed_1 * cfr_renamed_1 + (cfr_renamed_1 = cfr_renamed_1 - cj2.p()) * cfr_renamed_1 > cfr_renamed_1 * cfr_renamed_1 + 1 || adm2.p(cfr_renamed_0.c(cfr_renamed_1, cj2.o() - 1, cfr_renamed_1)).c() == this.a) continue;
                return false;
            }
        }
        for (cfr_renamed_1 = cj2.o(); cfr_renamed_1 < cj2.o() + n2 && cfr_renamed_1 < 256; ++cfr_renamed_1) {
            for (cfr_renamed_1 = cj2.n() - cfr_renamed_1; cfr_renamed_1 <= cj2.n() + cfr_renamed_1; ++cfr_renamed_1) {
                for (cfr_renamed_1 = cj2.p() - cfr_renamed_1; cfr_renamed_1 <= cj2.p() + cfr_renamed_1; ++cfr_renamed_1) {
                    cfr_renamed_1 = cfr_renamed_1 - cj2.n();
                    if (cfr_renamed_1 * cfr_renamed_1 + (cfr_renamed_1 = cfr_renamed_1 - cj2.p()) * cfr_renamed_1 > cfr_renamed_1 * cfr_renamed_1 + 1) continue;
                    adm2.a(new cj(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1), afi.Z.Q(), 2);
                }
            }
        }
        uf cfr_renamed_2 = new uf(adm2);
        cfr_renamed_2.b((float)cj2.n() + 0.5f, cj2.o() + n2, (float)cj2.p() + 0.5f, random.nextFloat() * 360.0f, 0.0f);
        adm2.d(cfr_renamed_2);
        adm2.a(cj2.b(n2), afi.h.Q(), 2);
        return true;
    }
}

