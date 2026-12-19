/*
 * Decompiled with CFR 0.152.
 */
public class bjr
extends biv<uq> {
    private static final jy a = new jy("textures/painting/paintings_kristoffer_zetterstrand.png");

    public bjr(biu biu2) {
        super(biu2);
    }

    @Override
    public void a(uq uq2, double d2, double d3, double d4, float f2, float f3) {
        bfl.E();
        bfl.b(d2, d3, d4);
        bfl.b(180.0f - f2, 0.0f, 1.0f, 0.0f);
        bfl.B();
        this.c(uq2);
        uq.a a2 = uq2.c;
        float cfr_renamed_0 = 0.0625f;
        bfl.a(cfr_renamed_0, cfr_renamed_0, cfr_renamed_0);
        this.a(uq2, a2.C, a2.D, a2.E, a2.F);
        bfl.C();
        bfl.F();
        super.a(uq2, d2, d3, d4, f2, f3);
    }

    @Override
    protected jy a(uq uq2) {
        return a;
    }

    private void a(uq uq2, int n2, int n3, int n4, int n5) {
        float f2 = (float)(-n2) / 2.0f;
        cfr_renamed_1 = (float)(-n3) / 2.0f;
        cfr_renamed_1 = 0.5f;
        cfr_renamed_1 = 0.75f;
        cfr_renamed_1 = 0.8125f;
        cfr_renamed_1 = 0.0f;
        cfr_renamed_1 = 0.0625f;
        cfr_renamed_1 = 0.75f;
        cfr_renamed_1 = 0.8125f;
        cfr_renamed_1 = 0.001953125f;
        cfr_renamed_1 = 0.001953125f;
        cfr_renamed_1 = 0.7519531f;
        cfr_renamed_1 = 0.7519531f;
        cfr_renamed_1 = 0.0f;
        cfr_renamed_1 = 0.0625f;
        for (int i2 = 0; i2 < n2 / 16; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n3 / 16; ++cfr_renamed_1) {
                float f3 = f2 + (float)((i2 + 1) * 16);
                cfr_renamed_1 = f2 + (float)(i2 * 16);
                cfr_renamed_1 = cfr_renamed_1 + (float)((cfr_renamed_1 + 1) * 16);
                cfr_renamed_1 = cfr_renamed_1 + (float)(cfr_renamed_1 * 16);
                this.a(uq2, (f3 + cfr_renamed_1) / 2.0f, (cfr_renamed_1 + cfr_renamed_1) / 2.0f);
                cfr_renamed_1 = (float)(n4 + n2 - i2 * 16) / 256.0f;
                cfr_renamed_1 = (float)(n4 + n2 - (i2 + 1) * 16) / 256.0f;
                cfr_renamed_1 = (float)(n5 + n3 - cfr_renamed_1 * 16) / 256.0f;
                cfr_renamed_1 = (float)(n5 + n3 - (cfr_renamed_1 + 1) * 16) / 256.0f;
                bfx cfr_renamed_0 = bfx.a();
                bfd cfr_renamed_2 = cfr_renamed_0.c();
                cfr_renamed_2.a(7, bms.j);
                cfr_renamed_2.b((double)f3, (double)cfr_renamed_1, (double)(-cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, 0.0f, -1.0f).d();
                cfr_renamed_2.b((double)cfr_renamed_1, (double)cfr_renamed_1, (double)(-cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, 0.0f, -1.0f).d();
                cfr_renamed_2.b((double)cfr_renamed_1, (double)cfr_renamed_1, (double)(-cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, 0.0f, -1.0f).d();
                cfr_renamed_2.b((double)f3, (double)cfr_renamed_1, (double)(-cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, 0.0f, -1.0f).d();
                cfr_renamed_2.b((double)f3, (double)cfr_renamed_1, (double)cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, 0.0f, 1.0f).d();
                cfr_renamed_2.b((double)cfr_renamed_1, (double)cfr_renamed_1, (double)cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, 0.0f, 1.0f).d();
                cfr_renamed_2.b((double)cfr_renamed_1, (double)cfr_renamed_1, (double)cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, 0.0f, 1.0f).d();
                cfr_renamed_2.b((double)f3, (double)cfr_renamed_1, (double)cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, 0.0f, 1.0f).d();
                cfr_renamed_2.b((double)f3, (double)cfr_renamed_1, (double)(-cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, 1.0f, 0.0f).d();
                cfr_renamed_2.b((double)cfr_renamed_1, (double)cfr_renamed_1, (double)(-cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, 1.0f, 0.0f).d();
                cfr_renamed_2.b((double)cfr_renamed_1, (double)cfr_renamed_1, (double)cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, 1.0f, 0.0f).d();
                cfr_renamed_2.b((double)f3, (double)cfr_renamed_1, (double)cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, 1.0f, 0.0f).d();
                cfr_renamed_2.b((double)f3, (double)cfr_renamed_1, (double)cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, -1.0f, 0.0f).d();
                cfr_renamed_2.b((double)cfr_renamed_1, (double)cfr_renamed_1, (double)cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, -1.0f, 0.0f).d();
                cfr_renamed_2.b((double)cfr_renamed_1, (double)cfr_renamed_1, (double)(-cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, -1.0f, 0.0f).d();
                cfr_renamed_2.b((double)f3, (double)cfr_renamed_1, (double)(-cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).c(0.0f, -1.0f, 0.0f).d();
                cfr_renamed_2.b((double)f3, (double)cfr_renamed_1, (double)cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).c(-1.0f, 0.0f, 0.0f).d();
                cfr_renamed_2.b((double)f3, (double)cfr_renamed_1, (double)cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).c(-1.0f, 0.0f, 0.0f).d();
                cfr_renamed_2.b((double)f3, (double)cfr_renamed_1, (double)(-cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).c(-1.0f, 0.0f, 0.0f).d();
                cfr_renamed_2.b((double)f3, (double)cfr_renamed_1, (double)(-cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).c(-1.0f, 0.0f, 0.0f).d();
                cfr_renamed_2.b((double)cfr_renamed_1, (double)cfr_renamed_1, (double)(-cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).c(1.0f, 0.0f, 0.0f).d();
                cfr_renamed_2.b((double)cfr_renamed_1, (double)cfr_renamed_1, (double)(-cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).c(1.0f, 0.0f, 0.0f).d();
                cfr_renamed_2.b((double)cfr_renamed_1, (double)cfr_renamed_1, (double)cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).c(1.0f, 0.0f, 0.0f).d();
                cfr_renamed_2.b((double)cfr_renamed_1, (double)cfr_renamed_1, (double)cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).c(1.0f, 0.0f, 0.0f).d();
                cfr_renamed_0.b();
            }
        }
    }

    private void a(uq uq2, float f2, float f3) {
        int n2 = ns.c(uq2.s);
        cfr_renamed_1 = ns.c(uq2.t + (double)(f3 / 16.0f));
        cfr_renamed_1 = ns.c(uq2.u);
        cq cfr_renamed_0 = uq2.b;
        if (cfr_renamed_0 == cq.c) {
            n2 = ns.c(uq2.s + (double)(f2 / 16.0f));
        }
        if (cfr_renamed_0 == cq.e) {
            cfr_renamed_1 = ns.c(uq2.u - (double)(f2 / 16.0f));
        }
        if (cfr_renamed_0 == cq.d) {
            n2 = ns.c(uq2.s - (double)(f2 / 16.0f));
        }
        if (cfr_renamed_0 == cq.f) {
            cfr_renamed_1 = ns.c(uq2.u + (double)(f2 / 16.0f));
        }
        cfr_renamed_1 = this.b.b.b(new cj(n2, cfr_renamed_1, cfr_renamed_1), 0);
        cfr_renamed_1 = cfr_renamed_1 % 65536;
        cfr_renamed_1 = cfr_renamed_1 / 65536;
        bqs.a(bqs.r, cfr_renamed_1, (float)cfr_renamed_1);
        bfl.c(1.0f, 1.0f, 1.0f);
    }
}

