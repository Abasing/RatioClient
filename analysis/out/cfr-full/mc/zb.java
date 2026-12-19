/*
 * Decompiled with CFR 0.152.
 */
public class zb
extends zw {
    private afh a;

    public zb(afh afh2) {
        this.a = afh2;
        this.a(yz.d);
    }

    @Override
    public boolean a(zx zx2, wn wn22, adm adm2, cj cj22, cq cq2, float f2, float f3, float f4) {
        wn wn22;
        if (cq2 != cq.b) {
            return false;
        }
        alz alz2 = adm2.p(cj22);
        afh cfr_renamed_0 = alz2.c();
        if (!cfr_renamed_0.a(adm2, cj22)) {
            cj cj22 = cj22.a(cq2);
        }
        if (!wn22.a(cj22, cq2, zx2)) {
            return false;
        }
        if (!this.a.d(adm2, cj22)) {
            return false;
        }
        zb.a(adm2, cj22, cq.a(wn22.y), this.a);
        --zx2.b;
        return true;
    }

    public static void a(adm adm2, cj cj2, cq cq2, afh afh2) {
        cj cj3 = cj2.a(cq2.e());
        cfr_renamed_1 = cj2.a(cq2.f());
        int cfr_renamed_0 = (adm2.p(cfr_renamed_1).c().v() ? 1 : 0) + (adm2.p(cfr_renamed_1.a()).c().v() ? 1 : 0);
        int cfr_renamed_2 = (adm2.p(cj3).c().v() ? 1 : 0) + (adm2.p(cj3.a()).c().v() ? 1 : 0);
        boolean cfr_renamed_4 = adm2.p(cfr_renamed_1).c() == afh2 || adm2.p(cfr_renamed_1.a()).c() == afh2;
        boolean cfr_renamed_5 = adm2.p(cj3).c() == afh2 || adm2.p(cj3.a()).c() == afh2;
        boolean cfr_renamed_6 = false;
        if (cfr_renamed_4 && !cfr_renamed_5 || cfr_renamed_2 > cfr_renamed_0) {
            cfr_renamed_6 = true;
        }
        cfr_renamed_1 = cj2.a();
        alz cfr_renamed_7 = afh2.Q().a(agh.a, cq2).a(agh.N, cfr_renamed_6 ? agh.b.b : agh.b.a);
        adm2.a(cj2, cfr_renamed_7.a(agh.P, agh.a.b), 2);
        adm2.a(cfr_renamed_1, cfr_renamed_7.a(agh.P, agh.a.a), 2);
        adm2.c(cj2, afh2);
        adm2.c(cfr_renamed_1, afh2);
    }
}

