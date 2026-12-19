/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  aax
 *  adf
 *  adq
 *  afi
 *  ahj
 *  alz
 *  amc
 *  amd
 *  amd$b
 *  amm
 *  amo
 *  arm
 *  cj
 *  com.google.common.cache.LoadingCache
 *  cy
 */
import com.google.common.cache.LoadingCache;
import java.util.Random;
import net.badlion.client.Wrapper;

public class aip
extends ahj {
    public static final amm<cq.a> a = amm.a((String)"axis", cq.a.class, (Enum[])new cq.a[]{cq.a.a, cq.a.c});

    public aip() {
        super(arm.E, false);
        this.j(this.M.b().a(a, (Comparable)((Object)cq.a.a)));
        this.a(true);
    }

    public void b(adm adm2, cj cj2, alz alz2, Random random) {
        super.b(adm2, cj2, alz2, random);
        if (adm2.t.d() && adm2.Q().b("doMobSpawning") && random.nextInt(2000) < adm2.aa().a()) {
            pk pk2;
            int n2 = cj2.o();
            cj cj3 = cj2;
            while (!adm.a(adm2, cj3) && cj3.o() > 0) {
                cj3 = cj3.b();
            }
            if (n2 > 0 && !adm2.p(cj3.a()).c().v() && (pk2 = aax.a((adm)adm2, (int)57, (double)((double)cj3.n() + 0.5), (double)((double)cj3.o() + 1.1), (double)((double)cj3.p() + 0.5))) != null) {
                pk2.aj = pk2.aq();
            }
        }
    }

    public aug a(adm adm2, cj cj2, alz alz2) {
        return null;
    }

    public void a(adq adq2, cj cj2) {
        cq.a a2 = (cq.a)((Object)adq2.p(cj2).b(a));
        float f2 = 0.125f;
        float f3 = 0.125f;
        if (a2 == cq.a.a) {
            f2 = 0.5f;
        }
        if (a2 == cq.a.c) {
            f3 = 0.5f;
        }
        this.a(0.5f - f2, 0.0f, 0.5f - f3, 0.5f + f2, 1.0f, 0.5f + f3);
    }

    public static int a(cq.a a2) {
        return a2 == cq.a.a ? 1 : (a2 == cq.a.c ? 2 : 0);
    }

    public boolean d() {
        return false;
    }

    public boolean e(adm adm2, cj cj2) {
        a a2 = new a(adm2, cj2, cq.a.a);
        if (a2.d() && a2.e == 0) {
            a2.e();
            return true;
        }
        a a3 = new a(adm2, cj2, cq.a.c);
        if (a3.d() && a3.e == 0) {
            a3.e();
            return true;
        }
        return false;
    }

    public void a(adm adm2, cj cj2, alz alz2, afh afh2) {
        a a2;
        cq.a a3 = (cq.a)((Object)alz2.b(a));
        if (a3 == cq.a.a) {
            a a4 = new a(adm2, cj2, cq.a.a);
            if (!a4.d() || a4.e < a4.h * a4.g) {
                adm2.a(cj2, afi.a.Q());
            }
        } else if (!(a3 != cq.a.c || (a2 = new a(adm2, cj2, cq.a.c)).d() && a2.e >= a2.h * a2.g)) {
            adm2.a(cj2, afi.a.Q());
        }
    }

    public boolean a(adq adq2, cj cj2, cq cq2) {
        boolean bl2;
        cq.a a2 = null;
        alz alz2 = adq2.p(cj2);
        if (adq2.p(cj2).c() == this) {
            a2 = (cq.a)((Object)alz2.b(a));
            if (a2 == null) {
                return false;
            }
            if (a2 == cq.a.c && cq2 != cq.f && cq2 != cq.e) {
                return false;
            }
            if (a2 == cq.a.a && cq2 != cq.d && cq2 != cq.c) {
                return false;
            }
        }
        boolean bl3 = adq2.p(cj2.e()).c() == this && adq2.p(cj2.f(2)).c() != this;
        boolean bl4 = adq2.p(cj2.f()).c() == this && adq2.p(cj2.g(2)).c() != this;
        boolean bl5 = adq2.p(cj2.c()).c() == this && adq2.p(cj2.d(2)).c() != this;
        boolean bl6 = adq2.p(cj2.d()).c() == this && adq2.p(cj2.e(2)).c() != this;
        boolean bl7 = bl3 || bl4 || a2 == cq.a.a;
        boolean bl8 = bl2 = bl5 || bl6 || a2 == cq.a.c;
        return bl7 && cq2 == cq.e ? true : (bl7 && cq2 == cq.f ? true : (bl2 && cq2 == cq.c ? true : bl2 && cq2 == cq.d));
    }

    public int a(Random random) {
        return 0;
    }

    public adf m() {
        return adf.d;
    }

    public void a(adm adm2, cj cj2, alz alz2, pk pk2) {
        if (pk2.m == null && pk2.l == null) {
            pk2.d(cj2);
        }
    }

    public void c(adm adm2, cj cj2, alz alz2, Random random) {
        if (random.nextInt(100) == 0) {
            adm2.a((double)cj2.n() + 0.5, (double)cj2.o() + 0.5, (double)cj2.p() + 0.5, "portal.portal", 0.5f, random.nextFloat() * 0.4f + 0.8f, false);
        }
        if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getDisablePortalTextures().booleanValue()) {
            for (int i2 = 0; i2 < 4; ++i2) {
                double d2 = (float)cj2.n() + random.nextFloat();
                double d3 = (float)cj2.o() + random.nextFloat();
                double d4 = (float)cj2.p() + random.nextFloat();
                double d5 = ((double)random.nextFloat() - 0.5) * 0.5;
                double d6 = ((double)random.nextFloat() - 0.5) * 0.5;
                double d7 = ((double)random.nextFloat() - 0.5) * 0.5;
                int n2 = random.nextInt(2) * 2 - 1;
                if (adm2.p(cj2.e()).c() != this && adm2.p(cj2.f()).c() != this) {
                    d2 = (double)cj2.n() + 0.5 + 0.25 * (double)n2;
                    d5 = random.nextFloat() * 2.0f * (float)n2;
                } else {
                    d4 = (double)cj2.p() + 0.5 + 0.25 * (double)n2;
                    d7 = random.nextFloat() * 2.0f * (float)n2;
                }
                adm2.a(cy.y, d2, d3, d4, d5, d6, d7, new int[0]);
            }
        }
    }

    public zw c(adm adm2, cj cj2) {
        return null;
    }

    public alz a(int n2) {
        return this.Q().a(a, (Comparable)((Object)((n2 & 3) == 2 ? cq.a.c : cq.a.a)));
    }

    public int c(alz alz2) {
        return aip.a((cq.a)((Object)alz2.b(a)));
    }

    protected ama e() {
        return new ama((afh)((Object)this), new amo[]{a});
    }

    /*
     * WARNING - void declaration
     */
    public amd.b f(adm adm2, cj cj2) {
        void var9_11;
        cq.a a2 = cq.a.c;
        a a3 = new a(adm2, cj2, cq.a.a);
        LoadingCache loadingCache = amd.a((adm)adm2, (boolean)true);
        if (!a3.d()) {
            a2 = cq.a.a;
            a3 = new a(adm2, cj2, cq.a.c);
        }
        if (!a3.d()) {
            return new amd.b(cj2, cq.c, cq.b, loadingCache, 1, 1, 1);
        }
        int[] nArray = new int[cq.b.values().length];
        cq cq2 = a3.c.f();
        cj cj3 = a3.f.b(a3.a() - 1);
        for (cq.b b2 : cq.b.values()) {
            cq.b b3 = new amd.b(cq2.c() == b2 ? cj3 : cj3.a(a3.c, a3.b() - 1), cq.a(b2, a2), cq.b, loadingCache, a3.b(), a3.a(), 1);
            for (int i2 = 0; i2 < a3.b(); ++i2) {
                for (int i3 = 0; i3 < a3.a(); ++i3) {
                    amc amc2 = b3.a(i2, i3, 1);
                    if (amc2.a() == null || amc2.a().c().t() == arm.a) continue;
                    int n2 = b2.ordinal();
                    nArray[n2] = nArray[n2] + 1;
                }
            }
        }
        cq.b b4 = cq.b.a;
        for (cq.b b3 : cq.b.values()) {
            if (nArray[b3.ordinal()] >= nArray[var9_11.ordinal()]) continue;
            cq.b b5 = b3;
        }
        return new amd.b(cq2.c() == var9_11 ? cj3 : cj3.a(a3.c, a3.b() - 1), cq.a((cq.b)var9_11, a2), cq.b, loadingCache, a3.b(), a3.a(), 1);
    }

    public static class a {
        private final adm a;
        private final cq.a b;
        private final cq c;
        private final cq d;
        private int e = 0;
        private cj f;
        private int g;
        private int h;

        public a(adm adm2, cj cj2, cq.a a2) {
            this.a = adm2;
            this.b = a2;
            if (a2 == cq.a.a) {
                this.d = cq.f;
                this.c = cq.e;
            } else {
                this.d = cq.c;
                this.c = cq.d;
            }
            cj cj3 = cj2;
            while (cj2.o() > cj3.o() - 21 && cj2.o() > 0 && this.a(adm2.p(cj2.b()).c())) {
                cj2 = cj2.b();
            }
            int n2 = this.a(cj2, this.d) - 1;
            if (n2 >= 0) {
                this.f = cj2.a(this.d, n2);
                this.h = this.a(this.f, this.c);
                if (this.h < 2 || this.h > 21) {
                    this.f = null;
                    this.h = 0;
                }
            }
            if (this.f != null) {
                this.g = this.c();
            }
        }

        protected int a(cj cj2, cq cq2) {
            Object object;
            int n2;
            for (n2 = 0; n2 < 22 && this.a(this.a.p((cj)(object = cj2.a(cq2, n2))).c()) && this.a.p(object.b()).c() == afi.Z; ++n2) {
            }
            object = this.a.p(cj2.a(cq2, n2)).c();
            return object == afi.Z ? n2 : 0;
        }

        public int a() {
            return this.g;
        }

        public int b() {
            return this.h;
        }

        protected int c() {
            int n2;
            this.g = 0;
            block0: while (this.g < 21) {
                for (n2 = 0; n2 < this.h; ++n2) {
                    cj cj2 = this.f.a(this.c, n2).b(this.g);
                    afh afh2 = this.a.p(cj2).c();
                    if (!this.a(afh2)) break block0;
                    if (afh2 == afi.aY) {
                        ++this.e;
                    }
                    if (n2 == 0 ? (afh2 = this.a.p(cj2.a(this.d)).c()) != afi.Z : n2 == this.h - 1 && (afh2 = this.a.p(cj2.a(this.c)).c()) != afi.Z) break block0;
                }
                ++this.g;
            }
            for (n2 = 0; n2 < this.h; ++n2) {
                if (this.a.p(this.f.a(this.c, n2).b(this.g)).c() == afi.Z) continue;
                this.g = 0;
                break;
            }
            if (this.g <= 21 && this.g >= 3) {
                return this.g;
            }
            this.f = null;
            this.h = 0;
            this.g = 0;
            return 0;
        }

        protected boolean a(afh afh2) {
            return afh2.J == arm.a || afh2 == afi.ab || afh2 == afi.aY;
        }

        public boolean d() {
            return this.f != null && this.h >= 2 && this.h <= 21 && this.g >= 3 && this.g <= 21;
        }

        public void e() {
            for (int i2 = 0; i2 < this.h; ++i2) {
                cj cj2 = this.f.a(this.c, i2);
                for (int i3 = 0; i3 < this.g; ++i3) {
                    this.a.a(cj2.b(i3), afi.aY.Q().a(a, (Comparable)((Object)this.b)), 2);
                }
            }
        }
    }
}

