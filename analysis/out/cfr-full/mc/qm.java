/*
 * Decompiled with CFR 0.152.
 */
public class qm {
    private pr a;
    private int b;
    private float c;

    public qm(pr pr2) {
        this.a = pr2;
    }

    public void a() {
        double d2 = this.a.s - this.a.p;
        cfr_renamed_1 = this.a.u - this.a.r;
        if (d2 * d2 + cfr_renamed_1 * cfr_renamed_1 > 2.500000277905201E-7) {
            this.a.aI = this.a.y;
            this.c = this.a.aK = this.a(this.a.aI, this.a.aK, 75.0f);
            this.b = 0;
            return;
        }
        float cfr_renamed_0 = 75.0f;
        if (Math.abs(this.a.aK - this.c) > 15.0f) {
            this.b = 0;
            this.c = this.a.aK;
        } else {
            ++this.b;
            int n2 = 10;
            if (this.b > 10) {
                cfr_renamed_0 = Math.max(1.0f - (float)(this.b - 10) / 10.0f, 0.0f) * 75.0f;
            }
        }
        this.a.aI = this.a(this.a.aK, this.a.aI, cfr_renamed_0);
    }

    private float a(float f2, float f3, float f4) {
        cfr_renamed_1 = ns.g(f2 - f3);
        if (cfr_renamed_1 < -f4) {
            cfr_renamed_1 = -f4;
        }
        if (cfr_renamed_1 >= f4) {
            cfr_renamed_1 = f4;
        }
        return f2 - cfr_renamed_1;
    }
}

