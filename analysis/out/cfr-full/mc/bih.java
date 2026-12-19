/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
import org.lwjgl.opengl.GL11;

public class bih
extends biv<wq> {
    private static final jy a = new jy("textures/entity/arrow.png");

    public bih(biu biu2) {
        super(biu2);
    }

    @Override
    public void a(wq wq22, double d2, double d3, double d4, float f2, float f3) {
        wq wq22;
        this.c(wq22);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.E();
        bfl.b((float)d2, (float)d3, (float)d4);
        bfl.b(wq22.A + (wq22.y - wq22.A) * f3 - 90.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(wq22.B + (wq22.z - wq22.B) * f3, 0.0f, 0.0f, 1.0f);
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        int cfr_renamed_2 = 0;
        float cfr_renamed_4 = 0.0f;
        float cfr_renamed_5 = 0.5f;
        float cfr_renamed_6 = (float)(0 + cfr_renamed_2 * 10) / 32.0f;
        float cfr_renamed_7 = (float)(5 + cfr_renamed_2 * 10) / 32.0f;
        float cfr_renamed_8 = 0.0f;
        float cfr_renamed_9 = 0.15625f;
        float cfr_renamed_10 = (float)(5 + cfr_renamed_2 * 10) / 32.0f;
        float cfr_renamed_11 = (float)(10 + cfr_renamed_2 * 10) / 32.0f;
        float cfr_renamed_12 = 0.05625f;
        bfl.B();
        float cfr_renamed_3 = (float)wq22.b - f3;
        if (cfr_renamed_3 > 0.0f) {
            float f4 = -ns.a(cfr_renamed_3 * 3.0f) * cfr_renamed_3;
            bfl.b(f4, 0.0f, 0.0f, 1.0f);
        }
        bfl.b(45.0f, 1.0f, 0.0f, 0.0f);
        bfl.a(cfr_renamed_12, cfr_renamed_12, cfr_renamed_12);
        bfl.b(-4.0f, 0.0f, 0.0f);
        GL11.glNormal3f((float)cfr_renamed_12, (float)0.0f, (float)0.0f);
        cfr_renamed_0.a(7, bms.g);
        cfr_renamed_0.b(-7.0, -2.0, -2.0).a(cfr_renamed_8, cfr_renamed_10).d();
        cfr_renamed_0.b(-7.0, -2.0, 2.0).a(cfr_renamed_9, cfr_renamed_10).d();
        cfr_renamed_0.b(-7.0, 2.0, 2.0).a(cfr_renamed_9, cfr_renamed_11).d();
        cfr_renamed_0.b(-7.0, 2.0, -2.0).a(cfr_renamed_8, cfr_renamed_11).d();
        bfx2.b();
        GL11.glNormal3f((float)(-cfr_renamed_12), (float)0.0f, (float)0.0f);
        cfr_renamed_0.a(7, bms.g);
        cfr_renamed_0.b(-7.0, 2.0, -2.0).a(cfr_renamed_8, cfr_renamed_10).d();
        cfr_renamed_0.b(-7.0, 2.0, 2.0).a(cfr_renamed_9, cfr_renamed_10).d();
        cfr_renamed_0.b(-7.0, -2.0, 2.0).a(cfr_renamed_9, cfr_renamed_11).d();
        cfr_renamed_0.b(-7.0, -2.0, -2.0).a(cfr_renamed_8, cfr_renamed_11).d();
        bfx2.b();
        for (int i2 = 0; i2 < 4; ++i2) {
            bfl.b(90.0f, 1.0f, 0.0f, 0.0f);
            GL11.glNormal3f((float)0.0f, (float)0.0f, (float)cfr_renamed_12);
            cfr_renamed_0.a(7, bms.g);
            cfr_renamed_0.b(-8.0, -2.0, 0.0).a(cfr_renamed_4, cfr_renamed_6).d();
            cfr_renamed_0.b(8.0, -2.0, 0.0).a(cfr_renamed_5, cfr_renamed_6).d();
            cfr_renamed_0.b(8.0, 2.0, 0.0).a(cfr_renamed_5, cfr_renamed_7).d();
            cfr_renamed_0.b(-8.0, 2.0, 0.0).a(cfr_renamed_4, cfr_renamed_7).d();
            bfx2.b();
        }
        bfl.C();
        bfl.F();
        super.a(wq22, d2, d3, d4, f2, f3);
    }

    @Override
    protected jy a(wq wq2) {
        return a;
    }
}

