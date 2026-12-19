/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class aoj
extends aoh {
    private static final alz a = afi.r.Q().a(ail.b, aio.a.c);
    private static final alz b = afi.t.Q().a(aik.Q, aio.a.c).a(aik.b, false);
    private boolean c;

    public aoj(boolean bl2, boolean bl3) {
        super(bl2);
        this.c = bl3;
    }

    @Override
    public boolean b(adm adm22, Random random, cj cj2) {
        int n2;
        adm adm22;
        int n3 = random.nextInt(3) + 5;
        if (this.c) {
            n3 += random.nextInt(7);
        }
        boolean cfr_renamed_0 = true;
        if (cj2.o() < 1 || cj2.o() + n3 + 1 > 256) {
            return false;
        }
        for (cfr_renamed_1 = cj2.o(); cfr_renamed_1 <= cj2.o() + 1 + n3; ++cfr_renamed_1) {
            n2 = 1;
            if (cfr_renamed_1 == cj2.o()) {
                n2 = 0;
            }
            if (cfr_renamed_1 >= cj2.o() + 1 + n3 - 2) {
                n2 = 2;
            }
            cj.a a2 = new cj.a();
            for (int i2 = cj2.n() - n2; i2 <= cj2.n() + n2 && cfr_renamed_0; ++i2) {
                for (cfr_renamed_1 = cj2.p() - n2; cfr_renamed_1 <= cj2.p() + n2 && cfr_renamed_0; ++cfr_renamed_1) {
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
        if (cfr_renamed_2 != afi.c && cfr_renamed_2 != afi.d && cfr_renamed_2 != afi.ak || cj2.o() >= 256 - n3 - 1) {
            return false;
        }
        this.a(adm22, cj2.b());
        for (n2 = cj2.o() - 3 + n3; n2 <= cj2.o() + n3; ++n2) {
            cfr_renamed_1 = n2 - (cj2.o() + n3);
            i2 = 1 - cfr_renamed_1 / 2;
            for (cfr_renamed_1 = cj2.n() - i2; cfr_renamed_1 <= cj2.n() + i2; ++cfr_renamed_1) {
                cfr_renamed_1 = cfr_renamed_1 - cj2.n();
                for (cfr_renamed_1 = cj2.p() - i2; cfr_renamed_1 <= cj2.p() + i2; ++cfr_renamed_1) {
                    cfr_renamed_1 = cfr_renamed_1 - cj2.p();
                    if (Math.abs(cfr_renamed_1) == i2 && Math.abs(cfr_renamed_1) == i2 && (random.nextInt(2) == 0 || cfr_renamed_1 == 0) || (cfr_renamed_1 = adm22.p(cfr_renamed_1 = new cj(cfr_renamed_1, n2, cfr_renamed_1)).c()).t() != arm.a && cfr_renamed_1.t() != arm.j) continue;
                    this.a(adm22, cfr_renamed_1, b);
                }
            }
        }
        for (n2 = 0; n2 < n3; ++n2) {
            afh afh2 = adm22.p(cj2.b(n2)).c();
            if (afh2.t() != arm.a && afh2.t() != arm.j) continue;
            this.a(adm22, cj2.b(n2), a);
        }
        return true;
    }
}

