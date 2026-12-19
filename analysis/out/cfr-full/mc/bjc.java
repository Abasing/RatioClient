/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
import org.lwjgl.opengl.GL11;

public class bjc
extends bjo<vt> {
    private static final jy e = new jy("textures/entity/guardian.png");
    private static final jy j = new jy("textures/entity/guardian_elder.png");
    private static final jy k = new jy("textures/entity/guardian_beam.png");
    int a;

    public bjc(biu biu2) {
        super(biu2, new bbg(), 0.5f);
        this.a = ((bbg)this.f).a();
    }

    @Override
    public boolean a(vt vt2, bia bia2, double d2, double d3, double d4) {
        if (super.a(vt2, bia2, d2, d3, d4)) {
            return true;
        }
        if (vt2.cp() && (cfr_renamed_1 = vt2.cq()) != null) {
            aui aui2 = this.a(cfr_renamed_1, (double)cfr_renamed_1.K * 0.5, 1.0f);
            cfr_renamed_1 = this.a(vt2, (double)vt2.aS(), 1.0f);
            if (bia2.a(aug.a(cfr_renamed_1.a, cfr_renamed_1.b, cfr_renamed_1.c, aui2.a, aui2.b, aui2.c))) {
                return true;
            }
        }
        return false;
    }

    private aui a(pr pr2, double d2, float f2) {
        double d3 = pr2.P + (pr2.s - pr2.P) * (double)f2;
        cfr_renamed_1 = d2 + pr2.Q + (pr2.t - pr2.Q) * (double)f2;
        cfr_renamed_1 = pr2.R + (pr2.u - pr2.R) * (double)f2;
        return new aui(d3, cfr_renamed_1, cfr_renamed_1);
    }

    @Override
    public void a(vt vt2, double d2, double d3, double d4, float f2, float f3) {
        if (this.a != ((bbg)this.f).a()) {
            this.f = new bbg();
            this.a = ((bbg)this.f).a();
        }
        super.a(vt2, d2, d3, d4, f2, f3);
        pr pr2 = vt2.cq();
        if (pr2 != null) {
            float f4 = vt2.q(f3);
            bfx cfr_renamed_0 = bfx.a();
            bfd cfr_renamed_2 = cfr_renamed_0.c();
            this.a(k);
            GL11.glTexParameterf((int)3553, (int)10242, (float)10497.0f);
            GL11.glTexParameterf((int)3553, (int)10243, (float)10497.0f);
            bfl.f();
            bfl.p();
            bfl.k();
            bfl.a(true);
            cfr_renamed_1 = 240.0f;
            bqs.a(bqs.r, cfr_renamed_1, cfr_renamed_1);
            bfl.a(770, 1, 1, 0);
            cfr_renamed_1 = (float)vt2.o.K() + f3;
            cfr_renamed_1 = cfr_renamed_1 * 0.5f % 1.0f;
            cfr_renamed_1 = vt2.aS();
            bfl.E();
            bfl.b((float)d2, (float)d3 + cfr_renamed_1, (float)d4);
            aui cfr_renamed_4 = this.a(pr2, (double)pr2.K * 0.5, f3);
            aui cfr_renamed_5 = this.a(vt2, (double)cfr_renamed_1, f3);
            aui cfr_renamed_6 = cfr_renamed_4.d(cfr_renamed_5);
            double cfr_renamed_7 = cfr_renamed_6.b() + 1.0;
            cfr_renamed_6 = cfr_renamed_6.a();
            cfr_renamed_1 = (float)Math.acos(cfr_renamed_6.b);
            cfr_renamed_1 = (float)Math.atan2(cfr_renamed_6.c, cfr_renamed_6.a);
            bfl.b((1.5707964f + -cfr_renamed_1) * 57.295776f, 0.0f, 1.0f, 0.0f);
            bfl.b(cfr_renamed_1 * 57.295776f, 1.0f, 0.0f, 0.0f);
            boolean cfr_renamed_8 = true;
            double cfr_renamed_9 = (double)cfr_renamed_1 * 0.05 * (1.0 - (double)(cfr_renamed_8 & true) * 2.5);
            cfr_renamed_2.a(7, bms.i);
            cfr_renamed_1 = f4 * f4;
            int cfr_renamed_10 = 64 + (int)(cfr_renamed_1 * 240.0f);
            int cfr_renamed_11 = 32 + (int)(cfr_renamed_1 * 192.0f);
            int cfr_renamed_12 = 128 - (int)(cfr_renamed_1 * 64.0f);
            double cfr_renamed_3 = (double)cfr_renamed_8 * 0.2;
            double cfr_renamed_13 = cfr_renamed_3 * 1.41;
            double cfr_renamed_14 = 0.0 + Math.cos(cfr_renamed_9 + 2.356194490192345) * cfr_renamed_13;
            double cfr_renamed_15 = 0.0 + Math.sin(cfr_renamed_9 + 2.356194490192345) * cfr_renamed_13;
            double cfr_renamed_21 = 0.0 + Math.cos(cfr_renamed_9 + 0.7853981633974483) * cfr_renamed_13;
            double cfr_renamed_22 = 0.0 + Math.sin(cfr_renamed_9 + 0.7853981633974483) * cfr_renamed_13;
            double cfr_renamed_23 = 0.0 + Math.cos(cfr_renamed_9 + 3.9269908169872414) * cfr_renamed_13;
            double cfr_renamed_24 = 0.0 + Math.sin(cfr_renamed_9 + 3.9269908169872414) * cfr_renamed_13;
            double cfr_renamed_25 = 0.0 + Math.cos(cfr_renamed_9 + 5.497787143782138) * cfr_renamed_13;
            double cfr_renamed_17 = 0.0 + Math.sin(cfr_renamed_9 + 5.497787143782138) * cfr_renamed_13;
            double cfr_renamed_26 = 0.0 + Math.cos(cfr_renamed_9 + Math.PI) * cfr_renamed_3;
            double cfr_renamed_27 = 0.0 + Math.sin(cfr_renamed_9 + Math.PI) * cfr_renamed_3;
            double cfr_renamed_28 = 0.0 + Math.cos(cfr_renamed_9 + 0.0) * cfr_renamed_3;
            double cfr_renamed_29 = 0.0 + Math.sin(cfr_renamed_9 + 0.0) * cfr_renamed_3;
            double cfr_renamed_30 = 0.0 + Math.cos(cfr_renamed_9 + 1.5707963267948966) * cfr_renamed_3;
            double cfr_renamed_31 = 0.0 + Math.sin(cfr_renamed_9 + 1.5707963267948966) * cfr_renamed_3;
            double cfr_renamed_36 = 0.0 + Math.cos(cfr_renamed_9 + 4.71238898038469) * cfr_renamed_3;
            double cfr_renamed_32 = 0.0 + Math.sin(cfr_renamed_9 + 4.71238898038469) * cfr_renamed_3;
            double cfr_renamed_33 = cfr_renamed_7;
            double cfr_renamed_19 = 0.0;
            double cfr_renamed_35 = 0.4999;
            double cfr_renamed_37 = -1.0f + cfr_renamed_1;
            double cfr_renamed_38 = cfr_renamed_7 * (0.5 / cfr_renamed_3) + cfr_renamed_37;
            cfr_renamed_2.b(cfr_renamed_26, cfr_renamed_33, cfr_renamed_27).a(0.4999, cfr_renamed_38).b(cfr_renamed_10, cfr_renamed_11, cfr_renamed_12, 255).d();
            cfr_renamed_2.b(cfr_renamed_26, 0.0, cfr_renamed_27).a(0.4999, cfr_renamed_37).b(cfr_renamed_10, cfr_renamed_11, cfr_renamed_12, 255).d();
            cfr_renamed_2.b(cfr_renamed_28, 0.0, cfr_renamed_29).a(0.0, cfr_renamed_37).b(cfr_renamed_10, cfr_renamed_11, cfr_renamed_12, 255).d();
            cfr_renamed_2.b(cfr_renamed_28, cfr_renamed_33, cfr_renamed_29).a(0.0, cfr_renamed_38).b(cfr_renamed_10, cfr_renamed_11, cfr_renamed_12, 255).d();
            cfr_renamed_2.b(cfr_renamed_30, cfr_renamed_33, cfr_renamed_31).a(0.4999, cfr_renamed_38).b(cfr_renamed_10, cfr_renamed_11, cfr_renamed_12, 255).d();
            cfr_renamed_2.b(cfr_renamed_30, 0.0, cfr_renamed_31).a(0.4999, cfr_renamed_37).b(cfr_renamed_10, cfr_renamed_11, cfr_renamed_12, 255).d();
            cfr_renamed_2.b(cfr_renamed_36, 0.0, cfr_renamed_32).a(0.0, cfr_renamed_37).b(cfr_renamed_10, cfr_renamed_11, cfr_renamed_12, 255).d();
            cfr_renamed_2.b(cfr_renamed_36, cfr_renamed_33, cfr_renamed_32).a(0.0, cfr_renamed_38).b(cfr_renamed_10, cfr_renamed_11, cfr_renamed_12, 255).d();
            double cfr_renamed_39 = 0.0;
            if (vt2.W % 2 == 0) {
                cfr_renamed_39 = 0.5;
            }
            cfr_renamed_2.b(cfr_renamed_14, cfr_renamed_33, cfr_renamed_15).a(0.5, cfr_renamed_39 + 0.5).b(cfr_renamed_10, cfr_renamed_11, cfr_renamed_12, 255).d();
            cfr_renamed_2.b(cfr_renamed_21, cfr_renamed_33, cfr_renamed_22).a(1.0, cfr_renamed_39 + 0.5).b(cfr_renamed_10, cfr_renamed_11, cfr_renamed_12, 255).d();
            cfr_renamed_2.b(cfr_renamed_25, cfr_renamed_33, cfr_renamed_17).a(1.0, cfr_renamed_39).b(cfr_renamed_10, cfr_renamed_11, cfr_renamed_12, 255).d();
            cfr_renamed_2.b(cfr_renamed_23, cfr_renamed_33, cfr_renamed_24).a(0.5, cfr_renamed_39).b(cfr_renamed_10, cfr_renamed_11, cfr_renamed_12, 255).d();
            cfr_renamed_0.b();
            bfl.F();
        }
    }

    @Override
    protected void a(vt vt2, float f2) {
        if (vt2.cn()) {
            bfl.a(2.35f, 2.35f, 2.35f);
        }
    }

    @Override
    protected jy a(vt vt2) {
        return vt2.cn() ? j : e;
    }
}

