/*
 * Decompiled with CFR 0.152.
 */
public class xv
extends yg {
    private wn a;
    private int b;

    public xv(wn wn2, og og2, int n2, int n3, int n4) {
        super(og2, n2, n3, n4);
        this.a = wn2;
    }

    @Override
    public boolean a(zx zx2) {
        return false;
    }

    @Override
    public zx a(int n2) {
        if (this.e()) {
            this.b += Math.min(n2, this.d().b);
        }
        return super.a(n2);
    }

    @Override
    public void a(wn wn2, zx zx2) {
        this.c(zx2);
        super.a(wn2, zx2);
    }

    @Override
    protected void a(zx zx2, int n2) {
        this.b += n2;
        this.c(zx2);
    }

    @Override
    protected void c(zx zx2) {
        zx2.a(this.a.o, this.a, this.b);
        if (!this.a.o.D) {
            int n2 = this.b;
            float cfr_renamed_0 = abo.a().b(zx2);
            if (cfr_renamed_0 == 0.0f) {
                n2 = 0;
            } else if (cfr_renamed_0 < 1.0f) {
                cfr_renamed_1 = ns.d((float)n2 * cfr_renamed_0);
                if (cfr_renamed_1 < ns.f((float)n2 * cfr_renamed_0) && Math.random() < (double)((float)n2 * cfr_renamed_0 - (float)cfr_renamed_1)) {
                    ++cfr_renamed_1;
                }
                n2 = cfr_renamed_1;
            }
            while (n2 > 0) {
                cfr_renamed_1 = pp.a(n2);
                n2 -= cfr_renamed_1;
                this.a.o.d(new pp(this.a.o, this.a.s, this.a.t + 0.5, this.a.u + 0.5, cfr_renamed_1));
            }
        }
        this.b = 0;
        if (zx2.b() == zy.j) {
            this.a.b(mr.k);
        }
        if (zx2.b() == zy.aV) {
            this.a.b(mr.p);
        }
    }
}

