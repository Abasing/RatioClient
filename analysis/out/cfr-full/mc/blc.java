/*
 * Decompiled with CFR 0.152.
 */
public class blc
implements blb<tv> {
    private static final jy a = new jy("textures/entity/sheep/sheep_fur.png");
    private final bjv b;
    private final bbv c = new bbv();

    public blc(bjv bjv2) {
        this.b = bjv2;
    }

    @Override
    public void a(tv tv2, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (tv2.cm() || tv2.ax()) {
            return;
        }
        this.b.a(a);
        if (tv2.l_() && "jeb_".equals(tv2.aM())) {
            int n2 = 25;
            cfr_renamed_1 = tv2.W / 25 + tv2.F();
            cfr_renamed_1 = zd.values().length;
            cfr_renamed_1 = cfr_renamed_1 % cfr_renamed_1;
            cfr_renamed_1 = (cfr_renamed_1 + 1) % cfr_renamed_1;
            float cfr_renamed_0 = ((float)(tv2.W % 25) + f4) / 25.0f;
            float[] cfr_renamed_2 = tv.a(zd.b(cfr_renamed_1));
            float[] cfr_renamed_4 = tv.a(zd.b(cfr_renamed_1));
            bfl.c(cfr_renamed_2[0] * (1.0f - cfr_renamed_0) + cfr_renamed_4[0] * cfr_renamed_0, cfr_renamed_2[1] * (1.0f - cfr_renamed_0) + cfr_renamed_4[1] * cfr_renamed_0, cfr_renamed_2[2] * (1.0f - cfr_renamed_0) + cfr_renamed_4[2] * cfr_renamed_0);
        } else {
            float[] cfr_renamed_5 = tv.a(tv2.cl());
            bfl.c(cfr_renamed_5[0], cfr_renamed_5[1], cfr_renamed_5[2]);
        }
        this.c.a(this.b.b());
        this.c.a(tv2, f2, f3, f4);
        this.c.a(tv2, f2, f3, f5, f6, f7, f8);
    }

    @Override
    public boolean b() {
        return true;
    }
}

