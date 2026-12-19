/*
 * Decompiled with CFR 0.152.
 */
public class abk
implements abs {
    @Override
    public boolean a(xp xp2, adm adm2) {
        int n2 = 0;
        zx cfr_renamed_0 = null;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < xp2.o_(); ++cfr_renamed_1) {
            zx zx2 = xp2.a(cfr_renamed_1);
            if (zx2 == null) continue;
            if (zx2.b() == zy.bN) {
                if (cfr_renamed_0 != null) {
                    return false;
                }
                cfr_renamed_0 = zx2;
                continue;
            }
            if (zx2.b() == zy.bM) {
                ++n2;
                continue;
            }
            return false;
        }
        return cfr_renamed_0 != null && n2 > 0;
    }

    @Override
    public zx a(xp xp2) {
        int n2 = 0;
        zx cfr_renamed_0 = null;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < xp2.o_(); ++cfr_renamed_1) {
            zx zx2 = xp2.a(cfr_renamed_1);
            if (zx2 == null) continue;
            if (zx2.b() == zy.bN) {
                if (cfr_renamed_0 != null) {
                    return null;
                }
                cfr_renamed_0 = zx2;
                continue;
            }
            if (zx2.b() == zy.bM) {
                ++n2;
                continue;
            }
            return null;
        }
        if (cfr_renamed_0 == null || n2 < 1 || abd.h(cfr_renamed_0) >= 2) {
            return null;
        }
        zx cfr_renamed_2 = new zx(zy.bN, n2);
        cfr_renamed_2.d((dn)cfr_renamed_0.o().b());
        cfr_renamed_2.o().a("generation", abd.h(cfr_renamed_0) + 1);
        if (cfr_renamed_0.s()) {
            cfr_renamed_2.c(cfr_renamed_0.q());
        }
        return cfr_renamed_2;
    }

    @Override
    public int a() {
        return 9;
    }

    @Override
    public zx b() {
        return null;
    }

    @Override
    public zx[] b(xp xp2) {
        zx[] zxArray = new zx[xp2.o_()];
        for (int i2 = 0; i2 < zxArray.length; ++i2) {
            zx zx2 = xp2.a(i2);
            if (zx2 == null || !(zx2.b() instanceof abd)) continue;
            zxArray[i2] = zx2;
            break;
        }
        return zxArray;
    }
}

