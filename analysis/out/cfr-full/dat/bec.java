/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adq
 *  alz
 *  arm
 *  bdj$a
 *  bdk$a
 *  bdk$b
 *  bdk$c
 *  bdl$a
 *  bdm$a
 *  bdm$b
 *  bdn$a
 *  bdn$b
 *  bdo$a
 *  bdp$a
 *  bdq$d
 *  bdr$a
 *  bdt$a
 *  bdt$b
 *  bdu$a
 *  bdv$a
 *  bdx$a
 *  bdy$a
 *  bdz$a
 *  bea$a
 *  bed
 *  bee$a
 *  bef$a
 *  beg$a
 *  beh$a
 *  bei$a
 *  bej$a
 *  bej$b
 *  bej$c
 *  bej$d
 *  bej$e
 *  bek$a
 *  bel$a
 *  bem$a
 *  bem$b
 *  ben$a
 *  beq$a
 *  ber$a
 *  bms
 *  c
 *  cj
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  cy
 *  e
 *  javax.annotation.Nullable
 *  jy
 *  ns
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.annotation.Nullable;
import net.badlion.a.aOk;
import net.badlion.a.aOr;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.ft;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.bE;

public class bec {
    private static final jy b = new jy("textures/particle/particles.png");
    protected adm a;
    public List<beb>[][] c = new List[4][];
    private List<bep> d = new CopyOnWriteArrayList<bep>();
    private bmj e;
    private Random f = new Random();
    private Map<Integer, bed> g = Maps.newHashMap();
    private static final Map<aOk, cy> particleConvert = new HashMap<aOk, cy>();

    public bec(adm adm2, bmj bmj2) {
        this.a = adm2;
        this.e = bmj2;
        for (int i2 = 0; i2 < 4; ++i2) {
            this.c[i2] = new List[2];
            for (int i3 = 0; i3 < 2; ++i3) {
                this.c[i2][i3] = Lists.newArrayList();
            }
        }
        this.c();
    }

    private void c() {
        this.a(cy.a.c(), (bed)new bdp.a());
        this.a(cy.e.c(), (bed)new bdl.a());
        this.a(cy.f.c(), (bed)new bek.a());
        this.a(cy.g.c(), (bed)new beq.a());
        this.a(cy.N.c(), (bed)new ber.a());
        this.a(cy.h.c(), (bed)new bel.a());
        this.a(cy.i.c(), (bed)new bem.b());
        this.a(cy.j.c(), (bed)new bdm.b());
        this.a(cy.k.c(), (bed)new bdm.a());
        this.a(cy.l.c(), (bed)new beh.a());
        this.a(cy.m.c(), (bed)new bdx.a());
        this.a(cy.n.c(), (bed)new bej.d());
        this.a(cy.o.c(), (bed)new bej.b());
        this.a(cy.p.c(), (bed)new bej.c());
        this.a(cy.q.c(), (bed)new bej.a());
        this.a(cy.r.c(), (bed)new bej.e());
        this.a(cy.s.c(), (bed)new bdn.b());
        this.a(cy.t.c(), (bed)new bdn.a());
        this.a(cy.u.c(), (bed)new bdt.a());
        this.a(cy.v.c(), (bed)new bem.a());
        this.a(cy.w.c(), (bed)new bem.b());
        this.a(cy.x.c(), (bed)new bea.a());
        this.a(cy.y.c(), (bed)new bef.a());
        this.a(cy.z.c(), (bed)new bdo.a());
        this.a(cy.A.c(), (bed)new bdr.a());
        this.a(cy.B.c(), (bed)new bdy.a());
        this.a(cy.C.c(), new bds.a());
        this.a(cy.D.c(), (bed)new bee.a());
        this.a(cy.E.c(), (bed)new beg.a());
        this.a(cy.F.c(), (bed)new bdk.c());
        this.a(cy.G.c(), (bed)new bei.a());
        this.a(cy.H.c(), (bed)new bdk.b());
        this.a(cy.I.c(), (bed)new bdt.b());
        this.a(cy.J.c(), (bed)new bdj.a());
        this.a(cy.K.c(), (bed)new bdk.a());
        this.a(cy.L.c(), new beo.a());
        this.a(cy.M.c(), (bed)new ben.a());
        this.a(cy.c.c(), (bed)new bdv.a());
        this.a(cy.b.c(), (bed)new bdu.a());
        this.a(cy.d.c(), (bed)new bdq.d());
        this.a(cy.P.c(), (bed)new bdz.a());
    }

    public void a(int n2, bed bed2) {
        this.g.put(n2, bed2);
    }

    public void a(pk pk2, cy cy2) {
        this.d.add(new bep(this.a, pk2, cy2));
    }

    public beb a(int n2, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
        beb beb2;
        bed bed2 = this.g.get(n2);
        if (bed2 != null && (beb2 = bed2.a(n2, this.a, d2, d3, d4, d5, d6, d7, nArray)) != null) {
            ft ft2 = new ft(d2, d3, d4, d5, d6, d7, beb2.getBadlionEntity());
            Wrapper.getInstance().getActiveModProfile().passEvent(ft2);
            this.a(beb2);
            return beb2;
        }
        return null;
    }

    public void a(beb beb2) {
        int n2;
        if (ais.bhy.aGq()) {
            ais.bhy.b(new aOr(beb2));
        }
        int n3 = beb2.a();
        int n4 = n2 = beb2.j() != 1.0f ? 0 : 1;
        if (this.c[n3][n2].size() >= 4000) {
            this.c[n3][n2].remove(0);
        }
        this.c[n3][n2].add(beb2);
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
        for (int i2 = 0; i2 < 2; ++i2) {
            this.a(this.c[n2][i2]);
        }
    }

    private void a(List<beb> list) {
        int n2;
        ArrayList arrayList = Lists.newArrayList();
        for (n2 = 0; n2 < list.size(); ++n2) {
            beb beb2 = list.get(n2);
            this.d(beb2);
            if (!beb2.I) continue;
            arrayList.add(n2);
        }
        if (!arrayList.isEmpty()) {
            for (n2 = arrayList.size() - 1; n2 >= 0; --n2) {
                int n3 = (Integer)arrayList.get(n2);
                list.remove(n3);
            }
        }
    }

    private void d(final beb beb2) {
        try {
            beb2.t_();
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Ticking Particle");
            c c2 = b2.a("Particle being ticked");
            final int n2 = beb2.a();
            c2.a("Particle", (Callable)new Callable<String>(){

                public String a() {
                    return beb2.toString();
                }

                @Override
                public /* synthetic */ Object call() {
                    return this.a();
                }
            });
            c2.a("Particle Type", (Callable)new Callable<String>(){

                public String a() {
                    return n2 == 0 ? "MISC_TEXTURE" : (n2 == 1 ? "TERRAIN_TEXTURE" : (n2 == 3 ? "ENTITY_PARTICLE_TEXTURE" : "Unknown - " + n2));
                }

                @Override
                public /* synthetic */ Object call() {
                    return this.a();
                }
            });
            throw new e(b2);
        }
    }

    public void a(pk pk2, float f2) {
        float f3 = auz.b();
        float f4 = auz.d();
        float f5 = auz.e();
        float f6 = auz.f();
        float f7 = auz.c();
        beb.aw = pk2.P + (pk2.s - pk2.P) * (double)f2;
        beb.ax = pk2.Q + (pk2.t - pk2.Q) * (double)f2;
        beb.ay = pk2.R + (pk2.u - pk2.R) * (double)f2;
        bfl.l();
        bfl.b(770, 771);
        bfl.a(516, 0.003921569f);
        for (int i2 = 0; i2 < 3; ++i2) {
            for (int i3 = 0; i3 < 2; ++i3) {
                if (this.c[i2][i3].isEmpty()) continue;
                switch (i3) {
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
                bfd bfd2 = bfx2.c();
                bfd2.a(7, bms.d);
                bE.Q(bfd2);
                ArrayList<beb> arrayList = new ArrayList<beb>();
                for (int i4 = 0; i4 < this.c[i2][i3].size(); ++i4) {
                    final beb beb2 = this.c[i2][i3].get(i4);
                    if (beb2 == null) continue;
                    if (db.ju.a(beb2.getBadlionEntity())) {
                        arrayList.add(beb2);
                        continue;
                    }
                    try {
                        beb2.a(bfd2, pk2, f2, f3, f7, f4, f5, f6);
                        continue;
                    }
                    catch (Throwable throwable) {
                        b b2 = b.a(throwable, "Rendering Particle");
                        c c2 = b2.a("Particle being rendered");
                        c2.a("Particle", (Callable)new Callable<String>(){

                            public String a() {
                                return beb2.toString();
                            }

                            @Override
                            public /* synthetic */ Object call() {
                                return this.a();
                            }
                        });
                        final int n2 = i2;
                        c2.a("Particle Type", (Callable)new Callable<String>(){

                            public String a() {
                                return n2 == 0 ? "MISC_TEXTURE" : (n2 == 1 ? "TERRAIN_TEXTURE" : (n2 == 3 ? "ENTITY_PARTICLE_TEXTURE" : "Unknown - " + n2));
                            }

                            @Override
                            public /* synthetic */ Object call() {
                                return this.a();
                            }
                        });
                        throw new e(b2);
                    }
                }
                bE.bCy();
                bfx2.b();
                if (arrayList.isEmpty()) continue;
                db.ju.LL();
                bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
                bfd2.a(7, bms.d);
                bE.Q(bfd2);
                for (final beb beb2 : arrayList) {
                    beb2.a(bfd2, pk2, f2, f3, f7, f4, f5, f6);
                }
                bE.bCy();
                bfx2.b();
                db.ju.LM();
            }
        }
        bfl.a(true);
        bfl.k();
        bfl.a(516, 0.1f);
    }

    public void b(pk pk2, float f2) {
        float f3 = (float)Math.PI / 180;
        float f4 = ns.b((float)(pk2.y * ((float)Math.PI / 180)));
        float f5 = ns.a((float)(pk2.y * ((float)Math.PI / 180)));
        float f6 = -f5 * ns.a((float)(pk2.z * ((float)Math.PI / 180)));
        float f7 = f4 * ns.a((float)(pk2.z * ((float)Math.PI / 180)));
        float f8 = ns.b((float)(pk2.z * ((float)Math.PI / 180)));
        for (int i2 = 0; i2 < 2; ++i2) {
            List<beb> list = this.c[3][i2];
            if (list.isEmpty()) continue;
            bfx bfx2 = bfx.a();
            bfd bfd2 = bfx2.c();
            for (int i3 = 0; i3 < list.size(); ++i3) {
                beb beb2 = list.get(i3);
                beb2.a(bfd2, pk2, f2, f4, f8, f5, f6, f7);
            }
        }
    }

    public void a(adm adm2) {
        this.a = adm2;
        for (int i2 = 0; i2 < 4; ++i2) {
            for (int i3 = 0; i3 < 2; ++i3) {
                this.c[i2][i3].clear();
            }
        }
        this.d.clear();
    }

    public void a(cj cj2, alz alz2) {
        if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getBlockHarvestParticles().booleanValue()) {
            return;
        }
        if (alz2.c().t() != arm.a) {
            alz2 = alz2.c().a(alz2, (adq)this.a, cj2);
            int n2 = 4;
            for (int i2 = 0; i2 < n2; ++i2) {
                for (int i3 = 0; i3 < n2; ++i3) {
                    for (int i4 = 0; i4 < n2; ++i4) {
                        double d2 = (double)cj2.n() + ((double)i2 + 0.5) / (double)n2;
                        double d3 = (double)cj2.o() + ((double)i3 + 0.5) / (double)n2;
                        double d4 = (double)cj2.p() + ((double)i4 + 0.5) / (double)n2;
                        this.a(new beo(this.a, d2, d3, d4, d2 - (double)cj2.n() - 0.5, d3 - (double)cj2.o() - 0.5, d4 - (double)cj2.p() - 0.5, alz2).a(cj2));
                    }
                }
            }
        }
    }

    public void a(cj cj2, cq cq2) {
        if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getBlockHarvestParticles().booleanValue()) {
            return;
        }
        alz alz2 = this.a.p(cj2);
        afh afh2 = alz2.c();
        if (afh2.b() != -1) {
            int n2 = cj2.n();
            int n3 = cj2.o();
            int n4 = cj2.p();
            float f2 = 0.1f;
            double d2 = (double)n2 + this.f.nextDouble() * (afh2.C() - afh2.B() - (double)(f2 * 2.0f)) + (double)f2 + afh2.B();
            double d3 = (double)n3 + this.f.nextDouble() * (afh2.E() - afh2.D() - (double)(f2 * 2.0f)) + (double)f2 + afh2.D();
            double d4 = (double)n4 + this.f.nextDouble() * (afh2.G() - afh2.F() - (double)(f2 * 2.0f)) + (double)f2 + afh2.F();
            if (cq2 == cq.a) {
                d3 = (double)n3 + afh2.D() - (double)f2;
            }
            if (cq2 == cq.b) {
                d3 = (double)n3 + afh2.E() + (double)f2;
            }
            if (cq2 == cq.c) {
                d4 = (double)n4 + afh2.F() - (double)f2;
            }
            if (cq2 == cq.d) {
                d4 = (double)n4 + afh2.G() + (double)f2;
            }
            if (cq2 == cq.e) {
                d2 = (double)n2 + afh2.B() - (double)f2;
            }
            if (cq2 == cq.f) {
                d2 = (double)n2 + afh2.C() + (double)f2;
            }
            this.a(new beo(this.a, d2, d3, d4, 0.0, 0.0, 0.0, alz2).a(cj2).a(0.2f).h(0.6f));
        }
    }

    public void b(beb beb2) {
        this.a(beb2, 1, 0);
    }

    public void c(beb beb2) {
        this.a(beb2, 0, 1);
    }

    private void a(beb beb2, int n2, int n3) {
        for (int i2 = 0; i2 < 4; ++i2) {
            if (!this.c[i2][n2].contains(beb2)) continue;
            this.c[i2][n2].remove(beb2);
            this.c[i2][n3].add(beb2);
        }
    }

    public String b() {
        int n2 = 0;
        for (int i2 = 0; i2 < 4; ++i2) {
            for (int i3 = 0; i3 < 2; ++i3) {
                n2 += this.c[i2][i3].size();
            }
        }
        return "" + n2;
    }

    @Nullable
    public static cy getParticle(aOk aOk2) {
        return particleConvert.get((Object)aOk2);
    }

    static {
        particleConvert.put(aOk.WATER_DROP, cy.N);
        particleConvert.put(aOk.WATER_BUBBLE, cy.e);
        particleConvert.put(aOk.SPELL_MOB, cy.p);
        particleConvert.put(aOk.EXPLODE, cy.a);
        particleConvert.put(aOk.SMOKE, cy.l);
        particleConvert.put(aOk.SNOW_PUFF, cy.F);
        particleConvert.put(aOk.FLAME, cy.A);
        particleConvert.put(aOk.CLOUD, cy.D);
        particleConvert.put(aOk.NOTE, cy.x);
        particleConvert.put(aOk.HEART, cy.I);
        particleConvert.put(aOk.VILLAGER_ANGRY, cy.u);
        particleConvert.put(aOk.VILLAGER_HAPPY, cy.v);
        particleConvert.put(aOk.CRIT, cy.j);
        particleConvert.put(aOk.CRIT_ENCHANT, cy.k);
        particleConvert.put(aOk.ENCHANT_GLYPHS, cy.z);
    }
}

