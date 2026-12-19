/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class alv
extends afc {
    public static final aml a = alt.a;
    public static final amm<alt.a> b = alt.b;

    public alv() {
        super(arm.H);
        this.j(this.M.b().a(a, cq.c).a(b, alt.a.a));
        this.c(-1.0f);
    }

    @Override
    public akw a(adm adm2, int n2) {
        return null;
    }

    public static akw a(alz alz2, cq cq2, boolean bl2, boolean bl3) {
        return new alu(alz2, cq2, bl2, bl3);
    }

    @Override
    public void b(adm adm2, cj cj2, alz alz2) {
        akw akw2 = adm2.s(cj2);
        if (akw2 instanceof alu) {
            ((alu)akw2).h();
        } else {
            super.b(adm2, cj2, alz2);
        }
    }

    @Override
    public boolean d(adm adm2, cj cj2) {
        return false;
    }

    @Override
    public boolean b(adm adm2, cj cj2, cq cq2) {
        return false;
    }

    @Override
    public void d(adm adm2, cj cj2, alz alz2) {
        cj cj3 = cj2.a(alz2.b(a).d());
        alz cfr_renamed_0 = adm2.p(cj3);
        if (cfr_renamed_0.c() instanceof als && cfr_renamed_0.b(als.b).booleanValue()) {
            adm2.g(cj3);
        }
    }

    @Override
    public boolean c() {
        return false;
    }

    @Override
    public boolean d() {
        return false;
    }

    @Override
    public boolean a(adm adm2, cj cj2, alz alz2, wn wn2, cq cq2, float f2, float f3, float f4) {
        if (!adm2.D && adm2.s(cj2) == null) {
            adm2.g(cj2);
            return true;
        }
        return false;
    }

    @Override
    public zw a(alz alz2, Random random, int n2) {
        return null;
    }

    @Override
    public void a(adm adm2, cj cj2, alz alz2, float f2, int n2) {
        if (adm2.D) {
            return;
        }
        alu alu2 = this.e((adq)adm2, cj2);
        if (alu2 == null) {
            return;
        }
        alz cfr_renamed_0 = alu2.b();
        cfr_renamed_0.c().b(adm2, cj2, cfr_renamed_0, 0);
    }

    @Override
    public auh a(adm adm2, cj cj2, aui aui2, aui aui3) {
        return null;
    }

    @Override
    public void a(adm adm2, cj cj2, alz alz2, afh afh2) {
        if (!adm2.D) {
            adm2.s(cj2);
        }
    }

    @Override
    public aug a(adm adm2, cj cj2, alz alz2) {
        alu alu2 = this.e((adq)adm2, cj2);
        if (alu2 == null) {
            return null;
        }
        float cfr_renamed_0 = alu2.a(0.0f);
        if (alu2.d()) {
            cfr_renamed_0 = 1.0f - cfr_renamed_0;
        }
        return this.a(adm2, cj2, alu2.b(), cfr_renamed_0, alu2.e());
    }

    @Override
    public void a(adq adq2, cj cj2) {
        alu alu2 = this.e(adq2, cj2);
        if (alu2 != null) {
            alz alz2 = alu2.b();
            afh cfr_renamed_0 = alz2.c();
            if (cfr_renamed_0 == this || cfr_renamed_0.t() == arm.a) {
                return;
            }
            float cfr_renamed_2 = alu2.a(0.0f);
            if (alu2.d()) {
                cfr_renamed_2 = 1.0f - cfr_renamed_2;
            }
            cfr_renamed_0.a(adq2, cj2);
            if (cfr_renamed_0 == afi.J || cfr_renamed_0 == afi.F) {
                cfr_renamed_2 = 0.0f;
            }
            cq cfr_renamed_4 = alu2.e();
            this.B = cfr_renamed_0.B() - (double)((float)cfr_renamed_4.g() * cfr_renamed_2);
            this.C = cfr_renamed_0.D() - (double)((float)cfr_renamed_4.h() * cfr_renamed_2);
            this.D = cfr_renamed_0.F() - (double)((float)cfr_renamed_4.i() * cfr_renamed_2);
            this.E = cfr_renamed_0.C() - (double)((float)cfr_renamed_4.g() * cfr_renamed_2);
            this.F = cfr_renamed_0.E() - (double)((float)cfr_renamed_4.h() * cfr_renamed_2);
            this.G = cfr_renamed_0.G() - (double)((float)cfr_renamed_4.i() * cfr_renamed_2);
        }
    }

    public aug a(adm adm2, cj cj2, alz alz2, float f2, cq cq2) {
        if (alz2.c() == this || alz2.c().t() == arm.a) {
            return null;
        }
        aug aug2 = alz2.c().a(adm2, cj2, alz2);
        if (aug2 == null) {
            return null;
        }
        double cfr_renamed_0 = aug2.a;
        double cfr_renamed_2 = aug2.b;
        double cfr_renamed_4 = aug2.c;
        double cfr_renamed_5 = aug2.d;
        double cfr_renamed_6 = aug2.e;
        double cfr_renamed_7 = aug2.f;
        if (cq2.g() < 0) {
            cfr_renamed_0 -= (double)((float)cq2.g() * f2);
        } else {
            cfr_renamed_5 -= (double)((float)cq2.g() * f2);
        }
        if (cq2.h() < 0) {
            cfr_renamed_2 -= (double)((float)cq2.h() * f2);
        } else {
            cfr_renamed_6 -= (double)((float)cq2.h() * f2);
        }
        if (cq2.i() < 0) {
            cfr_renamed_4 -= (double)((float)cq2.i() * f2);
        } else {
            cfr_renamed_7 -= (double)((float)cq2.i() * f2);
        }
        return new aug(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, cfr_renamed_5, cfr_renamed_6, cfr_renamed_7);
    }

    private alu e(adq adq2, cj cj2) {
        akw akw2 = adq2.s(cj2);
        if (akw2 instanceof alu) {
            return (alu)akw2;
        }
        return null;
    }

    @Override
    public zw c(adm adm2, cj cj2) {
        return null;
    }

    @Override
    public alz a(int n2) {
        return this.Q().a(a, alt.b(n2)).a(b, (n2 & 8) > 0 ? alt.a.b : alt.a.a);
    }

    @Override
    public int c(alz alz2) {
        int n2 = 0;
        n2 |= alz2.b(a).a();
        if (alz2.b(b) == alt.a.b) {
            n2 |= 8;
        }
        return n2;
    }

    @Override
    protected ama e() {
        return new ama(this, a, b);
    }
}

