/*
 * Decompiled with CFR 0.152.
 */
public class asu {
    private asv[] a = new asv[1024];
    private int b;

    public asv a(asv asv22) {
        asv asv22;
        if (asv22.d >= 0) {
            throw new IllegalStateException("OW KNOWS!");
        }
        if (this.b == this.a.length) {
            asv[] asvArray = new asv[this.b << 1];
            System.arraycopy(this.a, 0, asvArray, 0, this.b);
            this.a = asvArray;
        }
        this.a[this.b] = asv22;
        asv22.d = this.b;
        this.a(this.b++);
        return asv22;
    }

    public void a() {
        this.b = 0;
    }

    public asv c() {
        asv asv2 = this.a[0];
        this.a[0] = this.a[--this.b];
        this.a[this.b] = null;
        if (this.b > 0) {
            this.b(0);
        }
        asv2.d = -1;
        return asv2;
    }

    public void a(asv asv2, float f2) {
        cfr_renamed_1 = asv2.g;
        asv2.g = f2;
        if (f2 < cfr_renamed_1) {
            this.a(asv2.d);
        } else {
            this.b(asv2.d);
        }
    }

    private void a(int n2) {
        asv asv2 = this.a[n2];
        float cfr_renamed_0 = asv2.g;
        while (n2 > 0) {
            int n3 = n2 - 1 >> 1;
            asv cfr_renamed_2 = this.a[n3];
            if (!(cfr_renamed_0 < cfr_renamed_2.g)) break;
            this.a[n2] = cfr_renamed_2;
            cfr_renamed_2.d = n2;
            n2 = n3;
        }
        this.a[n2] = asv2;
        asv2.d = n2;
    }

    private void b(int cfr_renamed_20) {
        int cfr_renamed_20;
        asv asv2 = this.a[cfr_renamed_20];
        float cfr_renamed_0 = asv2.g;
        while (true) {
            float cfr_renamed_5;
            asv asv3;
            int n2 = 1 + (cfr_renamed_20 << 1);
            cfr_renamed_1 = n2 + 1;
            if (n2 >= this.b) break;
            asv cfr_renamed_2 = this.a[n2];
            float cfr_renamed_4 = cfr_renamed_2.g;
            if (cfr_renamed_1 >= this.b) {
                asv3 = null;
                cfr_renamed_5 = Float.POSITIVE_INFINITY;
            } else {
                asv3 = this.a[cfr_renamed_1];
                cfr_renamed_5 = asv3.g;
            }
            if (cfr_renamed_4 < cfr_renamed_5) {
                if (!(cfr_renamed_4 < cfr_renamed_0)) break;
                this.a[cfr_renamed_20] = cfr_renamed_2;
                cfr_renamed_2.d = cfr_renamed_20;
                cfr_renamed_20 = n2;
                continue;
            }
            if (!(cfr_renamed_5 < cfr_renamed_0)) break;
            this.a[cfr_renamed_20] = asv3;
            asv3.d = cfr_renamed_20;
            cfr_renamed_20 = cfr_renamed_1;
        }
        this.a[cfr_renamed_20] = asv2;
        asv2.d = cfr_renamed_20;
    }

    public boolean e() {
        return this.b == 0;
    }
}

