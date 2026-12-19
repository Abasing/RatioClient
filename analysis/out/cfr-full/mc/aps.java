/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class aps
extends aoh {
    private static final alz a = afi.r.Q().a(ail.b, aio.a.b);
    private static final alz b = afi.t.Q().a(aik.Q, aio.a.b).a(ahs.b, false);

    public aps(boolean bl2) {
        super(bl2);
    }

    @Override
    public boolean b(adm adm22, Random random2, cj cj2) {
        Random random2;
        int cfr_renamed_7;
        adm adm22;
        int cfr_renamed_6;
        int n2 = random2.nextInt(4) + 6;
        cfr_renamed_1 = 1 + random2.nextInt(2);
        cfr_renamed_1 = n2 - cfr_renamed_1;
        cfr_renamed_1 = 2 + random2.nextInt(2);
        boolean cfr_renamed_0 = true;
        if (cj2.o() < 1 || cj2.o() + n2 + 1 > 256) {
            return false;
        }
        for (cfr_renamed_1 = cj2.o(); cfr_renamed_1 <= cj2.o() + 1 + n2 && cfr_renamed_0; ++cfr_renamed_1) {
            cfr_renamed_4 = 1;
            cfr_renamed_4 = cfr_renamed_1 - cj2.o() < cfr_renamed_1 ? 0 : cfr_renamed_1;
            cj.a a2 = new cj.a();
            for (cfr_renamed_6 = cj2.n() - cfr_renamed_4; cfr_renamed_6 <= cj2.n() + cfr_renamed_4 && cfr_renamed_0; ++cfr_renamed_6) {
                for (cfr_renamed_7 = cj2.p() - cfr_renamed_4; cfr_renamed_7 <= cj2.p() + cfr_renamed_4 && cfr_renamed_0; ++cfr_renamed_7) {
                    if (cfr_renamed_1 >= 0 && cfr_renamed_1 < 256) {
                        afh afh2 = adm22.p(a2.c(cfr_renamed_6, cfr_renamed_1, cfr_renamed_7)).c();
                        if (afh2.t() == arm.a || afh2.t() == arm.j) continue;
                        cfr_renamed_0 = false;
                        continue;
                    }
                    cfr_renamed_0 = false;
                }
            }
        }
        if (!cfr_renamed_0) {
            return false;
        }
        afh cfr_renamed_2 = adm22.p(cj2.b()).c();
        if (cfr_renamed_2 != afi.c && cfr_renamed_2 != afi.d && cfr_renamed_2 != afi.ak || cj2.o() >= 256 - n2 - 1) {
            return false;
        }
        this.a(adm22, cj2.b());
        int cfr_renamed_4 = random2.nextInt(2);
        int cfr_renamed_5 = 1;
        cfr_renamed_6 = 0;
        for (cfr_renamed_7 = 0; cfr_renamed_7 <= cfr_renamed_1; ++cfr_renamed_7) {
            cfr_renamed_1 = cj2.o() + n2 - cfr_renamed_7;
            for (cfr_renamed_1 = cj2.n() - cfr_renamed_4; cfr_renamed_1 <= cj2.n() + cfr_renamed_4; ++cfr_renamed_1) {
                cfr_renamed_1 = cfr_renamed_1 - cj2.n();
                for (cfr_renamed_1 = cj2.p() - cfr_renamed_4; cfr_renamed_1 <= cj2.p() + cfr_renamed_4; ++cfr_renamed_1) {
                    cfr_renamed_1 = cfr_renamed_1 - cj2.p();
                    if (Math.abs(cfr_renamed_1) == cfr_renamed_4 && Math.abs(cfr_renamed_1) == cfr_renamed_4 && cfr_renamed_4 > 0 || adm22.p(cfr_renamed_1 = new cj(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1)).c().o()) continue;
                    this.a(adm22, cfr_renamed_1, b);
                }
            }
            if (cfr_renamed_4 >= cfr_renamed_5) {
                cfr_renamed_4 = cfr_renamed_6;
                cfr_renamed_6 = 1;
                if (++cfr_renamed_5 <= cfr_renamed_1) continue;
                cfr_renamed_5 = cfr_renamed_1;
                continue;
            }
            ++cfr_renamed_4;
        }
        cfr_renamed_7 = random2.nextInt(3);
        for (int i2 = 0; i2 < n2 - cfr_renamed_7; ++i2) {
            afh afh3 = adm22.p(cj2.b(i2)).c();
            if (afh3.t() != arm.a && afh3.t() != arm.j) continue;
            this.a(adm22, cj2.b(i2), a);
        }
        return true;
    }
}

