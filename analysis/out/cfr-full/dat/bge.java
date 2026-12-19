/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adq
 *  alz
 *  amo
 *  arm
 *  cj
 *  ns
 */
import net.badlion.a.R;
import net.badlion.a.abq;
import net.badlion.a.cM;
import net.badlion.client.Wrapper;

public class bge {
    private bmi[] a = new bmi[2];
    private bmi[] b = new bmi[2];

    public bge() {
        this.a();
    }

    protected void a() {
        bmh bmh2 = ave.A().T();
        this.a[0] = bmh2.a("minecraft:blocks/lava_still");
        this.a[1] = bmh2.a("minecraft:blocks/lava_flow");
        this.b[0] = bmh2.a("minecraft:blocks/water_still");
        this.b[1] = bmh2.a("minecraft:blocks/water_flow");
    }

    public boolean a(adq adq2, alz alz2, cj cj2, bfd bfd2) {
        float f2;
        float f3;
        float f4;
        float f5;
        bfd2.currentFluid = cj2;
        ahv ahv2 = (ahv)alz2.c();
        ahv2.a(adq2, cj2);
        bmi[] bmiArray = ahv2.t() == arm.i ? this.a : this.b;
        int n2 = ahv2.d(adq2, cj2);
        float f6 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f7 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f8 = (float)(n2 & 0xFF) / 255.0f;
        boolean bl2 = ahv2.a(adq2, cj2.a(), cq.b);
        boolean bl3 = ahv2.a(adq2, cj2.b(), cq.a);
        boolean[] blArray = new boolean[]{ahv2.a(adq2, cj2.c(), cq.c), ahv2.a(adq2, cj2.d(), cq.d), ahv2.a(adq2, cj2.e(), cq.e), ahv2.a(adq2, cj2.f(), cq.f)};
        if (!(bl2 || bl3 || blArray[0] || blArray[1] || blArray[2] || blArray[3])) {
            return false;
        }
        if (bfd2 instanceof cM) {
            ((cM)bfd2).c(null);
        }
        boolean bl4 = false;
        float f9 = 0.5f;
        float f10 = 1.0f;
        float f11 = 0.8f;
        float f12 = 0.6f;
        arm arm2 = ahv2.t();
        float f13 = this.a(adq2, cj2, arm2);
        float f14 = this.a(adq2, cj2.d(), arm2);
        float f15 = this.a(adq2, cj2.f().d(), arm2);
        float f16 = this.a(adq2, cj2.f(), arm2);
        double d2 = cj2.n();
        double d3 = cj2.o();
        double d4 = cj2.p();
        float f17 = 0.001f;
        float f18 = 1.0f;
        abq abq2 = Wrapper.getInstance().getActiveModProfile().getPackTweaks();
        if (arm2 != arm.i && abq2.isEnabled()) {
            f18 = abq2.arq();
        }
        if (bl2) {
            float f19;
            float f20;
            float f21;
            float f22;
            float f23;
            float f24;
            bl4 = true;
            bmi bmi2 = bmiArray[0];
            f5 = (float)ahv.a(adq2, cj2, arm2);
            if (f5 > -999.0f) {
                bmi2 = bmiArray[1];
            }
            f13 -= f17;
            f14 -= f17;
            f15 -= f17;
            f16 -= f17;
            if (f5 < -999.0f) {
                f4 = bmi2.a(0.0);
                f24 = bmi2.b(0.0);
                f3 = f4;
                f23 = bmi2.b(16.0);
                f22 = bmi2.a(16.0);
                f21 = f23;
                f20 = f22;
                f19 = f24;
            } else {
                float f25 = ns.a((float)f5) * 0.25f;
                float f26 = ns.b((float)f5) * 0.25f;
                float f27 = 8.0f;
                f4 = bmi2.a(8.0f + (-f26 - f25) * 16.0f);
                f24 = bmi2.b(8.0f + (-f26 + f25) * 16.0f);
                f3 = bmi2.a(8.0f + (-f26 + f25) * 16.0f);
                f23 = bmi2.b(8.0f + (f26 + f25) * 16.0f);
                f22 = bmi2.a(8.0f + (f26 + f25) * 16.0f);
                f21 = bmi2.b(8.0f + (f26 - f25) * 16.0f);
                f20 = bmi2.a(8.0f + (f26 - f25) * 16.0f);
                f19 = bmi2.b(8.0f + (-f26 - f25) * 16.0f);
            }
            int n3 = ahv2.c(adq2, cj2);
            int n4 = n3 >> 16 & 0xFFFF;
            int n5 = n3 & 0xFFFF;
            float f28 = f10 * f6;
            float f29 = f10 * f7;
            f2 = f10 * f8;
            if (R.applyBiomeLiquidBlending(ahv2, adq2, cj2, bfd2, f6, f7, f8, d2, d3, f13, f14, f15, f16, f18, f4, f3, f22, f20, f24, f23, f21, f19, n4, n5, d4)) {
                bfd2.b(d2 + 0.0, d3 + (double)f13, d4 + 0.0).a(f28, f29, f2, f18).a(f4, f24).a(n4, n5).d();
                bfd2.b(d2 + 0.0, d3 + (double)f14, d4 + 1.0).a(f28, f29, f2, f18).a(f3, f23).a(n4, n5).d();
                bfd2.b(d2 + 1.0, d3 + (double)f15, d4 + 1.0).a(f28, f29, f2, f18).a(f22, f21).a(n4, n5).d();
                bfd2.b(d2 + 1.0, d3 + (double)f16, d4 + 0.0).a(f28, f29, f2, f18).a(f20, f19).a(n4, n5).d();
                if (ahv2.g(adq2, cj2.a())) {
                    bfd2.b(d2 + 0.0, d3 + (double)f13, d4 + 0.0).a(f28, f29, f2, f18).a(f4, f24).a(n4, n5).d();
                    bfd2.b(d2 + 1.0, d3 + (double)f16, d4 + 0.0).a(f28, f29, f2, f18).a(f20, f19).a(n4, n5).d();
                    bfd2.b(d2 + 1.0, d3 + (double)f15, d4 + 1.0).a(f28, f29, f2, f18).a(f22, f21).a(n4, n5).d();
                    bfd2.b(d2 + 0.0, d3 + (double)f14, d4 + 1.0).a(f28, f29, f2, f18).a(f3, f23).a(n4, n5).d();
                }
            }
        }
        if (bl3) {
            float f30 = bmiArray[0].e();
            f5 = bmiArray[0].f();
            f4 = bmiArray[0].g();
            f3 = bmiArray[0].h();
            int n6 = ahv2.c(adq2, cj2.b());
            int n7 = n6 >> 16 & 0xFFFF;
            int n8 = n6 & 0xFFFF;
            bfd2.b(d2, d3, d4 + 1.0).a(f9, f9, f9, f18).a(f30, f3).a(n7, n8).d();
            bfd2.b(d2, d3, d4).a(f9, f9, f9, f18).a(f30, f4).a(n7, n8).d();
            bfd2.b(d2 + 1.0, d3, d4).a(f9, f9, f9, f18).a(f5, f4).a(n7, n8).d();
            bfd2.b(d2 + 1.0, d3, d4 + 1.0).a(f9, f9, f9, f18).a(f5, f3).a(n7, n8).d();
            bl4 = true;
        }
        for (int i2 = 0; i2 < 4; ++i2) {
            double d5;
            double d6;
            double d7;
            double d8;
            float f31;
            float f32;
            int n9 = 0;
            int n10 = 0;
            if (i2 == 0) {
                --n10;
            }
            if (i2 == 1) {
                ++n10;
            }
            if (i2 == 2) {
                --n9;
            }
            if (i2 == 3) {
                ++n9;
            }
            cj cj3 = cj2.a(n9, 0, n10);
            bmi bmi3 = bmiArray[1];
            if (!blArray[i2]) continue;
            if (i2 == 0) {
                f32 = f13;
                f31 = f16;
                d8 = d2;
                d7 = d2 + 1.0;
                d6 = d4 + (double)f17;
                d5 = d4 + (double)f17;
            } else if (i2 == 1) {
                f32 = f15;
                f31 = f14;
                d8 = d2 + 1.0;
                d7 = d2;
                d6 = d4 + 1.0 - (double)f17;
                d5 = d4 + 1.0 - (double)f17;
            } else if (i2 == 2) {
                f32 = f14;
                f31 = f13;
                d8 = d2 + (double)f17;
                d7 = d2 + (double)f17;
                d6 = d4 + 1.0;
                d5 = d4;
            } else {
                f32 = f16;
                f31 = f15;
                d8 = d2 + 1.0 - (double)f17;
                d7 = d2 + 1.0 - (double)f17;
                d6 = d4;
                d5 = d4 + 1.0;
            }
            bl4 = true;
            f2 = bmi3.a(0.0);
            float f33 = bmi3.a(8.0);
            float f34 = bmi3.b((1.0f - f32) * 16.0f * 0.5f);
            float f35 = bmi3.b((1.0f - f31) * 16.0f * 0.5f);
            float f36 = bmi3.b(8.0);
            int n11 = ahv2.c(adq2, cj3);
            int n12 = n11 >> 16 & 0xFFFF;
            int n13 = n11 & 0xFFFF;
            float f37 = i2 < 2 ? f11 : f12;
            float f38 = f10 * f37 * f6;
            float f39 = f10 * f37 * f7;
            float f40 = f10 * f37 * f8;
            bfd2.b(d8, d3 + (double)f32, d6).a(f38, f39, f40, f18).a(f2, f34).a(n12, n13).d();
            bfd2.b(d7, d3 + (double)f31, d5).a(f38, f39, f40, f18).a(f33, f35).a(n12, n13).d();
            bfd2.b(d7, d3 + 0.0, d5).a(f38, f39, f40, f18).a(f33, f36).a(n12, n13).d();
            bfd2.b(d8, d3 + 0.0, d6).a(f38, f39, f40, f18).a(f2, f36).a(n12, n13).d();
            bfd2.b(d8, d3 + 0.0, d6).a(f38, f39, f40, f18).a(f2, f36).a(n12, n13).d();
            bfd2.b(d7, d3 + 0.0, d5).a(f38, f39, f40, f18).a(f33, f36).a(n12, n13).d();
            bfd2.b(d7, d3 + (double)f31, d5).a(f38, f39, f40, f18).a(f33, f35).a(n12, n13).d();
            bfd2.b(d8, d3 + (double)f32, d6).a(f38, f39, f40, f18).a(f2, f34).a(n12, n13).d();
        }
        return bl4;
    }

    private float a(adq adq2, cj cj2, arm arm2) {
        int n2 = 0;
        float f2 = 0.0f;
        for (int i2 = 0; i2 < 4; ++i2) {
            cj cj3 = cj2.a(-(i2 & 1), 0, -(i2 >> 1 & 1));
            if (adq2.p(cj3.a()).c().t() == arm2) {
                return 1.0f;
            }
            alz alz2 = adq2.p(cj3);
            arm arm3 = alz2.c().t();
            if (arm3 != arm2) {
                if (arm3.a()) continue;
                f2 += 1.0f;
                ++n2;
                continue;
            }
            int n3 = (Integer)alz2.b((amo)ahv.b);
            if (n3 >= 8 || n3 == 0) {
                f2 += ahv.b(n3) * 10.0f;
                n2 += 10;
            }
            f2 += ahv.b(n3);
            ++n2;
        }
        return 1.0f - f2 / (float)n2;
    }
}

