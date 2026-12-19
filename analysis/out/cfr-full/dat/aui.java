/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  df
 *  ns
 */
public class aui {
    public double a;
    public double b;
    public double c;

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
        double d2 = ns.a((double)(this.a * this.a + this.b * this.b + this.c * this.c));
        return d2 < 1.0E-4 ? new aui(0.0, 0.0, 0.0) : new aui(this.a / d2, this.b / d2, this.c / d2);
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
        double d3 = aui2.b - this.b;
        double d4 = aui2.c - this.c;
        return ns.a((double)(d2 * d2 + d3 * d3 + d4 * d4));
    }

    public double g(aui aui2) {
        double d2 = aui2.a - this.a;
        double d3 = aui2.b - this.b;
        double d4 = aui2.c - this.c;
        return d2 * d2 + d3 * d3 + d4 * d4;
    }

    public double b() {
        return ns.a((double)(this.a * this.a + this.b * this.b + this.c * this.c));
    }

    public aui a(aui aui2, double d2) {
        double d3 = aui2.a - this.a;
        double d4 = aui2.b - this.b;
        double d5 = aui2.c - this.c;
        if (d3 * d3 < (double)1.0E-7f) {
            return null;
        }
        double d6 = (d2 - this.a) / d3;
        return d6 >= 0.0 && d6 <= 1.0 ? new aui(this.a + d3 * d6, this.b + d4 * d6, this.c + d5 * d6) : null;
    }

    public aui b(aui aui2, double d2) {
        double d3 = aui2.a - this.a;
        double d4 = aui2.b - this.b;
        double d5 = aui2.c - this.c;
        if (d4 * d4 < (double)1.0E-7f) {
            return null;
        }
        double d6 = (d2 - this.b) / d4;
        return d6 >= 0.0 && d6 <= 1.0 ? new aui(this.a + d3 * d6, this.b + d4 * d6, this.c + d5 * d6) : null;
    }

    public aui c(aui aui2, double d2) {
        double d3 = aui2.a - this.a;
        double d4 = aui2.b - this.b;
        double d5 = aui2.c - this.c;
        if (d5 * d5 < (double)1.0E-7f) {
            return null;
        }
        double d6 = (d2 - this.c) / d5;
        return d6 >= 0.0 && d6 <= 1.0 ? new aui(this.a + d3 * d6, this.b + d4 * d6, this.c + d5 * d6) : null;
    }

    public String toString() {
        return "(" + this.a + ", " + this.b + ", " + this.c + ")";
    }

    public aui a(float f2) {
        float f3 = ns.b((float)f2);
        float f4 = ns.a((float)f2);
        double d2 = this.a;
        double d3 = this.b * (double)f3 + this.c * (double)f4;
        double d4 = this.c * (double)f3 - this.b * (double)f4;
        return new aui(d2, d3, d4);
    }

    public aui b(float f2) {
        float f3 = ns.b((float)f2);
        float f4 = ns.a((float)f2);
        double d2 = this.a * (double)f3 + this.c * (double)f4;
        double d3 = this.b;
        double d4 = this.c * (double)f3 - this.a * (double)f4;
        return new aui(d2, d3, d4);
    }

    public aui set(double d2, double d3, double d4) {
        this.a = d2;
        this.b = d3;
        this.c = d4;
        return this;
    }

    public aui addThis(double d2, double d3, double d4) {
        this.a += d2;
        this.b += d3;
        this.c += d4;
        return this;
    }

    public aui normalizeThis() {
        double d2 = ns.a((double)(this.a * this.a + this.b * this.b + this.c * this.c));
        return d2 < 1.0E-4 ? this.set(0.0, 0.0, 0.0) : this.set(this.a / d2, this.b / d2, this.c / d2);
    }
}

