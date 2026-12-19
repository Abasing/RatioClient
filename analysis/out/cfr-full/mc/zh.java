/*
 * Decompiled with CFR 0.152.
 */
public class zh
extends yy {
    protected zh() {
        this.a(yz.f);
    }

    @Override
    public zx a(zx zx2, adm adm2, wn wn2) {
        zx zx3 = new zx(zy.bd, 1, adm2.b("map"));
        String cfr_renamed_0 = "map_" + zx3.i();
        atg cfr_renamed_2 = new atg(cfr_renamed_0);
        adm2.a(cfr_renamed_0, cfr_renamed_2);
        cfr_renamed_2.e = 0;
        cfr_renamed_2.a(wn2.s, wn2.u, cfr_renamed_2.e);
        cfr_renamed_2.d = (byte)adm2.t.q();
        cfr_renamed_2.c();
        --zx2.b;
        if (zx2.b <= 0) {
            return zx3;
        }
        if (!wn2.bi.a(zx3.k())) {
            wn2.a(zx3, false);
        }
        wn2.b(na.ad[zw.b(this)]);
        return zx2;
    }
}

