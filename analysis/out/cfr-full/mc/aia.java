/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class aia
extends afm
implements afj {
    protected aia() {
        float f2 = 0.2f;
        this.a(0.5f - f2, 0.0f, 0.5f - f2, 0.5f + f2, f2 * 2.0f, 0.5f + f2);
        this.a(true);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void b(adm adm22, cj object2, alz alz2, Random random) {
        if (random.nextInt(25) == 0) {
            void var8_10;
            int n2 = 5;
            int n3 = 4;
            for (cj cj2 : cj.b(((cj)object2).a(-4, -1, -4), ((cj)object2).a(4, 1, 4))) {
                if (adm22.p(cj2).c() != this || --n2 > 0) continue;
                return;
            }
            Object cfr_renamed_0 = ((cj)object2).a(random.nextInt(3) - 1, random.nextInt(2) - random.nextInt(2), random.nextInt(3) - 1);
            boolean bl2 = false;
            while (var8_10 < 4) {
                if (adm22.d((cj)cfr_renamed_0) && this.f(adm22, (cj)cfr_renamed_0, this.Q())) {
                    object2 = cfr_renamed_0;
                }
                cfr_renamed_0 = ((cj)object2).a(random.nextInt(3) - 1, random.nextInt(2) - random.nextInt(2), random.nextInt(3) - 1);
                ++var8_10;
            }
            if (adm22.d((cj)cfr_renamed_0) && this.f(adm22, (cj)cfr_renamed_0, this.Q())) {
                adm22.a((cj)cfr_renamed_0, this.Q(), 2);
            }
        }
    }

    @Override
    public boolean d(adm adm2, cj cj2) {
        return super.d(adm2, cj2) && this.f(adm2, cj2, this.Q());
    }

    @Override
    protected boolean c(afh afh2) {
        return afh2.o();
    }

    @Override
    public boolean f(adm adm2, cj cj2, alz alz2) {
        if (cj2.o() < 0 || cj2.o() >= 256) {
            return false;
        }
        cfr_renamed_1 = adm2.p(cj2.b());
        if (cfr_renamed_1.c() == afi.bw) {
            return true;
        }
        if (cfr_renamed_1.c() == afi.d && cfr_renamed_1.b(agf.a) == agf.a.c) {
            return true;
        }
        return adm2.k(cj2) < 13 && this.c(cfr_renamed_1.c());
    }

    public boolean d(adm adm2, cj cj2, alz alz2, Random random) {
        adm2.g(cj2);
        aoz aoz2 = null;
        if (this == afi.P) {
            aoz2 = new aoz(afi.bg);
        } else if (this == afi.Q) {
            aoz2 = new aoz(afi.bh);
        }
        if (aoz2 != null && ((aot)aoz2).b(adm2, random, cj2)) {
            return true;
        }
        adm2.a(cj2, alz2, 3);
        return false;
    }

    @Override
    public boolean a(adm adm2, cj cj2, alz alz2, boolean bl2) {
        return true;
    }

    @Override
    public boolean a(adm adm2, Random random, cj cj2, alz alz2) {
        return (double)random.nextFloat() < 0.4;
    }

    @Override
    public void b(adm adm2, Random random, cj cj2, alz alz2) {
        this.d(adm2, cj2, alz2, random);
    }
}

