/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Random;

public class aoa
implements amv {
    private Random h;
    private arc i;
    private arc j;
    private arc k;
    private ard l;
    public arc a;
    public arc b;
    public arc c;
    private adm m;
    private final boolean n;
    private adr o;
    private final double[] p;
    private final float[] q;
    private ant r;
    private afh s = afi.j;
    private double[] t = new double[256];
    private any u = new anx();
    private aqo v = new aqo();
    private aqv w = new aqv();
    private aqf x = new aqf();
    private aqm y = new aqm();
    private any z = new anr();
    private aqk A = new aqk();
    private ady[] B;
    double[] d;
    double[] e;
    double[] f;
    double[] g;

    public aoa(adm adm2, long l2, boolean bl2, String string2) {
        String string2;
        this.m = adm2;
        this.n = bl2;
        this.o = adm2.P().u();
        this.h = new Random(l2);
        this.i = new arc(this.h, 16);
        this.j = new arc(this.h, 16);
        this.k = new arc(this.h, 8);
        this.l = new ard(this.h, 4);
        this.a = new arc(this.h, 10);
        this.b = new arc(this.h, 16);
        this.c = new arc(this.h, 8);
        this.p = new double[825];
        this.q = new float[25];
        for (int i2 = -2; i2 <= 2; ++i2) {
            for (cfr_renamed_1 = -2; cfr_renamed_1 <= 2; ++cfr_renamed_1) {
                this.q[i2 + 2 + (cfr_renamed_1 + 2) * 5] = cfr_renamed_1 = 10.0f / ns.c((float)(i2 * i2 + cfr_renamed_1 * cfr_renamed_1) + 0.2f);
            }
        }
        if (string2 != null) {
            this.r = ant.a.a(string2).b();
            this.s = this.r.E ? afi.l : afi.j;
            adm2.b(this.r.q);
        }
    }

    public void a(int n2, int n3, ans ans2) {
        this.B = this.m.v().a(this.B, n2 * 4 - 2, n3 * 4 - 2, 10, 10);
        this.a(n2 * 4, 0, n3 * 4);
        for (int i2 = 0; i2 < 4; ++i2) {
            cfr_renamed_1 = i2 * 5;
            cfr_renamed_1 = (i2 + 1) * 5;
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 4; ++cfr_renamed_1) {
                cfr_renamed_1 = (cfr_renamed_1 + cfr_renamed_1) * 33;
                cfr_renamed_1 = (cfr_renamed_1 + cfr_renamed_1 + 1) * 33;
                cfr_renamed_1 = (cfr_renamed_1 + cfr_renamed_1) * 33;
                cfr_renamed_1 = (cfr_renamed_1 + cfr_renamed_1 + 1) * 33;
                for (cfr_renamed_1 = 0; cfr_renamed_1 < 32; ++cfr_renamed_1) {
                    double d2 = 0.125;
                    cfr_renamed_1 = this.p[cfr_renamed_1 + cfr_renamed_1];
                    cfr_renamed_1 = this.p[cfr_renamed_1 + cfr_renamed_1];
                    cfr_renamed_1 = this.p[cfr_renamed_1 + cfr_renamed_1];
                    cfr_renamed_1 = this.p[cfr_renamed_1 + cfr_renamed_1];
                    d3 = (this.p[cfr_renamed_1 + cfr_renamed_1 + 1] - cfr_renamed_1) * d2;
                    cfr_renamed_1 = (this.p[cfr_renamed_1 + cfr_renamed_1 + 1] - cfr_renamed_1) * d2;
                    cfr_renamed_1 = (this.p[cfr_renamed_1 + cfr_renamed_1 + 1] - cfr_renamed_1) * d2;
                    cfr_renamed_1 = (this.p[cfr_renamed_1 + cfr_renamed_1 + 1] - cfr_renamed_1) * d2;
                    for (int i3 = 0; i3 < 8; ++i3) {
                        double d3;
                        double d4 = 0.25;
                        cfr_renamed_1 = cfr_renamed_1;
                        cfr_renamed_1 = cfr_renamed_1;
                        d5 = (cfr_renamed_1 - cfr_renamed_1) * d4;
                        cfr_renamed_1 = (cfr_renamed_1 - cfr_renamed_1) * d4;
                        for (int i4 = 0; i4 < 4; ++i4) {
                            double d5;
                            double d6 = 0.25;
                            cfr_renamed_1 = cfr_renamed_1;
                            cfr_renamed_1 = (cfr_renamed_1 - cfr_renamed_1) * d6;
                            cfr_renamed_1 -= cfr_renamed_1;
                            for (int i5 = 0; i5 < 4; ++i5) {
                                double d7;
                                cfr_renamed_1 += cfr_renamed_1;
                                if (d7 > 0.0) {
                                    ans2.a(i2 * 4 + i4, cfr_renamed_1 * 8 + i3, cfr_renamed_1 * 4 + i5, afi.b.Q());
                                    continue;
                                }
                                if (cfr_renamed_1 * 8 + i3 >= this.r.q) continue;
                                ans2.a(i2 * 4 + i4, cfr_renamed_1 * 8 + i3, cfr_renamed_1 * 4 + i5, this.s.Q());
                            }
                            cfr_renamed_1 += d5;
                            cfr_renamed_1 += cfr_renamed_1;
                        }
                        cfr_renamed_1 += d3;
                        cfr_renamed_1 += cfr_renamed_1;
                        cfr_renamed_1 += cfr_renamed_1;
                        cfr_renamed_1 += cfr_renamed_1;
                    }
                }
            }
        }
    }

    public void a(int n2, int n3, ans ans2, ady[] adyArray) {
        double d2 = 0.03125;
        this.t = this.l.a(this.t, n2 * 16, n3 * 16, 16, 16, d2 * 2.0, d2 * 2.0, 1.0);
        for (int i2 = 0; i2 < 16; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 16; ++cfr_renamed_1) {
                ady ady2 = adyArray[cfr_renamed_1 + i2 * 16];
                ady2.a(this.m, this.h, ans2, n2 * 16 + i2, n3 * 16 + cfr_renamed_1, this.t[cfr_renamed_1 + i2 * 16]);
            }
        }
    }

    @Override
    public amy d(int n2, int n3) {
        this.h.setSeed((long)n2 * 341873128712L + (long)n3 * 132897987541L);
        ans ans2 = new ans();
        this.a(n2, n3, ans2);
        this.B = this.m.v().b(this.B, n2 * 16, n3 * 16, 16, 16);
        this.a(n2, n3, ans2, this.B);
        if (this.r.r) {
            this.u.a(this, this.m, n2, n3, ans2);
        }
        if (this.r.z) {
            this.z.a(this, this.m, n2, n3, ans2);
        }
        if (this.r.w && this.n) {
            this.x.a(this, this.m, n2, n3, ans2);
        }
        if (this.r.v && this.n) {
            this.w.a(this, this.m, n2, n3, ans2);
        }
        if (this.r.u && this.n) {
            this.v.a(this, this.m, n2, n3, ans2);
        }
        if (this.r.x && this.n) {
            this.y.a(this, this.m, n2, n3, ans2);
        }
        if (this.r.y && this.n) {
            this.A.a(this, this.m, n2, n3, ans2);
        }
        amy cfr_renamed_0 = new amy(this.m, ans2, n2, n3);
        byte[] cfr_renamed_2 = cfr_renamed_0.k();
        for (int i2 = 0; i2 < cfr_renamed_2.length; ++i2) {
            cfr_renamed_2[i2] = (byte)this.B[i2].az;
        }
        cfr_renamed_0.b();
        return cfr_renamed_0;
    }

    private void a(int cfr_renamed_19, int n2, int cfr_renamed_17) {
        this.g = this.b.a(this.g, cfr_renamed_19, cfr_renamed_17, 5, 5, this.r.e, this.r.f, this.r.g);
        float f2 = this.r.a;
        cfr_renamed_1 = this.r.b;
        this.d = this.k.a(this.d, cfr_renamed_19, n2, cfr_renamed_17, 5, 33, 5, f2 / this.r.h, cfr_renamed_1 / this.r.i, f2 / this.r.j);
        this.e = this.i.a(this.e, cfr_renamed_19, n2, cfr_renamed_17, 5, 33, 5, f2, cfr_renamed_1, f2);
        this.f = this.j.a(this.f, cfr_renamed_19, n2, cfr_renamed_17, 5, 33, 5, f2, cfr_renamed_1, f2);
        int cfr_renamed_17 = 0;
        int cfr_renamed_19 = 0;
        int n3 = 0;
        cfr_renamed_1 = 0;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 5; ++cfr_renamed_1) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 5; ++cfr_renamed_1) {
                float f3 = 0.0f;
                cfr_renamed_1 = 0.0f;
                cfr_renamed_1 = 0.0f;
                int cfr_renamed_4 = 2;
                ady cfr_renamed_5 = this.B[cfr_renamed_1 + 2 + (cfr_renamed_1 + 2) * 10];
                for (int i2 = -cfr_renamed_4; i2 <= cfr_renamed_4; ++i2) {
                    for (cfr_renamed_1 = -cfr_renamed_4; cfr_renamed_1 <= cfr_renamed_4; ++cfr_renamed_1) {
                        ady ady2 = this.B[cfr_renamed_1 + i2 + 2 + (cfr_renamed_1 + cfr_renamed_1 + 2) * 10];
                        float cfr_renamed_6 = this.r.n + ady2.an * this.r.m;
                        float cfr_renamed_7 = this.r.p + ady2.ao * this.r.o;
                        if (this.o == adr.e && cfr_renamed_6 > 0.0f) {
                            cfr_renamed_6 = 1.0f + cfr_renamed_6 * 2.0f;
                            cfr_renamed_7 = 1.0f + cfr_renamed_7 * 4.0f;
                        }
                        float cfr_renamed_8 = this.q[i2 + 2 + (cfr_renamed_1 + 2) * 5] / (cfr_renamed_6 + 2.0f);
                        if (ady2.an > cfr_renamed_5.an) {
                            cfr_renamed_8 /= 2.0f;
                        }
                        f3 += cfr_renamed_7 * cfr_renamed_8;
                        cfr_renamed_1 += cfr_renamed_6 * cfr_renamed_8;
                        cfr_renamed_1 += cfr_renamed_8;
                    }
                }
                f3 /= cfr_renamed_1;
                cfr_renamed_1 /= cfr_renamed_1;
                f3 = f3 * 0.9f + 0.1f;
                cfr_renamed_1 = (cfr_renamed_1 * 4.0f - 1.0f) / 8.0f;
                double cfr_renamed_9 = this.g[cfr_renamed_1] / 8000.0;
                if (cfr_renamed_9 < 0.0) {
                    cfr_renamed_9 = -cfr_renamed_9 * 0.3;
                }
                if ((cfr_renamed_9 = cfr_renamed_9 * 3.0 - 2.0) < 0.0) {
                    if ((cfr_renamed_9 /= 2.0) < -1.0) {
                        cfr_renamed_9 = -1.0;
                    }
                    cfr_renamed_9 /= 1.4;
                    cfr_renamed_9 /= 2.0;
                } else {
                    if (cfr_renamed_9 > 1.0) {
                        cfr_renamed_9 = 1.0;
                    }
                    cfr_renamed_9 /= 8.0;
                }
                ++cfr_renamed_1;
                double cfr_renamed_10 = cfr_renamed_1;
                double cfr_renamed_11 = f3;
                cfr_renamed_10 += cfr_renamed_9 * 0.2;
                cfr_renamed_10 = cfr_renamed_10 * (double)this.r.k / 8.0;
                double cfr_renamed_12 = (double)this.r.k + cfr_renamed_10 * 4.0;
                for (int i3 = 0; i3 < 33; ++i3) {
                    double d2 = ((double)i3 - cfr_renamed_12) * (double)this.r.l * 128.0 / 256.0 / cfr_renamed_11;
                    if (d2 < 0.0) {
                        d2 *= 4.0;
                    }
                    cfr_renamed_1 = this.e[n3] / (double)this.r.d;
                    cfr_renamed_1 = this.f[n3] / (double)this.r.c;
                    cfr_renamed_1 = (this.d[n3] / 10.0 + 1.0) / 2.0;
                    cfr_renamed_1 = ns.b(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1) - d2;
                    if (i3 > 29) {
                        cfr_renamed_1 = (float)(i3 - 29) / 3.0f;
                        cfr_renamed_1 = cfr_renamed_1 * (1.0 - cfr_renamed_1) + -10.0 * cfr_renamed_1;
                    }
                    this.p[n3] = cfr_renamed_1;
                    ++n3;
                }
            }
        }
    }

    @Override
    public boolean a(int n2, int n3) {
        return true;
    }

    @Override
    public void a(amv amv2, int n2, int n3) {
        int n4;
        int n5;
        agr.N = true;
        n4 = n2 * 16;
        cfr_renamed_1 = n3 * 16;
        cj cfr_renamed_7 = new cj(n4, 0, cfr_renamed_1);
        ady cfr_renamed_0 = this.m.b(cfr_renamed_7.a(16, 0, 16));
        this.h.setSeed(this.m.J());
        long cfr_renamed_2 = this.h.nextLong() / 2L * 2L + 1L;
        long cfr_renamed_4 = this.h.nextLong() / 2L * 2L + 1L;
        this.h.setSeed((long)n2 * cfr_renamed_2 + (long)n3 * cfr_renamed_4 ^ this.m.J());
        boolean cfr_renamed_5 = false;
        adg cfr_renamed_6 = new adg(n2, n3);
        if (this.r.w && this.n) {
            this.x.a(this.m, this.h, cfr_renamed_6);
        }
        if (this.r.v && this.n) {
            cfr_renamed_5 = this.w.a(this.m, this.h, cfr_renamed_6);
        }
        if (this.r.u && this.n) {
            this.v.a(this.m, this.h, cfr_renamed_6);
        }
        if (this.r.x && this.n) {
            this.y.a(this.m, this.h, cfr_renamed_6);
        }
        if (this.r.y && this.n) {
            this.A.a(this.m, this.h, cfr_renamed_6);
        }
        if (cfr_renamed_0 != ady.r && cfr_renamed_0 != ady.G && this.r.A && !cfr_renamed_5 && this.h.nextInt(this.r.B) == 0) {
            n5 = this.h.nextInt(16) + 8;
            cfr_renamed_1 = this.h.nextInt(256);
            cfr_renamed_1 = this.h.nextInt(16) + 8;
            new apc(afi.j).b(this.m, this.h, cfr_renamed_7.a(n5, cfr_renamed_1, cfr_renamed_1));
        }
        if (!cfr_renamed_5 && this.h.nextInt(this.r.D / 10) == 0 && this.r.C) {
            n5 = this.h.nextInt(16) + 8;
            cfr_renamed_1 = this.h.nextInt(this.h.nextInt(248) + 8);
            cfr_renamed_1 = this.h.nextInt(16) + 8;
            if (cfr_renamed_1 < this.m.F() || this.h.nextInt(this.r.D / 8) == 0) {
                new apc(afi.l).b(this.m, this.h, cfr_renamed_7.a(n5, cfr_renamed_1, cfr_renamed_1));
            }
        }
        if (this.r.s) {
            for (n5 = 0; n5 < this.r.t; ++n5) {
                cfr_renamed_1 = this.h.nextInt(16) + 8;
                cfr_renamed_1 = this.h.nextInt(256);
                cfr_renamed_1 = this.h.nextInt(16) + 8;
                new api().b(this.m, this.h, cfr_renamed_7.a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1));
            }
        }
        cfr_renamed_0.a(this.m, this.h, new cj(n4, 0, cfr_renamed_1));
        adt.a(this.m, cfr_renamed_0, n4 + 8, cfr_renamed_1 + 8, 16, 16, this.h);
        cfr_renamed_7 = cfr_renamed_7.a(8, 0, 8);
        for (n5 = 0; n5 < 16; ++n5) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 16; ++cfr_renamed_1) {
                cj cj2 = this.m.q(cfr_renamed_7.a(n5, 0, cfr_renamed_1));
                cfr_renamed_1 = cj2.b();
                if (this.m.v(cfr_renamed_1)) {
                    this.m.a(cfr_renamed_1, afi.aI.Q(), 2);
                }
                if (!this.m.f(cj2, true)) continue;
                this.m.a(cj2, afi.aH.Q(), 2);
            }
        }
        agr.N = false;
    }

    @Override
    public boolean a(amv amv2, amy amy2, int n2, int n3) {
        boolean bl2 = false;
        if (this.r.y && this.n && amy2.w() < 3600L) {
            bl2 |= this.A.a(this.m, this.h, new adg(n2, n3));
        }
        return bl2;
    }

    @Override
    public boolean a(boolean bl2, nu nu2) {
        return true;
    }

    @Override
    public void c() {
    }

    @Override
    public boolean d() {
        return false;
    }

    @Override
    public boolean e() {
        return true;
    }

    @Override
    public String f() {
        return "RandomLevelSource";
    }

    @Override
    public List<ady.c> a(pt pt2, cj cj2) {
        ady ady2 = this.m.b(cj2);
        if (this.n) {
            if (pt2 == pt.a && this.y.a(cj2)) {
                return this.y.b();
            }
            if (pt2 == pt.a && this.r.y && this.A.a(this.m, cj2)) {
                return this.A.b();
            }
        }
        return ady2.a(pt2);
    }

    @Override
    public cj a(adm adm2, String string, cj cj2) {
        if ("Stronghold".equals(string) && this.v != null) {
            return this.v.b(adm2, cj2);
        }
        return null;
    }

    @Override
    public int g() {
        return 0;
    }

    @Override
    public void a(amy amy2, int n2, int n3) {
        if (this.r.w && this.n) {
            this.x.a(this, this.m, n2, n3, null);
        }
        if (this.r.v && this.n) {
            this.w.a(this, this.m, n2, n3, null);
        }
        if (this.r.u && this.n) {
            this.v.a(this, this.m, n2, n3, null);
        }
        if (this.r.x && this.n) {
            this.y.a(this, this.m, n2, n3, null);
        }
        if (this.r.y && this.n) {
            this.A.a(this, this.m, n2, n3, null);
        }
    }

    @Override
    public amy a(cj cj2) {
        return this.d(cj2.n() >> 4, cj2.p() >> 4);
    }
}

