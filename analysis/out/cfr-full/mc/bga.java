/*
 * Decompiled with CFR 0.152.
 */
public class bga {
    protected final bfr a;
    protected final adm b;
    protected int c;
    protected int d;
    protected int e;
    public bht[] f;

    public bga(adm adm2, int n2, bfr bfr2, bhu bhu2) {
        this.a = bfr2;
        this.b = adm2;
        this.a(n2);
        this.a(bhu2);
    }

    protected void a(bhu bhu2) {
        int n2 = this.d * this.c * this.e;
        this.f = new bht[n2];
        cfr_renamed_1 = 0;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < this.d; ++cfr_renamed_1) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < this.c; ++cfr_renamed_1) {
                for (cfr_renamed_1 = 0; cfr_renamed_1 < this.e; ++cfr_renamed_1) {
                    cfr_renamed_1 = (cfr_renamed_1 * this.c + cfr_renamed_1) * this.d + cfr_renamed_1;
                    cj cj2 = new cj(cfr_renamed_1 * 16, cfr_renamed_1 * 16, cfr_renamed_1 * 16);
                    this.f[cfr_renamed_1] = bhu2.a(this.b, this.a, cj2, cfr_renamed_1++);
                }
            }
        }
    }

    public void a() {
        for (bht bht2 : this.f) {
            bht2.a();
        }
    }

    protected void a(int n2) {
        this.d = cfr_renamed_1 = n2 * 2 + 1;
        this.c = 16;
        this.e = cfr_renamed_1;
    }

    public void a(double d2, double d3) {
        int n2 = ns.c(d2) - 8;
        cfr_renamed_1 = ns.c(d3) - 8;
        cfr_renamed_1 = this.d * 16;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < this.d; ++cfr_renamed_1) {
            cfr_renamed_1 = this.a(n2, cfr_renamed_1, cfr_renamed_1);
            for (cfr_renamed_1 = 0; cfr_renamed_1 < this.e; ++cfr_renamed_1) {
                cfr_renamed_1 = this.a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
                for (cfr_renamed_1 = 0; cfr_renamed_1 < this.c; ++cfr_renamed_1) {
                    cfr_renamed_1 = cfr_renamed_1 * 16;
                    cj cj2 = new cj(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
                    bht cfr_renamed_0 = this.f[(cfr_renamed_1 * this.c + cfr_renamed_1) * this.d + cfr_renamed_1];
                    if (cj2.equals(cfr_renamed_0.j())) continue;
                    cfr_renamed_0.a(cj2);
                }
            }
        }
    }

    private int a(int n2, int n3, int n4) {
        cfr_renamed_1 = n4 * 16;
        cfr_renamed_1 = cfr_renamed_1 - n2 + n3 / 2;
        if (cfr_renamed_1 < 0) {
            cfr_renamed_1 -= n3 - 1;
        }
        return cfr_renamed_1 - cfr_renamed_1 / n3 * n3;
    }

    public void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        cfr_renamed_1 = ns.a(n2, 16);
        cfr_renamed_1 = ns.a(n3, 16);
        cfr_renamed_1 = ns.a(n4, 16);
        cfr_renamed_1 = ns.a(n5, 16);
        cfr_renamed_1 = ns.a(n6, 16);
        cfr_renamed_1 = ns.a(n7, 16);
        for (cfr_renamed_1 = cfr_renamed_1; cfr_renamed_1 <= cfr_renamed_1; ++cfr_renamed_1) {
            cfr_renamed_1 = cfr_renamed_1 % this.d;
            if (cfr_renamed_1 < 0) {
                cfr_renamed_1 += this.d;
            }
            for (cfr_renamed_1 = cfr_renamed_1; cfr_renamed_1 <= cfr_renamed_1; ++cfr_renamed_1) {
                cfr_renamed_1 = cfr_renamed_1 % this.c;
                if (cfr_renamed_1 < 0) {
                    cfr_renamed_1 += this.c;
                }
                for (cfr_renamed_1 = cfr_renamed_1; cfr_renamed_1 <= cfr_renamed_1; ++cfr_renamed_1) {
                    cfr_renamed_1 = cfr_renamed_1 % this.e;
                    if (cfr_renamed_1 < 0) {
                        cfr_renamed_1 += this.e;
                    }
                    cfr_renamed_1 = (cfr_renamed_1 * this.c + cfr_renamed_1) * this.d + cfr_renamed_1;
                    bht bht2 = this.f[cfr_renamed_1];
                    bht2.a(true);
                }
            }
        }
    }

    protected bht a(cj cj2) {
        int n2 = ns.a(cj2.n(), 16);
        cfr_renamed_1 = ns.a(cj2.o(), 16);
        cfr_renamed_1 = ns.a(cj2.p(), 16);
        if (cfr_renamed_1 < 0 || cfr_renamed_1 >= this.c) {
            return null;
        }
        if ((n2 %= this.d) < 0) {
            n2 += this.d;
        }
        if ((cfr_renamed_1 %= this.e) < 0) {
            cfr_renamed_1 += this.e;
        }
        cfr_renamed_1 = (cfr_renamed_1 * this.c + cfr_renamed_1) * this.d + n2;
        return this.f[cfr_renamed_1];
    }
}

