/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adq
 *  afi
 *  akf
 *  alz
 *  amo
 *  cj
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  cy
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class ajd
extends akf {
    public static Map<adm, List<a>> b = Maps.newHashMap();
    private final boolean N;

    private boolean a(adm adm2, cj cj2, boolean bl2) {
        if (!b.containsKey(adm2)) {
            b.put(adm2, Lists.newArrayList());
        }
        List<a> list = b.get(adm2);
        if (bl2) {
            list.add(new a(cj2, adm2.K()));
        }
        int n2 = 0;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            a a2 = list.get(i2);
            if (!a2.a.equals((Object)cj2) || ++n2 < 8) continue;
            return true;
        }
        return false;
    }

    protected ajd(boolean bl2) {
        this.N = bl2;
        this.a(true);
        this.a(null);
    }

    public int a(adm adm2) {
        return 2;
    }

    public void c(adm adm2, cj cj2, alz alz2) {
        if (this.N) {
            for (cq cq2 : cq.values()) {
                adm2.c(cj2.a(cq2), (afh)((Object)this));
            }
        }
    }

    public void b(adm adm2, cj cj2, alz alz2) {
        if (this.N) {
            for (cq cq2 : cq.values()) {
                adm2.c(cj2.a(cq2), (afh)((Object)this));
            }
        }
    }

    public int a(adq adq2, cj cj2, alz alz2, cq cq2) {
        return this.N && alz2.b((amo)a) != cq2 ? 15 : 0;
    }

    private boolean g(adm adm2, cj cj2, alz alz2) {
        cq cq2 = ((cq)((Object)alz2.b((amo)a))).d();
        return adm2.b(cj2.a(cq2), cq2);
    }

    public void a(adm adm2, cj cj2, alz alz2, Random random) {
    }

    public void b(adm adm2, cj cj2, alz alz2, Random random) {
        boolean bl2 = this.g(adm2, cj2, alz2);
        List<a> list = b.get(adm2);
        while (list != null && !list.isEmpty() && adm2.K() - list.get((int)0).b > 60L) {
            list.remove(0);
        }
        if (this.N) {
            if (bl2) {
                adm2.a(cj2, afi.aE.Q().a((amo)a, alz2.b((amo)a)), 3);
                if (this.a(adm2, cj2, true)) {
                    adm2.a((float)cj2.n() + 0.5f, (double)((float)cj2.o() + 0.5f), (double)((float)cj2.p() + 0.5f), "random.fizz", 0.5f, 2.6f + (adm2.s.nextFloat() - adm2.s.nextFloat()) * 0.8f);
                    for (int i2 = 0; i2 < 5; ++i2) {
                        double d2 = (double)cj2.n() + random.nextDouble() * 0.6 + 0.2;
                        double d3 = (double)cj2.o() + random.nextDouble() * 0.6 + 0.2;
                        double d4 = (double)cj2.p() + random.nextDouble() * 0.6 + 0.2;
                        adm2.a(cy.l, d2, d3, d4, 0.0, 0.0, 0.0, new int[0]);
                    }
                    adm2.a(cj2, adm2.p(cj2).c(), 160);
                }
            }
        } else if (!bl2 && !this.a(adm2, cj2, false)) {
            adm2.a(cj2, afi.aF.Q().a((amo)a, alz2.b((amo)a)), 3);
        }
    }

    public void a(adm adm2, cj cj2, alz alz2, afh afh2) {
        if (!this.e(adm2, cj2, alz2) && this.N == this.g(adm2, cj2, alz2)) {
            adm2.a(cj2, (afh)((Object)this), this.a(adm2));
        }
    }

    public int b(adq adq2, cj cj2, alz alz2, cq cq2) {
        return cq2 == cq.a ? this.a(adq2, cj2, alz2, cq2) : 0;
    }

    public zw a(alz alz2, Random random, int n2) {
        return zw.a(afi.aF);
    }

    public boolean i() {
        return true;
    }

    public void c(adm adm2, cj cj2, alz alz2, Random random) {
        if (this.N) {
            double d2 = (double)cj2.n() + 0.5 + (random.nextDouble() - 0.5) * 0.2;
            double d3 = (double)cj2.o() + 0.7 + (random.nextDouble() - 0.5) * 0.2;
            double d4 = (double)cj2.p() + 0.5 + (random.nextDouble() - 0.5) * 0.2;
            cq cq2 = (cq)((Object)alz2.b((amo)a));
            if (cq2.k().c()) {
                cq cq3 = cq2.d();
                double d5 = 0.27;
                d2 += 0.27 * (double)cq3.g();
                d3 += 0.22;
                d4 += 0.27 * (double)cq3.i();
            }
            adm2.a(cy.E, d2, d3, d4, 0.0, 0.0, 0.0, new int[0]);
        }
    }

    public zw c(adm adm2, cj cj2) {
        return zw.a(afi.aF);
    }

    public boolean b(afh afh2) {
        return afh2 == afi.aE || afh2 == afi.aF;
    }

    static class a {
        cj a;
        long b;

        public a(cj cj2, long l2) {
            this.a = cj2;
            this.b = l2;
        }
    }
}

