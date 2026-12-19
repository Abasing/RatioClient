/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ns
 */
public class avr {
    private final double a;
    private final double b;
    private int c;
    private int d;
    private int e;

    public avr(ave ave2) {
        this(ave2, ave2.d, ave2.e, Integer.MIN_VALUE);
    }

    public avr(ave ave2, int n2) {
        this(ave2, ave2.d, ave2.e, n2);
    }

    public avr(ave ave2, int n2, int n3, int n4) {
        int n5;
        this.c = n2;
        this.d = n3;
        this.e = 1;
        boolean bl2 = ave2.d();
        int n6 = n5 = n4 == Integer.MIN_VALUE ? ave2.t.aL : n4;
        if (n5 == 0) {
            n5 = 1000;
        }
        while (this.e < n5 && this.c / (this.e + 1) >= 320 && this.d / (this.e + 1) >= 240) {
            ++this.e;
        }
        if (bl2 && this.e % 2 != 0 && this.e != 1) {
            --this.e;
        }
        this.a = (double)this.c / (double)this.e;
        this.b = (double)this.d / (double)this.e;
        this.c = ns.f((double)this.a);
        this.d = ns.f((double)this.b);
    }

    public int a() {
        return this.c;
    }

    public int b() {
        return this.d;
    }

    public double c() {
        return this.a;
    }

    public double d() {
        return this.b;
    }

    public int e() {
        return this.e;
    }
}

