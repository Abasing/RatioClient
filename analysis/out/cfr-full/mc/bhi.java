/*
 * Decompiled with CFR 0.152.
 */
public class bhi
extends bhd<alu> {
    private final bgd c = ave.A().ae();

    @Override
    public void a(alu alu2, double d2, double d3, double d4, float f2, int n2) {
        cj cj2 = alu2.v();
        alz cfr_renamed_0 = alu2.b();
        afh cfr_renamed_2 = cfr_renamed_0.c();
        if (cfr_renamed_2.t() == arm.a || alu2.a(f2) >= 1.0f) {
            return;
        }
        bfx cfr_renamed_4 = bfx.a();
        bfd cfr_renamed_5 = cfr_renamed_4.c();
        this.a(bmh.g);
        avc.a();
        bfl.b(770, 771);
        bfl.l();
        bfl.p();
        if (ave.x()) {
            bfl.j(7425);
        } else {
            bfl.j(7424);
        }
        cfr_renamed_5.a(7, bms.a);
        cfr_renamed_5.c((double)((float)d2 - (float)cj2.n() + alu2.b(f2)), (double)((float)d3 - (float)cj2.o() + alu2.c(f2)), (double)((float)d4 - (float)cj2.p() + alu2.d(f2)));
        adm cfr_renamed_6 = this.b();
        if (cfr_renamed_2 == afi.K && alu2.a(f2) < 0.5f) {
            cfr_renamed_0 = cfr_renamed_0.a(alt.N, true);
            this.c.b().a((adq)cfr_renamed_6, this.c.a(cfr_renamed_0, cfr_renamed_6, cj2), cfr_renamed_0, cj2, cfr_renamed_5, true);
        } else if (alu2.g() && !alu2.d()) {
            alt.a a2 = cfr_renamed_2 == afi.F ? alt.a.b : alt.a.a;
            alz cfr_renamed_7 = afi.K.Q().a(alt.b, a2).a(alt.a, cfr_renamed_0.b(als.a));
            cfr_renamed_7 = cfr_renamed_7.a(alt.N, alu2.a(f2) >= 0.5f);
            this.c.b().a((adq)cfr_renamed_6, this.c.a(cfr_renamed_7, cfr_renamed_6, cj2), cfr_renamed_7, cj2, cfr_renamed_5, true);
            cfr_renamed_5.c((double)((float)d2 - (float)cj2.n()), (double)((float)d3 - (float)cj2.o()), (double)((float)d4 - (float)cj2.p()));
            cfr_renamed_0.a(als.b, true);
            this.c.b().a((adq)cfr_renamed_6, this.c.a(cfr_renamed_0, cfr_renamed_6, cj2), cfr_renamed_0, cj2, cfr_renamed_5, true);
        } else {
            this.c.b().a((adq)cfr_renamed_6, this.c.a(cfr_renamed_0, cfr_renamed_6, cj2), cfr_renamed_0, cj2, cfr_renamed_5, false);
        }
        cfr_renamed_5.c(0.0, 0.0, 0.0);
        cfr_renamed_4.b();
        avc.b();
    }
}

