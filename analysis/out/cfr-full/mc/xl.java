/*
 * Decompiled with CFR 0.152.
 */
public class xl
extends xi {
    private og a;
    private final a f;

    public xl(og og2, og og3) {
        this.a = og3;
        this.f = new a(og3, 0, 136, 110);
        this.a(this.f);
        int n2 = 36;
        cfr_renamed_1 = 137;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 3; ++cfr_renamed_1) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 9; ++cfr_renamed_1) {
                this.a(new yg(og2, cfr_renamed_1 + cfr_renamed_1 * 9 + 9, n2 + cfr_renamed_1 * 18, cfr_renamed_1 + cfr_renamed_1 * 18));
            }
        }
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 9; ++cfr_renamed_1) {
            this.a(new yg(og2, cfr_renamed_1, n2 + cfr_renamed_1 * 18, 58 + cfr_renamed_1));
        }
    }

    @Override
    public void a(xn xn2) {
        super.a(xn2);
        xn2.a((xi)this, this.a);
    }

    @Override
    public void b(int n2, int n3) {
        this.a.b(n2, n3);
    }

    public og e() {
        return this.a;
    }

    @Override
    public void b(wn wn2) {
        super.b(wn2);
        if (wn2 == null || wn2.o.D) {
            return;
        }
        zx zx2 = this.f.a(this.f.a());
        if (zx2 != null) {
            wn2.a(zx2, false);
        }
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
            if (n2 == 0) {
                if (!this.a(cfr_renamed_1, 1, 37, true)) {
                    return null;
                }
                cfr_renamed_0.a(cfr_renamed_1, zx2);
            } else if (!this.f.e() && this.f.a(cfr_renamed_1) && cfr_renamed_1.b == 1 ? !this.a(cfr_renamed_1, 0, 1, false) : (n2 >= 1 && n2 < 28 ? !this.a(cfr_renamed_1, 28, 37, false) : (n2 >= 28 && n2 < 37 ? !this.a(cfr_renamed_1, 1, 28, false) : !this.a(cfr_renamed_1, 1, 37, false)))) {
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

    class a
    extends yg {
        public a(og og2, int n2, int n3, int n4) {
            super(og2, n2, n3, n4);
        }

        @Override
        public boolean a(zx zx2) {
            if (zx2 != null) {
                return zx2.b() == zy.bO || zx2.b() == zy.i || zx2.b() == zy.k || zx2.b() == zy.j;
            }
            return false;
        }

        @Override
        public int a() {
            return 1;
        }
    }
}

