/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.LoadingCache
 */
import com.google.common.cache.LoadingCache;
import java.util.Random;

public class aip
extends ahj {
    public static final amm<cq.a> a = amm.a((String)"axis", cq.a.class, (Enum[])new cq.a[]{cq.a.a, cq.a.c});

    public aip() {
        super(arm.E, false);
        this.j(this.M.b().a(a, cq.a.a));
        this.a(true);
    }

    @Override
    public void b(adm adm2, cj cj2, alz alz2, Random random) {
        super.b(adm2, cj2, alz2, random);
        if (adm2.t.d() && adm2.Q().b("doMobSpawning") && random.nextInt(2000) < adm2.aa().a()) {
            int n2 = cj2.o();
            cj cfr_renamed_0 = cj2;
            while (!adm.a(adm2, cfr_renamed_0) && cfr_renamed_0.o() > 0) {
                cfr_renamed_0 = cfr_renamed_0.b();
            }
            if (n2 > 0 && !adm2.p(cfr_renamed_0.a()).c().v() && (cfr_renamed_1 = aax.a(adm2, 57, (double)cfr_renamed_0.n() + 0.5, (double)cfr_renamed_0.o() + 1.1, (double)cfr_renamed_0.p() + 0.5)) != null) {
                cfr_renamed_1.aj = cfr_renamed_1.aq();
            }
        }
    }

    @Override
    public aug a(adm adm2, cj cj2, alz alz2) {
        return null;
    }

    @Override
    public void a(adq adq2, cj cj2) {
        cq.a a2 = adq2.p(cj2).b(a);
        float cfr_renamed_0 = 0.125f;
        float cfr_renamed_2 = 0.125f;
        if (a2 == cq.a.a) {
            cfr_renamed_0 = 0.5f;
        }
        if (a2 == cq.a.c) {
            cfr_renamed_2 = 0.5f;
        }
        this.a(0.5f - cfr_renamed_0, 0.0f, 0.5f - cfr_renamed_2, 0.5f + cfr_renamed_0, 1.0f, 0.5f + cfr_renamed_2);
    }

    public static int a(cq.a a2) {
        if (a2 == cq.a.a) {
            return 1;
        }
        if (a2 == cq.a.c) {
            return 2;
        }
        return 0;
    }

    @Override
    public boolean d() {
        return false;
    }

    public boolean e(adm adm2, cj cj2) {
        a a2 = new a(adm2, cj2, cq.a.a);
        if (a2.d() && a2.e == 0) {
            a2.e();
            return true;
        }
        cfr_renamed_1 = new a(adm2, cj2, cq.a.c);
        if (cfr_renamed_1.d() && cfr_renamed_1.e == 0) {
            cfr_renamed_1.e();
            return true;
        }
        return false;
    }

    @Override
    public void a(adm adm2, cj cj2, alz alz2, afh afh2) {
        cq.a a2 = alz2.b(a);
        if (a2 == cq.a.a) {
            a a3 = new a(adm2, cj2, cq.a.a);
            if (!a3.d() || a3.e < a3.h * a3.g) {
                adm2.a(cj2, afi.a.Q());
            }
        } else if (!(a2 != cq.a.c || (cfr_renamed_1 = new a(adm2, cj2, cq.a.c)).d() && cfr_renamed_1.e >= cfr_renamed_1.h * cfr_renamed_1.g)) {
            adm2.a(cj2, afi.a.Q());
        }
    }

    @Override
    public boolean a(adq adq2, cj cj2, cq cq2) {
        cq.a a2 = null;
        alz cfr_renamed_0 = adq2.p(cj2);
        if (adq2.p(cj2).c() == this) {
            a2 = cfr_renamed_0.b(a);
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
        boolean cfr_renamed_2 = adq2.p(cj2.e()).c() == this && adq2.p(cj2.f(2)).c() != this;
        boolean cfr_renamed_4 = adq2.p(cj2.f()).c() == this && adq2.p(cj2.g(2)).c() != this;
        boolean cfr_renamed_5 = adq2.p(cj2.c()).c() == this && adq2.p(cj2.d(2)).c() != this;
        boolean cfr_renamed_6 = adq2.p(cj2.d()).c() == this && adq2.p(cj2.e(2)).c() != this;
        boolean cfr_renamed_7 = cfr_renamed_2 || cfr_renamed_4 || a2 == cq.a.a;
        boolean bl2 = cfr_renamed_1 = cfr_renamed_5 || cfr_renamed_6 || a2 == cq.a.c;
        if (cfr_renamed_7 && cq2 == cq.e) {
            return true;
        }
        if (cfr_renamed_7 && cq2 == cq.f) {
            return true;
        }
        if (cfr_renamed_1 && cq2 == cq.c) {
            return true;
        }
        return cfr_renamed_1 && cq2 == cq.d;
    }

    @Override
    public int a(Random random) {
        return 0;
    }

    @Override
    public adf m() {
        return adf.d;
    }

    @Override
    public void a(adm adm2, cj cj2, alz alz2, pk pk2) {
        if (pk2.m == null && pk2.l == null) {
            pk2.d(cj2);
        }
    }

    @Override
    public void c(adm adm2, cj cj2, alz alz2, Random random) {
        if (random.nextInt(100) == 0) {
            adm2.a((double)cj2.n() + 0.5, (double)cj2.o() + 0.5, (double)cj2.p() + 0.5, "portal.portal", 0.5f, random.nextFloat() * 0.4f + 0.8f, false);
        }
        for (int i2 = 0; i2 < 4; ++i2) {
            double d2 = (float)cj2.n() + random.nextFloat();
            cfr_renamed_1 = (float)cj2.o() + random.nextFloat();
            cfr_renamed_1 = (float)cj2.p() + random.nextFloat();
            cfr_renamed_1 = ((double)random.nextFloat() - 0.5) * 0.5;
            cfr_renamed_1 = ((double)random.nextFloat() - 0.5) * 0.5;
            cfr_renamed_1 = ((double)random.nextFloat() - 0.5) * 0.5;
            int cfr_renamed_0 = random.nextInt(2) * 2 - 1;
            if (adm2.p(cj2.e()).c() == this || adm2.p(cj2.f()).c() == this) {
                cfr_renamed_1 = (double)cj2.p() + 0.5 + 0.25 * (double)cfr_renamed_0;
                cfr_renamed_1 = random.nextFloat() * 2.0f * (float)cfr_renamed_0;
            } else {
                d2 = (double)cj2.n() + 0.5 + 0.25 * (double)cfr_renamed_0;
                cfr_renamed_1 = random.nextFloat() * 2.0f * (float)cfr_renamed_0;
            }
            adm2.a(cy.y, d2, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, new int[0]);
        }
    }

    @Override
    public zw c(adm adm2, cj cj2) {
        return null;
    }

    @Override
    public alz a(int n2) {
        return this.Q().a(a, (n2 & 3) == 2 ? cq.a.c : cq.a.a);
    }

    @Override
    public int c(alz alz2) {
        return aip.a(alz2.b(a));
    }

    @Override
    protected ama e() {
        return new ama(this, a);
    }

    /*
     * WARNING - void declaration
     */
    public amd.b f(adm adm2, cj cj2) {
        void var9_11;
        cq.a a2 = cq.a.c;
        a cfr_renamed_0 = new a(adm2, cj2, cq.a.a);
        LoadingCache<cj, amc> cfr_renamed_2 = amd.a(adm2, true);
        if (!cfr_renamed_0.d()) {
            a2 = cq.a.a;
            cfr_renamed_0 = new a(adm2, cj2, cq.a.c);
        }
        if (!cfr_renamed_0.d()) {
            return new amd.b(cj2, cq.c, cq.b, cfr_renamed_2, 1, 1, 1);
        }
        int[] cfr_renamed_4 = new int[cq.b.values().length];
        cq cfr_renamed_5 = cfr_renamed_0.c.f();
        cj cfr_renamed_6 = cfr_renamed_0.f.b(cfr_renamed_0.a() - 1);
        for (cq.b b2 : cq.b.values()) {
            amd.b b3 = new amd.b(cfr_renamed_5.c() == b2 ? cfr_renamed_6 : cfr_renamed_6.a(cfr_renamed_0.c, cfr_renamed_0.b() - 1), cq.a(b2, a2), cq.b, cfr_renamed_2, cfr_renamed_0.b(), cfr_renamed_0.a(), 1);
            for (int i2 = 0; i2 < cfr_renamed_0.b(); ++i2) {
                for (int i3 = 0; i3 < cfr_renamed_0.a(); ++i3) {
                    amc amc2 = b3.a(i2, i3, 1);
                    if (amc2.a() == null || amc2.a().c().t() == arm.a) continue;
                    int n2 = b2.ordinal();
                    cfr_renamed_4[n2] = cfr_renamed_4[n2] + 1;
                }
            }
        }
        cq.b b4 = cq.b.a;
        for (cq.b object2 : cq.b.values()) {
            if (cfr_renamed_4[object2.ordinal()] >= cfr_renamed_4[var9_11.ordinal()]) continue;
            cq.b b5 = object2;
        }
        return new amd.b(cfr_renamed_5.c() == var9_11 ? cfr_renamed_6 : cfr_renamed_6.a(cfr_renamed_0.c, cfr_renamed_0.b() - 1), cq.a((cq.b)var9_11, a2), cq.b, cfr_renamed_2, cfr_renamed_0.b(), cfr_renamed_0.a(), 1);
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
            int cfr_renamed_0 = this.a(cj2, this.d) - 1;
            if (cfr_renamed_0 >= 0) {
                this.f = cj2.a(this.d, cfr_renamed_0);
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

        protected int a(cj cj22, cq cq2) {
            cj cj22;
            for (int i2 = 0; i2 < 22 && this.a(this.a.p((cj)(cfr_renamed_0 = cj22.a(cq2, i2))).c()) && this.a.p(((cj)cfr_renamed_0).b()).c() == afi.Z; ++i2) {
            }
            Object cfr_renamed_0 = this.a.p(cj22.a(cq2, i2)).c();
            if (cfr_renamed_0 == afi.Z) {
                return i2;
            }
            return 0;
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
                    afh cfr_renamed_0 = this.a.p(cj2).c();
                    if (!this.a(cfr_renamed_0)) break block0;
                    if (cfr_renamed_0 == afi.aY) {
                        ++this.e;
                    }
                    if (n2 == 0 ? (cfr_renamed_0 = this.a.p(cj2.a(this.d)).c()) != afi.Z : n2 == this.h - 1 && (cfr_renamed_0 = this.a.p(cj2.a(this.c)).c()) != afi.Z) break block0;
                }
                ++this.g;
            }
            for (n2 = 0; n2 < this.h; ++n2) {
                if (this.a.p(this.f.a(this.c, n2).b(this.g)).c() == afi.Z) continue;
                this.g = 0;
                break;
            }
            if (this.g > 21 || this.g < 3) {
                this.f = null;
                this.h = 0;
                this.g = 0;
                return 0;
            }
            return this.g;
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
                    this.a.a(cj2.b(i3), afi.aY.Q().a(a, this.b), 2);
                }
            }
        }
    }
}

