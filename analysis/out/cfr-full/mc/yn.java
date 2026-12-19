/*
 * Decompiled with CFR 0.152.
 */
public class yn
extends zw {
    public yn() {
        this.a(yz.c);
    }

    @Override
    public boolean a(zx zx2, wn wn22, adm adm2, cj cj22, cq cq2, float f2, float f3, float f4) {
        wn wn22;
        if (adm2.D) {
            return true;
        }
        if (cq2 != cq.b) {
            return false;
        }
        alz alz2 = adm2.p(cj22);
        afh cfr_renamed_0 = alz2.c();
        boolean cfr_renamed_2 = cfr_renamed_0.a(adm2, cj22);
        if (!cfr_renamed_2) {
            cj cj22 = cj22.a();
        }
        int cfr_renamed_4 = ns.c((double)(wn22.y * 4.0f / 360.0f) + 0.5) & 3;
        cq cfr_renamed_5 = cq.b(cfr_renamed_4);
        cj cfr_renamed_6 = cj22.a(cfr_renamed_5);
        if (!wn22.a(cj22, cq2, zx2) || !wn22.a(cfr_renamed_6, cq2, zx2)) {
            return false;
        }
        boolean cfr_renamed_7 = adm2.p(cfr_renamed_6).c().a(adm2, cfr_renamed_6);
        boolean cfr_renamed_8 = cfr_renamed_2 || adm2.d(cj22);
        boolean bl2 = cfr_renamed_1 = cfr_renamed_7 || adm2.d(cfr_renamed_6);
        if (cfr_renamed_8 && cfr_renamed_1 && adm.a(adm2, cj22.b()) && adm.a(adm2, cfr_renamed_6.b())) {
            alz alz3 = afi.C.Q().a(afg.b, false).a(afg.O, cfr_renamed_5).a(afg.a, afg.a.b);
            if (adm2.a(cj22, alz3, 3)) {
                cfr_renamed_1 = alz3.a(afg.a, afg.a.a);
                adm2.a(cfr_renamed_6, cfr_renamed_1, 3);
            }
            --zx2.b;
            return true;
        }
        return false;
    }
}

