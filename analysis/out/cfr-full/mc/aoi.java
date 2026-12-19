/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class aoi
extends aoh {
    private Random k;
    private adm l;
    private cj m = cj.a;
    int a;
    int b;
    double c = 0.618;
    double d = 0.381;
    double e = 1.0;
    double f = 1.0;
    int g = 1;
    int h = 12;
    int i = 4;
    List<a> j;

    public aoi(boolean bl2) {
        super(bl2);
    }

    void a() {
        int n2;
        this.b = (int)((double)this.a * this.c);
        if (this.b >= this.a) {
            this.b = this.a - 1;
        }
        if ((n2 = (int)(1.382 + Math.pow(this.f * (double)this.a / 13.0, 2.0))) < 1) {
            n2 = 1;
        }
        cfr_renamed_1 = this.m.o() + this.b;
        this.j = Lists.newArrayList();
        this.j.add(new a(this.m.b(cfr_renamed_1), cfr_renamed_1));
        for (cfr_renamed_1 = this.a - this.i; cfr_renamed_1 >= 0; --cfr_renamed_1) {
            float f2 = this.a(cfr_renamed_1);
            if (f2 < 0.0f) continue;
            for (int i2 = 0; i2 < n2; ++i2) {
                double d2 = this.e * (double)f2 * ((double)this.k.nextFloat() + 0.328);
                cfr_renamed_1 = d2 * Math.sin(cfr_renamed_1 = (double)(this.k.nextFloat() * 2.0f) * Math.PI) + 0.5;
                cj cfr_renamed_0 = this.m.a(cfr_renamed_1, (double)(cfr_renamed_1 - 1), cfr_renamed_1 = d2 * Math.cos(cfr_renamed_1) + 0.5);
                if (this.a(cfr_renamed_0, cfr_renamed_1 = cfr_renamed_0.b(this.i)) != -1) continue;
                int cfr_renamed_2 = this.m.n() - cfr_renamed_0.n();
                int cfr_renamed_4 = this.m.p() - cfr_renamed_0.p();
                cfr_renamed_1 = (double)cfr_renamed_0.o() - Math.sqrt(cfr_renamed_2 * cfr_renamed_2 + cfr_renamed_4 * cfr_renamed_4) * this.d;
                int cfr_renamed_5 = cfr_renamed_1 > (double)cfr_renamed_1 ? cfr_renamed_1 : (int)cfr_renamed_1;
                cj cfr_renamed_6 = new cj(this.m.n(), cfr_renamed_5, this.m.p());
                if (this.a(cfr_renamed_6, cfr_renamed_0) != -1) continue;
                this.j.add(new a(cfr_renamed_0, cfr_renamed_6.o()));
            }
        }
    }

    void a(cj cj2, float f2, alz alz2) {
        int n2 = (int)((double)f2 + 0.618);
        for (cfr_renamed_1 = -n2; cfr_renamed_1 <= n2; ++cfr_renamed_1) {
            for (cfr_renamed_1 = -n2; cfr_renamed_1 <= n2; ++cfr_renamed_1) {
                if (!(Math.pow((double)Math.abs(cfr_renamed_1) + 0.5, 2.0) + Math.pow((double)Math.abs(cfr_renamed_1) + 0.5, 2.0) <= (double)(f2 * f2)) || (cfr_renamed_1 = this.l.p(cfr_renamed_1 = cj2.a(cfr_renamed_1, 0, cfr_renamed_1)).c().t()) != arm.a && cfr_renamed_1 != arm.j) continue;
                this.a(this.l, cfr_renamed_1, alz2);
            }
        }
    }

    float a(int n2) {
        if ((float)n2 < (float)this.a * 0.3f) {
            return -1.0f;
        }
        float f2 = (float)this.a / 2.0f;
        cfr_renamed_1 = f2 - (float)n2;
        cfr_renamed_1 = ns.c(f2 * f2 - cfr_renamed_1 * cfr_renamed_1);
        if (cfr_renamed_1 == 0.0f) {
            cfr_renamed_1 = f2;
        } else if (Math.abs(cfr_renamed_1) >= f2) {
            return 0.0f;
        }
        return cfr_renamed_1 * 0.5f;
    }

    float b(int n2) {
        if (n2 < 0 || n2 >= this.i) {
            return -1.0f;
        }
        if (n2 == 0 || n2 == this.i - 1) {
            return 2.0f;
        }
        return 3.0f;
    }

    void a(cj cj2) {
        for (int i2 = 0; i2 < this.i; ++i2) {
            this.a(cj2.b(i2), this.b(i2), afi.t.Q().a(ahs.b, false));
        }
    }

    void a(cj cj2, cj cj3, afh afh2) {
        cj cj4 = cj3.a(-cj2.n(), -cj2.o(), -cj2.p());
        int cfr_renamed_0 = this.b(cj4);
        float cfr_renamed_2 = (float)cj4.n() / (float)cfr_renamed_0;
        float cfr_renamed_4 = (float)cj4.o() / (float)cfr_renamed_0;
        float cfr_renamed_5 = (float)cj4.p() / (float)cfr_renamed_0;
        for (int i2 = 0; i2 <= cfr_renamed_0; ++i2) {
            cj cj5 = cj2.a(0.5f + (float)i2 * cfr_renamed_2, 0.5f + (float)i2 * cfr_renamed_4, 0.5f + (float)i2 * cfr_renamed_5);
            ahw.a cfr_renamed_6 = this.b(cj2, cj5);
            this.a(this.l, cj5, afh2.Q().a(ahw.a, cfr_renamed_6));
        }
    }

    private int b(cj cj2) {
        int n2 = ns.a(cj2.n());
        cfr_renamed_1 = ns.a(cj2.o());
        cfr_renamed_1 = ns.a(cj2.p());
        if (cfr_renamed_1 > n2 && cfr_renamed_1 > cfr_renamed_1) {
            return cfr_renamed_1;
        }
        if (cfr_renamed_1 > n2) {
            return cfr_renamed_1;
        }
        return n2;
    }

    private ahw.a b(cj cj2, cj cj3) {
        ahw.a a2 = ahw.a.b;
        int cfr_renamed_0 = Math.abs(cj3.n() - cj2.n());
        int cfr_renamed_2 = Math.max(cfr_renamed_0, cfr_renamed_1 = Math.abs(cj3.p() - cj2.p()));
        if (cfr_renamed_2 > 0) {
            if (cfr_renamed_0 == cfr_renamed_2) {
                a2 = ahw.a.a;
            } else if (cfr_renamed_1 == cfr_renamed_2) {
                a2 = ahw.a.c;
            }
        }
        return a2;
    }

    void b() {
        for (a a2 : this.j) {
            this.a(a2);
        }
    }

    boolean c(int n2) {
        return (double)n2 >= (double)this.a * 0.2;
    }

    void c() {
        cj cj2 = this.m;
        cfr_renamed_1 = this.m.b(this.b);
        afh cfr_renamed_0 = afi.r;
        this.a(cj2, cfr_renamed_1, cfr_renamed_0);
        if (this.g == 2) {
            this.a(cj2.f(), cfr_renamed_1.f(), cfr_renamed_0);
            this.a(cj2.f().d(), cfr_renamed_1.f().d(), cfr_renamed_0);
            this.a(cj2.d(), cfr_renamed_1.d(), cfr_renamed_0);
        }
    }

    void d() {
        for (a a2 : this.j) {
            int n2 = a2.q();
            cj cfr_renamed_0 = new cj(this.m.n(), n2, this.m.p());
            if (cfr_renamed_0.equals(a2) || !this.c(n2 - this.m.o())) continue;
            this.a(cfr_renamed_0, (cj)a2, afi.r);
        }
    }

    int a(cj cj2, cj cj3) {
        cfr_renamed_1 = cj3.a(-cj2.n(), -cj2.o(), -cj2.p());
        int n2 = this.b(cfr_renamed_1);
        float cfr_renamed_0 = (float)cfr_renamed_1.n() / (float)n2;
        float cfr_renamed_2 = (float)cfr_renamed_1.o() / (float)n2;
        float cfr_renamed_4 = (float)cfr_renamed_1.p() / (float)n2;
        if (n2 == 0) {
            return -1;
        }
        for (cfr_renamed_1 = 0; cfr_renamed_1 <= n2; ++cfr_renamed_1) {
            cj cj4 = cj2.a(0.5f + (float)cfr_renamed_1 * cfr_renamed_0, 0.5f + (float)cfr_renamed_1 * cfr_renamed_2, 0.5f + (float)cfr_renamed_1 * cfr_renamed_4);
            if (this.a(this.l.p(cj4).c())) continue;
            return cfr_renamed_1;
        }
        return -1;
    }

    @Override
    public void e() {
        this.i = 5;
    }

    @Override
    public boolean b(adm adm2, Random random, cj cj2) {
        this.l = adm2;
        this.m = cj2;
        this.k = new Random(random.nextLong());
        if (this.a == 0) {
            this.a = 5 + this.k.nextInt(this.h);
        }
        if (!this.f()) {
            return false;
        }
        this.a();
        this.b();
        this.c();
        this.d();
        return true;
    }

    private boolean f() {
        afh afh2 = this.l.p(this.m.b()).c();
        if (afh2 != afi.d && afh2 != afi.c && afh2 != afi.ak) {
            return false;
        }
        int cfr_renamed_0 = this.a(this.m, this.m.b(this.a - 1));
        if (cfr_renamed_0 == -1) {
            return true;
        }
        if (cfr_renamed_0 < 6) {
            return false;
        }
        this.a = cfr_renamed_0;
        return true;
    }

    static class a
    extends cj {
        private final int c;

        public a(cj cj2, int n2) {
            super(cj2.n(), cj2.o(), cj2.p());
            this.c = n2;
        }

        public int q() {
            return this.c;
        }
    }
}

