/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class zz
extends zw {
    public zz() {
        this.a(yz.i);
    }

    @Override
    public boolean a(zx zx2, wn wn2, adm adm2, cj cj2, cq cq2, float f2, float f3, float f4) {
        afh afh2 = adm2.p(cj2).c();
        if (afh2 instanceof agt) {
            if (adm2.D) {
                return true;
            }
            zz.a(wn2, adm2, cj2);
            return true;
        }
        return false;
    }

    public static boolean a(wn wn2, adm adm2, cj cj2) {
        up up2 = up.b(adm2, cj2);
        boolean cfr_renamed_0 = false;
        double cfr_renamed_2 = 7.0;
        int cfr_renamed_4 = cj2.n();
        int cfr_renamed_5 = cj2.o();
        int cfr_renamed_6 = cj2.p();
        List<ps> cfr_renamed_7 = adm2.a(ps.class, new aug((double)cfr_renamed_4 - cfr_renamed_2, (double)cfr_renamed_5 - cfr_renamed_2, (double)cfr_renamed_6 - cfr_renamed_2, (double)cfr_renamed_4 + cfr_renamed_2, (double)cfr_renamed_5 + cfr_renamed_2, (double)cfr_renamed_6 + cfr_renamed_2));
        for (ps ps22 : cfr_renamed_7) {
            ps ps22;
            if (!ps22.cc() || ps22.cd() != wn2) continue;
            if (up2 == null) {
                up2 = up.a(adm2, cj2);
            }
            ps22.a((pk)up2, true);
            cfr_renamed_0 = true;
        }
        return cfr_renamed_0;
    }
}

