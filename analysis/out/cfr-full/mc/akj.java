/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 */
import com.google.common.base.Objects;
import java.util.Random;

public class akj
extends afh {
    public static final aml a = aml.a("facing", cq.c.a);
    public static final amk b = amk.a("powered");
    public static final amk N = amk.a("attached");
    public static final amk O = amk.a("suspended");

    public akj() {
        super(arm.q);
        this.j(this.M.b().a(a, cq.c).a(b, false).a(N, false).a(O, false));
        this.a(yz.d);
        this.a(true);
    }

    @Override
    public alz a(alz alz2, adq adq2, cj cj2) {
        return alz2.a(O, !adm.a(adq2, cj2.b()));
    }

    @Override
    public aug a(adm adm2, cj cj2, alz alz2) {
        return null;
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
    public boolean b(adm adm2, cj cj2, cq cq2) {
        return cq2.k().c() && adm2.p(cj2.a(cq2.d())).c().v();
    }

    @Override
    public boolean d(adm adm2, cj cj2) {
        for (cq cq2 : cq.c.a) {
            if (!adm2.p(cj2.a(cq2)).c().v()) continue;
            return true;
        }
        return false;
    }

    @Override
    public alz a(adm adm2, cj cj2, cq cq2, float f2, float f3, float f4, int n2, pr pr2) {
        alz alz2 = this.Q().a(b, false).a(N, false).a(O, false);
        if (cq2.k().c()) {
            alz2 = alz2.a(a, cq2);
        }
        return alz2;
    }

    @Override
    public void a(adm adm2, cj cj2, alz alz2, pr pr2, zx zx2) {
        this.a(adm2, cj2, alz2, false, false, -1, null);
    }

    @Override
    public void a(adm adm2, cj cj2, alz alz2, afh afh2) {
        if (afh2 == this) {
            return;
        }
        if (this.e(adm2, cj2, alz2) && !adm2.p(cj2.a((cfr_renamed_1 = alz2.b(a)).d())).c().v()) {
            this.b(adm2, cj2, alz2, 0);
            adm2.g(cj2);
        }
    }

    public void a(adm adm22, cj cj2, alz alz2, boolean bl2, boolean bl3, int n2, alz alz3) {
        adm adm22;
        Object cfr_renamed_9;
        cj cj3;
        cq cq2 = alz2.b(a);
        boolean cfr_renamed_0 = alz2.b(N);
        boolean cfr_renamed_2 = alz2.b(b);
        boolean cfr_renamed_4 = !adm.a(adm22, cj2.b());
        boolean cfr_renamed_5 = !bl2;
        boolean cfr_renamed_6 = false;
        int cfr_renamed_7 = 0;
        alz[] cfr_renamed_8 = new alz[42];
        for (int i2 = 1; i2 < 42; ++i2) {
            cj3 = cj2.a(cq2, i2);
            cfr_renamed_9 = adm22.p(cj3);
            if (cfr_renamed_9.c() == afi.bR) {
                if (cfr_renamed_9.b(a) != cq2.d()) break;
                cfr_renamed_7 = i2;
                break;
            }
            if (cfr_renamed_9.c() == afi.bS || i2 == n2) {
                if (i2 == n2) {
                    cfr_renamed_9 = (alz)Objects.firstNonNull((Object)alz3, (Object)cfr_renamed_9);
                }
                boolean bl4 = cfr_renamed_9.b(aki.O) == false;
                cfr_renamed_1 = cfr_renamed_9.b(aki.a);
                cfr_renamed_1 = cfr_renamed_9.b(aki.b);
                cfr_renamed_5 &= cfr_renamed_1 == cfr_renamed_4;
                cfr_renamed_6 |= bl4 && cfr_renamed_1;
                cfr_renamed_8[i2] = cfr_renamed_9;
                if (i2 != n2) continue;
                adm22.a(cj2, (afh)this, this.a(adm22));
                cfr_renamed_5 &= bl4;
                continue;
            }
            cfr_renamed_8[i2] = null;
            cfr_renamed_5 = false;
        }
        alz alz4 = this.Q().a(N, cfr_renamed_5).a(b, cfr_renamed_6 &= (cfr_renamed_5 &= cfr_renamed_7 > 1));
        if (cfr_renamed_7 > 0) {
            cj3 = cj2.a(cq2, cfr_renamed_7);
            cfr_renamed_9 = cq2.d();
            adm22.a(cj3, alz4.a(a, cfr_renamed_9), 3);
            this.a(adm22, cj3, (cq)cfr_renamed_9);
            this.a(adm22, cj3, cfr_renamed_5, cfr_renamed_6, cfr_renamed_0, cfr_renamed_2);
        }
        this.a(adm22, cj2, cfr_renamed_5, cfr_renamed_6, cfr_renamed_0, cfr_renamed_2);
        if (!bl2) {
            adm22.a(cj2, alz4.a(a, cq2), 3);
            if (bl3) {
                this.a(adm22, cj2, cq2);
            }
        }
        if (cfr_renamed_0 != cfr_renamed_5) {
            for (int i3 = 1; i3 < cfr_renamed_7; ++i3) {
                cfr_renamed_9 = cj2.a(cq2, i3);
                alz alz5 = cfr_renamed_8[i3];
                if (alz5 == null || adm22.p((cj)cfr_renamed_9).c() == afi.a) continue;
                adm22.a((cj)cfr_renamed_9, alz5.a(N, cfr_renamed_5), 3);
            }
        }
    }

    @Override
    public void a(adm adm2, cj cj2, alz alz2, Random random) {
    }

    @Override
    public void b(adm adm2, cj cj2, alz alz2, Random random) {
        this.a(adm2, cj2, alz2, false, true, -1, null);
    }

    private void a(adm adm2, cj cj2, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        if (bl3 && !bl5) {
            adm2.a((double)cj2.n() + 0.5, (double)cj2.o() + 0.1, (double)cj2.p() + 0.5, "random.click", 0.4f, 0.6f);
        } else if (!bl3 && bl5) {
            adm2.a((double)cj2.n() + 0.5, (double)cj2.o() + 0.1, (double)cj2.p() + 0.5, "random.click", 0.4f, 0.5f);
        } else if (bl2 && !bl4) {
            adm2.a((double)cj2.n() + 0.5, (double)cj2.o() + 0.1, (double)cj2.p() + 0.5, "random.click", 0.4f, 0.7f);
        } else if (!bl2 && bl4) {
            adm2.a((double)cj2.n() + 0.5, (double)cj2.o() + 0.1, (double)cj2.p() + 0.5, "random.bowhit", 0.4f, 1.2f / (adm2.s.nextFloat() * 0.2f + 0.9f));
        }
    }

    private void a(adm adm2, cj cj2, cq cq2) {
        adm2.c(cj2, this);
        adm2.c(cj2.a(cq2.d()), this);
    }

    private boolean e(adm adm2, cj cj2, alz alz2) {
        if (!this.d(adm2, cj2)) {
            this.b(adm2, cj2, alz2, 0);
            adm2.g(cj2);
            return false;
        }
        return true;
    }

    @Override
    public void a(adq adq2, cj cj2) {
        float f2 = 0.1875f;
        switch (adq2.p(cj2).b(a)) {
            case f: {
                this.a(0.0f, 0.2f, 0.5f - f2, f2 * 2.0f, 0.8f, 0.5f + f2);
                break;
            }
            case e: {
                this.a(1.0f - f2 * 2.0f, 0.2f, 0.5f - f2, 1.0f, 0.8f, 0.5f + f2);
                break;
            }
            case d: {
                this.a(0.5f - f2, 0.2f, 0.0f, 0.5f + f2, 0.8f, f2 * 2.0f);
                break;
            }
            case c: {
                this.a(0.5f - f2, 0.2f, 1.0f - f2 * 2.0f, 0.5f + f2, 0.8f, 1.0f);
            }
        }
    }

    @Override
    public void b(adm adm2, cj cj2, alz alz2) {
        boolean bl2 = alz2.b(N);
        cfr_renamed_1 = alz2.b(b);
        if (bl2 || cfr_renamed_1) {
            this.a(adm2, cj2, alz2, true, false, -1, null);
        }
        if (cfr_renamed_1) {
            adm2.c(cj2, this);
            adm2.c(cj2.a(alz2.b(a).d()), this);
        }
        super.b(adm2, cj2, alz2);
    }

    @Override
    public int a(adq adq2, cj cj2, alz alz2, cq cq2) {
        return alz2.b(b) != false ? 15 : 0;
    }

    @Override
    public int b(adq adq2, cj cj2, alz alz2, cq cq2) {
        if (!alz2.b(b).booleanValue()) {
            return 0;
        }
        if (alz2.b(a) == cq2) {
            return 15;
        }
        return 0;
    }

    @Override
    public boolean i() {
        return true;
    }

    @Override
    public adf m() {
        return adf.b;
    }

    @Override
    public alz a(int n2) {
        return this.Q().a(a, cq.b(n2 & 3)).a(b, (n2 & 8) > 0).a(N, (n2 & 4) > 0);
    }

    @Override
    public int c(alz alz2) {
        int n2 = 0;
        n2 |= alz2.b(a).b();
        if (alz2.b(b).booleanValue()) {
            n2 |= 8;
        }
        if (alz2.b(N).booleanValue()) {
            n2 |= 4;
        }
        return n2;
    }

    @Override
    protected ama e() {
        return new ama(this, a, b, N, O);
    }
}

