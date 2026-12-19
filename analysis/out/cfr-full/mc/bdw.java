/*
 * Decompiled with CFR 0.152.
 */
public class bdw
extends beb {
    private pk a;
    private pk az;
    private int aA;
    private int aB;
    private float aC;
    private biu aD = ave.A().af();

    public bdw(adm adm2, pk pk2, pk pk3, float f2) {
        super(adm2, pk2.s, pk2.t, pk2.u, pk2.v, pk2.w, pk2.x);
        this.a = pk2;
        this.az = pk3;
        this.aB = 3;
        this.aC = f2;
    }

    @Override
    public void a(bfd bfd2, pk pk2, float f2, float f3, float f4, float f5, float f6, float f7) {
        cfr_renamed_1 = ((float)this.aA + f2) / (float)this.aB;
        cfr_renamed_1 *= cfr_renamed_1;
        double d2 = this.a.s;
        cfr_renamed_1 = this.a.t;
        cfr_renamed_1 = this.a.u;
        cfr_renamed_1 = this.az.P + (this.az.s - this.az.P) * (double)f2;
        cfr_renamed_1 = this.az.Q + (this.az.t - this.az.Q) * (double)f2 + (double)this.aC;
        cfr_renamed_1 = this.az.R + (this.az.u - this.az.R) * (double)f2;
        cfr_renamed_1 = d2 + (cfr_renamed_1 - d2) * (double)cfr_renamed_1;
        cfr_renamed_1 = cfr_renamed_1 + (cfr_renamed_1 - cfr_renamed_1) * (double)cfr_renamed_1;
        cfr_renamed_1 = cfr_renamed_1 + (cfr_renamed_1 - cfr_renamed_1) * (double)cfr_renamed_1;
        int cfr_renamed_0 = this.b(f2);
        int cfr_renamed_2 = cfr_renamed_0 % 65536;
        int cfr_renamed_4 = cfr_renamed_0 / 65536;
        bqs.a(bqs.r, (float)cfr_renamed_2 / 1.0f, (float)cfr_renamed_4 / 1.0f);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.aD.a(this.a, (float)(cfr_renamed_1 -= aw), (float)(cfr_renamed_1 -= ax), (float)(cfr_renamed_1 -= ay), this.a.y, f2);
    }

    @Override
    public void t_() {
        ++this.aA;
        if (this.aA == this.aB) {
            this.J();
        }
    }

    @Override
    public int a() {
        return 3;
    }
}

