/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Random;
import java.util.Set;

public class ajb
extends afh {
    public static final amm<a> a = amm.a("north", a.class);
    public static final amm<a> b = amm.a("east", a.class);
    public static final amm<a> N = amm.a("south", a.class);
    public static final amm<a> O = amm.a("west", a.class);
    public static final amn P = amn.a("power", 0, 15);
    private boolean Q = true;
    private final Set<cj> R = Sets.newHashSet();

    public ajb() {
        super(arm.q);
        this.j(this.M.b().a(a, ajb$a.c).a(b, ajb$a.c).a(N, ajb$a.c).a(O, ajb$a.c).a(P, 0));
        this.a(0.0f, 0.0f, 0.0f, 1.0f, 0.0625f, 1.0f);
    }

    @Override
    public alz a(alz alz22, adq adq2, cj cj2) {
        alz alz22 = alz22.a(O, this.c(adq2, cj2, cq.e));
        alz22 = alz22.a(b, this.c(adq2, cj2, cq.f));
        alz22 = alz22.a(a, this.c(adq2, cj2, cq.c));
        alz22 = alz22.a(N, this.c(adq2, cj2, cq.d));
        return alz22;
    }

    private a c(adq adq2, cj cj2, cq cq2) {
        cj cj3 = cj2.a(cq2);
        afh cfr_renamed_0 = adq2.p(cj2.a(cq2)).c();
        if (ajb.a(adq2.p(cj3), cq2) || !cfr_renamed_0.u() && ajb.d(adq2.p(cj3.b()))) {
            return ajb$a.b;
        }
        afh cfr_renamed_2 = adq2.p(cj2.a()).c();
        if (!cfr_renamed_2.u() && cfr_renamed_0.u() && ajb.d(adq2.p(cj3.a()))) {
            return ajb$a.a;
        }
        return ajb$a.c;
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
    public int a(adq adq2, cj cj2, int n2) {
        alz alz2 = adq2.p(cj2);
        if (alz2.c() != this) {
            return super.a(adq2, cj2, n2);
        }
        return this.b(alz2.b(P));
    }

    @Override
    public boolean d(adm adm2, cj cj2) {
        return adm.a(adm2, cj2.b()) || adm2.p(cj2.b()).c() == afi.aX;
    }

    private alz e(adm adm2, cj cj2, alz alz22) {
        alz alz22;
        alz22 = this.a(adm2, cj2, cj2, alz22);
        ArrayList arrayList = Lists.newArrayList(this.R);
        this.R.clear();
        for (cj cj3 : arrayList) {
            adm2.c(cj3, this);
        }
        return alz22;
    }

    private alz a(adm adm22, cj cj2, cj cj3, alz alz22) {
        alz alz22;
        int cfr_renamed_0;
        cfr_renamed_1 = alz22;
        int n2 = cfr_renamed_1.b(P);
        n3 = 0;
        n3 = this.a(adm22, cj3, n3);
        this.Q = false;
        cfr_renamed_1 = adm22.A(cj2);
        this.Q = true;
        if (cfr_renamed_1 > 0 && cfr_renamed_1 > n3 - 1) {
            n3 = cfr_renamed_1;
        }
        cfr_renamed_0 = 0;
        for (cq cq2 : cq.c.a) {
            adm adm22;
            cj cj4 = cj2.a(cq2);
            boolean bl2 = cfr_renamed_1 = cj4.n() != cj3.n() || cj4.p() != cj3.p();
            if (cfr_renamed_1) {
                cfr_renamed_0 = this.a(adm22, cj4, cfr_renamed_0);
            }
            if (adm22.p(cj4).c().v() && !adm22.p(cj2.a()).c().v()) {
                if (!cfr_renamed_1 || cj2.o() < cj3.o()) continue;
                cfr_renamed_0 = this.a(adm22, cj4.a(), cfr_renamed_0);
                continue;
            }
            if (adm22.p(cj4).c().v() || !cfr_renamed_1 || cj2.o() > cj3.o()) continue;
            cfr_renamed_0 = this.a(adm22, cj4.b(), cfr_renamed_0);
        }
        int n3 = cfr_renamed_0 > n3 ? cfr_renamed_0 - 1 : (n3 > 0 ? --n3 : 0);
        if (cfr_renamed_1 > n3 - 1) {
            n3 = cfr_renamed_1;
        }
        if (n2 != n3) {
            alz22 = alz22.a(P, n3);
            if (adm22.p(cj2) == cfr_renamed_1) {
                adm22.a(cj2, alz22, 2);
            }
            this.R.add(cj2);
            for (cq cq3 : cq.values()) {
                this.R.add(cj2.a(cq3));
            }
        }
        return alz22;
    }

    private void e(adm adm2, cj cj2) {
        if (adm2.p(cj2).c() != this) {
            return;
        }
        adm2.c(cj2, this);
        for (cq cq2 : cq.values()) {
            adm2.c(cj2.a(cq2), this);
        }
    }

    @Override
    public void c(adm adm2, cj cj2, alz alz2) {
        if (adm2.D) {
            return;
        }
        this.e(adm2, cj2, alz2);
        for (cq cq2 : cq.c.b) {
            adm2.c(cj2.a(cq2), this);
        }
        for (cq cq2 : cq.c.a) {
            this.e(adm2, cj2.a(cq2));
        }
        for (cq cq2 : cq.c.a) {
            cj cj3 = cj2.a(cq2);
            if (adm2.p(cj3).c().v()) {
                this.e(adm2, cj3.a());
                continue;
            }
            this.e(adm2, cj3.b());
        }
    }

    @Override
    public void b(adm adm22, cj cj2, alz alz2) {
        adm adm22;
        super.b(adm22, cj2, alz2);
        if (adm22.D) {
            return;
        }
        for (cq cq2 : cq.values()) {
            adm22.c(cj2.a(cq2), this);
        }
        this.e(adm22, cj2, alz2);
        for (cq cq3 : cq.c.a) {
            this.e(adm22, cj2.a(cq3));
        }
        for (cq cq4 : cq.c.a) {
            cj cj3 = cj2.a(cq4);
            if (adm22.p(cj3).c().v()) {
                this.e(adm22, cj3.a());
                continue;
            }
            this.e(adm22, cj3.b());
        }
    }

    private int a(adm adm2, cj cj2, int n2) {
        if (adm2.p(cj2).c() != this) {
            return n2;
        }
        cfr_renamed_1 = adm2.p(cj2).b(P);
        if (cfr_renamed_1 > n2) {
            return cfr_renamed_1;
        }
        return n2;
    }

    @Override
    public void a(adm adm2, cj cj2, alz alz2, afh afh2) {
        if (adm2.D) {
            return;
        }
        if (this.d(adm2, cj2)) {
            this.e(adm2, cj2, alz2);
        } else {
            this.b(adm2, cj2, alz2, 0);
            adm2.g(cj2);
        }
    }

    @Override
    public zw a(alz alz2, Random random, int n2) {
        return zy.aC;
    }

    @Override
    public int b(adq adq2, cj cj2, alz alz2, cq cq2) {
        if (!this.Q) {
            return 0;
        }
        return this.a(adq2, cj2, alz2, cq2);
    }

    @Override
    public int a(adq adq2, cj cj2, alz alz2, cq cq22) {
        cq cq22;
        if (!this.Q) {
            return 0;
        }
        int n2 = alz2.b(P);
        if (n2 == 0) {
            return 0;
        }
        if (cq22 == cq.b) {
            return n2;
        }
        EnumSet<cq> cfr_renamed_0 = EnumSet.noneOf(cq.class);
        for (cq cq3 : cq.c.a) {
            if (!this.d(adq2, cj2, cq3)) continue;
            cfr_renamed_0.add(cq3);
        }
        if (cq22.k().c() && cfr_renamed_0.isEmpty()) {
            return n2;
        }
        if (cfr_renamed_0.contains(cq22) && !cfr_renamed_0.contains(cq22.f()) && !cfr_renamed_0.contains(cq22.e())) {
            return n2;
        }
        return 0;
    }

    private boolean d(adq adq2, cj cj2, cq cq2) {
        cj cj3 = cj2.a(cq2);
        alz cfr_renamed_0 = adq2.p(cj3);
        afh cfr_renamed_2 = cfr_renamed_0.c();
        boolean cfr_renamed_4 = cfr_renamed_2.v();
        boolean cfr_renamed_5 = adq2.p(cj2.a()).c().v();
        if (!cfr_renamed_5 && cfr_renamed_4 && ajb.e(adq2, cj3.a())) {
            return true;
        }
        if (ajb.a(cfr_renamed_0, cq2)) {
            return true;
        }
        if (cfr_renamed_2 == afi.bc && cfr_renamed_0.b(agd.O) == cq2) {
            return true;
        }
        return !cfr_renamed_4 && ajb.e(adq2, cj3.b());
    }

    protected static boolean e(adq adq2, cj cj2) {
        return ajb.d(adq2.p(cj2));
    }

    protected static boolean d(alz alz2) {
        return ajb.a(alz2, null);
    }

    protected static boolean a(alz alz2, cq cq2) {
        afh afh2 = alz2.c();
        if (afh2 == afi.af) {
            return true;
        }
        if (afi.bb.e(afh2)) {
            cq cq3 = alz2.b(ajf.O);
            return cq3 == cq2 || cq3.d() == cq2;
        }
        return afh2.i() && cq2 != null;
    }

    @Override
    public boolean i() {
        return this.Q;
    }

    private int b(int n2) {
        float f2 = (float)n2 / 15.0f;
        cfr_renamed_1 = f2 * 0.6f + 0.4f;
        if (n2 == 0) {
            cfr_renamed_1 = 0.3f;
        }
        cfr_renamed_1 = f2 * f2 * 0.7f - 0.5f;
        cfr_renamed_1 = f2 * f2 * 0.6f - 0.7f;
        if (cfr_renamed_1 < 0.0f) {
            cfr_renamed_1 = 0.0f;
        }
        if (cfr_renamed_1 < 0.0f) {
            cfr_renamed_1 = 0.0f;
        }
        int cfr_renamed_0 = ns.a((int)(cfr_renamed_1 * 255.0f), 0, 255);
        int cfr_renamed_2 = ns.a((int)(cfr_renamed_1 * 255.0f), 0, 255);
        int cfr_renamed_4 = ns.a((int)(cfr_renamed_1 * 255.0f), 0, 255);
        return 0xFF000000 | cfr_renamed_0 << 16 | cfr_renamed_2 << 8 | cfr_renamed_4;
    }

    @Override
    public void c(adm adm2, cj cj2, alz alz2, Random random) {
        int n2 = alz2.b(P);
        if (n2 == 0) {
            return;
        }
        double cfr_renamed_0 = (double)cj2.n() + 0.5 + ((double)random.nextFloat() - 0.5) * 0.2;
        double cfr_renamed_2 = (float)cj2.o() + 0.0625f;
        double cfr_renamed_4 = (double)cj2.p() + 0.5 + ((double)random.nextFloat() - 0.5) * 0.2;
        float cfr_renamed_5 = (float)n2 / 15.0f;
        float cfr_renamed_6 = cfr_renamed_5 * 0.6f + 0.4f;
        float cfr_renamed_7 = Math.max(0.0f, cfr_renamed_5 * cfr_renamed_5 * 0.7f - 0.5f);
        float cfr_renamed_8 = Math.max(0.0f, cfr_renamed_5 * cfr_renamed_5 * 0.6f - 0.7f);
        adm2.a(cy.E, cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, (double)cfr_renamed_6, (double)cfr_renamed_7, (double)cfr_renamed_8, new int[0]);
    }

    @Override
    public zw c(adm adm2, cj cj2) {
        return zy.aC;
    }

    @Override
    public adf m() {
        return adf.c;
    }

    @Override
    public alz a(int n2) {
        return this.Q().a(P, n2);
    }

    @Override
    public int c(alz alz2) {
        return alz2.b(P);
    }

    @Override
    protected ama e() {
        return new ama(this, a, b, N, O, P);
    }

    static enum a implements nw
    {
        a("up"),
        b("side"),
        c("none");

        private final String d;

        private a(String string2) {
            this.d = string2;
        }

        public String toString() {
            return this.l();
        }

        @Override
        public String l() {
            return this.d;
        }
    }
}

