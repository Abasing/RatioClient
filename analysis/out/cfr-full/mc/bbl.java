/*
 * Decompiled with CFR 0.152.
 */
public class bbl
extends bbo {
    bct[] a = new bct[8];
    bct b;

    public bbl() {
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            cfr_renamed_1 = 0;
            cfr_renamed_1 = i2;
            if (i2 == 2) {
                cfr_renamed_1 = 24;
                cfr_renamed_1 = 10;
            } else if (i2 == 3) {
                cfr_renamed_1 = 24;
                cfr_renamed_1 = 19;
            }
            this.a[i2] = new bct(this, cfr_renamed_1, cfr_renamed_1);
            this.a[i2].a(-4.0f, 16 + i2, -4.0f, 8, 1, 8);
        }
        this.b = new bct(this, 0, 16);
        this.b.a(-2.0f, 18.0f, -2.0f, 4, 4, 4);
    }

    @Override
    public void a(pr pr2, float f2, float f3, float f4) {
        vu vu2 = (vu)pr2;
        float cfr_renamed_0 = vu2.c + (vu2.b - vu2.c) * f4;
        if (cfr_renamed_0 < 0.0f) {
            cfr_renamed_0 = 0.0f;
        }
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            this.a[i2].d = (float)(-(4 - i2)) * cfr_renamed_0 * 1.7f;
        }
    }

    @Override
    public void a(pk pk2, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.a(f2, f3, f4, f5, f6, f7, pk2);
        this.b.a(f7);
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            this.a[i2].a(f7);
        }
    }
}

