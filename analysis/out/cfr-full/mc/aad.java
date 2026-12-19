/*
 * Decompiled with CFR 0.152.
 */
public class aad
extends zw {
    private static final cr a = new cn(){
        private final cn b = new cn();

        @Override
        public zx b(ck ck2, zx zx2) {
            double cfr_renamed_8;
            cq cq2 = agg.b(ck2.f());
            adm cfr_renamed_0 = ck2.i();
            double cfr_renamed_2 = ck2.a() + (double)cq2.g() * 1.125;
            double cfr_renamed_4 = Math.floor(ck2.b()) + (double)cq2.h();
            double cfr_renamed_5 = ck2.c() + (double)cq2.i() * 1.125;
            cj cfr_renamed_6 = ck2.d().a(cq2);
            alz cfr_renamed_7 = cfr_renamed_0.p(cfr_renamed_6);
            afe.b b2 = cfr_renamed_1 = cfr_renamed_7.c() instanceof afe ? cfr_renamed_7.b(((afe)cfr_renamed_7.c()).n()) : afe.b.a;
            if (afe.d(cfr_renamed_7)) {
                cfr_renamed_8 = cfr_renamed_1.c() ? 0.6 : 0.1;
            } else if (cfr_renamed_7.c().t() == arm.a && afe.d(cfr_renamed_0.p(cfr_renamed_6.b()))) {
                Object object = cfr_renamed_0.p(cfr_renamed_6.b());
                afe.b b3 = cfr_renamed_1 = object.c() instanceof afe ? object.b(((afe)object.c()).n()) : afe.b.a;
                cfr_renamed_8 = cq2 == cq.a || !cfr_renamed_1.c() ? -0.9 : -0.4;
            } else {
                return this.b.a(ck2, zx2);
            }
            object = va.a(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4 + cfr_renamed_8, cfr_renamed_5, ((aad)zx2.b()).b);
            if (zx2.s()) {
                ((va)object).a(zx2.q());
            }
            cfr_renamed_0.d((pk)object);
            zx2.a(1);
            return zx2;
        }

        @Override
        protected void a(ck ck2) {
            ck2.i().b(1000, ck2.d(), 0);
        }
    };
    private final va.a b;

    public aad(va.a a2) {
        this.h = 1;
        this.b = a2;
        this.a(yz.e);
        agg.N.a(this, a);
    }

    @Override
    public boolean a(zx zx2, wn wn2, adm adm2, cj cj2, cq cq2, float f2, float f3, float f4) {
        alz alz2 = adm2.p(cj2);
        if (afe.d(alz2)) {
            if (!adm2.D) {
                afe.b b2 = alz2.c() instanceof afe ? alz2.b(((afe)alz2.c()).n()) : afe.b.a;
                double cfr_renamed_0 = 0.0;
                if (b2.c()) {
                    cfr_renamed_0 = 0.5;
                }
                va cfr_renamed_2 = va.a(adm2, (double)cj2.n() + 0.5, (double)cj2.o() + 0.0625 + cfr_renamed_0, (double)cj2.p() + 0.5, this.b);
                if (zx2.s()) {
                    cfr_renamed_2.a(zx2.q());
                }
                adm2.d(cfr_renamed_2);
            }
            --zx2.b;
            return true;
        }
        return false;
    }
}

