/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afi
 *  afj
 *  afm
 *  ags
 *  alz
 *  amn
 *  amo
 *  auh
 *  cj
 *  ns
 *  zy
 */
import java.util.Random;
import net.badlion.client.mods.misc.b;

public class afz
extends afm
implements afj {
    public static final amn a = amn.a((String)"age", (int)0, (int)7);

    protected afz() {
        this.j(this.M.b().a((amo)a, (Comparable)Integer.valueOf(0)));
        this.a(true);
        float f2 = 0.5f;
        this.a(0.5f - f2, 0.0f, 0.5f - f2, 0.5f + f2, 0.25f, 0.5f + f2);
        this.a(null);
        this.c(0.0f);
        this.a(h);
        this.K();
    }

    protected boolean c(afh afh2) {
        return afh2 == afi.ak;
    }

    public void b(adm adm2, cj cj2, alz alz2, Random random) {
        float f2;
        int n2;
        super.b(adm2, cj2, alz2, random);
        if (adm2.l(cj2.a()) >= 9 && (n2 = ((Integer)alz2.b((amo)a)).intValue()) < 7 && random.nextInt((int)(25.0f / (f2 = afz.a((afh)((Object)this), adm2, cj2))) + 1) == 0) {
            adm2.a(cj2, alz2.a((amo)a, (Comparable)Integer.valueOf(n2 + 1)), 2);
        }
    }

    public auh a(adm adm2, cj cj2, aui aui2, aui aui3) {
        b.a(adm2, cj2, adm2.p(cj2).c());
        return super.a(adm2, cj2, aui2, aui3);
    }

    public aug b(adm adm2, cj cj2) {
        b.a(adm2, cj2, adm2.p(cj2).c());
        return super.b(adm2, cj2);
    }

    public void g(adm adm2, cj cj2, alz alz2) {
        int n2 = (Integer)alz2.b((amo)a) + ns.a((Random)adm2.s, (int)2, (int)5);
        if (n2 > 7) {
            n2 = 7;
        }
        adm2.a(cj2, alz2.a((amo)a, (Comparable)Integer.valueOf(n2)), 2);
    }

    protected static float a(afh afh2, adm adm2, cj cj2) {
        boolean bl2;
        cj cj3;
        float f2 = 1.0f;
        cj cj4 = cj2.b();
        for (int i2 = -1; i2 <= 1; ++i2) {
            for (int i3 = -1; i3 <= 1; ++i3) {
                float f3 = 0.0f;
                cj3 = adm2.p(cj4.a(i2, 0, i3));
                if (cj3.c() == afi.ak) {
                    f3 = 1.0f;
                    if ((Integer)cj3.b((amo)ags.a) > 0) {
                        f3 = 3.0f;
                    }
                }
                if (i2 != 0 || i3 != 0) {
                    f3 /= 4.0f;
                }
                f2 += f3;
            }
        }
        cj cj5 = cj2.c();
        cj cj6 = cj2.d();
        cj cj7 = cj2.e();
        cj3 = cj2.f();
        boolean bl3 = afh2 == adm2.p(cj7).c() || afh2 == adm2.p(cj3).c();
        boolean bl4 = bl2 = afh2 == adm2.p(cj5).c() || afh2 == adm2.p(cj6).c();
        if (bl3 && bl2) {
            f2 /= 2.0f;
        } else {
            boolean bl5;
            boolean bl6 = bl5 = afh2 == adm2.p(cj7.c()).c() || afh2 == adm2.p(cj3.c()).c() || afh2 == adm2.p(cj3.d()).c() || afh2 == adm2.p(cj7.d()).c();
            if (bl5) {
                f2 /= 2.0f;
            }
        }
        return f2;
    }

    public boolean f(adm adm2, cj cj2, alz alz2) {
        return (adm2.k(cj2) >= 8 || adm2.i(cj2)) && this.c(adm2.p(cj2.b()).c());
    }

    protected zw l() {
        return zy.N;
    }

    protected zw n() {
        return zy.O;
    }

    public void a(adm adm2, cj cj2, alz alz2, float f2, int n2) {
        int n3;
        super.a(adm2, cj2, alz2, f2, 0);
        if (!adm2.D && (n3 = ((Integer)alz2.b((amo)a)).intValue()) >= 7) {
            int n4 = 3 + n2;
            for (int i2 = 0; i2 < n4; ++i2) {
                if (adm2.s.nextInt(15) > n3) continue;
                afz.a((adm)adm2, (cj)cj2, (zx)new zx(this.l(), 1, 0));
            }
        }
    }

    public zw a(alz alz2, Random random, int n2) {
        return (Integer)alz2.b((amo)a) == 7 ? this.n() : this.l();
    }

    public zw c(adm adm2, cj cj2) {
        return this.l();
    }

    public boolean a(adm adm2, cj cj2, alz alz2, boolean bl2) {
        return (Integer)alz2.b((amo)a) < 7;
    }

    public boolean a(adm adm2, Random random, cj cj2, alz alz2) {
        return true;
    }

    public void b(adm adm2, Random random, cj cj2, alz alz2) {
        this.g(adm2, cj2, alz2);
    }

    public alz a(int n2) {
        return this.Q().a((amo)a, (Comparable)Integer.valueOf(n2));
    }

    public int c(alz alz2) {
        return (Integer)alz2.b((amo)a);
    }

    protected ama e() {
        return new ama((afh)((Object)this), new amo[]{a});
    }
}

