/*
 * Decompiled with CFR 0.152.
 */
public class beo
extends beb {
    private alz a;
    private cj az;

    protected beo(adm adm2, double d2, double d3, double d4, double d5, double d6, double d7, alz alz2) {
        super(adm2, d2, d3, d4, d5, d6, d7);
        this.a = alz2;
        this.a(ave.A().ae().a().a(alz2));
        this.i = alz2.c().I;
        this.at = 0.6f;
        this.as = 0.6f;
        this.ar = 0.6f;
        this.h /= 2.0f;
    }

    public beo a(cj cj2) {
        this.az = cj2;
        if (this.a.c() == afi.c) {
            return this;
        }
        int n2 = this.a.c().d((adq)this.o, cj2);
        this.ar *= (float)(n2 >> 16 & 0xFF) / 255.0f;
        this.as *= (float)(n2 >> 8 & 0xFF) / 255.0f;
        this.at *= (float)(n2 & 0xFF) / 255.0f;
        return this;
    }

    public beo l() {
        this.az = new cj(this.s, this.t, this.u);
        afh afh2 = this.a.c();
        if (afh2 == afi.c) {
            return this;
        }
        int cfr_renamed_0 = afh2.h(this.a);
        this.ar *= (float)(cfr_renamed_0 >> 16 & 0xFF) / 255.0f;
        this.as *= (float)(cfr_renamed_0 >> 8 & 0xFF) / 255.0f;
        this.at *= (float)(cfr_renamed_0 & 0xFF) / 255.0f;
        return this;
    }

    @Override
    public int a() {
        return 1;
    }

    @Override
    public void a(bfd bfd2, pk pk2, float f2, float f3, float f4, float f5, float f6, float f7) {
        cfr_renamed_1 = ((float)this.b + this.d / 4.0f) / 16.0f;
        cfr_renamed_1 = cfr_renamed_1 + 0.015609375f;
        cfr_renamed_1 = ((float)this.c + this.e / 4.0f) / 16.0f;
        cfr_renamed_1 = cfr_renamed_1 + 0.015609375f;
        cfr_renamed_1 = 0.1f * this.h;
        if (this.av != null) {
            cfr_renamed_1 = this.av.a(this.d / 4.0f * 16.0f);
            cfr_renamed_1 = this.av.a((this.d + 1.0f) / 4.0f * 16.0f);
            cfr_renamed_1 = this.av.b(this.e / 4.0f * 16.0f);
            cfr_renamed_1 = this.av.b((this.e + 1.0f) / 4.0f * 16.0f);
        }
        cfr_renamed_1 = (float)(this.p + (this.s - this.p) * (double)f2 - aw);
        cfr_renamed_1 = (float)(this.q + (this.t - this.q) * (double)f2 - ax);
        cfr_renamed_1 = (float)(this.r + (this.u - this.r) * (double)f2 - ay);
        int n2 = this.b(f2);
        cfr_renamed_1 = n2 >> 16 & 0xFFFF;
        cfr_renamed_1 = n2 & 0xFFFF;
        bfd2.b((double)(cfr_renamed_1 - f3 * cfr_renamed_1 - f6 * cfr_renamed_1), (double)(cfr_renamed_1 - f4 * cfr_renamed_1), (double)(cfr_renamed_1 - f5 * cfr_renamed_1 - f7 * cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).a(this.ar, this.as, this.at, 1.0f).a(cfr_renamed_1, cfr_renamed_1).d();
        bfd2.b((double)(cfr_renamed_1 - f3 * cfr_renamed_1 + f6 * cfr_renamed_1), (double)(cfr_renamed_1 + f4 * cfr_renamed_1), (double)(cfr_renamed_1 - f5 * cfr_renamed_1 + f7 * cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).a(this.ar, this.as, this.at, 1.0f).a(cfr_renamed_1, cfr_renamed_1).d();
        bfd2.b((double)(cfr_renamed_1 + f3 * cfr_renamed_1 + f6 * cfr_renamed_1), (double)(cfr_renamed_1 + f4 * cfr_renamed_1), (double)(cfr_renamed_1 + f5 * cfr_renamed_1 + f7 * cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).a(this.ar, this.as, this.at, 1.0f).a(cfr_renamed_1, cfr_renamed_1).d();
        bfd2.b((double)(cfr_renamed_1 + f3 * cfr_renamed_1 - f6 * cfr_renamed_1), (double)(cfr_renamed_1 - f4 * cfr_renamed_1), (double)(cfr_renamed_1 + f5 * cfr_renamed_1 - f7 * cfr_renamed_1)).a(cfr_renamed_1, cfr_renamed_1).a(this.ar, this.as, this.at, 1.0f).a(cfr_renamed_1, cfr_renamed_1).d();
    }

    @Override
    public int b(float f2) {
        int n2 = super.b(f2);
        cfr_renamed_1 = 0;
        if (this.o.e(this.az)) {
            cfr_renamed_1 = this.o.b(this.az, 0);
        }
        return n2 == 0 ? cfr_renamed_1 : n2;
    }

    public static class a
    implements bed {
        @Override
        public beb a(int n2, adm adm2, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            return new beo(adm2, d2, d3, d4, d5, d6, d7, afh.d(nArray[0])).l();
        }
    }
}

