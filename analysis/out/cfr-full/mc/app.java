/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class app
extends aoh {
    private static final alz a = afi.s.Q().a(aig.b, aio.a.e);
    private static final alz b = afi.u.Q().a(aif.Q, aio.a.e).a(ahs.b, false);

    public app(boolean bl2) {
        super(bl2);
    }

    @Override
    public boolean b(adm adm22, Random random, cj cj2) {
        int n2;
        adm adm22;
        int cfr_renamed_6;
        int n3 = random.nextInt(3) + random.nextInt(3) + 5;
        boolean cfr_renamed_0 = true;
        if (cj2.o() < 1 || cj2.o() + n3 + 1 > 256) {
            return false;
        }
        for (cfr_renamed_1 = cj2.o(); cfr_renamed_1 <= cj2.o() + 1 + n3; ++cfr_renamed_1) {
            cfr_renamed_1 = 1;
            if (cfr_renamed_1 == cj2.o()) {
                cfr_renamed_1 = 0;
            }
            if (cfr_renamed_1 >= cj2.o() + 1 + n3 - 2) {
                cfr_renamed_1 = 2;
            }
            cj.a a2 = new cj.a();
            for (cfr_renamed_6 = cj2.n() - cfr_renamed_1; cfr_renamed_6 <= cj2.n() + cfr_renamed_1 && cfr_renamed_0; ++cfr_renamed_6) {
                for (cfr_renamed_7 = cj2.p() - cfr_renamed_1; cfr_renamed_7 <= cj2.p() + cfr_renamed_1 && cfr_renamed_0; ++cfr_renamed_7) {
                    if (cfr_renamed_1 >= 0 && cfr_renamed_1 < 256) {
                        if (this.a(adm22.p(a2.c(cfr_renamed_6, cfr_renamed_1, cfr_renamed_7)).c())) continue;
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
        cq cfr_renamed_4 = cq.c.a.a(random);
        int cfr_renamed_5 = n3 - random.nextInt(4) - 1;
        cfr_renamed_6 = 3 - random.nextInt(3);
        int cfr_renamed_7 = cj2.n();
        int cfr_renamed_8 = cj2.p();
        int cfr_renamed_9 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            n2 = cj2.o() + i2;
            if (i2 >= cfr_renamed_5 && cfr_renamed_6 > 0) {
                cfr_renamed_7 += cfr_renamed_4.g();
                cfr_renamed_8 += cfr_renamed_4.i();
                --cfr_renamed_6;
            }
            if ((cfr_renamed_1 = adm22.p(cfr_renamed_1 = new cj(cfr_renamed_7, n2, cfr_renamed_8)).c().t()) != arm.a && cfr_renamed_1 != arm.j) continue;
            this.b(adm22, cfr_renamed_1);
            cfr_renamed_9 = n2;
        }
        Object cfr_renamed_10 = new cj(cfr_renamed_7, cfr_renamed_9, cfr_renamed_8);
        for (n2 = -3; n2 <= 3; ++n2) {
            for (cfr_renamed_1 = -3; cfr_renamed_1 <= 3; ++cfr_renamed_1) {
                if (Math.abs(n2) == 3 && Math.abs(cfr_renamed_1) == 3) continue;
                this.c(adm22, ((cj)cfr_renamed_10).a(n2, 0, cfr_renamed_1));
            }
        }
        cfr_renamed_10 = ((cj)cfr_renamed_10).a();
        for (n2 = -1; n2 <= 1; ++n2) {
            for (cfr_renamed_1 = -1; cfr_renamed_1 <= 1; ++cfr_renamed_1) {
                this.c(adm22, ((cj)cfr_renamed_10).a(n2, 0, cfr_renamed_1));
            }
        }
        this.c(adm22, ((cj)cfr_renamed_10).g(2));
        this.c(adm22, ((cj)cfr_renamed_10).f(2));
        this.c(adm22, ((cj)cfr_renamed_10).e(2));
        this.c(adm22, ((cj)cfr_renamed_10).d(2));
        cfr_renamed_7 = cj2.n();
        cfr_renamed_8 = cj2.p();
        cfr_renamed_10 = cq.c.a.a(random);
        if (cfr_renamed_10 != cfr_renamed_4) {
            n2 = cfr_renamed_5 - random.nextInt(2) - 1;
            cfr_renamed_1 = 1 + random.nextInt(3);
            cfr_renamed_9 = 0;
            for (cfr_renamed_1 = n2; cfr_renamed_1 < n3 && cfr_renamed_1 > 0; ++cfr_renamed_1, --cfr_renamed_1) {
                if (cfr_renamed_1 < 1) continue;
                cfr_renamed_12 = cj2.o() + cfr_renamed_1;
                cj cj3 = new cj(cfr_renamed_7 += ((cq)cfr_renamed_10).g(), cfr_renamed_12, cfr_renamed_8 += ((cq)cfr_renamed_10).i());
                arm cfr_renamed_11 = adm22.p(cj3).c().t();
                if (cfr_renamed_11 != arm.a && cfr_renamed_11 != arm.j) continue;
                this.b(adm22, cj3);
                cfr_renamed_9 = cfr_renamed_12;
            }
            if (cfr_renamed_9 > 0) {
                cj cj4;
                int cfr_renamed_12;
                cj4 = new cj(cfr_renamed_7, cfr_renamed_9, cfr_renamed_8);
                for (cfr_renamed_12 = -2; cfr_renamed_12 <= 2; ++cfr_renamed_12) {
                    for (int i3 = -2; i3 <= 2; ++i3) {
                        if (Math.abs(cfr_renamed_12) == 2 && Math.abs(i3) == 2) continue;
                        this.c(adm22, cj4.a(cfr_renamed_12, 0, i3));
                    }
                }
                cj4 = cj4.a();
                for (cfr_renamed_12 = -1; cfr_renamed_12 <= 1; ++cfr_renamed_12) {
                    for (int i4 = -1; i4 <= 1; ++i4) {
                        this.c(adm22, cj4.a(cfr_renamed_12, 0, i4));
                    }
                }
            }
        }
        return true;
    }

    private void b(adm adm2, cj cj2) {
        this.a(adm2, cj2, a);
    }

    private void c(adm adm2, cj cj2) {
        arm arm2 = adm2.p(cj2).c().t();
        if (arm2 == arm.a || arm2 == arm.j) {
            this.a(adm2, cj2, b);
        }
    }
}

