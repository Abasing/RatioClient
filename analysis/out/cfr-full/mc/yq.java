/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class yq
extends zw {
    public yq() {
        this.h = 1;
        this.a(yz.e);
    }

    @Override
    public zx a(zx zx2, adm adm2, wn wn2) {
        pk cfr_renamed_3;
        float f2 = 1.0f;
        cfr_renamed_1 = wn2.B + (wn2.z - wn2.B) * f2;
        cfr_renamed_1 = wn2.A + (wn2.y - wn2.A) * f2;
        double cfr_renamed_0 = wn2.p + (wn2.s - wn2.p) * (double)f2;
        double cfr_renamed_2 = wn2.q + (wn2.t - wn2.q) * (double)f2 + (double)wn2.aS();
        double cfr_renamed_4 = wn2.r + (wn2.u - wn2.r) * (double)f2;
        aui cfr_renamed_5 = new aui(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4);
        cfr_renamed_1 = ns.b(-cfr_renamed_1 * ((float)Math.PI / 180) - (float)Math.PI);
        cfr_renamed_1 = ns.a(-cfr_renamed_1 * ((float)Math.PI / 180) - (float)Math.PI);
        cfr_renamed_1 = cfr_renamed_1 * (cfr_renamed_1 = -ns.b(-cfr_renamed_1 * ((float)Math.PI / 180)));
        aui cfr_renamed_6 = cfr_renamed_5.b((double)cfr_renamed_1 * (cfr_renamed_1 = 5.0), (double)(cfr_renamed_1 = (cfr_renamed_1 = ns.a(-cfr_renamed_1 * ((float)Math.PI / 180)))) * cfr_renamed_1, (double)(cfr_renamed_1 = cfr_renamed_1 * cfr_renamed_1) * cfr_renamed_1);
        auh cfr_renamed_7 = adm2.a(cfr_renamed_5, cfr_renamed_6, true);
        if (cfr_renamed_7 == null) {
            return zx2;
        }
        aui cfr_renamed_8 = wn2.d(f2);
        boolean cfr_renamed_9 = false;
        cfr_renamed_1 = 1.0f;
        List<pk> cfr_renamed_10 = adm2.b(wn2, wn2.aR().a(cfr_renamed_8.a * cfr_renamed_1, cfr_renamed_8.b * cfr_renamed_1, cfr_renamed_8.c * cfr_renamed_1).b(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1));
        for (int i2 = 0; i2 < cfr_renamed_10.size(); ++i2) {
            cfr_renamed_3 = cfr_renamed_10.get(i2);
            if (!cfr_renamed_3.ad()) continue;
            float cfr_renamed_11 = cfr_renamed_3.ao();
            aug cfr_renamed_12 = cfr_renamed_3.aR().b(cfr_renamed_11, cfr_renamed_11, cfr_renamed_11);
            if (!cfr_renamed_12.a(cfr_renamed_5)) continue;
            cfr_renamed_9 = true;
        }
        if (cfr_renamed_9) {
            return zx2;
        }
        if (cfr_renamed_7.a == auh.a.b) {
            cj cj2 = cfr_renamed_7.a();
            if (adm2.p(cj2).c() == afi.aH) {
                cj2 = cj2.b();
            }
            cfr_renamed_3 = new ux(adm2, (float)cj2.n() + 0.5f, (float)cj2.o() + 1.0f, (float)cj2.p() + 0.5f);
            ((ux)cfr_renamed_3).y = ((ns.c((double)(wn2.y * 4.0f / 360.0f) + 0.5) & 3) - 1) * 90;
            if (!adm2.a(cfr_renamed_3, cfr_renamed_3.aR().b(-0.1, -0.1, -0.1)).isEmpty()) {
                return zx2;
            }
            if (!adm2.D) {
                adm2.d(cfr_renamed_3);
            }
            if (!wn2.bA.d) {
                --zx2.b;
            }
            wn2.b(na.ad[zw.b(this)]);
        }
        return zx2;
    }
}

