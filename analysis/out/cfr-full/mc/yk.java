/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Random;

public class yk
extends zw {
    public yk() {
        this.a(yz.c);
    }

    @Override
    public boolean a(zx zx22, wn wn2, adm adm22, cj cj2, cq cq2, float f2, float f3, float f4) {
        zx zx22;
        if (cq2 == cq.a) {
            return false;
        }
        boolean bl2 = adm22.p(cj2).c().a(adm22, cj2);
        cj cj3 = cfr_renamed_1 = bl2 ? cj2 : cj2.a(cq2);
        if (!wn2.a(cfr_renamed_1, cq2, zx22)) {
            return false;
        }
        cj cfr_renamed_0 = cfr_renamed_1.a();
        cfr_renamed_1 = !adm22.d(cfr_renamed_1) && !adm22.p(cfr_renamed_1).c().a(adm22, cfr_renamed_1);
        if (cfr_renamed_1 |= !adm22.d(cfr_renamed_0) && !adm22.p(cfr_renamed_0).c().a(adm22, cfr_renamed_0)) {
            return false;
        }
        double cfr_renamed_2 = cfr_renamed_1.n();
        List<pk> cfr_renamed_4 = adm22.b(null, aug.a(cfr_renamed_2, cfr_renamed_1 = (double)cfr_renamed_1.o(), cfr_renamed_1 = (double)cfr_renamed_1.p(), cfr_renamed_2 + 1.0, cfr_renamed_1 + 2.0, cfr_renamed_1 + 1.0));
        if (cfr_renamed_4.size() > 0) {
            return false;
        }
        if (!adm22.D) {
            adm adm22;
            adm22.g(cfr_renamed_1);
            adm22.g(cfr_renamed_0);
            um um2 = new um(adm22, cfr_renamed_2 + 0.5, cfr_renamed_1, cfr_renamed_1 + 0.5);
            float cfr_renamed_5 = (float)ns.d((ns.g(wn2.y - 180.0f) + 22.5f) / 45.0f) * 45.0f;
            um2.b(cfr_renamed_2 + 0.5, cfr_renamed_1, cfr_renamed_1 + 0.5, cfr_renamed_5, 0.0f);
            this.a(um2, adm22.s);
            dn cfr_renamed_6 = zx22.o();
            if (cfr_renamed_6 != null && cfr_renamed_6.b("EntityTag", 10)) {
                dn dn2 = new dn();
                um2.d(dn2);
                dn2.a(cfr_renamed_6.m("EntityTag"));
                um2.f(dn2);
            }
            adm22.d(um2);
        }
        --zx22.b;
        return true;
    }

    private void a(um um2, Random random) {
        dc dc2 = um2.t();
        float cfr_renamed_0 = random.nextFloat() * 5.0f;
        float cfr_renamed_2 = random.nextFloat() * 20.0f - 10.0f;
        cfr_renamed_1 = new dc(dc2.b() + cfr_renamed_0, dc2.c() + cfr_renamed_2, dc2.d());
        um2.a(cfr_renamed_1);
        dc2 = um2.u();
        cfr_renamed_0 = random.nextFloat() * 10.0f - 5.0f;
        cfr_renamed_1 = new dc(dc2.b(), dc2.c() + cfr_renamed_0, dc2.d());
        um2.b(cfr_renamed_1);
    }
}

