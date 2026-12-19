/*
 * Decompiled with CFR 0.152.
 */
public class bef
extends beb {
    private float a;
    private double az;
    private double aA;
    private double aB;

    protected bef(adm adm2, double d2, double d3, double d4, double d5, double d6, double d7) {
        super(adm2, d2, d3, d4, d5, d6, d7);
        this.v = d5;
        this.w = d6;
        this.x = d7;
        this.az = this.s = d2;
        this.aA = this.t = d3;
        this.aB = this.u = d4;
        float f2 = this.V.nextFloat() * 0.6f + 0.4f;
        this.a = this.h = this.V.nextFloat() * 0.2f + 0.5f;
        this.as = this.at = 1.0f * f2;
        this.ar = this.at;
        this.as *= 0.3f;
        this.ar *= 0.9f;
        this.g = (int)(Math.random() * 10.0) + 40;
        this.T = true;
        this.k((int)(Math.random() * 8.0));
    }

    @Override
    public void a(bfd bfd2, pk pk2, float f2, float f3, float f4, float f5, float f6, float f7) {
        cfr_renamed_1 = ((float)this.f + f2) / (float)this.g;
        cfr_renamed_1 = 1.0f - cfr_renamed_1;
        cfr_renamed_1 *= cfr_renamed_1;
        cfr_renamed_1 = 1.0f - cfr_renamed_1;
        this.h = this.a * cfr_renamed_1;
        super.a(bfd2, pk2, f2, f3, f4, f5, f6, f7);
    }

    @Override
    public int b(float f2) {
        int n2 = super.b(f2);
        float cfr_renamed_0 = (float)this.f / (float)this.g;
        cfr_renamed_0 *= cfr_renamed_0;
        cfr_renamed_0 *= cfr_renamed_0;
        cfr_renamed_1 = n2 & 0xFF;
        cfr_renamed_1 = n2 >> 16 & 0xFF;
        if ((cfr_renamed_1 += (int)(cfr_renamed_0 * 15.0f * 16.0f)) > 240) {
            cfr_renamed_1 = 240;
        }
        return cfr_renamed_1 | cfr_renamed_1 << 16;
    }

    @Override
    public float c(float f2) {
        cfr_renamed_1 = super.c(f2);
        cfr_renamed_1 = (float)this.f / (float)this.g;
        cfr_renamed_1 = cfr_renamed_1 * cfr_renamed_1 * cfr_renamed_1 * cfr_renamed_1;
        return cfr_renamed_1 * (1.0f - cfr_renamed_1) + cfr_renamed_1;
    }

    @Override
    public void t_() {
        float f2;
        this.p = this.s;
        this.q = this.t;
        this.r = this.u;
        cfr_renamed_1 = f2 = (float)this.f / (float)this.g;
        f2 = -f2 + f2 * f2 * 2.0f;
        f2 = 1.0f - f2;
        this.s = this.az + this.v * (double)f2;
        this.t = this.aA + this.w * (double)f2 + (double)(1.0f - cfr_renamed_1);
        this.u = this.aB + this.x * (double)f2;
        if (this.f++ >= this.g) {
            this.J();
        }
    }

    public static class a
    implements bed {
        @Override
        public beb a(int n2, adm adm2, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            return new bef(adm2, d2, d3, d4, d5, d6, d7);
        }
    }
}

