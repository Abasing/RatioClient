/*
 * Decompiled with CFR 0.152.
 */
public abstract class bjo<T extends ps>
extends bjl<T> {
    public bjo(biu biu2, bbo bbo2, float f2) {
        super(biu2, bbo2, f2);
    }

    @Override
    protected boolean b(T t2) {
        return super.a(t2) && (((pr)t2).aO() || ((pk)t2).l_() && t2 == this.b.d);
    }

    @Override
    public boolean a(T t2, bia bia2, double d2, double d3, double d4) {
        if (super.a(t2, bia2, d2, d3, d4)) {
            return true;
        }
        if (((ps)t2).cc() && ((ps)t2).cd() != null) {
            pk pk2 = ((ps)t2).cd();
            return bia2.a(pk2.aR());
        }
        return false;
    }

    @Override
    public void a(T t2, double d2, double d3, double d4, float f2, float f3) {
        super.a(t2, d2, d3, d4, f2, f3);
        this.b(t2, d2, d3, d4, f2, f3);
    }

    @Override
    public void a(T t2, float f2) {
        int n2 = ((pk)t2).b(f2);
        cfr_renamed_1 = n2 % 65536;
        cfr_renamed_1 = n2 / 65536;
        bqs.a(bqs.r, (float)cfr_renamed_1 / 1.0f, (float)cfr_renamed_1 / 1.0f);
    }

    private double a(double d2, double d3, double d4) {
        return d2 + (d3 - d2) * d4;
    }

    protected void b(T t2, double d2, double d3, double d4, float f2, float f3) {
        pk pk2 = ((ps)t2).cd();
        if (pk2 != null) {
            float f4;
            int n2;
            d3 -= (1.6 - (double)((ps)t2).K) * 0.5;
            bfx bfx2 = bfx.a();
            bfd cfr_renamed_0 = bfx2.c();
            double cfr_renamed_2 = this.a((double)pk2.A, (double)pk2.y, (double)(f3 * 0.5f)) * 0.01745329238474369;
            double cfr_renamed_4 = this.a((double)pk2.B, (double)pk2.z, (double)(f3 * 0.5f)) * 0.01745329238474369;
            double cfr_renamed_5 = Math.cos(cfr_renamed_2);
            double cfr_renamed_6 = Math.sin(cfr_renamed_2);
            double cfr_renamed_7 = Math.sin(cfr_renamed_4);
            if (pk2 instanceof un) {
                cfr_renamed_5 = 0.0;
                cfr_renamed_6 = 0.0;
                cfr_renamed_7 = -1.0;
            }
            double cfr_renamed_8 = Math.cos(cfr_renamed_4);
            double cfr_renamed_9 = this.a(pk2.p, pk2.s, (double)f3) - cfr_renamed_5 * 0.7 - cfr_renamed_6 * 0.5 * cfr_renamed_8;
            double cfr_renamed_10 = this.a(pk2.q + (double)pk2.aS() * 0.7, pk2.t + (double)pk2.aS() * 0.7, (double)f3) - cfr_renamed_7 * 0.5 - 0.25;
            double cfr_renamed_11 = this.a(pk2.r, pk2.u, (double)f3) - cfr_renamed_6 * 0.7 + cfr_renamed_5 * 0.5 * cfr_renamed_8;
            double cfr_renamed_12 = this.a((double)((ps)t2).aJ, (double)((ps)t2).aI, (double)f3) * 0.01745329238474369 + 1.5707963267948966;
            cfr_renamed_5 = Math.cos(cfr_renamed_12) * (double)((ps)t2).J * 0.4;
            cfr_renamed_6 = Math.sin(cfr_renamed_12) * (double)((ps)t2).J * 0.4;
            double cfr_renamed_3 = this.a(((ps)t2).p, ((ps)t2).s, (double)f3) + cfr_renamed_5;
            double cfr_renamed_13 = this.a(((ps)t2).q, ((ps)t2).t, (double)f3);
            double cfr_renamed_14 = this.a(((ps)t2).r, ((ps)t2).u, (double)f3) + cfr_renamed_6;
            d2 += cfr_renamed_5;
            d4 += cfr_renamed_6;
            double cfr_renamed_15 = (float)(cfr_renamed_9 - cfr_renamed_3);
            double cfr_renamed_21 = (float)(cfr_renamed_10 - cfr_renamed_13);
            double cfr_renamed_22 = (float)(cfr_renamed_11 - cfr_renamed_14);
            bfl.x();
            bfl.f();
            bfl.p();
            int cfr_renamed_23 = 24;
            double cfr_renamed_24 = 0.025;
            cfr_renamed_0.a(5, bms.f);
            for (n2 = 0; n2 <= 24; ++n2) {
                f4 = 0.5f;
                cfr_renamed_1 = 0.4f;
                cfr_renamed_1 = 0.3f;
                if (n2 % 2 == 0) {
                    f4 *= 0.7f;
                    cfr_renamed_1 *= 0.7f;
                    cfr_renamed_1 *= 0.7f;
                }
                cfr_renamed_1 = (float)n2 / 24.0f;
                cfr_renamed_0.b(d2 + cfr_renamed_15 * (double)cfr_renamed_1 + 0.0, d3 + cfr_renamed_21 * (double)(cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1) * 0.5 + (double)((24.0f - (float)n2) / 18.0f + 0.125f), d4 + cfr_renamed_22 * (double)cfr_renamed_1).a(f4, cfr_renamed_1, cfr_renamed_1, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_15 * (double)cfr_renamed_1 + 0.025, d3 + cfr_renamed_21 * (double)(cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1) * 0.5 + (double)((24.0f - (float)n2) / 18.0f + 0.125f) + 0.025, d4 + cfr_renamed_22 * (double)cfr_renamed_1).a(f4, cfr_renamed_1, cfr_renamed_1, 1.0f).d();
            }
            bfx2.b();
            cfr_renamed_0.a(5, bms.f);
            for (n2 = 0; n2 <= 24; ++n2) {
                f4 = 0.5f;
                cfr_renamed_1 = 0.4f;
                cfr_renamed_1 = 0.3f;
                if (n2 % 2 == 0) {
                    f4 *= 0.7f;
                    cfr_renamed_1 *= 0.7f;
                    cfr_renamed_1 *= 0.7f;
                }
                cfr_renamed_1 = (float)n2 / 24.0f;
                cfr_renamed_0.b(d2 + cfr_renamed_15 * (double)cfr_renamed_1 + 0.0, d3 + cfr_renamed_21 * (double)(cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1) * 0.5 + (double)((24.0f - (float)n2) / 18.0f + 0.125f) + 0.025, d4 + cfr_renamed_22 * (double)cfr_renamed_1).a(f4, cfr_renamed_1, cfr_renamed_1, 1.0f).d();
                cfr_renamed_0.b(d2 + cfr_renamed_15 * (double)cfr_renamed_1 + 0.025, d3 + cfr_renamed_21 * (double)(cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1) * 0.5 + (double)((24.0f - (float)n2) / 18.0f + 0.125f), d4 + cfr_renamed_22 * (double)cfr_renamed_1 + 0.025).a(f4, cfr_renamed_1, cfr_renamed_1, 1.0f).d();
            }
            bfx2.b();
            bfl.e();
            bfl.w();
            bfl.o();
        }
    }

    @Override
    protected /* synthetic */ boolean a(pr pr2) {
        return this.b((T)((ps)pr2));
    }
}

