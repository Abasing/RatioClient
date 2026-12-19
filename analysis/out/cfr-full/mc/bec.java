/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;

public class bec {
    private static final jy b = new jy("textures/particle/particles.png");
    protected adm a;
    private List<beb>[][] c = new List[4][];
    private List<bep> d = Lists.newArrayList();
    private bmj e;
    private Random f = new Random();
    private Map<Integer, bed> g = Maps.newHashMap();

    public bec(adm adm2, bmj bmj2) {
        this.a = adm2;
        this.e = bmj2;
        for (int i2 = 0; i2 < 4; ++i2) {
            this.c[i2] = new List[2];
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 2; ++cfr_renamed_1) {
                this.c[i2][cfr_renamed_1] = Lists.newArrayList();
            }
        }
        this.c();
    }

    private void c() {
        this.a(cy.a.c(), new bdp.a());
        this.a(cy.e.c(), new bdl.a());
        this.a(cy.f.c(), new bek.a());
        this.a(cy.g.c(), new beq.a());
        this.a(cy.N.c(), new ber.a());
        this.a(cy.h.c(), new bel.a());
        this.a(cy.i.c(), new bem.b());
        this.a(cy.j.c(), new bdm.b());
        this.a(cy.k.c(), new bdm.a());
        this.a(cy.l.c(), new beh.a());
        this.a(cy.m.c(), new bdx.a());
        this.a(cy.n.c(), new bej.d());
        this.a(cy.o.c(), new bej.b());
        this.a(cy.p.c(), new bej.c());
        this.a(cy.q.c(), new bej.a());
        this.a(cy.r.c(), new bej.e());
        this.a(cy.s.c(), new bdn.b());
        this.a(cy.t.c(), new bdn.a());
        this.a(cy.u.c(), new bdt.a());
        this.a(cy.v.c(), new bem.a());
        this.a(cy.w.c(), new bem.b());
        this.a(cy.x.c(), new bea.a());
        this.a(cy.y.c(), new bef.a());
        this.a(cy.z.c(), new bdo.a());
        this.a(cy.A.c(), new bdr.a());
        this.a(cy.B.c(), new bdy.a());
        this.a(cy.C.c(), new bds.a());
        this.a(cy.D.c(), new bee.a());
        this.a(cy.E.c(), new beg.a());
        this.a(cy.F.c(), new bdk.c());
        this.a(cy.G.c(), new bei.a());
        this.a(cy.H.c(), new bdk.b());
        this.a(cy.I.c(), new bdt.b());
        this.a(cy.J.c(), new bdj.a());
        this.a(cy.K.c(), new bdk.a());
        this.a(cy.L.c(), new beo.a());
        this.a(cy.M.c(), new ben.a());
        this.a(cy.c.c(), new bdv.a());
        this.a(cy.b.c(), new bdu.a());
        this.a(cy.d.c(), new bdq.d());
        this.a(cy.P.c(), new bdz.a());
    }

    public void a(int n2, bed bed2) {
        this.g.put(n2, bed2);
    }

    public void a(pk pk2, cy cy2) {
        this.d.add(new bep(this.a, pk2, cy2));
    }

    public beb a(int n2, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
        bed bed2 = this.g.get(n2);
        if (bed2 != null && (cfr_renamed_1 = bed2.a(n2, this.a, d2, d3, d4, d5, d6, d7, nArray)) != null) {
            this.a(cfr_renamed_1);
            return cfr_renamed_1;
        }
        return null;
    }

    public void a(beb beb2) {
        int n2 = beb2.a();
        int n3 = cfr_renamed_1 = beb2.j() != 1.0f ? 0 : 1;
        if (this.c[n2][cfr_renamed_1].size() >= 4000) {
            this.c[n2][cfr_renamed_1].remove(0);
        }
        this.c[n2][cfr_renamed_1].add(beb2);
    }

    public void a() {
        for (int i2 = 0; i2 < 4; ++i2) {
            this.a(i2);
        }
        ArrayList arrayList = Lists.newArrayList();
        for (bep bep2 : this.d) {
            bep2.t_();
            if (!bep2.I) continue;
            arrayList.add(bep2);
        }
        this.d.removeAll(arrayList);
    }

    private void a(int n2) {
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 2; ++cfr_renamed_1) {
            this.a(this.c[n2][cfr_renamed_1]);
        }
    }

    private void a(List<beb> list2) {
        List<beb> list2;
        ArrayList arrayList = Lists.newArrayList();
        for (int i2 = 0; i2 < list2.size(); ++i2) {
            beb beb2 = list2.get(i2);
            this.d(beb2);
            if (!beb2.I) continue;
            arrayList.add(beb2);
        }
        list2.removeAll(arrayList);
    }

    private void d(final beb beb2) {
        try {
            beb2.t_();
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Ticking Particle");
            c cfr_renamed_0 = b2.a("Particle being ticked");
            final int cfr_renamed_2 = beb2.a();
            cfr_renamed_0.a("Particle", new Callable<String>(){

                public String a() throws Exception {
                    return beb2.toString();
                }

                @Override
                public /* synthetic */ Object call() throws Exception {
                    return this.a();
                }
            });
            cfr_renamed_0.a("Particle Type", new Callable<String>(){

                public String a() throws Exception {
                    if (cfr_renamed_2 == 0) {
                        return "MISC_TEXTURE";
                    }
                    if (cfr_renamed_2 == 1) {
                        return "TERRAIN_TEXTURE";
                    }
                    if (cfr_renamed_2 == 3) {
                        return "ENTITY_PARTICLE_TEXTURE";
                    }
                    return "Unknown - " + cfr_renamed_2;
                }

                @Override
                public /* synthetic */ Object call() throws Exception {
                    return this.a();
                }
            });
            throw new e(b2);
        }
    }

    public void a(pk pk2, float f2) {
        cfr_renamed_1 = auz.b();
        cfr_renamed_1 = auz.d();
        cfr_renamed_1 = auz.e();
        cfr_renamed_1 = auz.f();
        cfr_renamed_1 = auz.c();
        beb.aw = pk2.P + (pk2.s - pk2.P) * (double)f2;
        beb.ax = pk2.Q + (pk2.t - pk2.Q) * (double)f2;
        beb.ay = pk2.R + (pk2.u - pk2.R) * (double)f2;
        bfl.l();
        bfl.b(770, 771);
        bfl.a(516, 0.003921569f);
        for (int i2 = 0; i2 < 3; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 2; ++cfr_renamed_1) {
                if (this.c[i2][cfr_renamed_1].isEmpty()) continue;
                switch (cfr_renamed_1) {
                    case 0: {
                        bfl.a(false);
                        break;
                    }
                    case 1: {
                        bfl.a(true);
                    }
                }
                switch (i2) {
                    default: {
                        this.e.a(b);
                        break;
                    }
                    case 1: {
                        this.e.a(bmh.g);
                    }
                }
                bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
                bfx bfx2 = bfx.a();
                bfd cfr_renamed_0 = bfx2.c();
                cfr_renamed_0.a(7, bms.d);
                for (int i3 = 0; i3 < this.c[i2][cfr_renamed_1].size(); ++i3) {
                    final beb beb2 = this.c[i2][cfr_renamed_1].get(i3);
                    try {
                        beb2.a(cfr_renamed_0, pk2, f2, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
                        continue;
                    }
                    catch (Throwable cfr_renamed_2) {
                        b b2 = b.a(cfr_renamed_2, "Rendering Particle");
                        c cfr_renamed_4 = b2.a("Particle being rendered");
                        final int cfr_renamed_5 = i2;
                        cfr_renamed_4.a("Particle", new Callable<String>(){

                            public String a() throws Exception {
                                return beb2.toString();
                            }

                            @Override
                            public /* synthetic */ Object call() throws Exception {
                                return this.a();
                            }
                        });
                        cfr_renamed_4.a("Particle Type", new Callable<String>(){

                            public String a() throws Exception {
                                if (cfr_renamed_5 == 0) {
                                    return "MISC_TEXTURE";
                                }
                                if (cfr_renamed_5 == 1) {
                                    return "TERRAIN_TEXTURE";
                                }
                                if (cfr_renamed_5 == 3) {
                                    return "ENTITY_PARTICLE_TEXTURE";
                                }
                                return "Unknown - " + cfr_renamed_5;
                            }

                            @Override
                            public /* synthetic */ Object call() throws Exception {
                                return this.a();
                            }
                        });
                        throw new e(b2);
                    }
                }
                bfx2.b();
            }
        }
        bfl.a(true);
        bfl.k();
        bfl.a(516, 0.1f);
    }

    public void b(pk pk2, float f2) {
        cfr_renamed_1 = (float)Math.PI / 180;
        cfr_renamed_1 = ns.b(pk2.y * ((float)Math.PI / 180));
        cfr_renamed_1 = ns.a(pk2.y * ((float)Math.PI / 180));
        cfr_renamed_1 = -cfr_renamed_1 * ns.a(pk2.z * ((float)Math.PI / 180));
        cfr_renamed_1 = cfr_renamed_1 * ns.a(pk2.z * ((float)Math.PI / 180));
        cfr_renamed_1 = ns.b(pk2.z * ((float)Math.PI / 180));
        for (int i2 = 0; i2 < 2; ++i2) {
            List<beb> list = this.c[3][i2];
            if (list.isEmpty()) continue;
            bfx cfr_renamed_0 = bfx.a();
            bfd cfr_renamed_2 = cfr_renamed_0.c();
            for (int i3 = 0; i3 < list.size(); ++i3) {
                beb beb2 = list.get(i3);
                beb2.a(cfr_renamed_2, pk2, f2, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
            }
        }
    }

    public void a(adm adm2) {
        this.a = adm2;
        for (int i2 = 0; i2 < 4; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 2; ++cfr_renamed_1) {
                this.c[i2][cfr_renamed_1].clear();
            }
        }
        this.d.clear();
    }

    public void a(cj cj2, alz alz2) {
        if (alz2.c().t() == arm.a) {
            return;
        }
        alz2 = alz2.c().a(alz2, (adq)this.a, cj2);
        int n2 = 4;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
                for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
                    double d2 = (double)cj2.n() + ((double)cfr_renamed_1 + 0.5) / (double)n2;
                    cfr_renamed_1 = (double)cj2.o() + ((double)cfr_renamed_1 + 0.5) / (double)n2;
                    cfr_renamed_1 = (double)cj2.p() + ((double)cfr_renamed_1 + 0.5) / (double)n2;
                    this.a(new beo(this.a, d2, cfr_renamed_1, cfr_renamed_1, d2 - (double)cj2.n() - 0.5, cfr_renamed_1 - (double)cj2.o() - 0.5, cfr_renamed_1 - (double)cj2.p() - 0.5, alz2).a(cj2));
                }
            }
        }
    }

    public void a(cj cj2, cq cq2) {
        alz alz2 = this.a.p(cj2);
        afh cfr_renamed_0 = alz2.c();
        if (cfr_renamed_0.b() == -1) {
            return;
        }
        int cfr_renamed_2 = cj2.n();
        int cfr_renamed_4 = cj2.o();
        int cfr_renamed_5 = cj2.p();
        float cfr_renamed_6 = 0.1f;
        double cfr_renamed_7 = (double)cfr_renamed_2 + this.f.nextDouble() * (cfr_renamed_0.C() - cfr_renamed_0.B() - (double)(cfr_renamed_6 * 2.0f)) + (double)cfr_renamed_6 + cfr_renamed_0.B();
        double cfr_renamed_8 = (double)cfr_renamed_4 + this.f.nextDouble() * (cfr_renamed_0.E() - cfr_renamed_0.D() - (double)(cfr_renamed_6 * 2.0f)) + (double)cfr_renamed_6 + cfr_renamed_0.D();
        double cfr_renamed_9 = (double)cfr_renamed_5 + this.f.nextDouble() * (cfr_renamed_0.G() - cfr_renamed_0.F() - (double)(cfr_renamed_6 * 2.0f)) + (double)cfr_renamed_6 + cfr_renamed_0.F();
        if (cq2 == cq.a) {
            cfr_renamed_8 = (double)cfr_renamed_4 + cfr_renamed_0.D() - (double)cfr_renamed_6;
        }
        if (cq2 == cq.b) {
            cfr_renamed_8 = (double)cfr_renamed_4 + cfr_renamed_0.E() + (double)cfr_renamed_6;
        }
        if (cq2 == cq.c) {
            cfr_renamed_9 = (double)cfr_renamed_5 + cfr_renamed_0.F() - (double)cfr_renamed_6;
        }
        if (cq2 == cq.d) {
            cfr_renamed_9 = (double)cfr_renamed_5 + cfr_renamed_0.G() + (double)cfr_renamed_6;
        }
        if (cq2 == cq.e) {
            cfr_renamed_7 = (double)cfr_renamed_2 + cfr_renamed_0.B() - (double)cfr_renamed_6;
        }
        if (cq2 == cq.f) {
            cfr_renamed_7 = (double)cfr_renamed_2 + cfr_renamed_0.C() + (double)cfr_renamed_6;
        }
        this.a(new beo(this.a, cfr_renamed_7, cfr_renamed_8, cfr_renamed_9, 0.0, 0.0, 0.0, alz2).a(cj2).a(0.2f).h(0.6f));
    }

    public void b(beb beb2) {
        this.a(beb2, 1, 0);
    }

    public void c(beb beb2) {
        this.a(beb2, 0, 1);
    }

    private void a(beb beb2, int n2, int n3) {
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 4; ++cfr_renamed_1) {
            if (!this.c[cfr_renamed_1][n2].contains(beb2)) continue;
            this.c[cfr_renamed_1][n2].remove(beb2);
            this.c[cfr_renamed_1][n3].add(beb2);
        }
    }

    public String b() {
        int n2 = 0;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 4; ++cfr_renamed_1) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 2; ++cfr_renamed_1) {
                n2 += this.c[cfr_renamed_1][cfr_renamed_1].size();
            }
        }
        return "" + n2;
    }
}

