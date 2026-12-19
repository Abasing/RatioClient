/*
 * Decompiled with CFR 0.152.
 */
public class bkp
implements blb<bet> {
    private final bln a;

    public bkp(bln bln2) {
        this.a = bln2;
    }

    @Override
    public void a(bet bet2, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (!bet2.a() || bet2.ax() || !bet2.a(wo.a) || bet2.k() == null) {
            return;
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.a.a(bet2.k());
        bfl.E();
        bfl.b(0.0f, 0.0f, 0.125f);
        double d2 = bet2.bq + (bet2.bt - bet2.bq) * (double)f4 - (bet2.p + (bet2.s - bet2.p) * (double)f4);
        cfr_renamed_1 = bet2.br + (bet2.bu - bet2.br) * (double)f4 - (bet2.q + (bet2.t - bet2.q) * (double)f4);
        cfr_renamed_1 = bet2.bs + (bet2.bv - bet2.bs) * (double)f4 - (bet2.r + (bet2.u - bet2.r) * (double)f4);
        float cfr_renamed_0 = bet2.aJ + (bet2.aI - bet2.aJ) * f4;
        cfr_renamed_1 = ns.a(cfr_renamed_0 * (float)Math.PI / 180.0f);
        cfr_renamed_1 = -ns.b(cfr_renamed_0 * (float)Math.PI / 180.0f);
        float cfr_renamed_2 = (float)cfr_renamed_1 * 10.0f;
        cfr_renamed_2 = ns.a(cfr_renamed_2, -6.0f, 32.0f);
        float cfr_renamed_4 = (float)(d2 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1) * 100.0f;
        float cfr_renamed_5 = (float)(d2 * cfr_renamed_1 - cfr_renamed_1 * cfr_renamed_1) * 100.0f;
        if (cfr_renamed_4 < 0.0f) {
            cfr_renamed_4 = 0.0f;
        }
        float cfr_renamed_6 = bet2.bn + (bet2.bo - bet2.bn) * f4;
        cfr_renamed_2 += ns.a((bet2.L + (bet2.M - bet2.L) * f4) * 6.0f) * 32.0f * cfr_renamed_6;
        if (bet2.av()) {
            cfr_renamed_2 += 25.0f;
        }
        bfl.b(6.0f + cfr_renamed_4 / 2.0f + cfr_renamed_2, 1.0f, 0.0f, 0.0f);
        bfl.b(cfr_renamed_5 / 2.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(-cfr_renamed_5 / 2.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(180.0f, 0.0f, 1.0f, 0.0f);
        this.a.g().c(0.0625f);
        bfl.F();
    }

    @Override
    public boolean b() {
        return false;
    }
}

