/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class aov
extends apv {
    private final alz a;
    private final alz b;

    public aov(alz alz2, alz alz3) {
        super(false);
        this.b = alz2;
        this.a = alz3;
    }

    @Override
    public boolean b(adm adm2, Random random, cj cj22) {
        while (((cfr_renamed_1 = adm2.p(cj22).c()).t() == arm.a || cfr_renamed_1.t() == arm.j) && cj22.o() > 0) {
            cj22 = cj22.b();
        }
        afh afh2 = adm2.p(cj22).c();
        if (afh2 == afi.d || afh2 == afi.c) {
            cj cj22 = cj22.a();
            this.a(adm2, cj22, this.b);
            for (int i2 = cj22.o(); i2 <= cj22.o() + 2; ++i2) {
                cfr_renamed_1 = i2 - cj22.o();
                cfr_renamed_1 = 2 - cfr_renamed_1;
                for (cfr_renamed_1 = cj22.n() - cfr_renamed_1; cfr_renamed_1 <= cj22.n() + cfr_renamed_1; ++cfr_renamed_1) {
                    cfr_renamed_1 = cfr_renamed_1 - cj22.n();
                    for (cfr_renamed_1 = cj22.p() - cfr_renamed_1; cfr_renamed_1 <= cj22.p() + cfr_renamed_1; ++cfr_renamed_1) {
                        cfr_renamed_1 = cfr_renamed_1 - cj22.p();
                        if (Math.abs(cfr_renamed_1) == cfr_renamed_1 && Math.abs(cfr_renamed_1) == cfr_renamed_1 && random.nextInt(2) == 0 || adm2.p(cfr_renamed_1 = new cj(cfr_renamed_1, i2, cfr_renamed_1)).c().o()) continue;
                        this.a(adm2, cfr_renamed_1, this.a);
                    }
                }
            }
        }
        return true;
    }
}

