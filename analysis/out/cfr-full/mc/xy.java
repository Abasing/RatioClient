/*
 * Decompiled with CFR 0.152.
 */
public class xy
extends xi {
    public xp a = new xp(this, 2, 2);
    public og f = new ye();
    public boolean g;
    private final wn h;

    public xy(wm wm2, boolean bl2, wn wn2) {
        int n2;
        this.g = bl2;
        this.h = wn2;
        this.a(new yf(wm2.d, this.a, this.f, 0, 144, 36));
        for (n2 = 0; n2 < 2; ++n2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 2; ++cfr_renamed_1) {
                this.a(new yg(this.a, cfr_renamed_1 + n2 * 2, 88 + cfr_renamed_1 * 18, 26 + n2 * 18));
            }
        }
        for (n2 = 0; n2 < 4; ++n2) {
            cfr_renamed_1 = n2;
            this.a(new yg(wm2, wm2.o_() - 1 - n2, 8, 8 + n2 * 18){

                @Override
                public int a() {
                    return 1;
                }

                @Override
                public boolean a(zx zx2) {
                    if (zx2 == null) {
                        return false;
                    }
                    if (zx2.b() instanceof yj) {
                        return ((yj)zx2.b()).b == cfr_renamed_1;
                    }
                    if (zx2.b() == zw.a(afi.aU) || zx2.b() == zy.bX) {
                        return cfr_renamed_1 == 0;
                    }
                    return false;
                }

                @Override
                public String c() {
                    return yj.a[cfr_renamed_1];
                }
            });
        }
        for (n2 = 0; n2 < 3; ++n2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 9; ++cfr_renamed_1) {
                this.a(new yg(wm2, cfr_renamed_1 + (n2 + 1) * 9, 8 + cfr_renamed_1 * 18, 84 + n2 * 18));
            }
        }
        for (n2 = 0; n2 < 9; ++n2) {
            this.a(new yg(wm2, n2, 8 + n2 * 18, 142));
        }
        this.a(this.a);
    }

    @Override
    public void a(og og2) {
        this.f.a(0, abt.a().a(this.a, this.h.o));
    }

    @Override
    public void b(wn wn2) {
        super.b(wn2);
        for (int i2 = 0; i2 < 4; ++i2) {
            zx zx2 = this.a.b(i2);
            if (zx2 == null) continue;
            wn2.a(zx2, false);
        }
        this.f.a(0, null);
    }

    @Override
    public boolean a(wn wn2) {
        return true;
    }

    @Override
    public zx b(wn wn2, int n2) {
        zx zx2 = null;
        yg cfr_renamed_0 = (yg)this.c.get(n2);
        if (cfr_renamed_0 != null && cfr_renamed_0.e()) {
            cfr_renamed_1 = cfr_renamed_0.d();
            zx2 = cfr_renamed_1.k();
            if (n2 == 0) {
                if (!this.a(cfr_renamed_1, 9, 45, true)) {
                    return null;
                }
                cfr_renamed_0.a(cfr_renamed_1, zx2);
            } else if (n2 >= 1 && n2 < 5 ? !this.a(cfr_renamed_1, 9, 45, false) : (n2 >= 5 && n2 < 9 ? !this.a(cfr_renamed_1, 9, 45, false) : (zx2.b() instanceof yj && !((yg)this.c.get(5 + ((yj)zx2.b()).b)).e() ? !this.a(cfr_renamed_1, cfr_renamed_1 = 5 + ((yj)zx2.b()).b, cfr_renamed_1 + 1, false) : (n2 >= 9 && n2 < 36 ? !this.a(cfr_renamed_1, 36, 45, false) : (n2 >= 36 && n2 < 45 ? !this.a(cfr_renamed_1, 9, 36, false) : !this.a(cfr_renamed_1, 9, 45, false)))))) {
                return null;
            }
            if (cfr_renamed_1.b == 0) {
                cfr_renamed_0.d(null);
            } else {
                cfr_renamed_0.f();
            }
            if (cfr_renamed_1.b == zx2.b) {
                return null;
            }
            cfr_renamed_0.a(wn2, cfr_renamed_1);
        }
        return zx2;
    }

    @Override
    public boolean a(zx zx2, yg yg2) {
        return yg2.d != this.f && super.a(zx2, yg2);
    }
}

