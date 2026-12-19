/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class apv
extends aoh {
    private static final alz a = afi.r.Q().a(ail.b, aio.a.a);
    private static final alz b = afi.t.Q().a(aik.Q, aio.a.a).a(ahs.b, false);
    private final int c;
    private final boolean d;
    private final alz e;
    private final alz f;

    public apv(boolean bl2) {
        this(bl2, 4, a, b, false);
    }

    public apv(boolean bl2, int n2, alz alz2, alz alz3, boolean bl3) {
        super(bl2);
        this.c = n2;
        this.e = alz2;
        this.f = alz3;
        this.d = bl3;
    }

    @Override
    public boolean b(adm adm22, Random random, cj cj2) {
        adm adm22;
        int n2;
        int n3 = random.nextInt(3) + this.c;
        boolean cfr_renamed_0 = true;
        if (cj2.o() < 1 || cj2.o() + n3 + 1 > 256) {
            return false;
        }
        for (cfr_renamed_1 = cj2.o(); cfr_renamed_1 <= cj2.o() + 1 + n3; ++cfr_renamed_1) {
            cfr_renamed_4 = 1;
            if (cfr_renamed_1 == cj2.o()) {
                cfr_renamed_4 = 0;
            }
            if (cfr_renamed_1 >= cj2.o() + 1 + n3 - 2) {
                cfr_renamed_4 = 2;
            }
            cj.a a2 = new cj.a();
            for (n2 = cj2.n() - cfr_renamed_4; n2 <= cj2.n() + cfr_renamed_4 && cfr_renamed_0; ++n2) {
                for (cfr_renamed_1 = cj2.p() - cfr_renamed_4; cfr_renamed_1 <= cj2.p() + cfr_renamed_4 && cfr_renamed_0; ++cfr_renamed_1) {
                    if (cfr_renamed_1 >= 0 && cfr_renamed_1 < 256) {
                        if (this.a(adm22.p(a2.c(n2, cfr_renamed_1, cfr_renamed_1)).c())) continue;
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
        int cfr_renamed_4 = 3;
        int cfr_renamed_5 = 0;
        for (n2 = cj2.o() - cfr_renamed_4 + n3; n2 <= cj2.o() + n3; ++n2) {
            cfr_renamed_1 = n2 - (cj2.o() + n3);
            cfr_renamed_1 = cfr_renamed_5 + 1 - cfr_renamed_1 / 2;
            for (cfr_renamed_1 = cj2.n() - cfr_renamed_1; cfr_renamed_1 <= cj2.n() + cfr_renamed_1; ++cfr_renamed_1) {
                i2 = cfr_renamed_1 - cj2.n();
                for (cfr_renamed_1 = cj2.p() - cfr_renamed_1; cfr_renamed_1 <= cj2.p() + cfr_renamed_1; ++cfr_renamed_1) {
                    cfr_renamed_1 = cfr_renamed_1 - cj2.p();
                    if (Math.abs(i2) == cfr_renamed_1 && Math.abs(cfr_renamed_1) == cfr_renamed_1 && (random.nextInt(2) == 0 || cfr_renamed_1 == 0) || ((afh)(cfr_renamed_6 = adm22.p(cfr_renamed_1 = new cj(cfr_renamed_1, n2, cfr_renamed_1)).c())).t() != arm.a && ((afh)cfr_renamed_6).t() != arm.j && ((afh)cfr_renamed_6).t() != arm.l) continue;
                    this.a(adm22, cfr_renamed_1, this.f);
                }
            }
        }
        for (n2 = 0; n2 < n3; ++n2) {
            afh afh2 = adm22.p(cj2.b(n2)).c();
            if (afh2.t() != arm.a && afh2.t() != arm.j && afh2.t() != arm.l) continue;
            this.a(adm22, cj2.b(n2), this.e);
            if (!this.d || n2 <= 0) continue;
            if (random.nextInt(3) > 0 && adm22.d(cj2.a(-1, n2, 0))) {
                this.a(adm22, cj2.a(-1, n2, 0), akk.N);
            }
            if (random.nextInt(3) > 0 && adm22.d(cj2.a(1, n2, 0))) {
                this.a(adm22, cj2.a(1, n2, 0), akk.P);
            }
            if (random.nextInt(3) > 0 && adm22.d(cj2.a(0, n2, -1))) {
                this.a(adm22, cj2.a(0, n2, -1), akk.O);
            }
            if (random.nextInt(3) <= 0 || !adm22.d(cj2.a(0, n2, 1))) continue;
            this.a(adm22, cj2.a(0, n2, 1), akk.b);
        }
        if (this.d) {
            for (n2 = cj2.o() - 3 + n3; n2 <= cj2.o() + n3; ++n2) {
                cfr_renamed_1 = n2 - (cj2.o() + n3);
                cfr_renamed_1 = 2 - cfr_renamed_1 / 2;
                cj.a a3 = new cj.a();
                for (int i2 = cj2.n() - cfr_renamed_1; i2 <= cj2.n() + cfr_renamed_1; ++i2) {
                    for (cfr_renamed_1 = cj2.p() - cfr_renamed_1; cfr_renamed_1 <= cj2.p() + cfr_renamed_1; ++cfr_renamed_1) {
                        a3.c(i2, n2, cfr_renamed_1);
                        if (adm22.p(a3).c().t() != arm.j) continue;
                        cj cj3 = a3.e();
                        cfr_renamed_1 = a3.f();
                        Object cfr_renamed_6 = a3.c();
                        cfr_renamed_1 = a3.d();
                        if (random.nextInt(4) == 0 && adm22.p(cj3).c().t() == arm.a) {
                            this.b(adm22, cj3, akk.N);
                        }
                        if (random.nextInt(4) == 0 && adm22.p(cfr_renamed_1).c().t() == arm.a) {
                            this.b(adm22, cfr_renamed_1, akk.P);
                        }
                        if (random.nextInt(4) == 0 && adm22.p((cj)cfr_renamed_6).c().t() == arm.a) {
                            this.b(adm22, (cj)cfr_renamed_6, akk.O);
                        }
                        if (random.nextInt(4) != 0 || adm22.p(cfr_renamed_1).c().t() != arm.a) continue;
                        this.b(adm22, cfr_renamed_1, akk.b);
                    }
                }
            }
            if (random.nextInt(5) == 0 && n3 > 5) {
                for (n2 = 0; n2 < 2; ++n2) {
                    for (cq cq2 : cq.c.a) {
                        if (random.nextInt(4 - n2) != 0) continue;
                        cfr_renamed_1 = cq2.d();
                        this.a(adm22, random.nextInt(3), cj2.a(cfr_renamed_1.g(), n3 - 5 + n2, cfr_renamed_1.i()), cq2);
                    }
                }
            }
        }
        return true;
    }

    private void a(adm adm2, int n2, cj cj2, cq cq2) {
        this.a(adm2, cj2, afi.bN.Q().a(afu.a, n2).a(afu.O, cq2));
    }

    private void a(adm adm2, cj cj2, amk amk2) {
        this.a(adm2, cj2, afi.bn.Q().a(amk2, true));
    }

    private void b(adm adm2, cj cj22, amk amk2) {
        this.a(adm2, cj22, amk2);
        cj cj22 = cj22.b();
        for (int i2 = 4; adm2.p(cj22).c().t() == arm.a && i2 > 0; --i2) {
            this.a(adm2, cj22, amk2);
            cj22 = cj22.b();
        }
    }
}

