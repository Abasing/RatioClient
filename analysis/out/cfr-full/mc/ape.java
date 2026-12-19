/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class ape
extends apg {
    public ape(boolean bl2, int n2, int n3, alz alz2, alz alz3) {
        super(bl2, n2, n3, alz2, alz3);
    }

    @Override
    public boolean b(adm adm2, Random random2, cj cj2) {
        int n2 = this.a(random2);
        if (!this.a(adm2, random2, cj2, n2)) {
            return false;
        }
        this.c(adm2, cj2.b(n2), 2);
        for (cfr_renamed_1 = cj2.o() + n2 - 2 - random2.nextInt(4); cfr_renamed_1 > cj2.o() + n2 / 2; cfr_renamed_1 -= 2 + random2.nextInt(4)) {
            Random random2;
            int cfr_renamed_4;
            float f2 = random2.nextFloat() * (float)Math.PI * 2.0f;
            int cfr_renamed_0 = cj2.n() + (int)(0.5f + ns.b(f2) * 4.0f);
            int cfr_renamed_2 = cj2.p() + (int)(0.5f + ns.a(f2) * 4.0f);
            for (cfr_renamed_4 = 0; cfr_renamed_4 < 5; ++cfr_renamed_4) {
                cfr_renamed_0 = cj2.n() + (int)(1.5f + ns.b(f2) * (float)cfr_renamed_4);
                cfr_renamed_2 = cj2.p() + (int)(1.5f + ns.a(f2) * (float)cfr_renamed_4);
                this.a(adm2, new cj(cfr_renamed_0, cfr_renamed_1 - 3 + cfr_renamed_4 / 2, cfr_renamed_2), this.b);
            }
            cfr_renamed_4 = 1 + random2.nextInt(2);
            int cfr_renamed_5 = cfr_renamed_1;
            for (int i2 = cfr_renamed_5 - cfr_renamed_4; i2 <= cfr_renamed_5; ++i2) {
                cfr_renamed_1 = i2 - cfr_renamed_5;
                this.b(adm2, new cj(cfr_renamed_0, i2, cfr_renamed_2), 1 - cfr_renamed_1);
            }
        }
        for (int i3 = 0; i3 < n2; ++i3) {
            cj cj3 = cj2.b(i3);
            if (this.a(adm2.p(cj3).c())) {
                this.a(adm2, cj3, this.b);
                if (i3 > 0) {
                    this.a(adm2, random2, cj3.e(), akk.N);
                    this.a(adm2, random2, cj3.c(), akk.O);
                }
            }
            if (i3 >= n2 - 1) continue;
            cfr_renamed_1 = cj3.f();
            if (this.a(adm2.p(cfr_renamed_1).c())) {
                this.a(adm2, cfr_renamed_1, this.b);
                if (i3 > 0) {
                    this.a(adm2, random2, cfr_renamed_1.f(), akk.P);
                    this.a(adm2, random2, cfr_renamed_1.c(), akk.O);
                }
            }
            if (this.a(adm2.p(cfr_renamed_1 = cj3.d().f()).c())) {
                this.a(adm2, cfr_renamed_1, this.b);
                if (i3 > 0) {
                    this.a(adm2, random2, cfr_renamed_1.f(), akk.P);
                    this.a(adm2, random2, cfr_renamed_1.d(), akk.b);
                }
            }
            if (!this.a(adm2.p(cfr_renamed_1 = cj3.d()).c())) continue;
            this.a(adm2, cfr_renamed_1, this.b);
            if (i3 <= 0) continue;
            this.a(adm2, random2, cfr_renamed_1.e(), akk.N);
            this.a(adm2, random2, cfr_renamed_1.d(), akk.b);
        }
        return true;
    }

    private void a(adm adm2, Random random, cj cj2, amk amk2) {
        if (random.nextInt(3) > 0 && adm2.d(cj2)) {
            this.a(adm2, cj2, afi.bn.Q().a(amk2, true));
        }
    }

    private void c(adm adm2, cj cj2, int n2) {
        cfr_renamed_1 = 2;
        for (cfr_renamed_1 = -cfr_renamed_1; cfr_renamed_1 <= 0; ++cfr_renamed_1) {
            this.a(adm2, cj2.b(cfr_renamed_1), n2 + 1 - cfr_renamed_1);
        }
    }
}

