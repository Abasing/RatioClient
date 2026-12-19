/*
 * Decompiled with CFR 0.152.
 */
public class qp {
    private ps a;
    private float b;
    private float c;
    private boolean d;
    private double e;
    private double f;
    private double g;

    public qp(ps ps2) {
        this.a = ps2;
    }

    public void a(pk pk2, float f2, float f3) {
        this.e = pk2.s;
        this.f = pk2 instanceof pr ? pk2.t + (double)pk2.aS() : (pk2.aR().b + pk2.aR().e) / 2.0;
        this.g = pk2.u;
        this.b = f2;
        this.c = f3;
        this.d = true;
    }

    public void a(double d2, double d3, double d4, float f2, float f3) {
        this.e = d2;
        this.f = d3;
        this.g = d4;
        this.b = f2;
        this.c = f3;
        this.d = true;
    }

    public void a() {
        this.a.z = 0.0f;
        if (this.d) {
            this.d = false;
            double d2 = this.e - this.a.s;
            cfr_renamed_1 = this.f - (this.a.t + (double)this.a.aS());
            cfr_renamed_1 = this.g - this.a.u;
            cfr_renamed_1 = ns.a(d2 * d2 + cfr_renamed_1 * cfr_renamed_1);
            float cfr_renamed_0 = (float)(ns.b(cfr_renamed_1, d2) * 180.0 / 3.1415927410125732) - 90.0f;
            float cfr_renamed_2 = (float)(-(ns.b(cfr_renamed_1, cfr_renamed_1) * 180.0 / 3.1415927410125732));
            this.a.z = this.a(this.a.z, cfr_renamed_2, this.c);
            this.a.aK = this.a(this.a.aK, cfr_renamed_0, this.b);
        } else {
            this.a.aK = this.a(this.a.aK, this.a.aI, 10.0f);
        }
        float f2 = ns.g(this.a.aK - this.a.aI);
        if (!this.a.s().m()) {
            if (f2 < -75.0f) {
                this.a.aK = this.a.aI - 75.0f;
            }
            if (f2 > 75.0f) {
                this.a.aK = this.a.aI + 75.0f;
            }
        }
    }

    private float a(float f2, float f3, float f4) {
        cfr_renamed_1 = ns.g(f3 - f2);
        if (cfr_renamed_1 > f4) {
            cfr_renamed_1 = f4;
        }
        if (cfr_renamed_1 < -f4) {
            cfr_renamed_1 = -f4;
        }
        return f2 + cfr_renamed_1;
    }

    public boolean b() {
        return this.d;
    }

    public double e() {
        return this.e;
    }

    public double f() {
        return this.f;
    }

    public double g() {
        return this.g;
    }
}

