/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Random;

public class aob
implements amv {
    private Random h;
    private arc i;
    private arc j;
    private arc k;
    public arc a;
    public arc b;
    private adm l;
    private double[] m;
    private ady[] n;
    double[] c;
    double[] d;
    double[] e;
    double[] f;
    double[] g;

    public aob(adm adm2, long l2) {
        this.l = adm2;
        this.h = new Random(l2);
        this.i = new arc(this.h, 16);
        this.j = new arc(this.h, 16);
        this.k = new arc(this.h, 8);
        this.a = new arc(this.h, 10);
        this.b = new arc(this.h, 16);
    }

    public void a(int n2, int n3, ans ans2) {
        int n4 = 2;
        cfr_renamed_1 = n4 + 1;
        cfr_renamed_1 = 33;
        cfr_renamed_1 = n4 + 1;
        this.m = this.a(this.m, n2 * n4, 0, n3 * n4, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n4; ++cfr_renamed_1) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n4; ++cfr_renamed_1) {
                for (cfr_renamed_1 = 0; cfr_renamed_1 < 32; ++cfr_renamed_1) {
                    double d2 = 0.25;
                    cfr_renamed_1 = this.m[((cfr_renamed_1 + 0) * cfr_renamed_1 + cfr_renamed_1 + 0) * cfr_renamed_1 + cfr_renamed_1 + 0];
                    cfr_renamed_1 = this.m[((cfr_renamed_1 + 0) * cfr_renamed_1 + cfr_renamed_1 + 1) * cfr_renamed_1 + cfr_renamed_1 + 0];
                    cfr_renamed_1 = this.m[((cfr_renamed_1 + 1) * cfr_renamed_1 + cfr_renamed_1 + 0) * cfr_renamed_1 + cfr_renamed_1 + 0];
                    cfr_renamed_1 = this.m[((cfr_renamed_1 + 1) * cfr_renamed_1 + cfr_renamed_1 + 1) * cfr_renamed_1 + cfr_renamed_1 + 0];
                    cfr_renamed_1 = (this.m[((cfr_renamed_1 + 0) * cfr_renamed_1 + cfr_renamed_1 + 0) * cfr_renamed_1 + cfr_renamed_1 + 1] - cfr_renamed_1) * d2;
                    cfr_renamed_1 = (this.m[((cfr_renamed_1 + 0) * cfr_renamed_1 + cfr_renamed_1 + 1) * cfr_renamed_1 + cfr_renamed_1 + 1] - cfr_renamed_1) * d2;
                    cfr_renamed_1 = (this.m[((cfr_renamed_1 + 1) * cfr_renamed_1 + cfr_renamed_1 + 0) * cfr_renamed_1 + cfr_renamed_1 + 1] - cfr_renamed_1) * d2;
                    cfr_renamed_1 = (this.m[((cfr_renamed_1 + 1) * cfr_renamed_1 + cfr_renamed_1 + 1) * cfr_renamed_1 + cfr_renamed_1 + 1] - cfr_renamed_1) * d2;
                    for (int i2 = 0; i2 < 4; ++i2) {
                        double d3 = 0.125;
                        cfr_renamed_1 = cfr_renamed_1;
                        cfr_renamed_1 = cfr_renamed_1;
                        cfr_renamed_1 = (cfr_renamed_1 - cfr_renamed_1) * d3;
                        cfr_renamed_1 = (cfr_renamed_1 - cfr_renamed_1) * d3;
                        for (int i3 = 0; i3 < 8; ++i3) {
                            double d4 = 0.125;
                            cfr_renamed_1 = cfr_renamed_1;
                            cfr_renamed_1 = (cfr_renamed_1 - cfr_renamed_1) * d4;
                            for (int i4 = 0; i4 < 8; ++i4) {
                                alz alz2 = null;
                                if (cfr_renamed_1 > 0.0) {
                                    alz2 = afi.bH.Q();
                                }
                                int cfr_renamed_0 = i3 + cfr_renamed_1 * 8;
                                int cfr_renamed_2 = i2 + cfr_renamed_1 * 4;
                                int cfr_renamed_4 = i4 + cfr_renamed_1 * 8;
                                ans2.a(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, alz2);
                                cfr_renamed_1 += cfr_renamed_1;
                            }
                            cfr_renamed_1 += cfr_renamed_1;
                            cfr_renamed_1 += cfr_renamed_1;
                        }
                        cfr_renamed_1 += cfr_renamed_1;
                        cfr_renamed_1 += cfr_renamed_1;
                        cfr_renamed_1 += cfr_renamed_1;
                        cfr_renamed_1 += cfr_renamed_1;
                    }
                }
            }
        }
    }

    public void a(ans ans2) {
        for (int i2 = 0; i2 < 16; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 16; ++cfr_renamed_1) {
                cfr_renamed_1 = 1;
                n2 = -1;
                alz alz2 = afi.bH.Q();
                cfr_renamed_1 = afi.bH.Q();
                for (int i3 = 127; i3 >= 0; --i3) {
                    int n2;
                    alz alz3 = ans2.a(i2, i3, cfr_renamed_1);
                    if (alz3.c().t() == arm.a) {
                        n2 = -1;
                        continue;
                    }
                    if (alz3.c() != afi.b) continue;
                    if (n2 == -1) {
                        if (cfr_renamed_1 <= 0) {
                            alz2 = afi.a.Q();
                            cfr_renamed_1 = afi.bH.Q();
                        }
                        n2 = cfr_renamed_1;
                        if (i3 >= 0) {
                            ans2.a(i2, i3, cfr_renamed_1, alz2);
                            continue;
                        }
                        ans2.a(i2, i3, cfr_renamed_1, cfr_renamed_1);
                        continue;
                    }
                    if (n2 <= 0) continue;
                    --n2;
                    ans2.a(i2, i3, cfr_renamed_1, cfr_renamed_1);
                }
            }
        }
    }

    @Override
    public amy d(int n2, int n3) {
        this.h.setSeed((long)n2 * 341873128712L + (long)n3 * 132897987541L);
        ans ans2 = new ans();
        this.n = this.l.v().b(this.n, n2 * 16, n3 * 16, 16, 16);
        this.a(n2, n3, ans2);
        this.a(ans2);
        amy cfr_renamed_0 = new amy(this.l, ans2, n2, n3);
        byte[] cfr_renamed_2 = cfr_renamed_0.k();
        for (int i2 = 0; i2 < cfr_renamed_2.length; ++i2) {
            cfr_renamed_2[i2] = (byte)this.n[i2].az;
        }
        cfr_renamed_0.b();
        return cfr_renamed_0;
    }

    private double[] a(double[] dArray2, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (dArray2 == null) {
            double[] dArray2 = new double[n5 * n6 * n7];
        }
        double d2 = 684.412;
        cfr_renamed_1 = 684.412;
        this.f = this.a.a(this.f, n2, n4, n5, n7, 1.121, 1.121, 0.5);
        this.g = this.b.a(this.g, n2, n4, n5, n7, 200.0, 200.0, 0.5);
        this.c = this.k.a(this.c, n2, n3, n4, n5, n6, n7, (d2 *= 2.0) / 80.0, cfr_renamed_1 / 160.0, d2 / 80.0);
        this.d = this.i.a(this.d, n2, n3, n4, n5, n6, n7, d2, cfr_renamed_1, d2);
        this.e = this.j.a(this.e, n2, n3, n4, n5, n6, n7, d2, cfr_renamed_1, d2);
        int cfr_renamed_0 = 0;
        for (int i2 = 0; i2 < n5; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n7; ++cfr_renamed_1) {
                float f2 = (float)(i2 + n2) / 1.0f;
                cfr_renamed_1 = (float)(cfr_renamed_1 + n4) / 1.0f;
                cfr_renamed_1 = 100.0f - ns.c(f2 * f2 + cfr_renamed_1 * cfr_renamed_1) * 8.0f;
                if (cfr_renamed_1 > 80.0f) {
                    cfr_renamed_1 = 80.0f;
                }
                if (cfr_renamed_1 < -100.0f) {
                    cfr_renamed_1 = -100.0f;
                }
                for (int i3 = 0; i3 < n6; ++i3) {
                    double d3 = 0.0;
                    cfr_renamed_1 = this.d[cfr_renamed_0] / 512.0;
                    cfr_renamed_1 = this.e[cfr_renamed_0] / 512.0;
                    cfr_renamed_1 = (this.c[cfr_renamed_0] / 10.0 + 1.0) / 2.0;
                    d3 = cfr_renamed_1 < 0.0 ? cfr_renamed_1 : (cfr_renamed_1 > 1.0 ? cfr_renamed_1 : cfr_renamed_1 + (cfr_renamed_1 - cfr_renamed_1) * cfr_renamed_1);
                    d3 -= 8.0;
                    d3 += (double)cfr_renamed_1;
                    int cfr_renamed_2 = 2;
                    if (i3 > n6 / 2 - cfr_renamed_2) {
                        cfr_renamed_1 = (float)(i3 - (n6 / 2 - cfr_renamed_2)) / 64.0f;
                        cfr_renamed_1 = ns.a(cfr_renamed_1, 0.0, 1.0);
                        d3 = d3 * (1.0 - cfr_renamed_1) + -3000.0 * cfr_renamed_1;
                    }
                    if (i3 < (cfr_renamed_2 = 8)) {
                        cfr_renamed_1 = (float)(cfr_renamed_2 - i3) / ((float)cfr_renamed_2 - 1.0f);
                        d3 = d3 * (1.0 - cfr_renamed_1) + -30.0 * cfr_renamed_1;
                    }
                    dArray2[cfr_renamed_0] = d3;
                    ++cfr_renamed_0;
                }
            }
        }
        return dArray2;
    }

    @Override
    public boolean a(int n2, int n3) {
        return true;
    }

    @Override
    public void a(amv amv2, int n2, int n3) {
        agr.N = true;
        cj cj2 = new cj(n2 * 16, 0, n3 * 16);
        this.l.b(cj2.a(16, 0, 16)).a(this.l, this.l.s, cj2);
        agr.N = false;
    }

    @Override
    public boolean a(amv amv2, amy amy2, int n2, int n3) {
        return false;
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
        return this.l.b(cj2).a(pt2);
    }

    @Override
    public cj a(adm adm2, String string, cj cj2) {
        return null;
    }

    @Override
    public int g() {
        return 0;
    }

    @Override
    public void a(amy amy2, int n2, int n3) {
    }

    @Override
    public amy a(cj cj2) {
        return this.d(cj2.n() >> 4, cj2.p() >> 4);
    }
}

