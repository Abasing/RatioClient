/*
 * Decompiled with CFR 0.152.
 */
public class aal
extends zw {
    public aal() {
        this.a(yz.d);
    }

    @Override
    public boolean a(zx zx2, wn wn2, adm adm2, cj cj2, cq cq2, float f2, float f3, float f4) {
        boolean bl2 = adm2.p(cj2).c().a(adm2, cj2);
        cj cj3 = cfr_renamed_1 = bl2 ? cj2 : cj2.a(cq2);
        if (!wn2.a(cfr_renamed_1, cq2, zx2)) {
            return false;
        }
        afh cfr_renamed_0 = adm2.p(cfr_renamed_1).c();
        if (!adm2.a(cfr_renamed_0, cfr_renamed_1, false, cq2, null, zx2)) {
            return false;
        }
        if (afi.af.d(adm2, cfr_renamed_1)) {
            --zx2.b;
            adm2.a(cfr_renamed_1, afi.af.Q());
            return true;
        }
        return false;
    }
}

