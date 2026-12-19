/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bhu
 *  cj
 *  ns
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
        int n3 = 0;
        for (int i2 = 0; i2 < this.c; ++i2) {
            for (int i3 = 0; i3 < this.d; ++i3) {
                for (int i4 = 0; i4 < this.e; ++i4) {
                    int n4 = (i4 * this.c + i2) * this.d + i3;
                    bht bht2 = bhu2.a(this.b, this.a, cj.a, n3++);
                    bht2.setPosition(i3 * 16, i2 * 16, i4 * 16);
                    this.f[n4] = bht2;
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
        int n3;
        this.d = n3 = n2 * 2 + 1;
        this.c = 16;
        this.e = n3;
    }

    public void a(double d2, double d3) {
        int n2 = ns.c((double)d2) - 8;
        int n3 = ns.c((double)d3) - 8;
        int n4 = this.d * 16;
        for (int i2 = 0; i2 < this.d; ++i2) {
            int n5 = this.a(n2, n4, i2);
            for (int i3 = 0; i3 < this.e; ++i3) {
                int n6 = this.a(n3, n4, i3);
                for (int i4 = 0; i4 < this.c; ++i4) {
                    int n7 = i4 * 16;
                    bht bht2 = this.f[(i3 * this.c + i4) * this.d + i2];
                    cj cj2 = bht2.j();
                    if (n5 == cj2.n() && n7 == cj2.o() && n6 == cj2.p()) continue;
                    bht2.setPosition(n5, n7, n6);
                }
            }
        }
    }

    private int a(int n2, int n3, int n4) {
        int n5 = n4 * 16;
        int n6 = n5 - n2 + n3 / 2;
        if (n6 < 0) {
            n6 -= n3 - 1;
        }
        return n5 - n6 / n3 * n3;
    }

    public void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = ns.a((int)n2, (int)16);
        int n9 = ns.a((int)n3, (int)16);
        int n10 = ns.a((int)n4, (int)16);
        int n11 = ns.a((int)n5, (int)16);
        int n12 = ns.a((int)n6, (int)16);
        int n13 = ns.a((int)n7, (int)16);
        for (int i2 = n8; i2 <= n11; ++i2) {
            int n14 = i2 % this.d;
            if (n14 < 0) {
                n14 += this.d;
            }
            for (int i3 = n9; i3 <= n12; ++i3) {
                int n15 = i3 % this.c;
                if (n15 < 0) {
                    n15 += this.c;
                }
                for (int i4 = n10; i4 <= n13; ++i4) {
                    int n16 = i4 % this.e;
                    if (n16 < 0) {
                        n16 += this.e;
                    }
                    int n17 = (n16 * this.c + n15) * this.d + n14;
                    bht bht2 = this.f[n17];
                    bht2.a(true);
                }
            }
        }
    }

    public bht getRenderChunk(int n2, int n3, int n4) {
        int n5 = ns.a((int)n2, (int)16);
        int n6 = ns.a((int)n3, (int)16);
        int n7 = ns.a((int)n4, (int)16);
        if (n6 >= 0 && n6 < this.c) {
            if ((n5 %= this.d) < 0) {
                n5 += this.d;
            }
            if ((n7 %= this.e) < 0) {
                n7 += this.e;
            }
            int n8 = (n7 * this.c + n6) * this.d + n5;
            return this.f[n8];
        }
        return null;
    }

    public bht a(cj cj2) {
        return this.getRenderChunk(cj2.n(), cj2.o(), cj2.p());
    }
}

