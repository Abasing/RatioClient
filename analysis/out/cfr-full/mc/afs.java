/*
 * Decompiled with CFR 0.152.
 */
public class afs
extends afc {
    public static final aml a = aml.a("facing", cq.c.a);
    public final int b;

    protected afs(int n2) {
        super(arm.d);
        this.j(this.M.b().a(a, cq.c));
        this.b = n2;
        this.a(yz.c);
        this.a(0.0625f, 0.0f, 0.0625f, 0.9375f, 0.875f, 0.9375f);
    }

    @Override
    public boolean c() {
        return false;
    }

    @Override
    public boolean d() {
        return false;
    }

    @Override
    public int b() {
        return 2;
    }

    @Override
    public void a(adq adq2, cj cj2) {
        if (adq2.p(cj2.c()).c() == this) {
            this.a(0.0625f, 0.0f, 0.0f, 0.9375f, 0.875f, 0.9375f);
        } else if (adq2.p(cj2.d()).c() == this) {
            this.a(0.0625f, 0.0f, 0.0625f, 0.9375f, 0.875f, 1.0f);
        } else if (adq2.p(cj2.e()).c() == this) {
            this.a(0.0f, 0.0f, 0.0625f, 0.9375f, 0.875f, 0.9375f);
        } else if (adq2.p(cj2.f()).c() == this) {
            this.a(0.0625f, 0.0f, 0.0625f, 1.0f, 0.875f, 0.9375f);
        } else {
            this.a(0.0625f, 0.0f, 0.0625f, 0.9375f, 0.875f, 0.9375f);
        }
    }

    @Override
    public void c(adm adm2, cj cj2, alz alz2) {
        this.e(adm2, cj2, alz2);
        for (cq cq2 : cq.c.a) {
            cj cj3 = cj2.a(cq2);
            alz cfr_renamed_0 = adm2.p(cj3);
            if (cfr_renamed_0.c() != this) continue;
            this.e(adm2, cj3, cfr_renamed_0);
        }
    }

    @Override
    public alz a(adm adm2, cj cj2, cq cq2, float f2, float f3, float f4, int n2, pr pr2) {
        return this.Q().a(a, pr2.aP());
    }

    @Override
    public void a(adm adm2, cj cj2, alz cfr_renamed_17, pr pr2, zx zx2) {
        cq cq2 = cq.b(ns.c((double)(pr2.y * 4.0f / 360.0f) + 0.5) & 3).d();
        alz cfr_renamed_17 = cfr_renamed_17.a(a, cq2);
        cj cfr_renamed_2 = cj2.c();
        cj cfr_renamed_4 = cj2.d();
        cj cfr_renamed_5 = cj2.e();
        cj cfr_renamed_6 = cj2.f();
        boolean cfr_renamed_7 = this == adm2.p(cfr_renamed_2).c();
        boolean cfr_renamed_8 = this == adm2.p(cfr_renamed_4).c();
        boolean cfr_renamed_9 = this == adm2.p(cfr_renamed_5).c();
        boolean bl2 = cfr_renamed_1 = this == adm2.p(cfr_renamed_6).c();
        if (cfr_renamed_7 || cfr_renamed_8 || cfr_renamed_9 || cfr_renamed_1) {
            if (cq2.k() == cq.a.a && (cfr_renamed_7 || cfr_renamed_8)) {
                if (cfr_renamed_7) {
                    adm2.a(cfr_renamed_2, cfr_renamed_17, 3);
                } else {
                    adm2.a(cfr_renamed_4, cfr_renamed_17, 3);
                }
                adm2.a(cj2, cfr_renamed_17, 3);
            } else if (cq2.k() == cq.a.c && (cfr_renamed_9 || cfr_renamed_1)) {
                if (cfr_renamed_9) {
                    adm2.a(cfr_renamed_5, cfr_renamed_17, 3);
                } else {
                    adm2.a(cfr_renamed_6, cfr_renamed_17, 3);
                }
                adm2.a(cj2, cfr_renamed_17, 3);
            }
        } else {
            adm2.a(cj2, cfr_renamed_17, 3);
        }
        if (zx2.s() && (cfr_renamed_1 = adm2.s(cj2)) instanceof aky) {
            ((aky)cfr_renamed_1).a(zx2.q());
        }
    }

    public alz e(adm adm2, cj cj2, alz alz2) {
        if (adm2.D) {
            return alz2;
        }
        cfr_renamed_1 = adm2.p(cj2.c());
        cfr_renamed_1 = adm2.p(cj2.d());
        cfr_renamed_1 = adm2.p(cj2.e());
        cfr_renamed_1 = adm2.p(cj2.f());
        cq cfr_renamed_8 = alz2.b(a);
        afh cfr_renamed_0 = cfr_renamed_1.c();
        afh cfr_renamed_2 = cfr_renamed_1.c();
        afh cfr_renamed_4 = cfr_renamed_1.c();
        afh cfr_renamed_5 = cfr_renamed_1.c();
        if (cfr_renamed_0 == this || cfr_renamed_2 == this) {
            cj cj3 = cfr_renamed_0 == this ? cj2.c() : cj2.d();
            alz cfr_renamed_6 = adm2.p(cj3.e());
            alz cfr_renamed_7 = adm2.p(cj3.f());
            cfr_renamed_8 = cq.f;
            cq cfr_renamed_9 = cfr_renamed_0 == this ? cfr_renamed_1.b(a) : cfr_renamed_1.b(a);
            if (cfr_renamed_9 == cq.e) {
                cfr_renamed_8 = cq.e;
            }
            afh cfr_renamed_10 = cfr_renamed_6.c();
            afh cfr_renamed_11 = cfr_renamed_7.c();
            if ((cfr_renamed_4.o() || cfr_renamed_10.o()) && !cfr_renamed_5.o() && !cfr_renamed_11.o()) {
                cfr_renamed_8 = cq.f;
            }
            if ((cfr_renamed_5.o() || cfr_renamed_11.o()) && !cfr_renamed_4.o() && !cfr_renamed_10.o()) {
                cfr_renamed_8 = cq.e;
            }
        } else {
            boolean cfr_renamed_12 = cfr_renamed_0.o();
            boolean cfr_renamed_3 = cfr_renamed_2.o();
            if (cfr_renamed_4 == this || cfr_renamed_5 == this) {
                cfr_renamed_1 = cfr_renamed_4 == this ? cj2.e() : cj2.f();
                alz alz3 = adm2.p(cfr_renamed_1.c());
                cfr_renamed_1 = adm2.p(cfr_renamed_1.d());
                cfr_renamed_8 = cq.d;
                cq cfr_renamed_13 = cfr_renamed_4 == this ? cfr_renamed_1.b(a) : cfr_renamed_1.b(a);
                if (cfr_renamed_13 == cq.c) {
                    cfr_renamed_8 = cq.c;
                }
                afh cfr_renamed_14 = alz3.c();
                afh cfr_renamed_15 = cfr_renamed_1.c();
                if ((cfr_renamed_12 || cfr_renamed_14.o()) && !cfr_renamed_3 && !cfr_renamed_15.o()) {
                    cfr_renamed_8 = cq.d;
                }
                if ((cfr_renamed_3 || cfr_renamed_15.o()) && !cfr_renamed_12 && !cfr_renamed_14.o()) {
                    cfr_renamed_8 = cq.c;
                }
            }
        }
        alz2 = alz2.a(a, cfr_renamed_8);
        adm2.a(cj2, alz2, 3);
        return alz2;
    }

    public alz f(adm adm2, cj cj2, alz alz2) {
        cq cq2 = null;
        for (cq cq3 : cq.c.a) {
            alz alz3 = adm2.p(cj2.a(cq3));
            if (alz3.c() == this) {
                return alz2;
            }
            if (!alz3.c().o()) continue;
            if (cq2 == null) {
                cq2 = cq3;
                continue;
            }
            cq2 = null;
            break;
        }
        if (cq2 != null) {
            return alz2.a(a, cq2.d());
        }
        Object cfr_renamed_0 = alz2.b(a);
        if (adm2.p(cj2.a((cq)cfr_renamed_0)).c().o()) {
            cfr_renamed_0 = ((cq)cfr_renamed_0).d();
        }
        if (adm2.p(cj2.a((cq)cfr_renamed_0)).c().o()) {
            cfr_renamed_0 = ((cq)cfr_renamed_0).e();
        }
        if (adm2.p(cj2.a((cq)cfr_renamed_0)).c().o()) {
            cfr_renamed_0 = ((cq)cfr_renamed_0).d();
        }
        return alz2.a(a, cfr_renamed_0);
    }

    @Override
    public boolean d(adm adm2, cj cj2) {
        int n2 = 0;
        cj cfr_renamed_0 = cj2.e();
        cj cfr_renamed_2 = cj2.f();
        cj cfr_renamed_4 = cj2.c();
        cj cfr_renamed_5 = cj2.d();
        if (adm2.p(cfr_renamed_0).c() == this) {
            if (this.m(adm2, cfr_renamed_0)) {
                return false;
            }
            ++n2;
        }
        if (adm2.p(cfr_renamed_2).c() == this) {
            if (this.m(adm2, cfr_renamed_2)) {
                return false;
            }
            ++n2;
        }
        if (adm2.p(cfr_renamed_4).c() == this) {
            if (this.m(adm2, cfr_renamed_4)) {
                return false;
            }
            ++n2;
        }
        if (adm2.p(cfr_renamed_5).c() == this) {
            if (this.m(adm2, cfr_renamed_5)) {
                return false;
            }
            ++n2;
        }
        return n2 <= 1;
    }

    private boolean m(adm adm2, cj cj2) {
        if (adm2.p(cj2).c() != this) {
            return false;
        }
        for (cq cq2 : cq.c.a) {
            if (adm2.p(cj2.a(cq2)).c() != this) continue;
            return true;
        }
        return false;
    }

    @Override
    public void a(adm adm2, cj cj2, alz alz2, afh afh2) {
        super.a(adm2, cj2, alz2, afh2);
        akw akw2 = adm2.s(cj2);
        if (akw2 instanceof aky) {
            akw2.E();
        }
    }

    @Override
    public void b(adm adm2, cj cj2, alz alz2) {
        akw akw2 = adm2.s(cj2);
        if (akw2 instanceof og) {
            oi.a(adm2, cj2, (og)((Object)akw2));
            adm2.e(cj2, this);
        }
        super.b(adm2, cj2, alz2);
    }

    @Override
    public boolean a(adm adm2, cj cj2, alz alz2, wn wn2, cq cq2, float f2, float f3, float f4) {
        if (adm2.D) {
            return true;
        }
        oo oo2 = this.f(adm2, cj2);
        if (oo2 != null) {
            wn2.a(oo2);
            if (this.b == 0) {
                wn2.b(na.aa);
            } else if (this.b == 1) {
                wn2.b(na.U);
            }
        }
        return true;
    }

    public oo f(adm adm2, cj cj2) {
        akw akw2 = adm2.s(cj2);
        if (!(akw2 instanceof aky)) {
            return null;
        }
        oo cfr_renamed_0 = (aky)akw2;
        if (this.n(adm2, cj2)) {
            return null;
        }
        for (cq cq2 : cq.c.a) {
            cj cj3 = cj2.a(cq2);
            afh cfr_renamed_2 = adm2.p(cj3).c();
            if (cfr_renamed_2 != this) continue;
            if (this.n(adm2, cj3)) {
                return null;
            }
            akw cfr_renamed_4 = adm2.s(cj3);
            if (!(cfr_renamed_4 instanceof aky)) continue;
            if (cq2 == cq.e || cq2 == cq.c) {
                cfr_renamed_0 = new of("container.chestDouble", (aky)cfr_renamed_4, cfr_renamed_0);
                continue;
            }
            cfr_renamed_0 = new of("container.chestDouble", cfr_renamed_0, (aky)cfr_renamed_4);
        }
        return cfr_renamed_0;
    }

    @Override
    public akw a(adm adm2, int n2) {
        return new aky();
    }

    @Override
    public boolean i() {
        return this.b == 1;
    }

    @Override
    public int a(adq adq2, cj cj2, alz alz2, cq cq2) {
        if (!this.i()) {
            return 0;
        }
        int n2 = 0;
        akw cfr_renamed_0 = adq2.s(cj2);
        if (cfr_renamed_0 instanceof aky) {
            n2 = ((aky)cfr_renamed_0).l;
        }
        return ns.a(n2, 0, 15);
    }

    @Override
    public int b(adq adq2, cj cj2, alz alz2, cq cq2) {
        if (cq2 == cq.b) {
            return this.a(adq2, cj2, alz2, cq2);
        }
        return 0;
    }

    private boolean n(adm adm2, cj cj2) {
        return this.o(adm2, cj2) || this.p(adm2, cj2);
    }

    private boolean o(adm adm2, cj cj2) {
        return adm2.p(cj2.a()).c().v();
    }

    private boolean p(adm adm2, cj cj2) {
        for (pk pk2 : adm2.a(ts.class, new aug(cj2.n(), cj2.o() + 1, cj2.p(), cj2.n() + 1, cj2.o() + 2, cj2.p() + 1))) {
            ts ts2 = (ts)pk2;
            if (!ts2.cn()) continue;
            return true;
        }
        return false;
    }

    @Override
    public boolean O() {
        return true;
    }

    @Override
    public int l(adm adm2, cj cj2) {
        return xi.b(this.f(adm2, cj2));
    }

    @Override
    public alz a(int n2) {
        cq cq2 = cq.a(n2);
        if (cq2.k() == cq.a.b) {
            cq2 = cq.c;
        }
        return this.Q().a(a, cq2);
    }

    @Override
    public int c(alz alz2) {
        return alz2.b(a).a();
    }

    @Override
    protected ama e() {
        return new ama(this, a);
    }
}

