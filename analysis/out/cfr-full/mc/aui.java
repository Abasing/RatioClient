/*
 * Decompiled with CFR 0.152.
 */
public class aui {
    public final double a;
    public final double b;
    public final double c;

    public aui(double d2, double d3, double d4) {
        if (d2 == -0.0) {
            d2 = 0.0;
        }
        if (d3 == -0.0) {
            d3 = 0.0;
        }
        if (d4 == -0.0) {
            d4 = 0.0;
        }
        this.a = d2;
        this.b = d3;
        this.c = d4;
    }

    public aui(df df2) {
        this(df2.n(), df2.o(), df2.p());
    }

    public aui a(aui aui2) {
        return new aui(aui2.a - this.a, aui2.b - this.b, aui2.c - this.c);
    }

    public aui a() {
        double d2 = ns.a(this.a * this.a + this.b * this.b + this.c * this.c);
        if (d2 < 1.0E-4) {
            return new aui(0.0, 0.0, 0.0);
        }
        return new aui(this.a / d2, this.b / d2, this.c / d2);
    }

    public double b(aui aui2) {
        return this.a * aui2.a + this.b * aui2.b + this.c * aui2.c;
    }

    public aui c(aui aui2) {
        return new aui(this.b * aui2.c - this.c * aui2.b, this.c * aui2.a - this.a * aui2.c, this.a * aui2.b - this.b * aui2.a);
    }

    public aui d(aui aui2) {
        return this.a(aui2.a, aui2.b, aui2.c);
    }

    public aui a(double d2, double d3, double d4) {
        return this.b(-d2, -d3, -d4);
    }

    public aui e(aui aui2) {
        return this.b(aui2.a, aui2.b, aui2.c);
    }

    public aui b(double d2, double d3, double d4) {
        return new aui(this.a + d2, this.b + d3, this.c + d4);
    }

    public double f(aui aui2) {
        double d2 = aui2.a - this.a;
        cfr_renamed_1 = aui2.b - this.b;
        cfr_renamed_1 = aui2.c - this.c;
        return ns.a(d2 * d2 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1);
    }

    public double g(aui aui2) {
        double d2 = aui2.a - this.a;
        cfr_renamed_1 = aui2.b - this.b;
        cfr_renamed_1 = aui2.c - this.c;
        return d2 * d2 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1;
    }

    public double b() {
        return ns.a(this.a * this.a + this.b * this.b + this.c * this.c);
    }

    public aui a(aui aui2, double d2) {
        cfr_renamed_1 = aui2.a - this.a;
        cfr_renamed_1 = aui2.b - this.b;
        cfr_renamed_1 = aui2.c - this.c;
        if (cfr_renamed_1 * cfr_renamed_1 < (double)1.0E-7f) {
            return null;
        }
        cfr_renamed_1 = (d2 - this.a) / cfr_renamed_1;
        if (cfr_renamed_1 < 0.0 || cfr_renamed_1 > 1.0) {
            return null;
        }
        return new aui(this.a + cfr_renamed_1 * cfr_renamed_1, this.b + cfr_renamed_1 * cfr_renamed_1, this.c + cfr_renamed_1 * cfr_renamed_1);
    }

    public aui b(aui aui2, double d2) {
        cfr_renamed_1 = aui2.a - this.a;
        cfr_renamed_1 = aui2.b - this.b;
        cfr_renamed_1 = aui2.c - this.c;
        if (cfr_renamed_1 * cfr_renamed_1 < (double)1.0E-7f) {
            return null;
        }
        cfr_renamed_1 = (d2 - this.b) / cfr_renamed_1;
        if (cfr_renamed_1 < 0.0 || cfr_renamed_1 > 1.0) {
            return null;
        }
        return new aui(this.a + cfr_renamed_1 * cfr_renamed_1, this.b + cfr_renamed_1 * cfr_renamed_1, this.c + cfr_renamed_1 * cfr_renamed_1);
    }

    public aui c(aui aui2, double d2) {
        cfr_renamed_1 = aui2.a - this.a;
        cfr_renamed_1 = aui2.b - this.b;
        cfr_renamed_1 = aui2.c - this.c;
        if (cfr_renamed_1 * cfr_renamed_1 < (double)1.0E-7f) {
            return null;
        }
        cfr_renamed_1 = (d2 - this.c) / cfr_renamed_1;
        if (cfr_renamed_1 < 0.0 || cfr_renamed_1 > 1.0) {
            return null;
        }
        return new aui(this.a + cfr_renamed_1 * cfr_renamed_1, this.b + cfr_renamed_1 * cfr_renamed_1, this.c + cfr_renamed_1 * cfr_renamed_1);
    }

    public String toString() {
        return "(" + this.a + ", " + this.b + ", " + this.c + ")";
    }

    public aui a(float f2) {
        cfr_renamed_1 = ns.b(f2);
        cfr_renamed_1 = ns.a(f2);
        double d2 = this.a;
        cfr_renamed_1 = this.b * (double)cfr_renamed_1 + this.c * (double)cfr_renamed_1;
        cfr_renamed_1 = this.c * (double)cfr_renamed_1 - this.b * (double)cfr_renamed_1;
        return new aui(d2, cfr_renamed_1, cfr_renamed_1);
    }

    public aui b(float f2) {
        cfr_renamed_1 = ns.b(f2);
        cfr_renamed_1 = ns.a(f2);
        double d2 = this.a * (double)cfr_renamed_1 + this.c * (double)cfr_renamed_1;
        cfr_renamed_1 = this.b;
        cfr_renamed_1 = this.c * (double)cfr_renamed_1 - this.a * (double)cfr_renamed_1;
        return new aui(d2, cfr_renamed_1, cfr_renamed_1);
    }
}

