/*
 * Decompiled with CFR 0.152.
 */
public class avl {
    float a;
    private double f;
    public int b;
    public float c;
    public float d = 1.0f;
    public float e;
    private long g;
    private long h;
    private long i;
    private double j = 1.0;

    public avl(float f2) {
        this.a = f2;
        this.g = ave.J();
        this.h = System.nanoTime() / 1000000L;
    }

    public void a() {
        long l2 = ave.J();
        cfr_renamed_1 = l2 - this.g;
        l3 = System.nanoTime() / 1000000L;
        double cfr_renamed_0 = (double)l3 / 1000.0;
        if (cfr_renamed_1 > 1000L || cfr_renamed_1 < 0L) {
            this.f = cfr_renamed_0;
        } else {
            this.i += cfr_renamed_1;
            if (this.i > 1000L) {
                cfr_renamed_1 = l3 - this.h;
                double d2 = (double)this.i / (double)cfr_renamed_1;
                this.j += (d2 - this.j) * (double)0.2f;
                this.h = l3;
                this.i = 0L;
            }
            if (this.i < 0L) {
                long l3;
                this.h = l3;
            }
        }
        this.g = l2;
        double cfr_renamed_2 = (cfr_renamed_0 - this.f) * this.j;
        this.f = cfr_renamed_0;
        cfr_renamed_2 = ns.a(cfr_renamed_2, 0.0, 1.0);
        this.e = (float)((double)this.e + cfr_renamed_2 * (double)this.d * (double)this.a);
        this.b = (int)this.e;
        this.e -= (float)this.b;
        if (this.b > 10) {
            this.b = 10;
        }
        this.c = this.e;
    }
}

