/*
 * Decompiled with CFR 0.152.
 */
public class asy {
    private asu a = new asu();
    private asv[] b = new asv[32];
    private asw c;

    public asy(asw asw2) {
        this.c = asw2;
    }

    public asx a(adq adq2, pk pk2, pk pk3, float f2) {
        return this.a(adq2, pk2, pk3.s, pk3.aR().b, pk3.u, f2);
    }

    public asx a(adq adq2, pk pk2, cj cj2, float f2) {
        return this.a(adq2, pk2, (float)cj2.n() + 0.5f, (float)cj2.o() + 0.5f, (float)cj2.p() + 0.5f, f2);
    }

    private asx a(adq adq2, pk pk2, double d2, double d3, double d4, float f2) {
        this.a.a();
        this.c.a(adq2, pk2);
        asv asv2 = this.c.a(pk2);
        cfr_renamed_1 = this.c.a(pk2, d2, d3, d4);
        asx cfr_renamed_0 = this.a(pk2, asv2, cfr_renamed_1, f2);
        this.c.a();
        return cfr_renamed_0;
    }

    private asx a(pk pk2, asv asv2, asv asv3, float f2) {
        asv2.e = 0.0f;
        asv2.g = asv2.f = asv2.b(asv3);
        this.a.a();
        this.a.a(asv2);
        asv asv4 = asv2;
        while (!this.a.e()) {
            cfr_renamed_1 = this.a.c();
            if (cfr_renamed_1.equals(asv3)) {
                return this.a(asv2, asv3);
            }
            if (cfr_renamed_1.b(asv3) < asv4.b(asv3)) {
                asv4 = cfr_renamed_1;
            }
            cfr_renamed_1.i = true;
            int n2 = this.c.a(this.b, pk2, cfr_renamed_1, asv3, f2);
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
                asv asv5 = this.b[cfr_renamed_1];
                float cfr_renamed_0 = cfr_renamed_1.e + cfr_renamed_1.b(asv5);
                if (!(cfr_renamed_0 < f2 * 2.0f) || asv5.a() && !(cfr_renamed_0 < asv5.e)) continue;
                asv5.h = cfr_renamed_1;
                asv5.e = cfr_renamed_0;
                asv5.f = asv5.b(asv3);
                if (asv5.a()) {
                    this.a.a(asv5, asv5.e + asv5.f);
                    continue;
                }
                asv5.g = asv5.e + asv5.f;
                this.a.a(asv5);
            }
        }
        if (asv4 == asv2) {
            return null;
        }
        return this.a(asv2, asv4);
    }

    private asx a(asv asv2, asv asv3) {
        int n2 = 1;
        asv cfr_renamed_0 = asv3;
        while (cfr_renamed_0.h != null) {
            ++n2;
            cfr_renamed_0 = cfr_renamed_0.h;
        }
        asv[] cfr_renamed_2 = new asv[n2];
        cfr_renamed_0 = asv3;
        cfr_renamed_2[--n2] = cfr_renamed_0;
        while (cfr_renamed_0.h != null) {
            cfr_renamed_0 = cfr_renamed_0.h;
            cfr_renamed_2[--n2] = cfr_renamed_0;
        }
        return new asx(cfr_renamed_2);
    }
}

