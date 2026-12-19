/*
 * Decompiled with CFR 0.152.
 */
public class biy
extends biv<ws> {
    private float a;

    public biy(biu biu2, float f2) {
        super(biu2);
        this.a = f2;
    }

    @Override
    public void a(ws ws2, double d2, double d3, double d4, float f2, float f3) {
        bfl.E();
        this.c(ws2);
        bfl.b((float)d2, (float)d3, (float)d4);
        bfl.B();
        bfl.a(this.a, this.a, this.a);
        bmi bmi2 = ave.A().ag().a().a(zy.bL);
        bfx cfr_renamed_0 = bfx.a();
        bfd cfr_renamed_2 = cfr_renamed_0.c();
        float cfr_renamed_4 = bmi2.e();
        float cfr_renamed_5 = bmi2.f();
        float cfr_renamed_6 = bmi2.g();
        float cfr_renamed_7 = bmi2.h();
        float cfr_renamed_8 = 1.0f;
        float cfr_renamed_9 = 0.5f;
        float cfr_renamed_10 = 0.25f;
        bfl.b(180.0f - this.b.e, 0.0f, 1.0f, 0.0f);
        bfl.b(-this.b.f, 1.0f, 0.0f, 0.0f);
        cfr_renamed_2.a(7, bms.j);
        cfr_renamed_2.b(-0.5, -0.25, 0.0).a(cfr_renamed_4, cfr_renamed_7).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_2.b(0.5, -0.25, 0.0).a(cfr_renamed_5, cfr_renamed_7).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_2.b(0.5, 0.75, 0.0).a(cfr_renamed_5, cfr_renamed_6).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_2.b(-0.5, 0.75, 0.0).a(cfr_renamed_4, cfr_renamed_6).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_0.b();
        bfl.C();
        bfl.F();
        super.a(ws2, d2, d3, d4, f2, f3);
    }

    @Override
    protected jy a(ws ws2) {
        return bmh.g;
    }
}

