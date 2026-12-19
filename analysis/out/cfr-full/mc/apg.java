/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public abstract class apg
extends aoh {
    protected final int a;
    protected final alz b;
    protected final alz c;
    protected int d;

    public apg(boolean bl2, int n2, int n3, alz alz2, alz alz3) {
        super(bl2);
        this.a = n2;
        this.d = n3;
        this.b = alz2;
        this.c = alz3;
    }

    protected int a(Random random) {
        int n2 = random.nextInt(3) + this.a;
        if (this.d > 1) {
            n2 += random.nextInt(this.d);
        }
        return n2;
    }

    private boolean c(adm adm2, cj cj2, int n2) {
        boolean bl2 = true;
        if (cj2.o() < 1 || cj2.o() + n2 + 1 > 256) {
            return false;
        }
        for (int i2 = 0; i2 <= 1 + n2; ++i2) {
            cfr_renamed_1 = 2;
            if (i2 == 0) {
                cfr_renamed_1 = 1;
            } else if (i2 >= 1 + n2 - 2) {
                cfr_renamed_1 = 2;
            }
            for (cfr_renamed_1 = -cfr_renamed_1; cfr_renamed_1 <= cfr_renamed_1 && bl2; ++cfr_renamed_1) {
                for (cfr_renamed_1 = -cfr_renamed_1; cfr_renamed_1 <= cfr_renamed_1 && bl2; ++cfr_renamed_1) {
                    if (cj2.o() + i2 >= 0 && cj2.o() + i2 < 256 && this.a(adm2.p(cj2.a(cfr_renamed_1, i2, cfr_renamed_1)).c())) continue;
                    bl2 = false;
                }
            }
        }
        return bl2;
    }

    private boolean a(cj cj2, adm adm2) {
        cj cj3 = cj2.b();
        afh cfr_renamed_0 = adm2.p(cj3).c();
        if (cfr_renamed_0 != afi.c && cfr_renamed_0 != afi.d || cj2.o() < 2) {
            return false;
        }
        this.a(adm2, cj3);
        this.a(adm2, cj3.f());
        this.a(adm2, cj3.d());
        this.a(adm2, cj3.d().f());
        return true;
    }

    protected boolean a(adm adm2, Random random, cj cj2, int n2) {
        return this.c(adm2, cj2, n2) && this.a(cj2, adm2);
    }

    protected void a(adm adm2, cj cj2, int n2) {
        cfr_renamed_1 = n2 * n2;
        for (cfr_renamed_1 = -n2; cfr_renamed_1 <= n2 + 1; ++cfr_renamed_1) {
            for (cfr_renamed_1 = -n2; cfr_renamed_1 <= n2 + 1; ++cfr_renamed_1) {
                cfr_renamed_1 = cfr_renamed_1 - 1;
                cfr_renamed_1 = cfr_renamed_1 - 1;
                if (cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 > cfr_renamed_1 && cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 > cfr_renamed_1 && cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 > cfr_renamed_1 && cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 > cfr_renamed_1 || (cfr_renamed_1 = adm2.p(cfr_renamed_1 = cj2.a(cfr_renamed_1, 0, cfr_renamed_1)).c().t()) != arm.a && cfr_renamed_1 != arm.j) continue;
                this.a(adm2, cfr_renamed_1, this.c);
            }
        }
    }

    protected void b(adm adm2, cj cj2, int n2) {
        cfr_renamed_1 = n2 * n2;
        for (cfr_renamed_1 = -n2; cfr_renamed_1 <= n2; ++cfr_renamed_1) {
            for (cfr_renamed_1 = -n2; cfr_renamed_1 <= n2; ++cfr_renamed_1) {
                if (cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 > cfr_renamed_1 || (cfr_renamed_1 = adm2.p(cfr_renamed_1 = cj2.a(cfr_renamed_1, 0, cfr_renamed_1)).c().t()) != arm.a && cfr_renamed_1 != arm.j) continue;
                this.a(adm2, cfr_renamed_1, this.c);
            }
        }
    }
}

