/*
 * Decompiled with CFR 0.152.
 */
public class rr
extends rd {
    adm a;
    ps b;
    pr c;
    int d;

    public rr(ps ps2) {
        this.b = ps2;
        this.a = ps2.o;
        this.a(3);
    }

    @Override
    public boolean a() {
        pr pr2 = this.b.u();
        if (pr2 == null) {
            return false;
        }
        this.c = pr2;
        return true;
    }

    @Override
    public boolean b() {
        if (!this.c.ai()) {
            return false;
        }
        if (this.b.h(this.c) > 225.0) {
            return false;
        }
        return !this.b.s().m() || this.a();
    }

    @Override
    public void d() {
        this.c = null;
        this.b.s().n();
    }

    @Override
    public void e() {
        this.b.p().a(this.c, 30.0f, 30.0f);
        double d2 = this.b.J * 2.0f * (this.b.J * 2.0f);
        cfr_renamed_1 = this.b.e(this.c.s, this.c.aR().b, this.c.u);
        cfr_renamed_1 = 0.8;
        if (cfr_renamed_1 > d2 && cfr_renamed_1 < 16.0) {
            cfr_renamed_1 = 1.33;
        } else if (cfr_renamed_1 < 225.0) {
            cfr_renamed_1 = 0.6;
        }
        this.b.s().a(this.c, cfr_renamed_1);
        this.d = Math.max(this.d - 1, 0);
        if (cfr_renamed_1 > d2) {
            return;
        }
        if (this.d > 0) {
            return;
        }
        this.d = 20;
        this.b.r(this.c);
    }
}

