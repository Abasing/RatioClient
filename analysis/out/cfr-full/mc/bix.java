/*
 * Decompiled with CFR 0.152.
 */
public class bix
extends biv<uy> {
    public bix(biu biu2) {
        super(biu2);
        this.c = 0.5f;
    }

    @Override
    public void a(uy uy2, double d2, double d3, double d4, float f2, float f3) {
        if (uy2.l() == null) {
            return;
        }
        this.a(bmh.g);
        alz alz2 = uy2.l();
        afh cfr_renamed_0 = alz2.c();
        cj cfr_renamed_2 = new cj(uy2);
        adm cfr_renamed_4 = uy2.j();
        if (alz2 == cfr_renamed_4.p(cfr_renamed_2) || cfr_renamed_0.b() == -1) {
            return;
        }
        if (cfr_renamed_0.b() != 3) {
            return;
        }
        bfl.E();
        bfl.b((float)d2, (float)d3, (float)d4);
        bfl.f();
        bfx cfr_renamed_5 = bfx.a();
        bfd cfr_renamed_6 = cfr_renamed_5.c();
        cfr_renamed_6.a(7, bms.a);
        int cfr_renamed_7 = cfr_renamed_2.n();
        int cfr_renamed_8 = cfr_renamed_2.o();
        int cfr_renamed_9 = cfr_renamed_2.p();
        cfr_renamed_6.c((double)((float)(-cfr_renamed_7) - 0.5f), (double)(-cfr_renamed_8), (double)((float)(-cfr_renamed_9) - 0.5f));
        bgd cfr_renamed_10 = ave.A().ae();
        boq cfr_renamed_11 = cfr_renamed_10.a(alz2, cfr_renamed_4, null);
        cfr_renamed_10.b().a((adq)cfr_renamed_4, cfr_renamed_11, alz2, cfr_renamed_2, cfr_renamed_6, false);
        cfr_renamed_6.c(0.0, 0.0, 0.0);
        cfr_renamed_5.b();
        bfl.e();
        bfl.F();
        super.a(uy2, d2, d3, d4, f2, f3);
    }

    @Override
    protected jy a(uy uy2) {
        return bmh.g;
    }
}

