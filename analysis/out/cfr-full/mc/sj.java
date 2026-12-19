/*
 * Decompiled with CFR 0.152.
 */
public class sj
extends rg {
    private int e;
    private wi f;

    public sj(wi wi2) {
        super(wi2, wi.class, 3.0f, 0.02f);
        this.f = wi2;
    }

    @Override
    public void c() {
        super.c();
        this.e = this.f.cs() && this.b instanceof wi && ((wi)this.b).ct() ? 10 : 0;
    }

    @Override
    public void e() {
        super.e();
        if (this.e > 0) {
            --this.e;
            if (this.e == 0) {
                oq oq2 = this.f.cq();
                for (int i2 = 0; i2 < oq2.o_(); ++i2) {
                    zx cfr_renamed_0;
                    zx zx2 = oq2.a(i2);
                    cfr_renamed_0 = null;
                    if (zx2 != null) {
                        zw zw2 = zx2.b();
                        if ((zw2 == zy.P || zw2 == zy.bS || zw2 == zy.bR) && zx2.b > 3) {
                            int n2 = zx2.b / 2;
                            zx2.b -= n2;
                            cfr_renamed_0 = new zx(zw2, n2, zx2.i());
                        } else if (zw2 == zy.O && zx2.b > 5) {
                            n2 = zx2.b / 2 / 3 * 3;
                            cfr_renamed_1 = n2 / 3;
                            zx2.b -= n2;
                            cfr_renamed_0 = new zx(zy.P, cfr_renamed_1, 0);
                        }
                        if (zx2.b <= 0) {
                            oq2.a(i2, null);
                        }
                    }
                    if (cfr_renamed_0 == null) continue;
                    double d2 = this.f.t - (double)0.3f + (double)this.f.aS();
                    uz cfr_renamed_2 = new uz(this.f.o, this.f.s, d2, this.f.u, cfr_renamed_0);
                    float cfr_renamed_4 = 0.3f;
                    float cfr_renamed_5 = this.f.aK;
                    float cfr_renamed_6 = this.f.z;
                    cfr_renamed_2.v = -ns.a(cfr_renamed_5 / 180.0f * (float)Math.PI) * ns.b(cfr_renamed_6 / 180.0f * (float)Math.PI) * cfr_renamed_4;
                    cfr_renamed_2.x = ns.b(cfr_renamed_5 / 180.0f * (float)Math.PI) * ns.b(cfr_renamed_6 / 180.0f * (float)Math.PI) * cfr_renamed_4;
                    cfr_renamed_2.w = -ns.a(cfr_renamed_6 / 180.0f * (float)Math.PI) * cfr_renamed_4 + 0.1f;
                    cfr_renamed_2.p();
                    this.f.o.d(cfr_renamed_2);
                    break;
                }
            }
        }
    }
}

