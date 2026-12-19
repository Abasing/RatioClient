/*
 * Decompiled with CFR 0.152.
 */
public class yb
extends xi {
    private acy a;
    private ya f;
    private final adm g;

    public yb(wm wm2, acy acy2, adm adm2) {
        int n2;
        this.a = acy2;
        this.g = adm2;
        this.f = new ya(wm2.d, acy2);
        this.a(new yg(this.f, 0, 36, 53));
        this.a(new yg(this.f, 1, 62, 53));
        this.a(new yc(wm2.d, acy2, this.f, 2, 120, 53));
        for (n2 = 0; n2 < 3; ++n2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 9; ++cfr_renamed_1) {
                this.a(new yg(wm2, cfr_renamed_1 + n2 * 9 + 9, 8 + cfr_renamed_1 * 18, 84 + n2 * 18));
            }
        }
        for (n2 = 0; n2 < 9; ++n2) {
            this.a(new yg(wm2, n2, 8 + n2 * 18, 142));
        }
    }

    public ya e() {
        return this.f;
    }

    @Override
    public void a(xn xn2) {
        super.a(xn2);
    }

    @Override
    public void b() {
        super.b();
    }

    @Override
    public void a(og og2) {
        this.f.h();
        super.a(og2);
    }

    public void d(int n2) {
        this.f.d(n2);
    }

    @Override
    public void b(int n2, int n3) {
    }

    @Override
    public boolean a(wn wn2) {
        return this.a.v_() == wn2;
    }

    @Override
    public zx b(wn wn2, int n2) {
        zx zx2 = null;
        yg cfr_renamed_0 = (yg)this.c.get(n2);
        if (cfr_renamed_0 != null && cfr_renamed_0.e()) {
            cfr_renamed_1 = cfr_renamed_0.d();
            zx2 = cfr_renamed_1.k();
            if (n2 == 2) {
                if (!this.a(cfr_renamed_1, 3, 39, true)) {
                    return null;
                }
                cfr_renamed_0.a(cfr_renamed_1, zx2);
            } else if (n2 == 0 || n2 == 1 ? !this.a(cfr_renamed_1, 3, 39, false) : (n2 >= 3 && n2 < 30 ? !this.a(cfr_renamed_1, 30, 39, false) : n2 >= 30 && n2 < 39 && !this.a(cfr_renamed_1, 3, 30, false))) {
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
    public void b(wn wn2) {
        super.b(wn2);
        this.a.a_((wn)null);
        super.b(wn2);
        if (this.g.D) {
            return;
        }
        zx zx2 = this.f.b(0);
        if (zx2 != null) {
            wn2.a(zx2, false);
        }
        if ((zx2 = this.f.b(1)) != null) {
            wn2.a(zx2, false);
        }
    }
}

