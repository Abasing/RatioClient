/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
import com.google.common.base.Predicate;
import java.util.Random;

public class apj
extends aot {
    private final alz a;
    private final int b;
    private final Predicate<alz> c;

    public apj(alz alz2, int n2) {
        this(alz2, n2, amg.a(afi.b));
    }

    public apj(alz alz2, int n2, Predicate<alz> predicate) {
        this.a = alz2;
        this.b = n2;
        this.c = predicate;
    }

    @Override
    public boolean b(adm adm2, Random random, cj cj2) {
        float f2 = random.nextFloat() * (float)Math.PI;
        double cfr_renamed_0 = (float)(cj2.n() + 8) + ns.a(f2) * (float)this.b / 8.0f;
        double cfr_renamed_2 = (float)(cj2.n() + 8) - ns.a(f2) * (float)this.b / 8.0f;
        double cfr_renamed_4 = (float)(cj2.p() + 8) + ns.b(f2) * (float)this.b / 8.0f;
        double cfr_renamed_5 = (float)(cj2.p() + 8) - ns.b(f2) * (float)this.b / 8.0f;
        double cfr_renamed_6 = cj2.o() + random.nextInt(3) - 2;
        double cfr_renamed_7 = cj2.o() + random.nextInt(3) - 2;
        for (int i2 = 0; i2 < this.b; ++i2) {
            float f3 = (float)i2 / (float)this.b;
            double cfr_renamed_8 = cfr_renamed_0 + (cfr_renamed_2 - cfr_renamed_0) * (double)f3;
            double cfr_renamed_9 = cfr_renamed_6 + (cfr_renamed_7 - cfr_renamed_6) * (double)f3;
            double cfr_renamed_10 = cfr_renamed_4 + (cfr_renamed_5 - cfr_renamed_4) * (double)f3;
            double cfr_renamed_11 = random.nextDouble() * (double)this.b / 16.0;
            double cfr_renamed_12 = (double)(ns.a((float)Math.PI * f3) + 1.0f) * cfr_renamed_11 + 1.0;
            double cfr_renamed_3 = (double)(ns.a((float)Math.PI * f3) + 1.0f) * cfr_renamed_11 + 1.0;
            int cfr_renamed_13 = ns.c(cfr_renamed_8 - cfr_renamed_12 / 2.0);
            int cfr_renamed_14 = ns.c(cfr_renamed_9 - cfr_renamed_3 / 2.0);
            int cfr_renamed_15 = ns.c(cfr_renamed_10 - cfr_renamed_12 / 2.0);
            int cfr_renamed_21 = ns.c(cfr_renamed_8 + cfr_renamed_12 / 2.0);
            int cfr_renamed_22 = ns.c(cfr_renamed_9 + cfr_renamed_3 / 2.0);
            int cfr_renamed_23 = ns.c(cfr_renamed_10 + cfr_renamed_12 / 2.0);
            for (int i3 = cfr_renamed_13; i3 <= cfr_renamed_21; ++i3) {
                double d2 = ((double)i3 + 0.5 - cfr_renamed_8) / (cfr_renamed_12 / 2.0);
                if (!(d2 * d2 < 1.0)) continue;
                for (int i4 = cfr_renamed_14; i4 <= cfr_renamed_22; ++i4) {
                    double d3 = ((double)i4 + 0.5 - cfr_renamed_9) / (cfr_renamed_3 / 2.0);
                    if (!(d2 * d2 + d3 * d3 < 1.0)) continue;
                    for (int i5 = cfr_renamed_15; i5 <= cfr_renamed_23; ++i5) {
                        double d4 = ((double)i5 + 0.5 - cfr_renamed_10) / (cfr_renamed_12 / 2.0);
                        if (!(d2 * d2 + d3 * d3 + d4 * d4 < 1.0) || !this.c.apply((Object)adm2.p(cfr_renamed_1 = new cj(i3, i4, i5)))) continue;
                        adm2.a(cfr_renamed_1, this.a, 2);
                    }
                }
            }
        }
        return true;
    }
}

