/*
 * Decompiled with CFR 0.152.
 */
public class agk
extends agg {
    private final cr P = new cn();

    @Override
    protected cr a(zx zx2) {
        return this.P;
    }

    @Override
    public akw a(adm adm2, int n2) {
        return new ald();
    }

    @Override
    protected void f(adm adm2, cj cj2) {
        zx zx2;
        cl cl2 = new cl(adm2, cj2);
        alc cfr_renamed_0 = (alc)cl2.h();
        if (cfr_renamed_0 == null) {
            return;
        }
        int cfr_renamed_2 = cfr_renamed_0.m();
        if (cfr_renamed_2 < 0) {
            adm2.b(1001, cj2, 0);
            return;
        }
        zx cfr_renamed_4 = cfr_renamed_0.a(cfr_renamed_2);
        if (cfr_renamed_4 == null) {
            return;
        }
        cq cfr_renamed_5 = adm2.p(cj2).b(a);
        cj cfr_renamed_6 = cj2.a(cfr_renamed_5);
        og cfr_renamed_7 = alj.b(adm2, cfr_renamed_6.n(), (double)cfr_renamed_6.o(), cfr_renamed_6.p());
        if (cfr_renamed_7 == null) {
            zx2 = this.P.a(cl2, cfr_renamed_4);
            if (zx2 != null && zx2.b <= 0) {
                zx2 = null;
            }
        } else {
            zx2 = alj.a(cfr_renamed_7, cfr_renamed_4.k().a(1), cfr_renamed_5.d());
            if (zx2 == null) {
                zx2 = cfr_renamed_4.k();
                if (--zx2.b <= 0) {
                    zx2 = null;
                }
            } else {
                zx2 = cfr_renamed_4.k();
            }
        }
        cfr_renamed_0.a(cfr_renamed_2, zx2);
    }
}

