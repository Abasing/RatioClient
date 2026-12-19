/*
 * Decompiled with CFR 0.152.
 */
public class biw
extends biv<pp> {
    private static final jy a = new jy("textures/entity/experience_orb.png");

    public biw(biu biu2) {
        super(biu2);
        this.c = 0.15f;
        this.d = 0.75f;
    }

    @Override
    public void a(pp pp2, double d2, double d3, double d4, float f2, float f3) {
        bfl.E();
        bfl.b((float)d2, (float)d3, (float)d4);
        this.c(pp2);
        int n2 = pp2.l();
        float cfr_renamed_0 = (float)(n2 % 4 * 16 + 0) / 64.0f;
        float cfr_renamed_2 = (float)(n2 % 4 * 16 + 16) / 64.0f;
        float cfr_renamed_4 = (float)(n2 / 4 * 16 + 0) / 64.0f;
        float cfr_renamed_5 = (float)(n2 / 4 * 16 + 16) / 64.0f;
        float cfr_renamed_6 = 1.0f;
        float cfr_renamed_7 = 0.5f;
        float cfr_renamed_8 = 0.25f;
        cfr_renamed_1 = pp2.b(f3);
        cfr_renamed_1 = cfr_renamed_1 % 65536;
        cfr_renamed_1 = cfr_renamed_1 / 65536;
        bqs.a(bqs.r, (float)cfr_renamed_1 / 1.0f, (float)cfr_renamed_1 / 1.0f);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        float cfr_renamed_9 = 255.0f;
        float cfr_renamed_10 = ((float)pp2.a + f3) / 2.0f;
        cfr_renamed_1 = (int)((ns.a(cfr_renamed_10 + 0.0f) + 1.0f) * 0.5f * 255.0f);
        cfr_renamed_1 = 255;
        cfr_renamed_1 = (int)((ns.a(cfr_renamed_10 + 4.1887903f) + 1.0f) * 0.1f * 255.0f);
        bfl.b(180.0f - this.b.e, 0.0f, 1.0f, 0.0f);
        bfl.b(-this.b.f, 1.0f, 0.0f, 0.0f);
        float cfr_renamed_11 = 0.3f;
        bfl.a(0.3f, 0.3f, 0.3f);
        bfx cfr_renamed_12 = bfx.a();
        bfd cfr_renamed_3 = cfr_renamed_12.c();
        cfr_renamed_3.a(7, bms.l);
        cfr_renamed_3.b((double)(0.0f - cfr_renamed_7), (double)(0.0f - cfr_renamed_8), 0.0).a(cfr_renamed_0, cfr_renamed_5).b(cfr_renamed_1, 255, cfr_renamed_1, 128).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_3.b((double)(cfr_renamed_6 - cfr_renamed_7), (double)(0.0f - cfr_renamed_8), 0.0).a(cfr_renamed_2, cfr_renamed_5).b(cfr_renamed_1, 255, cfr_renamed_1, 128).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_3.b((double)(cfr_renamed_6 - cfr_renamed_7), (double)(1.0f - cfr_renamed_8), 0.0).a(cfr_renamed_2, cfr_renamed_4).b(cfr_renamed_1, 255, cfr_renamed_1, 128).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_3.b((double)(0.0f - cfr_renamed_7), (double)(1.0f - cfr_renamed_8), 0.0).a(cfr_renamed_0, cfr_renamed_4).b(cfr_renamed_1, 255, cfr_renamed_1, 128).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_12.b();
        bfl.k();
        bfl.C();
        bfl.F();
        super.a(pp2, d2, d3, d4, f2, f3);
    }

    @Override
    protected jy a(pp pp2) {
        return a;
    }
}

