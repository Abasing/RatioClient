/*
 * Decompiled with CFR 0.152.
 */
public class biz
extends biv<ur> {
    private static final jy a = new jy("textures/particle/particles.png");

    public biz(biu biu2) {
        super(biu2);
    }

    @Override
    public void a(ur ur22, double d2, double d3, double d4, float f2, float f3) {
        bfl.E();
        bfl.b((float)d2, (float)d3, (float)d4);
        bfl.B();
        bfl.a(0.5f, 0.5f, 0.5f);
        this.c(ur22);
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        boolean cfr_renamed_2 = true;
        int cfr_renamed_4 = 2;
        float cfr_renamed_5 = 0.0625f;
        float cfr_renamed_6 = 0.125f;
        float cfr_renamed_7 = 0.125f;
        float cfr_renamed_8 = 0.1875f;
        float cfr_renamed_9 = 1.0f;
        float cfr_renamed_10 = 0.5f;
        float cfr_renamed_11 = 0.5f;
        bfl.b(180.0f - this.b.e, 0.0f, 1.0f, 0.0f);
        bfl.b(-this.b.f, 1.0f, 0.0f, 0.0f);
        cfr_renamed_0.a(7, bms.j);
        cfr_renamed_0.b(-0.5, -0.5, 0.0).a(0.0625, 0.1875).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_0.b(0.5, -0.5, 0.0).a(0.125, 0.1875).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_0.b(0.5, 0.5, 0.0).a(0.125, 0.125).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_0.b(-0.5, 0.5, 0.0).a(0.0625, 0.125).c(0.0f, 1.0f, 0.0f).d();
        bfx2.b();
        bfl.C();
        bfl.F();
        if (ur22.b != null) {
            ur ur22;
            float f4 = ur22.b.l(f3);
            cfr_renamed_1 = ns.a(ns.c(f4) * (float)Math.PI);
            aui cfr_renamed_12 = new aui(-0.36, 0.03, 0.35);
            cfr_renamed_12 = cfr_renamed_12.a(-(ur22.b.B + (ur22.b.z - ur22.b.B) * f3) * (float)Math.PI / 180.0f);
            cfr_renamed_12 = cfr_renamed_12.b(-(ur22.b.A + (ur22.b.y - ur22.b.A) * f3) * (float)Math.PI / 180.0f);
            cfr_renamed_12 = cfr_renamed_12.b(cfr_renamed_1 * 0.5f);
            cfr_renamed_12 = cfr_renamed_12.a(-cfr_renamed_1 * 0.7f);
            double cfr_renamed_3 = ur22.b.p + (ur22.b.s - ur22.b.p) * (double)f3 + cfr_renamed_12.a;
            double cfr_renamed_13 = ur22.b.q + (ur22.b.t - ur22.b.q) * (double)f3 + cfr_renamed_12.b;
            double cfr_renamed_14 = ur22.b.r + (ur22.b.u - ur22.b.r) * (double)f3 + cfr_renamed_12.c;
            double cfr_renamed_15 = ur22.b.aS();
            if (this.b.g != null && this.b.g.aB > 0 || ur22.b != ave.A().h) {
                cfr_renamed_1 = (ur22.b.aJ + (ur22.b.aI - ur22.b.aJ) * f3) * (float)Math.PI / 180.0f;
                double d5 = ns.a(cfr_renamed_1);
                cfr_renamed_1 = ns.b(cfr_renamed_1);
                cfr_renamed_1 = 0.35;
                cfr_renamed_1 = 0.8;
                cfr_renamed_3 = ur22.b.p + (ur22.b.s - ur22.b.p) * (double)f3 - cfr_renamed_1 * 0.35 - d5 * 0.8;
                cfr_renamed_13 = ur22.b.q + cfr_renamed_15 + (ur22.b.t - ur22.b.q) * (double)f3 - 0.45;
                cfr_renamed_14 = ur22.b.r + (ur22.b.u - ur22.b.r) * (double)f3 - d5 * 0.35 + cfr_renamed_1 * 0.8;
                cfr_renamed_15 = ur22.b.av() ? -0.1875 : 0.0;
            }
            double cfr_renamed_21 = ur22.p + (ur22.s - ur22.p) * (double)f3;
            double cfr_renamed_22 = ur22.q + (ur22.t - ur22.q) * (double)f3 + 0.25;
            double cfr_renamed_23 = ur22.r + (ur22.u - ur22.r) * (double)f3;
            double cfr_renamed_24 = (float)(cfr_renamed_3 - cfr_renamed_21);
            double cfr_renamed_25 = (double)((float)(cfr_renamed_13 - cfr_renamed_22)) + cfr_renamed_15;
            double cfr_renamed_17 = (float)(cfr_renamed_14 - cfr_renamed_23);
            bfl.x();
            bfl.f();
            cfr_renamed_0.a(3, bms.f);
            int cfr_renamed_26 = 16;
            for (int i2 = 0; i2 <= 16; ++i2) {
                float f5 = (float)i2 / 16.0f;
                cfr_renamed_0.b(d2 + cfr_renamed_24 * (double)f5, d3 + cfr_renamed_25 * (double)(f5 * f5 + f5) * 0.5 + 0.25, d4 + cfr_renamed_17 * (double)f5).b(0, 0, 0, 255).d();
            }
            bfx2.b();
            bfl.e();
            bfl.w();
            super.a(ur22, d2, d3, d4, f2, f3);
        }
    }

    @Override
    protected jy a(ur ur2) {
        return a;
    }
}

