/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class apk
extends aoh {
    private static final alz a = afi.r.Q().a(ail.b, aio.a.b);
    private static final alz b = afi.t.Q().a(aik.Q, aio.a.b).a(ahs.b, false);

    public apk() {
        super(false);
    }

    @Override
    public boolean b(adm adm22, Random random, cj cj2) {
        int n2;
        adm adm22;
        int n3 = random.nextInt(5) + 7;
        cfr_renamed_1 = n3 - random.nextInt(2) - 3;
        cfr_renamed_1 = n3 - cfr_renamed_1;
        cfr_renamed_1 = 1 + random.nextInt(cfr_renamed_1 + 1);
        boolean cfr_renamed_0 = true;
        if (cj2.o() < 1 || cj2.o() + n3 + 1 > 256) {
            return false;
        }
        for (cfr_renamed_1 = cj2.o(); cfr_renamed_1 <= cj2.o() + 1 + n3 && cfr_renamed_0; ++cfr_renamed_1) {
            cfr_renamed_4 = 1;
            cfr_renamed_4 = cfr_renamed_1 - cj2.o() < cfr_renamed_1 ? 0 : cfr_renamed_1;
            cj.a a2 = new cj.a();
            for (int i2 = cj2.n() - cfr_renamed_4; i2 <= cj2.n() + cfr_renamed_4 && cfr_renamed_0; ++i2) {
                for (cfr_renamed_1 = cj2.p() - cfr_renamed_4; cfr_renamed_1 <= cj2.p() + cfr_renamed_4 && cfr_renamed_0; ++cfr_renamed_1) {
                    if (cfr_renamed_1 >= 0 && cfr_renamed_1 < 256) {
                        if (this.a(adm22.p(a2.c(i2, cfr_renamed_1, cfr_renamed_1)).c())) continue;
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
        if (cfr_renamed_2 != afi.c && cfr_renamed_2 != afi.d || cj2.o() >= 256 - n3 - 1) {
            return false;
        }
        this.a(adm22, cj2.b());
        int cfr_renamed_4 = 0;
        for (n2 = cj2.o() + n3; n2 >= cj2.o() + cfr_renamed_1; --n2) {
            for (i2 = cj2.n() - cfr_renamed_4; i2 <= cj2.n() + cfr_renamed_4; ++i2) {
                cfr_renamed_1 = i2 - cj2.n();
                for (cfr_renamed_1 = cj2.p() - cfr_renamed_4; cfr_renamed_1 <= cj2.p() + cfr_renamed_4; ++cfr_renamed_1) {
                    cfr_renamed_1 = cfr_renamed_1 - cj2.p();
                    if (Math.abs(cfr_renamed_1) == cfr_renamed_4 && Math.abs(cfr_renamed_1) == cfr_renamed_4 && cfr_renamed_4 > 0 || adm22.p(cfr_renamed_1 = new cj(i2, n2, cfr_renamed_1)).c().o()) continue;
                    this.a(adm22, cfr_renamed_1, b);
                }
            }
            if (cfr_renamed_4 >= 1 && n2 == cj2.o() + cfr_renamed_1 + 1) {
                --cfr_renamed_4;
                continue;
            }
            if (cfr_renamed_4 >= cfr_renamed_1) continue;
            ++cfr_renamed_4;
        }
        for (n2 = 0; n2 < n3 - 1; ++n2) {
            afh afh2 = adm22.p(cj2.b(n2)).c();
            if (afh2.t() != arm.a && afh2.t() != arm.j) continue;
            this.a(adm22, cj2.b(n2), a);
        }
        return true;
    }
}

