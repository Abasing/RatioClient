/*
 * Decompiled with CFR 0.152.
 */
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
        float cfr_renamed_32;
        float cfr_renamed_33;
        float cfr_renamed_27;
        bmi cfr_renamed_34;
        ahv ahv2 = (ahv)alz2.c();
        ahv2.a(adq2, cj2);
        bmi[] cfr_renamed_0 = ahv2.t() == arm.i ? this.a : this.b;
        int cfr_renamed_2 = ahv2.d(adq2, cj2);
        float cfr_renamed_4 = (float)(cfr_renamed_2 >> 16 & 0xFF) / 255.0f;
        float cfr_renamed_5 = (float)(cfr_renamed_2 >> 8 & 0xFF) / 255.0f;
        float cfr_renamed_6 = (float)(cfr_renamed_2 & 0xFF) / 255.0f;
        boolean cfr_renamed_7 = ahv2.a(adq2, cj2.a(), cq.b);
        boolean cfr_renamed_8 = ahv2.a(adq2, cj2.b(), cq.a);
        boolean[] cfr_renamed_9 = new boolean[]{ahv2.a(adq2, cj2.c(), cq.c), ahv2.a(adq2, cj2.d(), cq.d), ahv2.a(adq2, cj2.e(), cq.e), ahv2.a(adq2, cj2.f(), cq.f)};
        if (!(cfr_renamed_7 || cfr_renamed_8 || cfr_renamed_9[0] || cfr_renamed_9[1] || cfr_renamed_9[2] || cfr_renamed_9[3])) {
            return false;
        }
        boolean cfr_renamed_10 = false;
        float cfr_renamed_11 = 0.5f;
        float cfr_renamed_12 = 1.0f;
        float cfr_renamed_3 = 0.8f;
        float cfr_renamed_13 = 0.6f;
        arm cfr_renamed_14 = ahv2.t();
        float cfr_renamed_15 = this.a(adq2, cj2, cfr_renamed_14);
        float cfr_renamed_21 = this.a(adq2, cj2.d(), cfr_renamed_14);
        float cfr_renamed_22 = this.a(adq2, cj2.f().d(), cfr_renamed_14);
        float cfr_renamed_23 = this.a(adq2, cj2.f(), cfr_renamed_14);
        double cfr_renamed_24 = cj2.n();
        double cfr_renamed_25 = cj2.o();
        double cfr_renamed_17 = cj2.p();
        float cfr_renamed_26 = 0.001f;
        if (cfr_renamed_7) {
            cfr_renamed_10 = true;
            cfr_renamed_34 = cfr_renamed_0[0];
            cfr_renamed_27 = (float)ahv.a(adq2, cj2, cfr_renamed_14);
            if (cfr_renamed_27 > -999.0f) {
                cfr_renamed_34 = cfr_renamed_0[1];
            }
            cfr_renamed_15 -= cfr_renamed_26;
            cfr_renamed_21 -= cfr_renamed_26;
            cfr_renamed_22 -= cfr_renamed_26;
            cfr_renamed_23 -= cfr_renamed_26;
            if (cfr_renamed_27 < -999.0f) {
                cfr_renamed_33 = cfr_renamed_34.a(0.0);
                cfr_renamed_1 = cfr_renamed_34.b(0.0);
                cfr_renamed_19 = cfr_renamed_33;
                cfr_renamed_1 = cfr_renamed_34.b(16.0);
                cfr_renamed_35 = cfr_renamed_34.a(16.0);
                cfr_renamed_1 = cfr_renamed_1;
                cfr_renamed_1 = cfr_renamed_35;
                cfr_renamed_1 = cfr_renamed_1;
            } else {
                float f2 = ns.a(cfr_renamed_27) * 0.25f;
                cfr_renamed_1 = ns.b(cfr_renamed_27) * 0.25f;
                cfr_renamed_1 = 8.0f;
                cfr_renamed_33 = cfr_renamed_34.a(8.0f + (-cfr_renamed_1 - f2) * 16.0f);
                cfr_renamed_1 = cfr_renamed_34.b(8.0f + (-cfr_renamed_1 + f2) * 16.0f);
                cfr_renamed_19 = cfr_renamed_34.a(8.0f + (-cfr_renamed_1 + f2) * 16.0f);
                cfr_renamed_1 = cfr_renamed_34.b(8.0f + (cfr_renamed_1 + f2) * 16.0f);
                cfr_renamed_35 = cfr_renamed_34.a(8.0f + (cfr_renamed_1 + f2) * 16.0f);
                cfr_renamed_1 = cfr_renamed_34.b(8.0f + (cfr_renamed_1 - f2) * 16.0f);
                cfr_renamed_1 = cfr_renamed_34.a(8.0f + (cfr_renamed_1 - f2) * 16.0f);
                cfr_renamed_1 = cfr_renamed_34.b(8.0f + (-cfr_renamed_1 - f2) * 16.0f);
            }
            int cfr_renamed_28 = ahv2.c(adq2, cj2);
            int cfr_renamed_29 = cfr_renamed_28 >> 16 & 0xFFFF;
            int cfr_renamed_30 = cfr_renamed_28 & 0xFFFF;
            float cfr_renamed_31 = cfr_renamed_12 * cfr_renamed_4;
            float cfr_renamed_36 = cfr_renamed_12 * cfr_renamed_5;
            cfr_renamed_32 = cfr_renamed_12 * cfr_renamed_6;
            bfd2.b(cfr_renamed_24 + 0.0, cfr_renamed_25 + (double)cfr_renamed_15, cfr_renamed_17 + 0.0).a(cfr_renamed_31, cfr_renamed_36, cfr_renamed_32, 1.0f).a(cfr_renamed_33, cfr_renamed_1).a(cfr_renamed_29, cfr_renamed_30).d();
            bfd2.b(cfr_renamed_24 + 0.0, cfr_renamed_25 + (double)cfr_renamed_21, cfr_renamed_17 + 1.0).a(cfr_renamed_31, cfr_renamed_36, cfr_renamed_32, 1.0f).a(cfr_renamed_19, cfr_renamed_1).a(cfr_renamed_29, cfr_renamed_30).d();
            bfd2.b(cfr_renamed_24 + 1.0, cfr_renamed_25 + (double)cfr_renamed_22, cfr_renamed_17 + 1.0).a(cfr_renamed_31, cfr_renamed_36, cfr_renamed_32, 1.0f).a(cfr_renamed_35, cfr_renamed_1).a(cfr_renamed_29, cfr_renamed_30).d();
            bfd2.b(cfr_renamed_24 + 1.0, cfr_renamed_25 + (double)cfr_renamed_23, cfr_renamed_17 + 0.0).a(cfr_renamed_31, cfr_renamed_36, cfr_renamed_32, 1.0f).a(cfr_renamed_1, cfr_renamed_1).a(cfr_renamed_29, cfr_renamed_30).d();
            if (ahv2.g(adq2, cj2.a())) {
                bfd2.b(cfr_renamed_24 + 0.0, cfr_renamed_25 + (double)cfr_renamed_15, cfr_renamed_17 + 0.0).a(cfr_renamed_31, cfr_renamed_36, cfr_renamed_32, 1.0f).a(cfr_renamed_33, cfr_renamed_1).a(cfr_renamed_29, cfr_renamed_30).d();
                bfd2.b(cfr_renamed_24 + 1.0, cfr_renamed_25 + (double)cfr_renamed_23, cfr_renamed_17 + 0.0).a(cfr_renamed_31, cfr_renamed_36, cfr_renamed_32, 1.0f).a(cfr_renamed_1, cfr_renamed_1).a(cfr_renamed_29, cfr_renamed_30).d();
                bfd2.b(cfr_renamed_24 + 1.0, cfr_renamed_25 + (double)cfr_renamed_22, cfr_renamed_17 + 1.0).a(cfr_renamed_31, cfr_renamed_36, cfr_renamed_32, 1.0f).a(cfr_renamed_35, cfr_renamed_1).a(cfr_renamed_29, cfr_renamed_30).d();
                bfd2.b(cfr_renamed_24 + 0.0, cfr_renamed_25 + (double)cfr_renamed_21, cfr_renamed_17 + 1.0).a(cfr_renamed_31, cfr_renamed_36, cfr_renamed_32, 1.0f).a(cfr_renamed_19, cfr_renamed_1).a(cfr_renamed_29, cfr_renamed_30).d();
            }
        }
        if (cfr_renamed_8) {
            cfr_renamed_27 = cfr_renamed_0[0].e();
            cfr_renamed_33 = cfr_renamed_0[0].f();
            float cfr_renamed_19 = cfr_renamed_0[0].g();
            float cfr_renamed_35 = cfr_renamed_0[0].h();
            int cfr_renamed_37 = ahv2.c(adq2, cj2.b());
            int cfr_renamed_38 = cfr_renamed_37 >> 16 & 0xFFFF;
            int cfr_renamed_39 = cfr_renamed_37 & 0xFFFF;
            bfd2.b(cfr_renamed_24, cfr_renamed_25, cfr_renamed_17 + 1.0).a(cfr_renamed_11, cfr_renamed_11, cfr_renamed_11, 1.0f).a(cfr_renamed_27, cfr_renamed_35).a(cfr_renamed_38, cfr_renamed_39).d();
            bfd2.b(cfr_renamed_24, cfr_renamed_25, cfr_renamed_17).a(cfr_renamed_11, cfr_renamed_11, cfr_renamed_11, 1.0f).a(cfr_renamed_27, cfr_renamed_19).a(cfr_renamed_38, cfr_renamed_39).d();
            bfd2.b(cfr_renamed_24 + 1.0, cfr_renamed_25, cfr_renamed_17).a(cfr_renamed_11, cfr_renamed_11, cfr_renamed_11, 1.0f).a(cfr_renamed_33, cfr_renamed_19).a(cfr_renamed_38, cfr_renamed_39).d();
            bfd2.b(cfr_renamed_24 + 1.0, cfr_renamed_25, cfr_renamed_17 + 1.0).a(cfr_renamed_11, cfr_renamed_11, cfr_renamed_11, 1.0f).a(cfr_renamed_33, cfr_renamed_35).a(cfr_renamed_38, cfr_renamed_39).d();
            cfr_renamed_10 = true;
        }
        for (int cfr_renamed_40 = 0; cfr_renamed_40 < 4; ++cfr_renamed_40) {
            double cfr_renamed_41;
            double cfr_renamed_42;
            double cfr_renamed_43;
            double cfr_renamed_44;
            int n2 = 0;
            cfr_renamed_1 = 0;
            if (cfr_renamed_40 == 0) {
                --cfr_renamed_1;
            }
            if (cfr_renamed_40 == 1) {
                ++cfr_renamed_1;
            }
            if (cfr_renamed_40 == 2) {
                --n2;
            }
            if (cfr_renamed_40 == 3) {
                ++n2;
            }
            cj cfr_renamed_45 = cj2.a(n2, 0, cfr_renamed_1);
            cfr_renamed_34 = cfr_renamed_0[1];
            if (!cfr_renamed_9[cfr_renamed_40]) continue;
            if (cfr_renamed_40 == 0) {
                float f3 = cfr_renamed_15;
                cfr_renamed_1 = cfr_renamed_23;
                cfr_renamed_44 = cfr_renamed_24;
                cfr_renamed_43 = cfr_renamed_24 + 1.0;
                cfr_renamed_42 = cfr_renamed_17 + (double)cfr_renamed_26;
                cfr_renamed_41 = cfr_renamed_17 + (double)cfr_renamed_26;
            } else if (cfr_renamed_40 == 1) {
                f3 = cfr_renamed_22;
                cfr_renamed_1 = cfr_renamed_21;
                cfr_renamed_44 = cfr_renamed_24 + 1.0;
                cfr_renamed_43 = cfr_renamed_24;
                cfr_renamed_42 = cfr_renamed_17 + 1.0 - (double)cfr_renamed_26;
                cfr_renamed_41 = cfr_renamed_17 + 1.0 - (double)cfr_renamed_26;
            } else if (cfr_renamed_40 == 2) {
                f3 = cfr_renamed_21;
                cfr_renamed_1 = cfr_renamed_15;
                cfr_renamed_44 = cfr_renamed_24 + (double)cfr_renamed_26;
                cfr_renamed_43 = cfr_renamed_24 + (double)cfr_renamed_26;
                cfr_renamed_42 = cfr_renamed_17 + 1.0;
                cfr_renamed_41 = cfr_renamed_17;
            } else {
                f3 = cfr_renamed_23;
                cfr_renamed_1 = cfr_renamed_22;
                cfr_renamed_44 = cfr_renamed_24 + 1.0 - (double)cfr_renamed_26;
                cfr_renamed_43 = cfr_renamed_24 + 1.0 - (double)cfr_renamed_26;
                cfr_renamed_42 = cfr_renamed_17;
                cfr_renamed_41 = cfr_renamed_17 + 1.0;
            }
            cfr_renamed_10 = true;
            cfr_renamed_32 = cfr_renamed_34.a(0.0);
            cfr_renamed_1 = cfr_renamed_34.a(8.0);
            cfr_renamed_1 = cfr_renamed_34.b((1.0f - f3) * 16.0f * 0.5f);
            cfr_renamed_1 = cfr_renamed_34.b((1.0f - cfr_renamed_1) * 16.0f * 0.5f);
            cfr_renamed_1 = cfr_renamed_34.b(8.0);
            int n3 = ahv2.c(adq2, cfr_renamed_45);
            cfr_renamed_1 = n3 >> 16 & 0xFFFF;
            cfr_renamed_1 = n3 & 0xFFFF;
            float cfr_renamed_46 = cfr_renamed_40 < 2 ? cfr_renamed_3 : cfr_renamed_13;
            float cfr_renamed_47 = cfr_renamed_12 * cfr_renamed_46 * cfr_renamed_4;
            float cfr_renamed_48 = cfr_renamed_12 * cfr_renamed_46 * cfr_renamed_5;
            float cfr_renamed_49 = cfr_renamed_12 * cfr_renamed_46 * cfr_renamed_6;
            bfd2.b(cfr_renamed_44, cfr_renamed_25 + (double)f3, cfr_renamed_42).a(cfr_renamed_47, cfr_renamed_48, cfr_renamed_49, 1.0f).a(cfr_renamed_32, cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).d();
            bfd2.b(cfr_renamed_43, cfr_renamed_25 + (double)cfr_renamed_1, cfr_renamed_41).a(cfr_renamed_47, cfr_renamed_48, cfr_renamed_49, 1.0f).a(cfr_renamed_1, cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).d();
            bfd2.b(cfr_renamed_43, cfr_renamed_25 + 0.0, cfr_renamed_41).a(cfr_renamed_47, cfr_renamed_48, cfr_renamed_49, 1.0f).a(cfr_renamed_1, cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).d();
            bfd2.b(cfr_renamed_44, cfr_renamed_25 + 0.0, cfr_renamed_42).a(cfr_renamed_47, cfr_renamed_48, cfr_renamed_49, 1.0f).a(cfr_renamed_32, cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).d();
            bfd2.b(cfr_renamed_44, cfr_renamed_25 + 0.0, cfr_renamed_42).a(cfr_renamed_47, cfr_renamed_48, cfr_renamed_49, 1.0f).a(cfr_renamed_32, cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).d();
            bfd2.b(cfr_renamed_43, cfr_renamed_25 + 0.0, cfr_renamed_41).a(cfr_renamed_47, cfr_renamed_48, cfr_renamed_49, 1.0f).a(cfr_renamed_1, cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).d();
            bfd2.b(cfr_renamed_43, cfr_renamed_25 + (double)cfr_renamed_1, cfr_renamed_41).a(cfr_renamed_47, cfr_renamed_48, cfr_renamed_49, 1.0f).a(cfr_renamed_1, cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).d();
            bfd2.b(cfr_renamed_44, cfr_renamed_25 + (double)f3, cfr_renamed_42).a(cfr_renamed_47, cfr_renamed_48, cfr_renamed_49, 1.0f).a(cfr_renamed_32, cfr_renamed_1).a(cfr_renamed_1, cfr_renamed_1).d();
        }
        return cfr_renamed_10;
    }

    private float a(adq adq2, cj cj2, arm arm2) {
        int n2 = 0;
        float cfr_renamed_0 = 0.0f;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 4; ++cfr_renamed_1) {
            cj cj3 = cj2.a(-(cfr_renamed_1 & 1), 0, -(cfr_renamed_1 >> 1 & 1));
            if (adq2.p(cj3.a()).c().t() == arm2) {
                return 1.0f;
            }
            alz cfr_renamed_2 = adq2.p(cj3);
            arm cfr_renamed_4 = cfr_renamed_2.c().t();
            if (cfr_renamed_4 == arm2) {
                int n3 = cfr_renamed_2.b(ahv.b);
                if (n3 >= 8 || n3 == 0) {
                    cfr_renamed_0 += ahv.b(n3) * 10.0f;
                    n2 += 10;
                }
                cfr_renamed_0 += ahv.b(n3);
                ++n2;
                continue;
            }
            if (cfr_renamed_4.a()) continue;
            cfr_renamed_0 += 1.0f;
            ++n2;
        }
        return 1.0f - cfr_renamed_0 / (float)n2;
    }
}

