/*
 * Decompiled with CFR 0.152.
 */
public class xo
extends xi {
    private og a;
    private int f;

    public xo(og og2, og og3, wn wn2) {
        this.a = og3;
        this.f = og3.o_() / 9;
        og3.b(wn2);
        int n2 = (this.f - 4) * 18;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < this.f; ++cfr_renamed_1) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 9; ++cfr_renamed_1) {
                this.a(new yg(og3, cfr_renamed_1 + cfr_renamed_1 * 9, 8 + cfr_renamed_1 * 18, 18 + cfr_renamed_1 * 18));
            }
        }
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 3; ++cfr_renamed_1) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 9; ++cfr_renamed_1) {
                this.a(new yg(og2, cfr_renamed_1 + cfr_renamed_1 * 9 + 9, 8 + cfr_renamed_1 * 18, 103 + cfr_renamed_1 * 18 + n2));
            }
        }
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 9; ++cfr_renamed_1) {
            this.a(new yg(og2, cfr_renamed_1, 8 + cfr_renamed_1 * 18, 161 + n2));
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
            if (n2 < this.f * 9 ? !this.a(cfr_renamed_1, this.f * 9, this.c.size(), true) : !this.a(cfr_renamed_1, 0, this.f * 9, false)) {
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

    public og e() {
        return this.a;
    }
}

