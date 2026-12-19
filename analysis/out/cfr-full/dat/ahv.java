/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adf
 *  adq
 *  afi
 *  agl
 *  ajw
 *  alz
 *  amn
 *  amo
 *  arm
 *  cj
 *  cj$a
 *  cy
 *  ns
 */
import java.util.Random;
import net.badlion.a.XG;
import net.badlion.a.aQG;
import net.badlion.client.Wrapper;

public abstract class ahv
extends afh {
    public static final amn b = amn.a((String)"level", (int)0, (int)15);

    protected ahv(arm arm2) {
        super(arm2);
        this.j(this.M.b().a((amo)b, (Comparable)Integer.valueOf(0)));
        this.a(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        this.a(true);
    }

    @Override
    public boolean b(adq adq2, cj cj2) {
        return this.J != arm.i;
    }

    @Override
    public int a(adq adq2, cj cj2, int n2) {
        return this.J == arm.h ? aea.c(adq2, cj2) : 0xFFFFFF;
    }

    public static float b(int n2) {
        if (n2 >= 8) {
            n2 = 0;
        }
        return (float)(n2 + 1) / 9.0f;
    }

    protected int getLevel(adm adm2, int n2, int n3, int n4) {
        alz alz2 = adm2.getBlockState(n2, n3, n4);
        return alz2.c().t() == this.J ? (Integer)alz2.b((amo)b) : -1;
    }

    protected int e(adq adq2, cj cj2) {
        return adq2.p(cj2).c().t() == this.J ? (Integer)adq2.p(cj2).b((amo)b) : -1;
    }

    protected int getEffectiveFlowDecay(adm adm2, int n2, int n3, int n4) {
        int n5 = this.getLevel(adm2, n2, n3, n4);
        return n5 >= 8 ? 0 : n5;
    }

    protected int f(adq adq2, cj cj2) {
        int n2 = this.e(adq2, cj2);
        return n2 >= 8 ? 0 : n2;
    }

    @Override
    public boolean d() {
        return false;
    }

    @Override
    public boolean c() {
        return false;
    }

    @Override
    public boolean a(alz alz2, boolean bl2) {
        return bl2 && (Integer)alz2.b((amo)b) == 0;
    }

    @Override
    public boolean b(adq adq2, cj cj2, cq cq2) {
        arm arm2 = adq2.p(cj2).c().t();
        return arm2 == this.J ? false : (cq2 == cq.b ? true : (arm2 == arm.w ? false : super.b(adq2, cj2, cq2)));
    }

    @Override
    public boolean a(adq adq2, cj cj2, cq cq2) {
        return adq2.p(cj2).c().t() == this.J ? false : (cq2 == cq.b ? true : super.a(adq2, cj2, cq2));
    }

    public boolean g(adq adq2, cj cj2) {
        cj.a a2 = aQG.av(0, 0, 0);
        int n2 = cj2.n();
        int n3 = cj2.o();
        int n4 = cj2.p();
        for (int i2 = -1; i2 <= 1; ++i2) {
            for (int i3 = -1; i3 <= 1; ++i3) {
                alz alz2 = adq2.p((cj)a2.c(n2 + i2, n3, n4 + i3));
                afh afh2 = alz2.c();
                arm arm2 = afh2.t();
                if (arm2 == this.J || afh2.o()) continue;
                return true;
            }
        }
        return false;
    }

    @Override
    public aug a(adm adm2, cj cj2, alz alz2) {
        return null;
    }

    @Override
    public int b() {
        return 1;
    }

    @Override
    public zw a(alz alz2, Random random, int n2) {
        return null;
    }

    @Override
    public int a(Random random) {
        return 0;
    }

    protected aui h(adq adq2, cj cj2) {
        cj cj3;
        aui aui2 = new aui(0.0, 0.0, 0.0);
        int n2 = this.f(adq2, cj2);
        for (cq cq2 : cq.c.a) {
            int n3;
            cj3 = cj2.a(cq2);
            int n4 = this.f(adq2, cj3);
            if (n4 < 0) {
                if (adq2.p(cj3).c().t().c() || (n4 = this.f(adq2, cj3.b())) < 0) continue;
                n3 = n4 - (n2 - 8);
                aui2 = aui2.addThis((cj3.n() - cj2.n()) * n3, (cj3.o() - cj2.o()) * n3, (cj3.p() - cj2.p()) * n3);
                continue;
            }
            if (n4 < 0) continue;
            n3 = n4 - n2;
            aui2 = aui2.addThis((cj3.n() - cj2.n()) * n3, (cj3.o() - cj2.o()) * n3, (cj3.p() - cj2.p()) * n3);
        }
        if ((Integer)adq2.p(cj2).b((amo)b) >= 8) {
            for (cq cq2 : cq.c.a) {
                cj3 = cj2.a(cq2);
                if (!this.b(adq2, cj3, cq2) && !this.b(adq2, cj3.a(), cq2)) continue;
                aui2 = aui2.normalizeThis().addThis(0.0, -6.0, 0.0);
                break;
            }
        }
        return aui2.normalizeThis();
    }

    protected void modifyFlowVector(adm adm2, cj cj2, aui aui2) {
        double d2;
        int n2;
        int n3;
        int n4;
        int n5 = cj2.n();
        int n6 = cj2.o();
        int n7 = cj2.p();
        double d3 = 0.0;
        double d4 = 0.0;
        double d5 = 0.0;
        int n8 = this.getEffectiveFlowDecay(adm2, n5, n6, n7);
        for (cq cq2 : cq.c.a.a()) {
            int n9;
            int n10 = n5 + cq2.g();
            n2 = this.getEffectiveFlowDecay(adm2, n10, n4 = n6 + cq2.h(), n3 = n7 + cq2.i());
            if (n2 < 0) {
                if (adm2.getBlockState(n10, n4, n3).c().t().c() || (n2 = this.getEffectiveFlowDecay(adm2, n10, n4 - 1, n3)) < 0) continue;
                n9 = n2 - (n8 - 8);
                d3 += (double)((n10 - cj2.n()) * n9);
                d4 += (double)((n4 - cj2.o()) * n9);
                d5 += (double)((n3 - cj2.p()) * n9);
                continue;
            }
            if (n2 < 0) continue;
            n9 = n2 - n8;
            d3 += (double)((n10 - cj2.n()) * n9);
            d4 += (double)((n4 - cj2.o()) * n9);
            d5 += (double)((n3 - cj2.p()) * n9);
        }
        if ((Integer)adm2.p(cj2).b((amo)b) >= 8) {
            cj.a a2 = aQG.av(0, 0, 0);
            for (cq cq3 : cq.c.a.a()) {
                n4 = n5 + cq3.g();
                n3 = n6 + cq3.h();
                n2 = n7 + cq3.i();
                a2.c(n4, n3, n2);
                if (!this.b((adq)adm2, (cj)a2, cq3) && !this.b((adq)adm2, (cj)a2.c(n4, n3 + 1, n2), cq3)) continue;
                double d6 = XG.length(d3, d4, d5);
                if (d6 < 1.0E-4) {
                    d3 = 0.0;
                    d4 = 0.0;
                    d5 = 0.0;
                } else {
                    d3 /= d6;
                    d4 /= d6;
                    d5 /= d6;
                }
                d4 -= 6.0;
                break;
            }
        }
        if ((d2 = XG.length(d3, d4, d5)) < 1.0E-4) {
            d3 = 0.0;
            d4 = 0.0;
            d5 = 0.0;
        } else {
            d3 /= d2;
            d4 /= d2;
            d5 /= d2;
        }
        aui2.a += d3;
        aui2.b += d4;
        aui2.c += d5;
    }

    @Override
    public aui a(adm adm2, cj cj2, pk pk2, aui aui2) {
        this.modifyFlowVector(adm2, cj2, aui2);
        return aui2;
    }

    @Override
    public int a(adm adm2) {
        return this.J == arm.h ? 5 : (this.J == arm.i ? (adm2.t.o() ? 10 : 30) : 0);
    }

    @Override
    public int c(adq adq2, cj cj2) {
        int n2 = adq2.b(cj2, 0);
        int n3 = adq2.b(cj2.a(), 0);
        int n4 = n2 & 0xFF;
        int n5 = n3 & 0xFF;
        int n6 = n2 >> 16 & 0xFF;
        int n7 = n3 >> 16 & 0xFF;
        return (n4 > n5 ? n4 : n5) | (n6 > n7 ? n6 : n7) << 16;
    }

    @Override
    public adf m() {
        return this.J == arm.h ? adf.d : adf.a;
    }

    @Override
    public void c(adm adm2, cj cj2, alz alz2, Random random) {
        arm arm2;
        double d2 = cj2.n();
        double d3 = cj2.o();
        double d4 = cj2.p();
        if (this.J == arm.h) {
            int n2 = (Integer)alz2.b((amo)b);
            if (n2 > 0 && n2 < 8) {
                if (random.nextInt(64) == 0) {
                    adm2.a(d2 + 0.5, d3 + 0.5, d4 + 0.5, "liquid.water", random.nextFloat() * 0.25f + 0.75f, random.nextFloat() * 1.0f + 0.5f, false);
                }
            } else if (random.nextInt(10) == 0) {
                adm2.a(cy.h, d2 + (double)random.nextFloat(), d3 + (double)random.nextFloat(), d4 + (double)random.nextFloat(), 0.0, 0.0, 0.0, new int[0]);
            }
        }
        if (this.J == arm.i && adm2.p(cj2.a()).c().t() == arm.a && !adm2.p(cj2.a()).c().c()) {
            if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getDisableLavaParticles().booleanValue() && random.nextInt(100) == 0) {
                double d5 = d2 + (double)random.nextFloat();
                double d6 = d3 + this.F;
                double d7 = d4 + (double)random.nextFloat();
                adm2.a(cy.B, d5, d6, d7, 0.0, 0.0, 0.0, new int[0]);
                adm2.a(d5, d6, d7, "liquid.lavapop", 0.2f + random.nextFloat() * 0.2f, 0.9f + random.nextFloat() * 0.15f, false);
            }
            if (random.nextInt(200) == 0) {
                adm2.a(d2, d3, d4, "liquid.lava", 0.2f + random.nextFloat() * 0.2f, 0.9f + random.nextFloat() * 0.15f, false);
            }
        }
        if (random.nextInt(10) == 0 && adm.a(adm2, cj2.b()) && !(arm2 = adm2.p(cj2.c(2)).c().t()).c() && !arm2.d()) {
            double d8 = d2 + (double)random.nextFloat();
            double d9 = d3 - 1.05;
            double d10 = d4 + (double)random.nextFloat();
            if (this.J == arm.h) {
                adm2.a(cy.s, d8, d9, d10, 0.0, 0.0, 0.0, new int[0]);
            } else {
                adm2.a(cy.t, d8, d9, d10, 0.0, 0.0, 0.0, new int[0]);
            }
        }
    }

    public static double a(adq adq2, cj cj2, arm arm2) {
        aui aui2 = ahv.a(arm2).h(adq2, cj2);
        return aui2.a == 0.0 && aui2.c == 0.0 ? -1000.0 : ns.b((double)aui2.c, (double)aui2.a) - 1.5707963267948966;
    }

    @Override
    public void c(adm adm2, cj cj2, alz alz2) {
        this.e(adm2, cj2, alz2);
    }

    @Override
    public void a(adm adm2, cj cj2, alz alz2, afh afh2) {
        this.e(adm2, cj2, alz2);
    }

    public boolean e(adm adm2, cj cj2, alz alz2) {
        if (this.J == arm.i) {
            boolean bl2 = false;
            for (cq cq2 : cq.values()) {
                if (cq2 == cq.a || adm2.p(cj2.a(cq2)).c().t() != arm.h) continue;
                bl2 = true;
                break;
            }
            if (bl2) {
                Integer n2 = (Integer)alz2.b((amo)b);
                if (n2 == 0) {
                    adm2.a(cj2, afi.Z.Q());
                    this.e(adm2, cj2);
                    return true;
                }
                if (n2 <= 4) {
                    adm2.a(cj2, afi.e.Q());
                    this.e(adm2, cj2);
                    return true;
                }
            }
        }
        return false;
    }

    protected void e(adm adm2, cj cj2) {
        double d2 = cj2.n();
        double d3 = cj2.o();
        double d4 = cj2.p();
        adm2.a(d2 + 0.5, d3 + 0.5, d4 + 0.5, "random.fizz", 0.5f, 2.6f + (adm2.s.nextFloat() - adm2.s.nextFloat()) * 0.8f);
        for (int i2 = 0; i2 < 8; ++i2) {
            adm2.a(cy.m, d2 + Math.random(), d3 + 1.2, d4 + Math.random(), 0.0, 0.0, 0.0, new int[0]);
        }
    }

    @Override
    public alz a(int n2) {
        return this.Q().a((amo)b, (Comparable)Integer.valueOf(n2));
    }

    @Override
    public int c(alz alz2) {
        return (Integer)alz2.b((amo)b);
    }

    @Override
    protected ama e() {
        return new ama(this, new amo[]{b});
    }

    public static agl a(arm arm2) {
        if (arm2 == arm.h) {
            return afi.i;
        }
        if (arm2 == arm.i) {
            return afi.k;
        }
        throw new IllegalArgumentException("Invalid material");
    }

    public static ajw b(arm arm2) {
        if (arm2 == arm.h) {
            return afi.j;
        }
        if (arm2 == arm.i) {
            return afi.l;
        }
        throw new IllegalArgumentException("Invalid material");
    }
}

