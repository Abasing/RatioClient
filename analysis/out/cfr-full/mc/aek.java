/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Random;

public class aek
extends ady {
    private alz[] aD;
    private long aE;
    private ard aF;
    private ard aG;
    private ard aH;
    private boolean aI;
    private boolean aJ;

    public aek(int n2, boolean bl2, boolean bl3) {
        super(n2);
        this.aI = bl2;
        this.aJ = bl3;
        this.b();
        this.a(2.0f, 0.0f);
        this.au.clear();
        this.ak = afi.m.Q().a(ajh.a, ajh.a.b);
        this.al = afi.cu.Q();
        this.as.A = -999;
        this.as.D = 20;
        this.as.F = 3;
        this.as.G = 5;
        this.as.B = 0;
        this.au.clear();
        if (bl3) {
            this.as.A = 5;
        }
    }

    @Override
    public aoh a(Random random) {
        return this.aA;
    }

    @Override
    public int c(cj cj2) {
        return 10387789;
    }

    @Override
    public int b(cj cj2) {
        return 9470285;
    }

    @Override
    public void a(adm adm2, Random random, cj cj2) {
        super.a(adm2, random, cj2);
    }

    @Override
    public void a(adm adm22, Random random, ans ans22, int n22, int n3, double d2) {
        int n22;
        adm adm22;
        if (this.aD == null || this.aE != adm22.J()) {
            this.a(adm22.J());
        }
        if (this.aF == null || this.aG == null || this.aE != adm22.J()) {
            Random random2 = new Random(this.aE);
            this.aF = new ard(random2, 4);
            this.aG = new ard(random2, 1);
        }
        this.aE = adm22.J();
        double cfr_renamed_0 = 0.0;
        if (this.aI) {
            int n4 = (n22 & 0xFFFFFFF0) + (n3 & 0xF);
            cfr_renamed_1 = (n3 & 0xFFFFFFF0) + (n22 & 0xF);
            double cfr_renamed_2 = Math.min(Math.abs(d2), this.aF.a((double)n4 * 0.25, (double)cfr_renamed_1 * 0.25));
            if (cfr_renamed_2 > 0.0) {
                cfr_renamed_0 = cfr_renamed_2 * cfr_renamed_2 * 2.5;
                double d3 = 0.001953125;
                cfr_renamed_1 = Math.abs(this.aG.a((double)n4 * d3, (double)cfr_renamed_1 * d3));
                cfr_renamed_1 = Math.ceil(cfr_renamed_1 * 50.0) + 14.0;
                if (cfr_renamed_0 > cfr_renamed_1) {
                    cfr_renamed_0 = cfr_renamed_1;
                }
                cfr_renamed_0 += 64.0;
            }
        }
        n4 = n22 & 0xF;
        cfr_renamed_1 = n3 & 0xF;
        cfr_renamed_1 = adm22.F();
        alz cfr_renamed_4 = afi.cu.Q();
        alz cfr_renamed_5 = this.al;
        cfr_renamed_1 = (int)(d2 / 3.0 + 3.0 + random.nextDouble() * 0.25);
        boolean cfr_renamed_6 = Math.cos(d2 / 3.0 * Math.PI) > 0.0;
        n5 = -1;
        boolean cfr_renamed_7 = false;
        for (cfr_renamed_1 = 255; cfr_renamed_1 >= 0; --cfr_renamed_1) {
            alz cfr_renamed_8;
            int n5;
            if (ans22.a(cfr_renamed_1, cfr_renamed_1, n4).c().t() == arm.a && cfr_renamed_1 < (int)cfr_renamed_0) {
                ans22.a(cfr_renamed_1, cfr_renamed_1, n4, afi.b.Q());
            }
            if (cfr_renamed_1 <= random.nextInt(5)) {
                ans22.a(cfr_renamed_1, cfr_renamed_1, n4, afi.h.Q());
                continue;
            }
            alz alz2 = ans22.a(cfr_renamed_1, cfr_renamed_1, n4);
            if (alz2.c().t() == arm.a) {
                n5 = -1;
                continue;
            }
            if (alz2.c() != afi.b) continue;
            if (n5 == -1) {
                ans ans22;
                cfr_renamed_7 = false;
                if (cfr_renamed_1 <= 0) {
                    cfr_renamed_4 = null;
                    cfr_renamed_5 = afi.b.Q();
                } else if (cfr_renamed_1 >= cfr_renamed_1 - 4 && cfr_renamed_1 <= cfr_renamed_1 + 1) {
                    cfr_renamed_4 = afi.cu.Q();
                    cfr_renamed_5 = this.al;
                }
                if (cfr_renamed_1 < cfr_renamed_1 && (cfr_renamed_4 == null || cfr_renamed_4.c().t() == arm.a)) {
                    cfr_renamed_4 = afi.j.Q();
                }
                n5 = cfr_renamed_1 + Math.max(0, cfr_renamed_1 - cfr_renamed_1);
                if (cfr_renamed_1 >= cfr_renamed_1 - 1) {
                    if (this.aJ && cfr_renamed_1 > 86 + cfr_renamed_1 * 2) {
                        if (cfr_renamed_6) {
                            ans22.a(cfr_renamed_1, cfr_renamed_1, n4, afi.d.Q().a(agf.a, agf.a.b));
                            continue;
                        }
                        ans22.a(cfr_renamed_1, cfr_renamed_1, n4, afi.c.Q());
                        continue;
                    }
                    if (cfr_renamed_1 > cfr_renamed_1 + 3 + cfr_renamed_1) {
                        cfr_renamed_8 = cfr_renamed_1 < 64 || cfr_renamed_1 > 127 ? afi.cu.Q().a(afv.a, zd.b) : (cfr_renamed_6 ? afi.cz.Q() : this.a(n22, cfr_renamed_1, n3));
                        ans22.a(cfr_renamed_1, cfr_renamed_1, n4, cfr_renamed_8);
                        continue;
                    }
                    ans22.a(cfr_renamed_1, cfr_renamed_1, n4, this.ak);
                    cfr_renamed_7 = true;
                    continue;
                }
                ans22.a(cfr_renamed_1, cfr_renamed_1, n4, cfr_renamed_5);
                if (cfr_renamed_5.c() != afi.cu) continue;
                ans22.a(cfr_renamed_1, cfr_renamed_1, n4, cfr_renamed_5.c().Q().a(afv.a, zd.b));
                continue;
            }
            if (n5 <= 0) continue;
            --n5;
            if (cfr_renamed_7) {
                ans22.a(cfr_renamed_1, cfr_renamed_1, n4, afi.cu.Q().a(afv.a, zd.b));
                continue;
            }
            cfr_renamed_8 = this.a(n22, cfr_renamed_1, n3);
            ans22.a(cfr_renamed_1, cfr_renamed_1, n4, cfr_renamed_8);
        }
    }

    private void a(long l2) {
        int cfr_renamed_5;
        int cfr_renamed_4;
        int cfr_renamed_2;
        int cfr_renamed_0;
        this.aD = new alz[64];
        Arrays.fill(this.aD, afi.cz.Q());
        Random random = new Random(l2);
        this.aH = new ard(random, 1);
        for (cfr_renamed_0 = 0; cfr_renamed_0 < 64; ++cfr_renamed_0) {
            if ((cfr_renamed_0 += random.nextInt(5) + 1) >= 64) continue;
            this.aD[cfr_renamed_0] = afi.cu.Q().a(afv.a, zd.b);
        }
        cfr_renamed_0 = random.nextInt(4) + 2;
        for (cfr_renamed_2 = 0; cfr_renamed_2 < cfr_renamed_0; ++cfr_renamed_2) {
            cfr_renamed_4 = random.nextInt(3) + 1;
            cfr_renamed_5 = random.nextInt(64);
            for (cfr_renamed_6 = 0; cfr_renamed_5 + cfr_renamed_6 < 64 && cfr_renamed_6 < cfr_renamed_4; ++cfr_renamed_6) {
                this.aD[cfr_renamed_5 + cfr_renamed_6] = afi.cu.Q().a(afv.a, zd.e);
            }
        }
        cfr_renamed_2 = random.nextInt(4) + 2;
        for (cfr_renamed_4 = 0; cfr_renamed_4 < cfr_renamed_2; ++cfr_renamed_4) {
            cfr_renamed_5 = random.nextInt(3) + 2;
            cfr_renamed_6 = random.nextInt(64);
            for (i2 = 0; cfr_renamed_6 + i2 < 64 && i2 < cfr_renamed_5; ++i2) {
                this.aD[cfr_renamed_6 + i2] = afi.cu.Q().a(afv.a, zd.m);
            }
        }
        cfr_renamed_4 = random.nextInt(4) + 2;
        for (cfr_renamed_5 = 0; cfr_renamed_5 < cfr_renamed_4; ++cfr_renamed_5) {
            cfr_renamed_6 = random.nextInt(3) + 1;
            i2 = random.nextInt(64);
            for (cfr_renamed_1 = 0; i2 + cfr_renamed_1 < 64 && cfr_renamed_1 < cfr_renamed_6; ++cfr_renamed_1) {
                this.aD[i2 + cfr_renamed_1] = afi.cu.Q().a(afv.a, zd.o);
            }
        }
        cfr_renamed_5 = random.nextInt(3) + 3;
        int cfr_renamed_6 = 0;
        for (int i2 = 0; i2 < cfr_renamed_5; ++i2) {
            cfr_renamed_1 = 1;
            cfr_renamed_6 += random.nextInt(16) + 4;
            for (cfr_renamed_1 = 0; cfr_renamed_6 + cfr_renamed_1 < 64 && cfr_renamed_1 < cfr_renamed_1; ++cfr_renamed_1) {
                this.aD[cfr_renamed_6 + cfr_renamed_1] = afi.cu.Q().a(afv.a, zd.a);
                if (cfr_renamed_6 + cfr_renamed_1 > 1 && random.nextBoolean()) {
                    this.aD[cfr_renamed_6 + cfr_renamed_1 - 1] = afi.cu.Q().a(afv.a, zd.i);
                }
                if (cfr_renamed_6 + cfr_renamed_1 >= 63 || !random.nextBoolean()) continue;
                this.aD[cfr_renamed_6 + cfr_renamed_1 + 1] = afi.cu.Q().a(afv.a, zd.i);
            }
        }
    }

    private alz a(int n2, int n3, int n4) {
        cfr_renamed_1 = (int)Math.round(this.aH.a((double)n2 * 1.0 / 512.0, (double)n2 * 1.0 / 512.0) * 2.0);
        return this.aD[(n3 + cfr_renamed_1 + 64) % 64];
    }

    @Override
    protected ady d(int n2) {
        boolean bl2 = this.az == ady.aa.az;
        aek cfr_renamed_0 = new aek(n2, bl2, this.aJ);
        if (!bl2) {
            cfr_renamed_0.a(g);
            cfr_renamed_0.a(this.ah + " M");
        } else {
            cfr_renamed_0.a(this.ah + " (Bryce)");
        }
        cfr_renamed_0.a(this.ai, true);
        return cfr_renamed_0;
    }
}

