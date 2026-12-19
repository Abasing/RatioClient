/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;

public abstract class ayw
extends ayl {
    private boolean u;

    public ayw(xi xi2) {
        super(xi2);
    }

    @Override
    public void b() {
        super.b();
        this.a();
    }

    protected void a() {
        if (!this.j.h.bl().isEmpty()) {
            this.i = 160 + (this.l - this.f - 200) / 2;
            this.u = true;
        } else {
            this.i = (this.l - this.f) / 2;
            this.u = false;
        }
    }

    @Override
    public void a(int n2, int n3, float f2) {
        super.a(n2, n3, f2);
        if (this.u) {
            this.f();
        }
    }

    private void f() {
        int n2 = this.i - 124;
        cfr_renamed_1 = this.r;
        cfr_renamed_1 = 166;
        Collection<pf> cfr_renamed_0 = this.j.h.bl();
        if (cfr_renamed_0.isEmpty()) {
            return;
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.f();
        cfr_renamed_1 = 33;
        if (cfr_renamed_0.size() > 5) {
            cfr_renamed_1 = 132 / (cfr_renamed_0.size() - 1);
        }
        for (pf pf2 : this.j.h.bl()) {
            pe pe2 = pe.a[pf2.a()];
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            this.j.P().a(a);
            this.b(n2, cfr_renamed_1, 0, 166, 140, 32);
            if (pe2.e()) {
                int n3 = pe2.f();
                this.b(n2 + 6, cfr_renamed_1 + 7, 0 + n3 % 8 * 18, 198 + n3 / 8 * 18, 18, 18);
            }
            String cfr_renamed_2 = bnq.a(pe2.a(), new Object[0]);
            if (pf2.c() == 1) {
                cfr_renamed_2 = cfr_renamed_2 + " " + bnq.a("enchantment.level.2", new Object[0]);
            } else if (pf2.c() == 2) {
                cfr_renamed_2 = cfr_renamed_2 + " " + bnq.a("enchantment.level.3", new Object[0]);
            } else if (pf2.c() == 3) {
                cfr_renamed_2 = cfr_renamed_2 + " " + bnq.a("enchantment.level.4", new Object[0]);
            }
            this.q.a(cfr_renamed_2, (float)(n2 + 10 + 18), (float)(cfr_renamed_1 + 6), 0xFFFFFF);
            String cfr_renamed_4 = pe.a(pf2);
            this.q.a(cfr_renamed_4, (float)(n2 + 10 + 18), (float)(cfr_renamed_1 + 6 + 10), 0x7F7F7F);
            cfr_renamed_1 += cfr_renamed_1;
        }
    }
}

