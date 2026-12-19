/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  auh
 *  cj
 */
public class aug {
    public double a;
    public double b;
    public double c;
    public double d;
    public double e;
    public double f;

    public aug(double d2, double d3, double d4, double d5, double d6, double d7) {
        this.a = Math.min(d2, d5);
        this.b = Math.min(d3, d6);
        this.c = Math.min(d4, d7);
        this.d = Math.max(d2, d5);
        this.e = Math.max(d3, d6);
        this.f = Math.max(d4, d7);
    }

    public aug(cj cj2, cj cj3) {
        this.a = cj2.n();
        this.b = cj2.o();
        this.c = cj2.p();
        this.d = cj3.n();
        this.e = cj3.o();
        this.f = cj3.p();
    }

    public aug a(double d2, double d3, double d4) {
        double d5 = this.a;
        double d6 = this.b;
        double d7 = this.c;
        double d8 = this.d;
        double d9 = this.e;
        double d10 = this.f;
        if (d2 < 0.0) {
            d5 += d2;
        } else if (d2 > 0.0) {
            d8 += d2;
        }
        if (d3 < 0.0) {
            d6 += d3;
        } else if (d3 > 0.0) {
            d9 += d3;
        }
        if (d4 < 0.0) {
            d7 += d4;
        } else if (d4 > 0.0) {
            d10 += d4;
        }
        return new aug(d5, d6, d7, d8, d9, d10);
    }

    public aug b(double d2, double d3, double d4) {
        double d5 = this.a - d2;
        double d6 = this.b - d3;
        double d7 = this.c - d4;
        double d8 = this.d + d2;
        double d9 = this.e + d3;
        double d10 = this.f + d4;
        return new aug(d5, d6, d7, d8, d9, d10);
    }

    public aug a(aug aug2) {
        double d2 = Math.min(this.a, aug2.a);
        double d3 = Math.min(this.b, aug2.b);
        double d4 = Math.min(this.c, aug2.c);
        double d5 = Math.max(this.d, aug2.d);
        double d6 = Math.max(this.e, aug2.e);
        double d7 = Math.max(this.f, aug2.f);
        return new aug(d2, d3, d4, d5, d6, d7);
    }

    public static aug a(double d2, double d3, double d4, double d5, double d6, double d7) {
        double d8 = Math.min(d2, d5);
        double d9 = Math.min(d3, d6);
        double d10 = Math.min(d4, d7);
        double d11 = Math.max(d2, d5);
        double d12 = Math.max(d3, d6);
        double d13 = Math.max(d4, d7);
        return new aug(d8, d9, d10, d11, d12, d13);
    }

    public aug c(double d2, double d3, double d4) {
        return new aug(this.a + d2, this.b + d3, this.c + d4, this.d + d2, this.e + d3, this.f + d4);
    }

    public double a(aug aug2, double d2) {
        if (aug2.e > this.b && aug2.b < this.e && aug2.f > this.c && aug2.c < this.f) {
            double d3;
            if (d2 > 0.0 && aug2.d <= this.a) {
                double d4 = this.a - aug2.d;
                if (d4 < d2) {
                    d2 = d4;
                }
            } else if (d2 < 0.0 && aug2.a >= this.d && (d3 = this.d - aug2.a) > d2) {
                d2 = d3;
            }
            return d2;
        }
        return d2;
    }

    public double b(aug aug2, double d2) {
        if (aug2.d > this.a && aug2.a < this.d && aug2.f > this.c && aug2.c < this.f) {
            double d3;
            if (d2 > 0.0 && aug2.e <= this.b) {
                double d4 = this.b - aug2.e;
                if (d4 < d2) {
                    d2 = d4;
                }
            } else if (d2 < 0.0 && aug2.b >= this.e && (d3 = this.e - aug2.b) > d2) {
                d2 = d3;
            }
            return d2;
        }
        return d2;
    }

    public double c(aug aug2, double d2) {
        if (aug2.d > this.a && aug2.a < this.d && aug2.e > this.b && aug2.b < this.e) {
            double d3;
            if (d2 > 0.0 && aug2.f <= this.c) {
                double d4 = this.c - aug2.f;
                if (d4 < d2) {
                    d2 = d4;
                }
            } else if (d2 < 0.0 && aug2.c >= this.f && (d3 = this.f - aug2.c) > d2) {
                d2 = d3;
            }
            return d2;
        }
        return d2;
    }

    public boolean b(aug aug2) {
        return aug2.d > this.a && aug2.a < this.d ? (aug2.e > this.b && aug2.b < this.e ? aug2.f > this.c && aug2.c < this.f : false) : false;
    }

    public boolean a(aui aui2) {
        return aui2.a > this.a && aui2.a < this.d ? (aui2.b > this.b && aui2.b < this.e ? aui2.c > this.c && aui2.c < this.f : false) : false;
    }

    public double a() {
        double d2 = this.d - this.a;
        double d3 = this.e - this.b;
        double d4 = this.f - this.c;
        return (d2 + d3 + d4) / 3.0;
    }

    public aug d(double d2, double d3, double d4) {
        double d5 = this.a + d2;
        double d6 = this.b + d3;
        double d7 = this.c + d4;
        double d8 = this.d - d2;
        double d9 = this.e - d3;
        double d10 = this.f - d4;
        return new aug(d5, d6, d7, d8, d9, d10);
    }

    public auh a(aui aui2, aui aui3) {
        aui aui4 = aui2.a(aui3, this.a);
        aui aui5 = aui2.a(aui3, this.d);
        aui aui6 = aui2.b(aui3, this.b);
        aui aui7 = aui2.b(aui3, this.e);
        aui aui8 = aui2.c(aui3, this.c);
        aui aui9 = aui2.c(aui3, this.f);
        if (!this.b(aui4)) {
            aui4 = null;
        }
        if (!this.b(aui5)) {
            aui5 = null;
        }
        if (!this.c(aui6)) {
            aui6 = null;
        }
        if (!this.c(aui7)) {
            aui7 = null;
        }
        if (!this.d(aui8)) {
            aui8 = null;
        }
        if (!this.d(aui9)) {
            aui9 = null;
        }
        aui aui10 = null;
        if (aui4 != null) {
            aui10 = aui4;
        }
        if (aui5 != null && (aui10 == null || aui2.g(aui5) < aui2.g(aui10))) {
            aui10 = aui5;
        }
        if (aui6 != null && (aui10 == null || aui2.g(aui6) < aui2.g(aui10))) {
            aui10 = aui6;
        }
        if (aui7 != null && (aui10 == null || aui2.g(aui7) < aui2.g(aui10))) {
            aui10 = aui7;
        }
        if (aui8 != null && (aui10 == null || aui2.g(aui8) < aui2.g(aui10))) {
            aui10 = aui8;
        }
        if (aui9 != null && (aui10 == null || aui2.g(aui9) < aui2.g(aui10))) {
            aui10 = aui9;
        }
        if (aui10 == null) {
            return null;
        }
        cq cq2 = null;
        cq2 = aui10 == aui4 ? cq.e : (aui10 == aui5 ? cq.f : (aui10 == aui6 ? cq.a : (aui10 == aui7 ? cq.b : (aui10 == aui8 ? cq.c : cq.d))));
        return new auh(aui10, cq2);
    }

    private boolean b(aui aui2) {
        return aui2 == null ? false : aui2.b >= this.b && aui2.b <= this.e && aui2.c >= this.c && aui2.c <= this.f;
    }

    private boolean c(aui aui2) {
        return aui2 == null ? false : aui2.a >= this.a && aui2.a <= this.d && aui2.c >= this.c && aui2.c <= this.f;
    }

    private boolean d(aui aui2) {
        return aui2 == null ? false : aui2.a >= this.a && aui2.a <= this.d && aui2.b >= this.b && aui2.b <= this.e;
    }

    public String toString() {
        return "box[" + this.a + ", " + this.b + ", " + this.c + " -> " + this.d + ", " + this.e + ", " + this.f + "]";
    }

    public boolean b() {
        return Double.isNaN(this.a) || Double.isNaN(this.b) || Double.isNaN(this.c) || Double.isNaN(this.d) || Double.isNaN(this.e) || Double.isNaN(this.f);
    }

    public aug set(double d2, double d3, double d4, double d5, double d6, double d7) {
        this.a = Math.min(d2, d5);
        this.b = Math.min(d3, d6);
        this.c = Math.min(d4, d7);
        this.d = Math.max(d2, d5);
        this.e = Math.max(d3, d6);
        this.f = Math.max(d4, d7);
        return this;
    }

    public aug addCoordThis(double d2, double d3, double d4) {
        double d5 = this.a;
        double d6 = this.b;
        double d7 = this.c;
        double d8 = this.d;
        double d9 = this.e;
        double d10 = this.f;
        if (d2 < 0.0) {
            d5 += d2;
        } else if (d2 > 0.0) {
            d8 += d2;
        }
        if (d3 < 0.0) {
            d6 += d3;
        } else if (d3 > 0.0) {
            d9 += d3;
        }
        if (d4 < 0.0) {
            d7 += d4;
        } else if (d4 > 0.0) {
            d10 += d4;
        }
        return this.set(d5, d6, d7, d8, d9, d10);
    }

    public aug expandThis(double d2, double d3, double d4) {
        double d5 = this.a - d2;
        double d6 = this.b - d3;
        double d7 = this.c - d4;
        double d8 = this.d + d2;
        double d9 = this.e + d3;
        double d10 = this.f + d4;
        return this.set(d5, d6, d7, d8, d9, d10);
    }

    public aug unionThis(aug aug2) {
        double d2 = Math.min(this.a, aug2.a);
        double d3 = Math.min(this.b, aug2.b);
        double d4 = Math.min(this.c, aug2.c);
        double d5 = Math.max(this.d, aug2.d);
        double d6 = Math.max(this.e, aug2.e);
        double d7 = Math.max(this.f, aug2.f);
        return this.set(d2, d3, d4, d5, d6, d7);
    }

    public aug offsetThis(double d2, double d3, double d4) {
        return this.set(this.a + d2, this.b + d3, this.c + d4, this.d + d2, this.e + d3, this.f + d4);
    }

    public aug contractThis(double d2, double d3, double d4) {
        double d5 = this.a + d2;
        double d6 = this.b + d3;
        double d7 = this.c + d4;
        double d8 = this.d - d2;
        double d9 = this.e - d3;
        double d10 = this.f - d4;
        return this.set(d5, d6, d7, d8, d9, d10);
    }

    public aug copy() {
        return new aug(this.a, this.b, this.c, this.d, this.e, this.f);
    }

    public aug copyFrom(aug aug2) {
        this.a = aug2.a;
        this.b = aug2.b;
        this.c = aug2.c;
        this.d = aug2.d;
        this.e = aug2.e;
        this.f = aug2.f;
        return this;
    }
}

