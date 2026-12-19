/*
 * Decompiled with CFR 0.152.
 */
public class yv
extends zw {
    private afh a;

    public yv(afh afh2) {
        this.h = 1;
        this.a = afh2;
        this.a(yz.f);
    }

    @Override
    public zx a(zx zx2, adm adm2, wn wn2) {
        boolean bl2 = this.a == afi.a;
        auh cfr_renamed_0 = this.a(adm2, wn2, bl2);
        if (cfr_renamed_0 == null) {
            return zx2;
        }
        if (cfr_renamed_0.a == auh.a.b) {
            cj cj2 = cfr_renamed_0.a();
            if (!adm2.a(wn2, cj2)) {
                return zx2;
            }
            if (bl2) {
                if (!wn2.a(cj2.a(cfr_renamed_0.b), cfr_renamed_0.b, zx2)) {
                    return zx2;
                }
                alz alz2 = adm2.p(cj2);
                arm cfr_renamed_2 = alz2.c().t();
                if (cfr_renamed_2 == arm.h && alz2.b(ahv.b) == 0) {
                    adm2.g(cj2);
                    wn2.b(na.ad[zw.b(this)]);
                    return this.a(zx2, wn2, zy.ax);
                }
                if (cfr_renamed_2 == arm.i && alz2.b(ahv.b) == 0) {
                    adm2.g(cj2);
                    wn2.b(na.ad[zw.b(this)]);
                    return this.a(zx2, wn2, zy.ay);
                }
            } else {
                if (this.a == afi.a) {
                    return new zx(zy.aw);
                }
                cj cfr_renamed_4 = cj2.a(cfr_renamed_0.b);
                if (!wn2.a(cfr_renamed_4, cfr_renamed_0.b, zx2)) {
                    return zx2;
                }
                if (this.a(adm2, cfr_renamed_4) && !wn2.bA.d) {
                    wn2.b(na.ad[zw.b(this)]);
                    return new zx(zy.aw);
                }
            }
        }
        return zx2;
    }

    private zx a(zx zx2, wn wn2, zw zw2) {
        if (wn2.bA.d) {
            return zx2;
        }
        if (--zx2.b <= 0) {
            return new zx(zw2);
        }
        if (!wn2.bi.a(new zx(zw2))) {
            wn2.a(new zx(zw2, 1, 0), false);
        }
        return zx2;
    }

    public boolean a(adm adm22, cj cj2) {
        if (this.a == afi.a) {
            return false;
        }
        arm arm2 = adm22.p(cj2).c().t();
        boolean bl2 = cfr_renamed_1 = !arm2.a();
        if (adm22.d(cj2) || cfr_renamed_1) {
            if (adm22.t.n() && this.a == afi.i) {
                int n2 = cj2.n();
                cfr_renamed_1 = cj2.o();
                cfr_renamed_1 = cj2.p();
                adm22.a((float)n2 + 0.5f, (double)((float)cfr_renamed_1 + 0.5f), (double)((float)cfr_renamed_1 + 0.5f), "random.fizz", 0.5f, 2.6f + (adm22.s.nextFloat() - adm22.s.nextFloat()) * 0.8f);
                for (cfr_renamed_1 = 0; cfr_renamed_1 < 8; ++cfr_renamed_1) {
                    adm22.a(cy.m, (double)n2 + Math.random(), (double)cfr_renamed_1 + Math.random(), (double)cfr_renamed_1 + Math.random(), 0.0, 0.0, 0.0, new int[0]);
                }
            } else {
                adm adm22;
                if (!adm22.D && cfr_renamed_1 && !arm2.d()) {
                    adm22.b(cj2, true);
                }
                adm22.a(cj2, this.a.Q(), 3);
            }
            return true;
        }
        return false;
    }
}

