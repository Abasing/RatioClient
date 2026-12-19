/*
 * Decompiled with CFR 0.152.
 */
public class bdj
extends beb {
    protected bdj(adm adm2, double d2, double d3, double d4, zw zw2) {
        super(adm2, d2, d3, d4, 0.0, 0.0, 0.0);
        this.a(ave.A().ag().a().a(zw2));
        this.at = 1.0f;
        this.as = 1.0f;
        this.ar = 1.0f;
        this.x = 0.0;
        this.w = 0.0;
        this.v = 0.0;
        this.i = 0.0f;
        this.g = 80;
    }

    @Override
    public int a() {
        return 1;
    }

    @Override
    public void a(bfd bfd2, pk pk2, float f2, float f3, float f4, float f5, float f6, float f7) {
        cfr_renamed_1 = this.av.e();
        cfr_renamed_1 = this.av.f();
        cfr_renamed_1 = this.av.g();
        cfr_renamed_1 = this.av.h();
        cfr_renamed_1 = 0.5f;
        cfr_renamed_1 = (float)(this.p + (this.s - this.p) * (double)f2 - aw);
        cfr_renamed_1 = (float)(this.q + (this.t - this.q) * (double)f2 - ax);
        cfr_renamed_1 = (float)(this.r + (this.u - this.r) * (double)f2 - ay);
        int n2 = this.b(f2);
        cfr_renamed_1 = n2 >> 16 & 0xFFFF;
        cfr_renamed_1 = n2 & 0xFFFF;
        bfd2.b((double)(cfr_renamed_1 - f3 * 0.5f - f6 * 0.5f), (double)(cfr_renamed_1 - f4 * 0.5f), (double)(cfr_renamed_1 - f5 * 0.5f - f7 * 0.5f)).a(cfr_renamed_1, cfr_renamed_1).a(this.ar, this.as, this.at, 1.0f).a(cfr_renamed_1, cfr_renamed_1).d();
        bfd2.b((double)(cfr_renamed_1 - f3 * 0.5f + f6 * 0.5f), (double)(cfr_renamed_1 + f4 * 0.5f), (double)(cfr_renamed_1 - f5 * 0.5f + f7 * 0.5f)).a(cfr_renamed_1, cfr_renamed_1).a(this.ar, this.as, this.at, 1.0f).a(cfr_renamed_1, cfr_renamed_1).d();
        bfd2.b((double)(cfr_renamed_1 + f3 * 0.5f + f6 * 0.5f), (double)(cfr_renamed_1 + f4 * 0.5f), (double)(cfr_renamed_1 + f5 * 0.5f + f7 * 0.5f)).a(cfr_renamed_1, cfr_renamed_1).a(this.ar, this.as, this.at, 1.0f).a(cfr_renamed_1, cfr_renamed_1).d();
        bfd2.b((double)(cfr_renamed_1 + f3 * 0.5f - f6 * 0.5f), (double)(cfr_renamed_1 - f4 * 0.5f), (double)(cfr_renamed_1 + f5 * 0.5f - f7 * 0.5f)).a(cfr_renamed_1, cfr_renamed_1).a(this.ar, this.as, this.at, 1.0f).a(cfr_renamed_1, cfr_renamed_1).d();
    }

    public static class a
    implements bed {
        @Override
        public beb a(int n2, adm adm2, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            return new bdj(adm2, d2, d3, d4, zw.a(afi.cv));
        }
    }
}

