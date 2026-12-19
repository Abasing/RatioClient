/*
 * Decompiled with CFR 0.152.
 */
public class zj
extends zw {
    public zj() {
        this.a(yz.f);
    }

    @Override
    public boolean a(zx zx2, wn wn2, adm adm2, cj cj22, cq cq2, float f2, float f3, float f4) {
        alz alz2 = adm2.p(cj22);
        if (wn2.a(cj22.a(cq2), cq2, zx2) && alz2.c() == afi.bG && !alz2.b(ago.b).booleanValue()) {
            Object cfr_renamed_8;
            if (adm2.D) {
                return true;
            }
            adm2.a(cj22, alz2.a(ago.b, true), 2);
            adm2.e(cj22, afi.bG);
            --zx2.b;
            for (int i2 = 0; i2 < 16; ++i2) {
                double d2 = (float)cj22.n() + (5.0f + g.nextFloat() * 6.0f) / 16.0f;
                cfr_renamed_1 = (float)cj22.o() + 0.8125f;
                cfr_renamed_1 = (float)cj22.p() + (5.0f + g.nextFloat() * 6.0f) / 16.0f;
                cfr_renamed_1 = 0.0;
                cfr_renamed_1 = 0.0;
                cfr_renamed_1 = 0.0;
                adm2.a(cy.l, d2, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, new int[0]);
            }
            cq cfr_renamed_0 = alz2.b(ago.a);
            int cfr_renamed_2 = 0;
            int cfr_renamed_4 = 0;
            boolean cfr_renamed_5 = false;
            boolean cfr_renamed_6 = true;
            cq cfr_renamed_7 = cfr_renamed_0.e();
            for (int i3 = -2; i3 <= 2; ++i3) {
                cj cj3 = cj22.a(cfr_renamed_7, i3);
                cfr_renamed_8 = adm2.p(cj3);
                if (cfr_renamed_8.c() != afi.bG) continue;
                if (!cfr_renamed_8.b(ago.b).booleanValue()) {
                    cfr_renamed_6 = false;
                    break;
                }
                cfr_renamed_4 = i3;
                if (cfr_renamed_5) continue;
                cfr_renamed_2 = i3;
                cfr_renamed_5 = true;
            }
            if (cfr_renamed_6 && cfr_renamed_4 == cfr_renamed_2 + 2) {
                int cfr_renamed_9;
                cfr_renamed_1 = cj22.a(cfr_renamed_0, 4);
                for (cfr_renamed_9 = cfr_renamed_2; cfr_renamed_9 <= cfr_renamed_4; ++cfr_renamed_9) {
                    cfr_renamed_8 = cfr_renamed_1.a(cfr_renamed_7, cfr_renamed_9);
                    alz alz3 = adm2.p((cj)cfr_renamed_8);
                    if (alz3.c() == afi.bG && alz3.b(ago.b).booleanValue()) continue;
                    cfr_renamed_6 = false;
                    break;
                }
                block3: for (cfr_renamed_9 = cfr_renamed_2 - 1; cfr_renamed_9 <= cfr_renamed_4 + 1; cfr_renamed_9 += 4) {
                    cj cj22;
                    cfr_renamed_1 = cj22.a(cfr_renamed_7, cfr_renamed_9);
                    for (int i4 = 1; i4 <= 3; ++i4) {
                        cj cj4 = cfr_renamed_1.a(cfr_renamed_0, i4);
                        alz cfr_renamed_10 = adm2.p(cj4);
                        if (cfr_renamed_10.c() == afi.bG && cfr_renamed_10.b(ago.b).booleanValue()) continue;
                        cfr_renamed_6 = false;
                        continue block3;
                    }
                }
                if (cfr_renamed_6) {
                    for (cfr_renamed_9 = cfr_renamed_2; cfr_renamed_9 <= cfr_renamed_4; ++cfr_renamed_9) {
                        cfr_renamed_1 = cj22.a(cfr_renamed_7, cfr_renamed_9);
                        for (int cfr_renamed_11 = 1; cfr_renamed_11 <= 3; ++cfr_renamed_11) {
                            cfr_renamed_1 = cfr_renamed_1.a(cfr_renamed_0, cfr_renamed_11);
                            adm2.a(cfr_renamed_1, afi.bF.Q(), 2);
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public zx a(zx zx22, adm adm2, wn wn2) {
        zx zx22;
        auh auh2 = this.a(adm2, wn2, false);
        if (auh2 != null && auh2.a == auh.a.b && adm2.p(auh2.a()).c() == afi.bG) {
            return zx22;
        }
        if (!adm2.D && (cfr_renamed_1 = adm2.a("Stronghold", new cj(wn2))) != null) {
            wr wr2 = new wr(adm2, wn2.s, wn2.t, wn2.u);
            wr2.a(cfr_renamed_1);
            adm2.d(wr2);
            adm2.a((pk)wn2, "random.bow", 0.5f, 0.4f / (g.nextFloat() * 0.4f + 0.8f));
            adm2.a(null, 1002, new cj(wn2), 0);
            if (!wn2.bA.d) {
                --zx22.b;
            }
            wn2.b(na.ad[zw.b(this)]);
        }
        return zx22;
    }
}

