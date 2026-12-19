/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  abs
 *  xp
 */
public class abv
implements abs {
    public final int a;
    public final int b;
    public final zx[] c;
    private final zx d;
    private boolean e;

    public abv(int n2, int n3, zx[] zxArray, zx zx2) {
        this.a = n2;
        this.b = n3;
        this.c = zxArray;
        this.d = zx2;
    }

    public zx b() {
        return this.d;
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
        for (int i2 = 0; i2 <= 3 - this.a; ++i2) {
            for (int i3 = 0; i3 <= 3 - this.b; ++i3) {
                if (this.a(xp2, i2, i3, true)) {
                    return true;
                }
                if (!this.a(xp2, i2, i3, false)) continue;
                return true;
            }
        }
        return false;
    }

    private boolean a(xp xp2, int n2, int n3, boolean bl2) {
        for (int i2 = 0; i2 < 3; ++i2) {
            for (int i3 = 0; i3 < 3; ++i3) {
                zx zx2;
                int n4 = i2 - n2;
                int n5 = i3 - n3;
                zx zx3 = null;
                if (n4 >= 0 && n5 >= 0 && n4 < this.a && n5 < this.b) {
                    zx3 = bl2 ? this.c[this.a - n4 - 1 + n5 * this.a] : this.c[n4 + n5 * this.a];
                }
                if ((zx2 = xp2.c(i2, i3)) == null && zx3 == null) continue;
                if (zx2 == null && zx3 != null || zx2 != null && zx3 == null) {
                    return false;
                }
                if (zx3.b() != zx2.b()) {
                    return false;
                }
                if (zx3.i() == Short.MAX_VALUE || zx3.i() == zx2.i()) continue;
                return false;
            }
        }
        return true;
    }

    public zx a(xp xp2) {
        zx zx2 = this.b().k();
        if (this.e) {
            for (int i2 = 0; i2 < xp2.o_(); ++i2) {
                zx zx3 = xp2.a(i2);
                if (zx3 == null || !zx3.n()) continue;
                zx2.d((dn)zx3.o().b());
            }
        }
        return zx2;
    }

    public int a() {
        return this.a * this.b;
    }
}

