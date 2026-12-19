/*
 * Decompiled with CFR 0.152.
 */
public class cn
implements cr {
    @Override
    public final zx a(ck ck2, zx zx2) {
        cfr_renamed_1 = this.b(ck2, zx2);
        this.a(ck2);
        this.a(ck2, agg.b(ck2.f()));
        return cfr_renamed_1;
    }

    protected zx b(ck ck2, zx zx2) {
        cq cq2 = agg.b(ck2.f());
        cz cfr_renamed_0 = agg.a(ck2);
        zx cfr_renamed_2 = zx2.a(1);
        cn.a(ck2.i(), cfr_renamed_2, 6, cq2, cfr_renamed_0);
        return zx2;
    }

    public static void a(adm adm2, zx zx2, int n2, cq cq2, cz cz2) {
        double d2 = cz2.a();
        cfr_renamed_1 = cz2.b();
        cfr_renamed_1 = cz2.c();
        cfr_renamed_1 = cq2.k() == cq.a.b ? (cfr_renamed_1 -= 0.125) : (cfr_renamed_1 -= 0.15625);
        uz cfr_renamed_0 = new uz(adm2, d2, cfr_renamed_1, cfr_renamed_1, zx2);
        cfr_renamed_1 = adm2.s.nextDouble() * 0.1 + 0.2;
        cfr_renamed_0.v = (double)cq2.g() * cfr_renamed_1;
        cfr_renamed_0.w = 0.2f;
        cfr_renamed_0.x = (double)cq2.i() * cfr_renamed_1;
        cfr_renamed_0.v += adm2.s.nextGaussian() * (double)0.0075f * (double)n2;
        cfr_renamed_0.w += adm2.s.nextGaussian() * (double)0.0075f * (double)n2;
        cfr_renamed_0.x += adm2.s.nextGaussian() * (double)0.0075f * (double)n2;
        adm2.d(cfr_renamed_0);
    }

    protected void a(ck ck2) {
        ck2.i().b(1000, ck2.d(), 0);
    }

    protected void a(ck ck2, cq cq2) {
        ck2.i().b(2000, ck2.d(), this.a(cq2));
    }

    private int a(cq cq2) {
        return cq2.g() + 1 + (cq2.i() + 1) * 3;
    }
}

