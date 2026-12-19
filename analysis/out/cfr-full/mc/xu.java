/*
 * Decompiled with CFR 0.152.
 */
public class xu
extends xi {
    private final og a;
    private int f;
    private int g;
    private int h;
    private int i;

    public xu(wm wm2, og og2) {
        int n2;
        this.a = og2;
        this.a(new yg(og2, 0, 56, 17));
        this.a(new xt(og2, 1, 56, 53));
        this.a(new xv(wm2.d, og2, 2, 116, 35));
        for (n2 = 0; n2 < 3; ++n2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 9; ++cfr_renamed_1) {
                this.a(new yg(wm2, cfr_renamed_1 + n2 * 9 + 9, 8 + cfr_renamed_1 * 18, 84 + n2 * 18));
            }
        }
        for (n2 = 0; n2 < 9; ++n2) {
            this.a(new yg(wm2, n2, 8 + n2 * 18, 142));
        }
    }

    @Override
    public void a(xn xn2) {
        super.a(xn2);
        xn2.a((xi)this, this.a);
    }

    @Override
    public void b() {
        super.b();
        for (int i2 = 0; i2 < this.e.size(); ++i2) {
            xn xn2 = (xn)this.e.get(i2);
            if (this.f != this.a.a_(2)) {
                xn2.a((xi)this, 2, this.a.a_(2));
            }
            if (this.h != this.a.a_(0)) {
                xn2.a((xi)this, 0, this.a.a_(0));
            }
            if (this.i != this.a.a_(1)) {
                xn2.a((xi)this, 1, this.a.a_(1));
            }
            if (this.g == this.a.a_(3)) continue;
            xn2.a((xi)this, 3, this.a.a_(3));
        }
        this.f = this.a.a_(2);
        this.h = this.a.a_(0);
        this.i = this.a.a_(1);
        this.g = this.a.a_(3);
    }

    @Override
    public void b(int n2, int n3) {
        this.a.b(n2, n3);
    }

    @Override
    public boolean a(wn wn2) {
        return this.a.a(wn2);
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
            } else if (n2 == 1 || n2 == 0 ? !this.a(cfr_renamed_1, 3, 39, false) : (abo.a().a(cfr_renamed_1) != null ? !this.a(cfr_renamed_1, 0, 1, false) : (alh.c(cfr_renamed_1) ? !this.a(cfr_renamed_1, 1, 2, false) : (n2 >= 3 && n2 < 30 ? !this.a(cfr_renamed_1, 30, 39, false) : n2 >= 30 && n2 < 39 && !this.a(cfr_renamed_1, 3, 30, false))))) {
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
}

