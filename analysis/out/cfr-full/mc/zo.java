/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

public class zo
extends zw {
    @Override
    public boolean a(zx zx2, wn wn2, adm adm2, cj cj2, cq cq2, float f2, float f3, float f4) {
        if (!adm2.D) {
            wt wt2 = new wt(adm2, (float)cj2.n() + f2, (float)cj2.o() + f3, (float)cj2.p() + f4, zx2);
            adm2.d(wt2);
            if (!wn2.bA.d) {
                --zx2.b;
            }
            return true;
        }
        return false;
    }

    @Override
    public void a(zx zx2, wn wn2, List<String> list2, boolean bl2) {
        if (!zx2.n()) {
            return;
        }
        dn dn2 = zx2.o().m("Fireworks");
        if (dn2 == null) {
            return;
        }
        if (dn2.b("Flight", 99)) {
            list2.add(di.a("item.fireworks.flight") + " " + dn2.d("Flight"));
        }
        if ((cfr_renamed_1 = dn2.c("Explosions", 10)) != null && cfr_renamed_1.c() > 0) {
            for (int i2 = 0; i2 < cfr_renamed_1.c(); ++i2) {
                List<String> list2;
                dn dn3 = cfr_renamed_1.b(i2);
                ArrayList cfr_renamed_0 = Lists.newArrayList();
                zn.a(dn3, cfr_renamed_0);
                if (cfr_renamed_0.size() <= 0) continue;
                for (int i3 = 1; i3 < cfr_renamed_0.size(); ++i3) {
                    cfr_renamed_0.set(i3, "  " + (String)cfr_renamed_0.get(i3));
                }
                list2.addAll(cfr_renamed_0);
            }
        }
    }
}

