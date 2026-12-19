/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
import java.util.List;
import org.lwjgl.opengl.GL11;

public class bhb
extends bhd<akv> {
    private static final jy c = new jy("textures/entity/beacon_beam.png");

    @Override
    public void a(akv akv2, double d2, double d3, double d4, float f2, int n2) {
        float f3 = akv2.o();
        bfl.a(516, 0.1f);
        if (f3 > 0.0f) {
            bfx bfx2 = bfx.a();
            bfd cfr_renamed_0 = bfx2.c();
            bfl.n();
            List<akv.a> cfr_renamed_2 = akv2.n();
            int cfr_renamed_4 = 0;
            for (int i2 = 0; i2 < cfr_renamed_2.size(); ++i2) {
                akv.a a2 = cfr_renamed_2.get(i2);
                int cfr_renamed_5 = cfr_renamed_4 + a2.c();
                this.a(c);
                GL11.glTexParameterf((int)3553, (int)10242, (float)10497.0f);
                GL11.glTexParameterf((int)3553, (int)10243, (float)10497.0f);
                bfl.f();
                bfl.p();
                bfl.k();
                bfl.a(true);
                bfl.a(770, 1, 1, 0);
                double cfr_renamed_6 = (double)akv2.z().K() + (double)f2;
                double cfr_renamed_7 = ns.h(-cfr_renamed_6 * 0.2 - (double)ns.c(-cfr_renamed_6 * 0.1));
                float cfr_renamed_8 = a2.b()[0];
                float cfr_renamed_9 = a2.b()[1];
                float cfr_renamed_10 = a2.b()[2];
                double cfr_renamed_11 = cfr_renamed_6 * 0.025 * -1.5;
                double cfr_renamed_12 = 0.2;
                double cfr_renamed_3 = 0.5 + Math.cos(cfr_renamed_11 + 2.356194490192345) * 0.2;
                double cfr_renamed_13 = 0.5 + Math.sin(cfr_renamed_11 + 2.356194490192345) * 0.2;
                double cfr_renamed_14 = 0.5 + Math.cos(cfr_renamed_11 + 0.7853981633974483) * 0.2;
                double cfr_renamed_15 = 0.5 + Math.sin(cfr_renamed_11 + 0.7853981633974483) * 0.2;
                double cfr_renamed_21 = 0.5 + Math.cos(cfr_renamed_11 + 3.9269908169872414) * 0.2;
                double cfr_renamed_22 = 0.5 + Math.sin(cfr_renamed_11 + 3.9269908169872414) * 0.2;
                double cfr_renamed_23 = 0.5 + Math.cos(cfr_renamed_11 + 5.497787143782138) * 0.2;
                double cfr_renamed_24 = 0.5 + Math.sin(cfr_renamed_11 + 5.497787143782138) * 0.2;
                double cfr_renamed_25 = 0.0;
                double cfr_renamed_17 = 1.0;
                double cfr_renamed_26 = -1.0 + cfr_renamed_7;
                double cfr_renamed_27 = (double)((float)a2.c() * f3) * 2.5 + cfr_renamed_26;
                cfr_renamed_0.a(7, bms.i);
                cfr_renamed_0.b(d2 + cfr_renamed_3, d3 + (double)cfr_renamed_5, d4 + cfr_renamed_13).a(1.0, cfr_renamed_27).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_3, d3 + (double)cfr_renamed_4, d4 + cfr_renamed_13).a(1.0, cfr_renamed_26).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_14, d3 + (double)cfr_renamed_4, d4 + cfr_renamed_15).a(0.0, cfr_renamed_26).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_14, d3 + (double)cfr_renamed_5, d4 + cfr_renamed_15).a(0.0, cfr_renamed_27).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_23, d3 + (double)cfr_renamed_5, d4 + cfr_renamed_24).a(1.0, cfr_renamed_27).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_23, d3 + (double)cfr_renamed_4, d4 + cfr_renamed_24).a(1.0, cfr_renamed_26).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_21, d3 + (double)cfr_renamed_4, d4 + cfr_renamed_22).a(0.0, cfr_renamed_26).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_21, d3 + (double)cfr_renamed_5, d4 + cfr_renamed_22).a(0.0, cfr_renamed_27).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_14, d3 + (double)cfr_renamed_5, d4 + cfr_renamed_15).a(1.0, cfr_renamed_27).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_14, d3 + (double)cfr_renamed_4, d4 + cfr_renamed_15).a(1.0, cfr_renamed_26).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_23, d3 + (double)cfr_renamed_4, d4 + cfr_renamed_24).a(0.0, cfr_renamed_26).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_23, d3 + (double)cfr_renamed_5, d4 + cfr_renamed_24).a(0.0, cfr_renamed_27).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_21, d3 + (double)cfr_renamed_5, d4 + cfr_renamed_22).a(1.0, cfr_renamed_27).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_21, d3 + (double)cfr_renamed_4, d4 + cfr_renamed_22).a(1.0, cfr_renamed_26).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_3, d3 + (double)cfr_renamed_4, d4 + cfr_renamed_13).a(0.0, cfr_renamed_26).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_3, d3 + (double)cfr_renamed_5, d4 + cfr_renamed_13).a(0.0, cfr_renamed_27).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 1.0f).d();
                bfx2.b();
                bfl.l();
                bfl.a(770, 771, 1, 0);
                bfl.a(false);
                cfr_renamed_11 = 0.2;
                cfr_renamed_12 = 0.2;
                cfr_renamed_3 = 0.8;
                cfr_renamed_13 = 0.2;
                cfr_renamed_14 = 0.2;
                cfr_renamed_15 = 0.8;
                cfr_renamed_21 = 0.8;
                cfr_renamed_22 = 0.8;
                cfr_renamed_23 = 0.0;
                cfr_renamed_24 = 1.0;
                cfr_renamed_25 = -1.0 + cfr_renamed_7;
                cfr_renamed_17 = (double)((float)a2.c() * f3) + cfr_renamed_25;
                cfr_renamed_0.a(7, bms.i);
                cfr_renamed_0.b(d2 + 0.2, d3 + (double)cfr_renamed_5, d4 + 0.2).a(1.0, cfr_renamed_17).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.2, d3 + (double)cfr_renamed_4, d4 + 0.2).a(1.0, cfr_renamed_25).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.8, d3 + (double)cfr_renamed_4, d4 + 0.2).a(0.0, cfr_renamed_25).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.8, d3 + (double)cfr_renamed_5, d4 + 0.2).a(0.0, cfr_renamed_17).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.8, d3 + (double)cfr_renamed_5, d4 + 0.8).a(1.0, cfr_renamed_17).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.8, d3 + (double)cfr_renamed_4, d4 + 0.8).a(1.0, cfr_renamed_25).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.2, d3 + (double)cfr_renamed_4, d4 + 0.8).a(0.0, cfr_renamed_25).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.2, d3 + (double)cfr_renamed_5, d4 + 0.8).a(0.0, cfr_renamed_17).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.8, d3 + (double)cfr_renamed_5, d4 + 0.2).a(1.0, cfr_renamed_17).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.8, d3 + (double)cfr_renamed_4, d4 + 0.2).a(1.0, cfr_renamed_25).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.8, d3 + (double)cfr_renamed_4, d4 + 0.8).a(0.0, cfr_renamed_25).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.8, d3 + (double)cfr_renamed_5, d4 + 0.8).a(0.0, cfr_renamed_17).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.2, d3 + (double)cfr_renamed_5, d4 + 0.8).a(1.0, cfr_renamed_17).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.2, d3 + (double)cfr_renamed_4, d4 + 0.8).a(1.0, cfr_renamed_25).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.2, d3 + (double)cfr_renamed_4, d4 + 0.2).a(0.0, cfr_renamed_25).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                cfr_renamed_0.b(d2 + 0.2, d3 + (double)cfr_renamed_5, d4 + 0.2).a(0.0, cfr_renamed_17).a(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, 0.125f).d();
                bfx2.b();
                bfl.e();
                bfl.w();
                bfl.a(true);
                cfr_renamed_4 = cfr_renamed_5;
            }
            bfl.m();
        }
    }

    @Override
    public boolean a() {
        return true;
    }
}

