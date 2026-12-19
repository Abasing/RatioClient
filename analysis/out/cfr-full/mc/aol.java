/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Random;

public class aol
extends aot {
    private final List<ob> a;
    private final int b;

    public aol(List<ob> list, int n2) {
        this.a = list;
        this.b = n2;
    }

    @Override
    public boolean b(adm adm2, Random random, cj cj2) {
        while (((cfr_renamed_1 = adm2.p(cj2).c()).t() == arm.a || cfr_renamed_1.t() == arm.j) && cj2.o() > 1) {
            cj2 = cj2.b();
        }
        if (cj2.o() < 1) {
            return false;
        }
        cj2 = cj2.a();
        for (int i2 = 0; i2 < 4; ++i2) {
            cj cj3 = cj2.a(random.nextInt(4) - random.nextInt(4), random.nextInt(3) - random.nextInt(3), random.nextInt(4) - random.nextInt(4));
            if (!adm2.d(cj3) || !adm.a(adm2, cj3.b())) continue;
            adm2.a(cj3, afi.ae.Q(), 2);
            akw cfr_renamed_0 = adm2.s(cj3);
            if (cfr_renamed_0 instanceof aky) {
                ob.a(random, this.a, (aky)cfr_renamed_0, this.b);
            }
            cfr_renamed_1 = cj3.f();
            cfr_renamed_1 = cj3.e();
            cfr_renamed_1 = cj3.c();
            cfr_renamed_1 = cj3.d();
            if (adm2.d(cfr_renamed_1) && adm.a(adm2, cfr_renamed_1.b())) {
                adm2.a(cfr_renamed_1, afi.aa.Q(), 2);
            }
            if (adm2.d(cfr_renamed_1) && adm.a(adm2, cfr_renamed_1.b())) {
                adm2.a(cfr_renamed_1, afi.aa.Q(), 2);
            }
            if (adm2.d(cfr_renamed_1) && adm.a(adm2, cfr_renamed_1.b())) {
                adm2.a(cfr_renamed_1, afi.aa.Q(), 2);
            }
            if (adm2.d(cfr_renamed_1) && adm.a(adm2, cfr_renamed_1.b())) {
                adm2.a(cfr_renamed_1, afi.aa.Q(), 2);
            }
            return true;
        }
        return false;
    }
}

