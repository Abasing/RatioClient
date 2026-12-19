/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class adu {
    private final le a;
    private final Random b;
    private final nq<a> c = new nq();
    private final List<Long> d = Lists.newArrayList();

    public adu(le le2) {
        this.a = le2;
        this.b = new Random(le2.J());
    }

    public void a(pk pk22, float f2) {
        pk pk22;
        if (this.a.t.q() == 1) {
            int n2 = ns.c(pk22.s);
            cfr_renamed_1 = ns.c(pk22.t) - 1;
            cfr_renamed_1 = ns.c(pk22.u);
            cfr_renamed_1 = 1;
            cfr_renamed_1 = 0;
            for (cfr_renamed_1 = -2; cfr_renamed_1 <= 2; ++cfr_renamed_1) {
                for (cfr_renamed_1 = -2; cfr_renamed_1 <= 2; ++cfr_renamed_1) {
                    for (cfr_renamed_1 = -1; cfr_renamed_1 < 3; ++cfr_renamed_1) {
                        cfr_renamed_1 = n2 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1;
                        cfr_renamed_1 = cfr_renamed_1 + cfr_renamed_1;
                        cfr_renamed_1 = cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 - cfr_renamed_1 * cfr_renamed_1;
                        boolean bl2 = cfr_renamed_1 < 0;
                        this.a.a(new cj(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1), bl2 ? afi.Z.Q() : afi.a.Q());
                    }
                }
            }
            pk22.b(n2, cfr_renamed_1, cfr_renamed_1, pk22.y, 0.0f);
            pk22.x = 0.0;
            pk22.w = 0.0;
            pk22.v = 0.0;
            return;
        }
        if (this.b(pk22, f2)) {
            return;
        }
        this.a(pk22);
        this.b(pk22, f2);
    }

    public boolean b(pk pk22, float f2) {
        cj cfr_renamed_6;
        int n2 = 128;
        double cfr_renamed_0 = -1.0;
        cfr_renamed_1 = ns.c(pk22.s);
        cfr_renamed_1 = ns.c(pk22.u);
        boolean cfr_renamed_2 = true;
        cj cfr_renamed_4 = cj.a;
        long cfr_renamed_5 = adg.a(cfr_renamed_1, cfr_renamed_1);
        if (this.c.b(cfr_renamed_5)) {
            cfr_renamed_6 = this.c.a(cfr_renamed_5);
            cfr_renamed_0 = 0.0;
            cfr_renamed_4 = cfr_renamed_6;
            ((a)cfr_renamed_6).c = this.a.K();
            cfr_renamed_2 = false;
        } else {
            pk pk22;
            cfr_renamed_6 = new cj(pk22);
            for (int i2 = -128; i2 <= 128; ++i2) {
                for (cfr_renamed_1 = -128; cfr_renamed_1 <= 128; ++cfr_renamed_1) {
                    cj cj2 = cfr_renamed_6.a(i2, this.a.V() - 1 - cfr_renamed_6.o(), cfr_renamed_1);
                    while (cj2.o() >= 0) {
                        cj cj3;
                        cj3 = cj2.b();
                        if (this.a.p(cj2).c() == afi.aY) {
                            while (this.a.p(cj3 = cj2.b()).c() == afi.aY) {
                                cj2 = cj3;
                            }
                            double d2 = cj2.i(cfr_renamed_6);
                            if (cfr_renamed_0 < 0.0 || d2 < cfr_renamed_0) {
                                cfr_renamed_0 = d2;
                                cfr_renamed_4 = cj2;
                            }
                        }
                        cj2 = cj3;
                    }
                }
            }
        }
        if (cfr_renamed_0 >= 0.0) {
            if (cfr_renamed_2) {
                this.c.a(cfr_renamed_5, new a(cfr_renamed_4, this.a.K()));
                this.d.add(cfr_renamed_5);
            }
            double d3 = (double)cfr_renamed_4.n() + 0.5;
            cfr_renamed_1 = (double)cfr_renamed_4.o() + 0.5;
            cfr_renamed_1 = (double)cfr_renamed_4.p() + 0.5;
            amd.b cfr_renamed_7 = afi.aY.f(this.a, cfr_renamed_4);
            boolean cfr_renamed_8 = cfr_renamed_7.b().e().c() == cq.b.b;
            cfr_renamed_1 = cfr_renamed_7.b().k() == cq.a.a ? (double)cfr_renamed_7.a().p() : (double)cfr_renamed_7.a().n();
            cfr_renamed_1 = (double)(cfr_renamed_7.a().o() + 1) - pk22.aG().b * (double)cfr_renamed_7.e();
            if (cfr_renamed_8) {
                cfr_renamed_1 += 1.0;
            }
            if (cfr_renamed_7.b().k() == cq.a.a) {
                cfr_renamed_1 = cfr_renamed_1 + (1.0 - pk22.aG().a) * (double)cfr_renamed_7.d() * (double)cfr_renamed_7.b().e().c().a();
            } else {
                d3 = cfr_renamed_1 + (1.0 - pk22.aG().a) * (double)cfr_renamed_7.d() * (double)cfr_renamed_7.b().e().c().a();
            }
            float cfr_renamed_9 = 0.0f;
            float cfr_renamed_10 = 0.0f;
            float cfr_renamed_11 = 0.0f;
            float cfr_renamed_12 = 0.0f;
            if (cfr_renamed_7.b().d() == pk22.aH()) {
                cfr_renamed_9 = 1.0f;
                cfr_renamed_10 = 1.0f;
            } else if (cfr_renamed_7.b().d() == pk22.aH().d()) {
                cfr_renamed_9 = -1.0f;
                cfr_renamed_10 = -1.0f;
            } else if (cfr_renamed_7.b().d() == pk22.aH().e()) {
                cfr_renamed_11 = 1.0f;
                cfr_renamed_12 = -1.0f;
            } else {
                cfr_renamed_11 = -1.0f;
                cfr_renamed_12 = 1.0f;
            }
            cfr_renamed_1 = pk22.v;
            cfr_renamed_1 = pk22.x;
            pk22.v = cfr_renamed_1 * (double)cfr_renamed_9 + cfr_renamed_1 * (double)cfr_renamed_12;
            pk22.x = cfr_renamed_1 * (double)cfr_renamed_11 + cfr_renamed_1 * (double)cfr_renamed_10;
            pk22.y = f2 - (float)(pk22.aH().d().b() * 90) + (float)(cfr_renamed_7.b().b() * 90);
            pk22.b(d3, cfr_renamed_1, cfr_renamed_1, pk22.y, pk22.z);
            return true;
        }
        return false;
    }

    public boolean a(pk pk2) {
        int n2;
        int cfr_renamed_7;
        int cfr_renamed_6;
        int cfr_renamed_5;
        int cfr_renamed_4;
        int n3;
        double d2;
        int n4;
        double d3;
        int n5 = 16;
        double cfr_renamed_0 = -1.0;
        cfr_renamed_1 = ns.c(pk2.s);
        cfr_renamed_1 = ns.c(pk2.t);
        cfr_renamed_1 = ns.c(pk2.u);
        cfr_renamed_4 = cfr_renamed_1;
        cfr_renamed_5 = cfr_renamed_1;
        cfr_renamed_6 = cfr_renamed_1;
        cfr_renamed_7 = 0;
        cfr_renamed_1 = this.b.nextInt(4);
        cj.a cfr_renamed_2 = new cj.a();
        for (n2 = cfr_renamed_1 - n5; n2 <= cfr_renamed_1 + n5; ++n2) {
            d3 = (double)n2 + 0.5 - pk2.s;
            for (n4 = cfr_renamed_1 - n5; n4 <= cfr_renamed_1 + n5; ++n4) {
                d2 = (double)n4 + 0.5 - pk2.u;
                block2: for (n3 = this.a.V() - 1; n3 >= 0; --n3) {
                    if (!this.a.d(cfr_renamed_2.c(n2, n3, n4))) continue;
                    while (n3 > 0 && this.a.d(cfr_renamed_2.c(n2, n3 - 1, n4))) {
                        --n3;
                    }
                    for (cfr_renamed_1 = cfr_renamed_1; cfr_renamed_1 < cfr_renamed_1 + 4; ++cfr_renamed_1) {
                        i2 = cfr_renamed_1 % 2;
                        cfr_renamed_1 = 1 - i2;
                        if (cfr_renamed_1 % 4 >= 2) {
                            i2 = -i2;
                            cfr_renamed_1 = -cfr_renamed_1;
                        }
                        for (cfr_renamed_1 = 0; cfr_renamed_1 < 3; ++cfr_renamed_1) {
                            for (cfr_renamed_1 = 0; cfr_renamed_1 < 4; ++cfr_renamed_1) {
                                for (cfr_renamed_1 = -1; cfr_renamed_1 < 4; ++cfr_renamed_1) {
                                    cfr_renamed_1 = n2 + (cfr_renamed_1 - 1) * i2 + cfr_renamed_1 * cfr_renamed_1;
                                    cfr_renamed_1 = n3 + cfr_renamed_1;
                                    cfr_renamed_1 = n4 + (cfr_renamed_1 - 1) * cfr_renamed_1 - cfr_renamed_1 * i2;
                                    cfr_renamed_2.c(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
                                    if (cfr_renamed_1 < 0 && !this.a.p(cfr_renamed_2).c().t().a() || cfr_renamed_1 >= 0 && !this.a.d(cfr_renamed_2)) continue block2;
                                }
                            }
                        }
                        double d4 = (double)n3 + 0.5 - pk2.t;
                        cfr_renamed_1 = d3 * d3 + d4 * d4 + d2 * d2;
                        if (!(cfr_renamed_0 < 0.0) && !(cfr_renamed_1 < cfr_renamed_0)) continue;
                        cfr_renamed_0 = cfr_renamed_1;
                        cfr_renamed_4 = n2;
                        cfr_renamed_5 = n3;
                        cfr_renamed_6 = n4;
                        cfr_renamed_7 = cfr_renamed_1 % 4;
                    }
                }
            }
        }
        if (cfr_renamed_0 < 0.0) {
            for (n2 = cfr_renamed_1 - n5; n2 <= cfr_renamed_1 + n5; ++n2) {
                d3 = (double)n2 + 0.5 - pk2.s;
                for (n4 = cfr_renamed_1 - n5; n4 <= cfr_renamed_1 + n5; ++n4) {
                    d2 = (double)n4 + 0.5 - pk2.u;
                    block10: for (n3 = this.a.V() - 1; n3 >= 0; --n3) {
                        if (!this.a.d(cfr_renamed_2.c(n2, n3, n4))) continue;
                        while (n3 > 0 && this.a.d(cfr_renamed_2.c(n2, n3 - 1, n4))) {
                            --n3;
                        }
                        for (cfr_renamed_1 = cfr_renamed_1; cfr_renamed_1 < cfr_renamed_1 + 2; ++cfr_renamed_1) {
                            i2 = cfr_renamed_1 % 2;
                            cfr_renamed_1 = 1 - i2;
                            for (cfr_renamed_1 = 0; cfr_renamed_1 < 4; ++cfr_renamed_1) {
                                for (cfr_renamed_1 = -1; cfr_renamed_1 < 4; ++cfr_renamed_1) {
                                    cfr_renamed_1 = n2 + (cfr_renamed_1 - 1) * i2;
                                    cfr_renamed_1 = n3 + cfr_renamed_1;
                                    cfr_renamed_1 = n4 + (cfr_renamed_1 - 1) * cfr_renamed_1;
                                    cfr_renamed_2.c(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
                                    if (cfr_renamed_1 < 0 && !this.a.p(cfr_renamed_2).c().t().a() || cfr_renamed_1 >= 0 && !this.a.d(cfr_renamed_2)) continue block10;
                                }
                            }
                            double d5 = (double)n3 + 0.5 - pk2.t;
                            cfr_renamed_1 = d3 * d3 + d5 * d5 + d2 * d2;
                            if (!(cfr_renamed_0 < 0.0) && !(cfr_renamed_1 < cfr_renamed_0)) continue;
                            cfr_renamed_0 = cfr_renamed_1;
                            cfr_renamed_4 = n2;
                            cfr_renamed_5 = n3;
                            cfr_renamed_6 = n4;
                            cfr_renamed_7 = cfr_renamed_1 % 2;
                        }
                    }
                }
            }
        }
        n2 = cfr_renamed_7;
        cfr_renamed_1 = cfr_renamed_4;
        cfr_renamed_1 = cfr_renamed_5;
        n4 = cfr_renamed_6;
        cfr_renamed_1 = n2 % 2;
        cfr_renamed_1 = 1 - cfr_renamed_1;
        if (n2 % 4 >= 2) {
            cfr_renamed_1 = -cfr_renamed_1;
            cfr_renamed_1 = -cfr_renamed_1;
        }
        if (cfr_renamed_0 < 0.0) {
            cfr_renamed_1 = cfr_renamed_5 = ns.a(cfr_renamed_5, 70, this.a.V() - 10);
            for (n3 = -1; n3 <= 1; ++n3) {
                for (cfr_renamed_1 = 1; cfr_renamed_1 < 3; ++cfr_renamed_1) {
                    for (i2 = -1; i2 < 3; ++i2) {
                        cfr_renamed_1 = cfr_renamed_1 + (cfr_renamed_1 - 1) * cfr_renamed_1 + n3 * cfr_renamed_1;
                        cfr_renamed_1 = cfr_renamed_1 + i2;
                        cfr_renamed_1 = n4 + (cfr_renamed_1 - 1) * cfr_renamed_1 - n3 * cfr_renamed_1;
                        cfr_renamed_1 = i2 < 0 ? 1 : 0;
                        this.a.a(new cj(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1), cfr_renamed_1 != 0 ? afi.Z.Q() : afi.a.Q());
                    }
                }
            }
        }
        alz cfr_renamed_8 = afi.aY.Q().a(aip.a, cfr_renamed_1 != 0 ? cq.a.a : cq.a.c);
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 4; ++cfr_renamed_1) {
            for (i2 = 0; i2 < 4; ++i2) {
                for (cfr_renamed_1 = -1; cfr_renamed_1 < 4; ++cfr_renamed_1) {
                    cfr_renamed_1 = cfr_renamed_1 + (i2 - 1) * cfr_renamed_1;
                    cfr_renamed_1 = cfr_renamed_1 + cfr_renamed_1;
                    cfr_renamed_1 = n4 + (i2 - 1) * cfr_renamed_1;
                    boolean bl2 = i2 == 0 || i2 == 3 || cfr_renamed_1 == -1 || cfr_renamed_1 == 3;
                    this.a.a(new cj(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1), bl2 ? afi.Z.Q() : cfr_renamed_8, 2);
                }
            }
            for (int i2 = 0; i2 < 4; ++i2) {
                for (cfr_renamed_1 = -1; cfr_renamed_1 < 4; ++cfr_renamed_1) {
                    cfr_renamed_1 = cfr_renamed_1 + (i2 - 1) * cfr_renamed_1;
                    cfr_renamed_1 = cfr_renamed_1 + cfr_renamed_1;
                    cfr_renamed_1 = n4 + (i2 - 1) * cfr_renamed_1;
                    cj cj2 = new cj(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
                    this.a.c(cj2, this.a.p(cj2).c());
                }
            }
        }
        return true;
    }

    public void a(long l2) {
        if (l2 % 100L == 0L) {
            Iterator<Long> iterator = this.d.iterator();
            long cfr_renamed_0 = l2 - 300L;
            while (iterator.hasNext()) {
                Long l3 = iterator.next();
                a cfr_renamed_2 = this.c.a(l3);
                if (cfr_renamed_2 != null && cfr_renamed_2.c >= cfr_renamed_0) continue;
                iterator.remove();
                this.c.d(l3);
            }
        }
    }

    public class a
    extends cj {
        public long c;

        public a(cj cj2, long l2) {
            super(cj2.n(), cj2.o(), cj2.p());
            this.c = l2;
        }
    }
}

