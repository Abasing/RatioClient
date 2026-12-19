/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class bko
implements blb<pr> {
    private final bjl a;

    public bko(bjl bjl2) {
        this.a = bjl2;
    }

    @Override
    public void a(pr pr2, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        int n2 = pr2.bv();
        if (n2 <= 0) {
            return;
        }
        wq cfr_renamed_0 = new wq(pr2.o, pr2.s, pr2.t, pr2.u);
        Random cfr_renamed_2 = new Random(pr2.F());
        avc.a();
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
            bfl.E();
            bct bct2 = this.a.b().a(cfr_renamed_2);
            bcr cfr_renamed_4 = bct2.l.get(cfr_renamed_2.nextInt(bct2.l.size()));
            bct2.c(0.0625f);
            float cfr_renamed_5 = cfr_renamed_2.nextFloat();
            float cfr_renamed_6 = cfr_renamed_2.nextFloat();
            float cfr_renamed_7 = cfr_renamed_2.nextFloat();
            float cfr_renamed_8 = (cfr_renamed_4.a + (cfr_renamed_4.d - cfr_renamed_4.a) * cfr_renamed_5) / 16.0f;
            float cfr_renamed_9 = (cfr_renamed_4.b + (cfr_renamed_4.e - cfr_renamed_4.b) * cfr_renamed_6) / 16.0f;
            float cfr_renamed_10 = (cfr_renamed_4.c + (cfr_renamed_4.f - cfr_renamed_4.c) * cfr_renamed_7) / 16.0f;
            bfl.b(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10);
            cfr_renamed_5 = cfr_renamed_5 * 2.0f - 1.0f;
            cfr_renamed_6 = cfr_renamed_6 * 2.0f - 1.0f;
            cfr_renamed_7 = cfr_renamed_7 * 2.0f - 1.0f;
            float cfr_renamed_11 = ns.c((cfr_renamed_5 *= -1.0f) * cfr_renamed_5 + (cfr_renamed_7 *= -1.0f) * cfr_renamed_7);
            cfr_renamed_0.A = cfr_renamed_0.y = (float)(Math.atan2(cfr_renamed_5, cfr_renamed_7) * 180.0 / 3.1415927410125732);
            cfr_renamed_0.B = cfr_renamed_0.z = (float)(Math.atan2(cfr_renamed_6 *= -1.0f, cfr_renamed_11) * 180.0 / 3.1415927410125732);
            double cfr_renamed_12 = 0.0;
            double cfr_renamed_3 = 0.0;
            double cfr_renamed_13 = 0.0;
            this.a.d().a(cfr_renamed_0, cfr_renamed_12, cfr_renamed_3, cfr_renamed_13, 0.0f, f4);
            bfl.F();
        }
        avc.b();
    }

    @Override
    public boolean b() {
        return false;
    }
}

