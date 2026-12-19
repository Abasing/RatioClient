/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public abstract class sw {
    protected ps b;
    protected adm c;
    protected asx d;
    protected double e;
    private final qc a;
    private int f;
    private int g;
    private aui h = new aui(0.0, 0.0, 0.0);
    private float i = 1.0f;
    private final asy j;

    public sw(ps ps2, adm adm2) {
        this.b = ps2;
        this.c = adm2;
        this.a = ps2.a(vy.b);
        this.j = this.a();
    }

    protected abstract asy a();

    public void a(double d2) {
        this.e = d2;
    }

    public float i() {
        return (float)this.a.e();
    }

    public final asx a(double d2, double d3, double d4) {
        return this.a(new cj(ns.c(d2), (int)d3, ns.c(d4)));
    }

    public asx a(cj cj2) {
        if (!this.b()) {
            return null;
        }
        float f2 = this.i();
        this.c.B.a("pathfind");
        cj cfr_renamed_0 = new cj(this.b);
        int cfr_renamed_2 = (int)(f2 + 8.0f);
        adv cfr_renamed_4 = new adv(this.c, cfr_renamed_0.a(-cfr_renamed_2, -cfr_renamed_2, -cfr_renamed_2), cfr_renamed_0.a(cfr_renamed_2, cfr_renamed_2, cfr_renamed_2), 0);
        asx cfr_renamed_5 = this.j.a((adq)cfr_renamed_4, (pk)this.b, cj2, f2);
        this.c.B.b();
        return cfr_renamed_5;
    }

    public boolean a(double d2, double d3, double d4, double d5) {
        asx asx2 = this.a(ns.c(d2), (int)d3, ns.c(d4));
        return this.a(asx2, d5);
    }

    public void a(float f2) {
        this.i = f2;
    }

    public asx a(pk pk2) {
        if (!this.b()) {
            return null;
        }
        float f2 = this.i();
        this.c.B.a("pathfind");
        cj cfr_renamed_0 = new cj(this.b).a();
        int cfr_renamed_2 = (int)(f2 + 16.0f);
        adv cfr_renamed_4 = new adv(this.c, cfr_renamed_0.a(-cfr_renamed_2, -cfr_renamed_2, -cfr_renamed_2), cfr_renamed_0.a(cfr_renamed_2, cfr_renamed_2, cfr_renamed_2), 0);
        asx cfr_renamed_5 = this.j.a((adq)cfr_renamed_4, (pk)this.b, pk2, f2);
        this.c.B.b();
        return cfr_renamed_5;
    }

    public boolean a(pk pk2, double d2) {
        asx asx2 = this.a(pk2);
        if (asx2 != null) {
            return this.a(asx2, d2);
        }
        return false;
    }

    public boolean a(asx asx2, double d2) {
        if (asx2 == null) {
            this.d = null;
            return false;
        }
        if (!asx2.a(this.d)) {
            this.d = asx2;
        }
        this.d();
        if (this.d.d() == 0) {
            return false;
        }
        this.e = d2;
        aui aui2 = this.c();
        this.g = this.f;
        this.h = aui2;
        return true;
    }

    public asx j() {
        return this.d;
    }

    public void k() {
        Object cfr_renamed_0;
        aui aui2;
        ++this.f;
        if (this.m()) {
            return;
        }
        if (this.b()) {
            this.l();
        } else if (this.d != null && this.d.e() < this.d.d()) {
            aui2 = this.c();
            cfr_renamed_0 = this.d.a(this.b, this.d.e());
            if (aui2.b > ((aui)cfr_renamed_0).b && !this.b.C && ns.c(aui2.a) == ns.c(((aui)cfr_renamed_0).a) && ns.c(aui2.c) == ns.c(((aui)cfr_renamed_0).c)) {
                this.d.c(this.d.e() + 1);
            }
        }
        if (this.m()) {
            return;
        }
        aui2 = this.d.a(this.b);
        if (aui2 == null) {
            return;
        }
        cfr_renamed_0 = new aug(aui2.a, aui2.b, aui2.c, aui2.a, aui2.b, aui2.c).b(0.5, 0.5, 0.5);
        List<aug> list = this.c.a((pk)this.b, ((aug)cfr_renamed_0).a(0.0, -1.0, 0.0));
        double cfr_renamed_2 = -1.0;
        cfr_renamed_0 = ((aug)cfr_renamed_0).c(0.0, 1.0, 0.0);
        for (aug aug2 : list) {
            cfr_renamed_2 = aug2.b((aug)cfr_renamed_0, cfr_renamed_2);
        }
        this.b.q().a(aui2.a, aui2.b + cfr_renamed_2, aui2.c, this.e);
    }

    protected void l() {
        int n2;
        aui aui2 = this.c();
        int cfr_renamed_0 = this.d.d();
        for (int i2 = this.d.e(); i2 < this.d.d(); ++i2) {
            if (this.d.a((int)i2).b == (int)aui2.b) continue;
            cfr_renamed_0 = i2;
            break;
        }
        float f2 = this.b.J * this.b.J * this.i;
        for (n2 = this.d.e(); n2 < cfr_renamed_0; ++n2) {
            aui aui3 = this.d.a(this.b, n2);
            if (!(aui2.g(aui3) < (double)f2)) continue;
            this.d.c(n2 + 1);
        }
        n2 = ns.f(this.b.J);
        cfr_renamed_1 = (int)this.b.K + 1;
        cfr_renamed_1 = n2;
        for (cfr_renamed_1 = cfr_renamed_0 - 1; cfr_renamed_1 >= this.d.e(); --cfr_renamed_1) {
            if (!this.a(aui2, this.d.a(this.b, cfr_renamed_1), n2, cfr_renamed_1, cfr_renamed_1)) continue;
            this.d.c(cfr_renamed_1);
            break;
        }
        this.a(aui2);
    }

    protected void a(aui aui2) {
        if (this.f - this.g > 100) {
            if (aui2.g(this.h) < 2.25) {
                this.n();
            }
            this.g = this.f;
            this.h = aui2;
        }
    }

    public boolean m() {
        return this.d == null || this.d.b();
    }

    public void n() {
        this.d = null;
    }

    protected abstract aui c();

    protected abstract boolean b();

    protected boolean o() {
        return this.b.V() || this.b.ab();
    }

    protected void d() {
    }

    protected abstract boolean a(aui var1, aui var2, int var3, int var4, int var5);
}

