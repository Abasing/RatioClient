/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

public class abw
implements abs {
    private final zx a;
    private final List<zx> b;

    public abw(zx zx2, List<zx> list) {
        this.a = zx2;
        this.b = list;
    }

    @Override
    public zx b() {
        return this.a;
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

    @Override
    public boolean a(xp xp2, adm adm2) {
        ArrayList arrayList = Lists.newArrayList(this.b);
        for (int i2 = 0; i2 < xp2.h(); ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < xp2.i(); ++cfr_renamed_1) {
                zx zx2 = xp2.c(cfr_renamed_1, i2);
                if (zx2 == null) continue;
                boolean cfr_renamed_0 = false;
                for (zx zx3 : arrayList) {
                    if (zx2.b() != zx3.b() || zx3.i() != Short.MAX_VALUE && zx2.i() != zx3.i()) continue;
                    cfr_renamed_0 = true;
                    arrayList.remove(zx3);
                    break;
                }
                if (cfr_renamed_0) continue;
                return false;
            }
        }
        return arrayList.isEmpty();
    }

    @Override
    public zx a(xp xp2) {
        return this.a.k();
    }

    @Override
    public int a() {
        return this.b.size();
    }
}

