/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afi
 *  afm
 *  alz
 *  amn
 *  amo
 *  arm
 *  arn
 *  auh
 *  cj
 *  zy
 */
import java.util.Random;
import net.badlion.client.mods.misc.b;

public class aid
extends afm {
    public static final amn a = amn.a((String)"age", (int)0, (int)3);

    protected aid() {
        super(arm.k, arn.D);
        this.j(this.M.b().a((amo)a, (Comparable)Integer.valueOf(0)));
        this.a(true);
        float f2 = 0.5f;
        this.a(0.5f - f2, 0.0f, 0.5f - f2, 0.5f + f2, 0.25f, 0.5f + f2);
        this.a(null);
    }

    protected boolean c(afh afh2) {
        return afh2 == afi.aW;
    }

    public boolean f(adm adm2, cj cj2, alz alz2) {
        return this.c(adm2.p(cj2.b()).c());
    }

    public auh a(adm adm2, cj cj2, aui aui2, aui aui3) {
        b.b(adm2, cj2, adm2.p(cj2).c());
        return super.a(adm2, cj2, aui2, aui3);
    }

    public aug b(adm adm2, cj cj2) {
        b.b(adm2, cj2, adm2.p(cj2).c());
        return super.b(adm2, cj2);
    }

    public void b(adm adm2, cj cj2, alz alz2, Random random) {
        int n2 = (Integer)alz2.b((amo)a);
        if (n2 < 3 && random.nextInt(10) == 0) {
            alz2 = alz2.a((amo)a, (Comparable)Integer.valueOf(n2 + 1));
            adm2.a(cj2, alz2, 2);
        }
        super.b(adm2, cj2, alz2, random);
    }

    public void a(adm adm2, cj cj2, alz alz2, float f2, int n2) {
        if (!adm2.D) {
            int n3 = 1;
            if ((Integer)alz2.b((amo)a) >= 3) {
                n3 = 2 + adm2.s.nextInt(3);
                if (n2 > 0) {
                    n3 += adm2.s.nextInt(n2 + 1);
                }
            }
            for (int i2 = 0; i2 < n3; ++i2) {
                aid.a((adm)adm2, (cj)cj2, (zx)new zx(zy.by));
            }
        }
    }

    public zw a(alz alz2, Random random, int n2) {
        return null;
    }

    public int a(Random random) {
        return 0;
    }

    public zw c(adm adm2, cj cj2) {
        return zy.by;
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

