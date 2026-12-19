/*
 * Decompiled with CFR 0.152.
 */
public class xx
extends xi {
    private og a;
    private tp f;

    public xx(og og2, og og3, final tp tp2, wn wn2) {
        this.a = og3;
        this.f = tp2;
        int n2 = 3;
        og3.b(wn2);
        cfr_renamed_1 = (n2 - 4) * 18;
        this.a(new yg(og3, 0, 8, 18){

            @Override
            public boolean a(zx zx2) {
                return super.a(zx2) && zx2.b() == zy.aA && !this.e();
            }
        });
        this.a(new yg(og3, 1, 8, 36){

            @Override
            public boolean a(zx zx2) {
                return super.a(zx2) && tp2.cO() && tp.a(zx2.b());
            }

            @Override
            public boolean b() {
                return tp2.cO();
            }
        });
        if (tp2.cw()) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
                for (cfr_renamed_1 = 0; cfr_renamed_1 < 5; ++cfr_renamed_1) {
                    this.a(new yg(og3, 2 + cfr_renamed_1 + cfr_renamed_1 * 5, 80 + cfr_renamed_1 * 18, 18 + cfr_renamed_1 * 18));
                }
            }
        }
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 3; ++cfr_renamed_1) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 9; ++cfr_renamed_1) {
                this.a(new yg(og2, cfr_renamed_1 + cfr_renamed_1 * 9 + 9, 8 + cfr_renamed_1 * 18, 102 + cfr_renamed_1 * 18 + cfr_renamed_1));
            }
        }
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 9; ++cfr_renamed_1) {
            this.a(new yg(og2, cfr_renamed_1, 8 + cfr_renamed_1 * 18, 160 + cfr_renamed_1));
        }
    }

    @Override
    public boolean a(wn wn2) {
        return this.a.a(wn2) && this.f.ai() && this.f.g((pk)wn2) < 8.0f;
    }

    @Override
    public zx b(wn wn2, int n2) {
        zx zx2 = null;
        yg cfr_renamed_0 = (yg)this.c.get(n2);
        if (cfr_renamed_0 != null && cfr_renamed_0.e()) {
            cfr_renamed_1 = cfr_renamed_0.d();
            zx2 = cfr_renamed_1.k();
            if (n2 < this.a.o_() ? !this.a(cfr_renamed_1, this.a.o_(), this.c.size(), true) : (this.a(1).a(cfr_renamed_1) && !this.a(1).e() ? !this.a(cfr_renamed_1, 1, 2, false) : (this.a(0).a(cfr_renamed_1) ? !this.a(cfr_renamed_1, 0, 1, false) : this.a.o_() <= 2 || !this.a(cfr_renamed_1, 2, this.a.o_(), false)))) {
                return null;
            }
            if (cfr_renamed_1.b == 0) {
                cfr_renamed_0.d(null);
            } else {
                cfr_renamed_0.f();
            }
        }
        return zx2;
    }

    @Override
    public void b(wn wn2) {
        super.b(wn2);
        this.a.c(wn2);
    }
}

