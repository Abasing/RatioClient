/*
 * Decompiled with CFR 0.152.
 */
public class abp
implements abs {
    @Override
    public boolean a(xp xp2, adm adm2) {
        int n2 = 0;
        zx cfr_renamed_0 = null;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < xp2.o_(); ++cfr_renamed_1) {
            zx zx2 = xp2.a(cfr_renamed_1);
            if (zx2 == null) continue;
            if (zx2.b() == zy.bd) {
                if (cfr_renamed_0 != null) {
                    return false;
                }
                cfr_renamed_0 = zx2;
                continue;
            }
            if (zx2.b() == zy.bV) {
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
            if (zx2.b() == zy.bd) {
                if (cfr_renamed_0 != null) {
                    return null;
                }
                cfr_renamed_0 = zx2;
                continue;
            }
            if (zx2.b() == zy.bV) {
                ++n2;
                continue;
            }
            return null;
        }
        if (cfr_renamed_0 == null || n2 < 1) {
            return null;
        }
        zx cfr_renamed_2 = new zx(zy.bd, n2 + 1, cfr_renamed_0.i());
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
            if (zx2 == null || !zx2.b().r()) continue;
            zxArray[i2] = new zx(zx2.b().q());
        }
        return zxArray;
    }
}

