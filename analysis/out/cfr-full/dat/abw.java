/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  abs
 *  com.google.common.collect.Lists
 *  xp
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

public class abw
implements abs {
    private final zx a;
    public final List<zx> b;

    public abw(zx zx2, List<zx> list) {
        this.a = zx2;
        this.b = list;
    }

    public zx b() {
        return this.a;
    }

    public zx[] b(xp xp2) {
        zx[] zxArray = new zx[xp2.o_()];
        for (int i2 = 0; i2 < zxArray.length; ++i2) {
            zx zx2 = xp2.a(i2);
            if (zx2 == null || !zx2.b().r()) continue;
            zxArray[i2] = new zx(zx2.b().q());
        }
        return zxArray;
    }

    public boolean a(xp xp2, adm adm2) {
        ArrayList arrayList = Lists.newArrayList(this.b);
        for (int i2 = 0; i2 < xp2.h(); ++i2) {
            for (int i3 = 0; i3 < xp2.i(); ++i3) {
                zx zx2 = xp2.c(i3, i2);
                if (zx2 == null) continue;
                boolean bl2 = false;
                for (zx zx3 : arrayList) {
                    if (zx2.b() != zx3.b() || zx3.i() != Short.MAX_VALUE && zx2.i() != zx3.i()) continue;
                    bl2 = true;
                    arrayList.remove(zx3);
                    break;
                }
                if (bl2) continue;
                return false;
            }
        }
        return arrayList.isEmpty();
    }

    public zx a(xp xp2) {
        return this.a.k();
    }

    public int a() {
        return this.b.size();
    }
}

