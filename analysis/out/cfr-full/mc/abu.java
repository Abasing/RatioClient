/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;

public class abu
implements abs {
    @Override
    public boolean a(xp xp2, adm adm2) {
        ArrayList arrayList = Lists.newArrayList();
        for (int i2 = 0; i2 < xp2.o_(); ++i2) {
            zx zx2 = xp2.a(i2);
            if (zx2 == null) continue;
            arrayList.add(zx2);
            if (arrayList.size() <= 1) continue;
            cfr_renamed_1 = (zx)arrayList.get(0);
            if (zx2.b() == cfr_renamed_1.b() && cfr_renamed_1.b == 1 && zx2.b == 1 && cfr_renamed_1.b().m()) continue;
            return false;
        }
        return arrayList.size() == 2;
    }

    @Override
    public zx a(xp xp2) {
        Object cfr_renamed_0;
        ArrayList arrayList = Lists.newArrayList();
        for (int i2 = 0; i2 < xp2.o_(); ++i2) {
            zx zx2 = xp2.a(i2);
            if (zx2 == null) continue;
            arrayList.add(zx2);
            if (arrayList.size() <= 1) continue;
            cfr_renamed_0 = (zx)arrayList.get(0);
            if (zx2.b() == ((zx)cfr_renamed_0).b() && ((zx)cfr_renamed_0).b == 1 && zx2.b == 1 && ((zx)cfr_renamed_0).b().m()) continue;
            return null;
        }
        if (arrayList.size() == 2) {
            cfr_renamed_1 = (zx)arrayList.get(0);
            zx2 = (zx)arrayList.get(1);
            if (cfr_renamed_1.b() == zx2.b() && cfr_renamed_1.b == 1 && zx2.b == 1 && cfr_renamed_1.b().m()) {
                cfr_renamed_0 = cfr_renamed_1.b();
                int cfr_renamed_2 = ((zw)cfr_renamed_0).l() - cfr_renamed_1.h();
                int cfr_renamed_4 = ((zw)cfr_renamed_0).l() - zx2.h();
                int cfr_renamed_5 = cfr_renamed_2 + cfr_renamed_4 + ((zw)cfr_renamed_0).l() * 5 / 100;
                int cfr_renamed_6 = ((zw)cfr_renamed_0).l() - cfr_renamed_5;
                if (cfr_renamed_6 < 0) {
                    cfr_renamed_6 = 0;
                }
                return new zx(cfr_renamed_1.b(), 1, cfr_renamed_6);
            }
        }
        return null;
    }

    @Override
    public int a() {
        return 4;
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

