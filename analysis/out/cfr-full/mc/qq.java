/*
 * Decompiled with CFR 0.152.
 */
public class qq {
    protected ps a;
    protected double b;
    protected double c;
    protected double d;
    protected double e;
    protected boolean f;

    public qq(ps ps2) {
        this.a = ps2;
        this.b = ps2.s;
        this.c = ps2.t;
        this.d = ps2.u;
    }

    public boolean a() {
        return this.f;
    }

    public double b() {
        return this.e;
    }

    public void a(double d2, double d3, double d4, double d5) {
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = true;
    }

    public void c() {
        this.a.n(0.0f);
        if (!this.f) {
            return;
        }
        this.f = false;
        double d2 = this.b - this.a.s;
        int cfr_renamed_0 = ns.c(this.a.aR().b + 0.5);
        cfr_renamed_1 = this.c - (double)cfr_renamed_0;
        cfr_renamed_1 = d2 * d2 + cfr_renamed_1 * cfr_renamed_1 + (cfr_renamed_1 = this.d - this.a.u) * cfr_renamed_1;
        if (cfr_renamed_1 < 2.500000277905201E-7) {
            return;
        }
        float cfr_renamed_2 = (float)(ns.b(cfr_renamed_1, d2) * 180.0 / 3.1415927410125732) - 90.0f;
        this.a.y = this.a(this.a.y, cfr_renamed_2, 30.0f);
        this.a.k((float)(this.e * this.a.a(vy.d).e()));
        if (cfr_renamed_1 > 0.0 && d2 * d2 + cfr_renamed_1 * cfr_renamed_1 < 1.0) {
            this.a.r().a();
        }
    }

    protected float a(float f2, float f3, float f4) {
        cfr_renamed_1 = ns.g(f3 - f2);
        if (cfr_renamed_1 > f4) {
            cfr_renamed_1 = f4;
        }
        if (cfr_renamed_1 < -f4) {
            cfr_renamed_1 = -f4;
        }
        if ((cfr_renamed_1 = f2 + cfr_renamed_1) < 0.0f) {
            cfr_renamed_1 += 360.0f;
        } else if (cfr_renamed_1 > 360.0f) {
            cfr_renamed_1 -= 360.0f;
        }
        return cfr_renamed_1;
    }

    public double d() {
        return this.b;
    }

    public double e() {
        return this.c;
    }

    public double f() {
        return this.d;
    }
}

