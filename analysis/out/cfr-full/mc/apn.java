/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class apn
extends aoh {
    private static final alz a = afi.s.Q().a(aig.b, aio.a.f);
    private static final alz b = afi.u.Q().a(aif.Q, aio.a.f).a(ahs.b, false);

    public apn(boolean bl2) {
        super(bl2);
    }

    @Override
    public boolean b(adm adm2, Random random, cj cj2) {
        int n2 = random.nextInt(3) + random.nextInt(2) + 6;
        cfr_renamed_1 = cj2.n();
        cfr_renamed_1 = cj2.o();
        cfr_renamed_1 = cj2.p();
        if (cfr_renamed_1 < 1 || cfr_renamed_1 + n2 + 1 >= 256) {
            return false;
        }
        cj cfr_renamed_0 = cj2.b();
        afh cfr_renamed_2 = adm2.p(cfr_renamed_0).c();
        if (cfr_renamed_2 != afi.c && cfr_renamed_2 != afi.d) {
            return false;
        }
        if (!this.a(adm2, cj2, n2)) {
            return false;
        }
        this.a(adm2, cfr_renamed_0);
        this.a(adm2, cfr_renamed_0.f());
        this.a(adm2, cfr_renamed_0.d());
        this.a(adm2, cfr_renamed_0.d().f());
        cq cfr_renamed_4 = cq.c.a.a(random);
        cfr_renamed_1 = n2 - random.nextInt(4);
        cfr_renamed_1 = 2 - random.nextInt(3);
        cfr_renamed_1 = cfr_renamed_1;
        cfr_renamed_1 = cfr_renamed_1;
        cfr_renamed_1 = cfr_renamed_1 + n2 - 1;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
            if (cfr_renamed_1 >= cfr_renamed_1 && cfr_renamed_1 > 0) {
                cfr_renamed_1 += cfr_renamed_4.g();
                cfr_renamed_1 += cfr_renamed_4.i();
                --cfr_renamed_1;
            }
            if ((cfr_renamed_1 = adm2.p(cfr_renamed_1 = new cj(cfr_renamed_1, cfr_renamed_1 = cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1)).c().t()) != arm.a && cfr_renamed_1 != arm.j) continue;
            this.b(adm2, cfr_renamed_1);
            this.b(adm2, cfr_renamed_1.f());
            this.b(adm2, cfr_renamed_1.d());
            this.b(adm2, cfr_renamed_1.f().d());
        }
        for (cfr_renamed_1 = -2; cfr_renamed_1 <= 0; ++cfr_renamed_1) {
            for (cfr_renamed_1 = -2; cfr_renamed_1 <= 0; ++cfr_renamed_1) {
                cfr_renamed_1 = -1;
                this.a(adm2, cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1);
                this.a(adm2, 1 + cfr_renamed_1 - cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1);
                this.a(adm2, cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1, 1 + cfr_renamed_1 - cfr_renamed_1);
                this.a(adm2, 1 + cfr_renamed_1 - cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1, 1 + cfr_renamed_1 - cfr_renamed_1);
                if (cfr_renamed_1 <= -2 && cfr_renamed_1 <= -1 || cfr_renamed_1 == -1 && cfr_renamed_1 == -2) continue;
                cfr_renamed_1 = 1;
                this.a(adm2, cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1);
                this.a(adm2, 1 + cfr_renamed_1 - cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1);
                this.a(adm2, cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1, 1 + cfr_renamed_1 - cfr_renamed_1);
                this.a(adm2, 1 + cfr_renamed_1 - cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1, 1 + cfr_renamed_1 - cfr_renamed_1);
            }
        }
        if (random.nextBoolean()) {
            this.a(adm2, cfr_renamed_1, cfr_renamed_1 + 2, cfr_renamed_1);
            this.a(adm2, cfr_renamed_1 + 1, cfr_renamed_1 + 2, cfr_renamed_1);
            this.a(adm2, cfr_renamed_1 + 1, cfr_renamed_1 + 2, cfr_renamed_1 + 1);
            this.a(adm2, cfr_renamed_1, cfr_renamed_1 + 2, cfr_renamed_1 + 1);
        }
        for (cfr_renamed_1 = -3; cfr_renamed_1 <= 4; ++cfr_renamed_1) {
            for (cfr_renamed_1 = -3; cfr_renamed_1 <= 4; ++cfr_renamed_1) {
                if (cfr_renamed_1 == -3 && cfr_renamed_1 == -3 || cfr_renamed_1 == -3 && cfr_renamed_1 == 4 || cfr_renamed_1 == 4 && cfr_renamed_1 == -3 || cfr_renamed_1 == 4 && cfr_renamed_1 == 4 || Math.abs(cfr_renamed_1) >= 3 && Math.abs(cfr_renamed_1) >= 3) continue;
                this.a(adm2, cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1);
            }
        }
        for (cfr_renamed_1 = -1; cfr_renamed_1 <= 2; ++cfr_renamed_1) {
            for (cfr_renamed_1 = -1; cfr_renamed_1 <= 2; ++cfr_renamed_1) {
                if (cfr_renamed_1 >= 0 && cfr_renamed_1 <= 1 && cfr_renamed_1 >= 0 && cfr_renamed_1 <= 1 || random.nextInt(3) > 0) continue;
                cfr_renamed_1 = random.nextInt(3) + 2;
                for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_1; ++cfr_renamed_1) {
                    this.b(adm2, new cj(cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1 - cfr_renamed_1 - 1, cfr_renamed_1 + cfr_renamed_1));
                }
                for (cfr_renamed_1 = -1; cfr_renamed_1 <= 1; ++cfr_renamed_1) {
                    for (cfr_renamed_1 = -1; cfr_renamed_1 <= 1; ++cfr_renamed_1) {
                        this.a(adm2, cfr_renamed_1 + cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1 + cfr_renamed_1);
                    }
                }
                for (cfr_renamed_1 = -2; cfr_renamed_1 <= 2; ++cfr_renamed_1) {
                    for (cfr_renamed_1 = -2; cfr_renamed_1 <= 2; ++cfr_renamed_1) {
                        if (Math.abs(cfr_renamed_1) == 2 && Math.abs(cfr_renamed_1) == 2) continue;
                        this.a(adm2, cfr_renamed_1 + cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1 - 1, cfr_renamed_1 + cfr_renamed_1 + cfr_renamed_1);
                    }
                }
            }
        }
        return true;
    }

    private boolean a(adm adm2, cj cj2, int n2) {
        cfr_renamed_1 = cj2.n();
        cfr_renamed_1 = cj2.o();
        cfr_renamed_1 = cj2.p();
        cj.a a2 = new cj.a();
        for (int i2 = 0; i2 <= n2 + 1; ++i2) {
            cfr_renamed_1 = 1;
            if (i2 == 0) {
                cfr_renamed_1 = 0;
            }
            if (i2 >= n2 - 1) {
                cfr_renamed_1 = 2;
            }
            for (cfr_renamed_1 = -cfr_renamed_1; cfr_renamed_1 <= cfr_renamed_1; ++cfr_renamed_1) {
                for (cfr_renamed_1 = -cfr_renamed_1; cfr_renamed_1 <= cfr_renamed_1; ++cfr_renamed_1) {
                    if (this.a(adm2.p(a2.c(cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1 + i2, cfr_renamed_1 + cfr_renamed_1)).c())) continue;
                    return false;
                }
            }
        }
        return true;
    }

    private void b(adm adm2, cj cj2) {
        if (this.a(adm2.p(cj2).c())) {
            this.a(adm2, cj2, a);
        }
    }

    private void a(adm adm2, int n2, int n3, int n4) {
        cj cj2 = new cj(n2, n3, n4);
        afh cfr_renamed_0 = adm2.p(cj2).c();
        if (cfr_renamed_0.t() == arm.a) {
            this.a(adm2, cj2, b);
        }
    }
}

