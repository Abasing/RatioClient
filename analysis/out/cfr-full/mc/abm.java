/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;

public class abm
implements abs {
    private zx a;

    @Override
    public boolean a(xp xp2, adm adm2) {
        int n2;
        int n3;
        Object cfr_renamed_0;
        this.a = null;
        int n4 = 0;
        n2 = 0;
        n3 = 0;
        cfr_renamed_1 = 0;
        cfr_renamed_1 = 0;
        cfr_renamed_1 = 0;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < xp2.o_(); ++cfr_renamed_1) {
            cfr_renamed_0 = xp2.a(cfr_renamed_1);
            if (cfr_renamed_0 == null) continue;
            if (((zx)cfr_renamed_0).b() == zy.H) {
                ++n2;
                continue;
            }
            if (((zx)cfr_renamed_0).b() == zy.cc) {
                ++cfr_renamed_1;
                continue;
            }
            if (((zx)cfr_renamed_0).b() == zy.aW) {
                ++n3;
                continue;
            }
            if (((zx)cfr_renamed_0).b() == zy.aK) {
                ++n4;
                continue;
            }
            if (((zx)cfr_renamed_0).b() == zy.aT) {
                ++cfr_renamed_1;
                continue;
            }
            if (((zx)cfr_renamed_0).b() == zy.i) {
                ++cfr_renamed_1;
                continue;
            }
            if (((zx)cfr_renamed_0).b() == zy.bL) {
                ++cfr_renamed_1;
                continue;
            }
            if (((zx)cfr_renamed_0).b() == zy.G) {
                ++cfr_renamed_1;
                continue;
            }
            if (((zx)cfr_renamed_0).b() == zy.bx) {
                ++cfr_renamed_1;
                continue;
            }
            if (((zx)cfr_renamed_0).b() == zy.bX) {
                ++cfr_renamed_1;
                continue;
            }
            return false;
        }
        cfr_renamed_1 += n3 + cfr_renamed_1;
        if (n2 > 3 || n4 > 1) {
            return false;
        }
        if (n2 >= 1 && n4 == 1 && cfr_renamed_1 == 0) {
            this.a = new zx(zy.cb);
            if (cfr_renamed_1 > 0) {
                dn dn2 = new dn();
                cfr_renamed_0 = new dn();
                du cfr_renamed_2 = new du();
                for (int i2 = 0; i2 < xp2.o_(); ++i2) {
                    zx zx2 = xp2.a(i2);
                    if (zx2 == null || zx2.b() != zy.cc || !zx2.n() || !zx2.o().b("Explosion", 10)) continue;
                    cfr_renamed_2.a(zx2.o().m("Explosion"));
                }
                ((dn)cfr_renamed_0).a("Explosions", cfr_renamed_2);
                ((dn)cfr_renamed_0).a("Flight", (byte)n2);
                dn2.a("Fireworks", (eb)cfr_renamed_0);
                this.a.d(dn2);
            }
            return true;
        }
        if (n2 == 1 && n4 == 0 && cfr_renamed_1 == 0 && n3 > 0 && cfr_renamed_1 <= 1) {
            this.a = new zx(zy.cc);
            dn dn3 = new dn();
            cfr_renamed_0 = new dn();
            int cfr_renamed_4 = 0;
            ArrayList cfr_renamed_5 = Lists.newArrayList();
            for (int i3 = 0; i3 < xp2.o_(); ++i3) {
                zx zx3 = xp2.a(i3);
                if (zx3 == null) continue;
                if (zx3.b() == zy.aW) {
                    cfr_renamed_5.add(ze.a[zx3.i() & 0xF]);
                    continue;
                }
                if (zx3.b() == zy.aT) {
                    ((dn)cfr_renamed_0).a("Flicker", true);
                    continue;
                }
                if (zx3.b() == zy.i) {
                    ((dn)cfr_renamed_0).a("Trail", true);
                    continue;
                }
                if (zx3.b() == zy.bL) {
                    cfr_renamed_4 = 1;
                    continue;
                }
                if (zx3.b() == zy.G) {
                    cfr_renamed_4 = 4;
                    continue;
                }
                if (zx3.b() == zy.bx) {
                    cfr_renamed_4 = 2;
                    continue;
                }
                if (zx3.b() != zy.bX) continue;
                cfr_renamed_4 = 3;
            }
            int[] nArray = new int[cfr_renamed_5.size()];
            for (int i4 = 0; i4 < nArray.length; ++i4) {
                nArray[i4] = (Integer)cfr_renamed_5.get(i4);
            }
            ((dn)cfr_renamed_0).a("Colors", nArray);
            ((dn)cfr_renamed_0).a("Type", (byte)cfr_renamed_4);
            dn3.a("Explosion", (eb)cfr_renamed_0);
            this.a.d(dn3);
            return true;
        }
        if (n2 == 0 && n4 == 0 && cfr_renamed_1 == 1 && n3 > 0 && n3 == cfr_renamed_1) {
            dn dn4;
            ArrayList arrayList = Lists.newArrayList();
            for (int i5 = 0; i5 < xp2.o_(); ++i5) {
                zx zx4 = xp2.a(i5);
                if (zx4 == null) continue;
                if (zx4.b() == zy.aW) {
                    arrayList.add(ze.a[zx4.i() & 0xF]);
                    continue;
                }
                if (zx4.b() != zy.cc) continue;
                this.a = zx4.k();
                this.a.b = 1;
            }
            int[] cfr_renamed_6 = new int[arrayList.size()];
            for (int i6 = 0; i6 < cfr_renamed_6.length; ++i6) {
                cfr_renamed_6[i6] = (Integer)arrayList.get(i6);
            }
            if (this.a != null && this.a.n()) {
                dn4 = this.a.o().m("Explosion");
                if (dn4 == null) {
                    return false;
                }
            } else {
                return false;
            }
            dn4.a("FadeColors", cfr_renamed_6);
            return true;
        }
        return false;
    }

    @Override
    public zx a(xp xp2) {
        return this.a.k();
    }

    @Override
    public int a() {
        return 10;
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
}

