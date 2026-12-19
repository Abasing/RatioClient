/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class aok
extends aot {
    private final afh a;
    private final int b;

    public aok(afh afh2, int n2) {
        super(false);
        this.a = afh2;
        this.b = n2;
    }

    @Override
    public boolean b(adm adm2, Random random, cj cj22) {
        while (cj22.o() > 3 && (adm2.d(cj22.b()) || (cfr_renamed_1 = adm2.p(cj22.b()).c()) != afi.c && cfr_renamed_1 != afi.d && cfr_renamed_1 != afi.b)) {
            cj22 = cj22.b();
        }
        if (cj22.o() <= 3) {
            return false;
        }
        int n2 = this.b;
        for (cfr_renamed_1 = 0; n2 >= 0 && cfr_renamed_1 < 3; ++cfr_renamed_1) {
            cj cj22;
            cfr_renamed_1 = n2 + random.nextInt(2);
            cfr_renamed_1 = n2 + random.nextInt(2);
            cfr_renamed_1 = n2 + random.nextInt(2);
            float f2 = (float)(cfr_renamed_1 + cfr_renamed_1 + cfr_renamed_1) * 0.333f + 0.5f;
            for (cj cj3 : cj.a(cj22.a(-cfr_renamed_1, -cfr_renamed_1, -cfr_renamed_1), cj22.a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1))) {
                if (!(cj3.i(cj22) <= (double)(f2 * f2))) continue;
                adm2.a(cj3, this.a.Q(), 4);
            }
            cj22 = cj22.a(-(n2 + 1) + random.nextInt(2 + n2 * 2), 0 - random.nextInt(2), -(n2 + 1) + random.nextInt(2 + n2 * 2));
        }
        return true;
    }
}

