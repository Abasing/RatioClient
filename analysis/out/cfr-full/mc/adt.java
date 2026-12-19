/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Random;
import java.util.Set;

public final class adt {
    private static final int a = (int)Math.pow(17.0, 2.0);
    private final Set<adg> b = Sets.newHashSet();

    public int a(le le2, boolean bl2, boolean bl3, boolean bl4) {
        Object cfr_renamed_17;
        if (!bl2 && !bl3) {
            return 0;
        }
        this.b.clear();
        int n2 = 0;
        for (Object cfr_renamed_17 : le2.j) {
            if (((wn)cfr_renamed_17).v()) continue;
            int n3 = ns.c(((wn)cfr_renamed_17).s / 16.0);
            cfr_renamed_1 = ns.c(((wn)cfr_renamed_17).u / 16.0);
            cfr_renamed_1 = 8;
            for (cfr_renamed_1 = -cfr_renamed_1; cfr_renamed_1 <= cfr_renamed_1; ++cfr_renamed_1) {
                for (cfr_renamed_1 = -cfr_renamed_1; cfr_renamed_1 <= cfr_renamed_1; ++cfr_renamed_1) {
                    cfr_renamed_1 = cfr_renamed_1 == -cfr_renamed_1 || cfr_renamed_1 == cfr_renamed_1 || cfr_renamed_1 == -cfr_renamed_1 || cfr_renamed_1 == cfr_renamed_1 ? 1 : 0;
                    adg adg2 = new adg(cfr_renamed_1 + n3, cfr_renamed_1 + cfr_renamed_1);
                    if (this.b.contains(adg2)) continue;
                    ++n2;
                    if (cfr_renamed_1 != 0 || !le2.af().a(adg2)) continue;
                    this.b.add(adg2);
                }
            }
        }
        int n4 = 0;
        cfr_renamed_17 = le2.M();
        for (pt pt2 : pt.values()) {
            if (pt2.d() && !bl3 || !pt2.d() && !bl2 || pt2.e() && !bl4 || (cfr_renamed_1 = le2.a(pt2.a())) > (cfr_renamed_1 = pt2.b() * n2 / a)) continue;
            block6: for (adg adg3 : this.b) {
                cj cj2 = adt.a(le2, adg3.a, adg3.b);
                int cfr_renamed_2 = cj2.n();
                int cfr_renamed_4 = cj2.o();
                int cfr_renamed_5 = cj2.p();
                afh cfr_renamed_6 = le2.p(cj2).c();
                if (cfr_renamed_6.v()) continue;
                int cfr_renamed_7 = 0;
                block7: for (int i2 = 0; i2 < 3; ++i2) {
                    cfr_renamed_1 = cfr_renamed_2;
                    cfr_renamed_1 = cfr_renamed_4;
                    cfr_renamed_1 = cfr_renamed_5;
                    cfr_renamed_1 = 6;
                    ady.c c2 = null;
                    pu cfr_renamed_8 = null;
                    for (int i3 = 0; i3 < 4; ++i3) {
                        cj cj3 = new cj(cfr_renamed_1 += le2.s.nextInt(cfr_renamed_1) - le2.s.nextInt(cfr_renamed_1), cfr_renamed_1 += le2.s.nextInt(1) - le2.s.nextInt(1), cfr_renamed_1 += le2.s.nextInt(cfr_renamed_1) - le2.s.nextInt(cfr_renamed_1));
                        float cfr_renamed_9 = (float)cfr_renamed_1 + 0.5f;
                        float cfr_renamed_10 = (float)cfr_renamed_1 + 0.5f;
                        if (le2.b(cfr_renamed_9, cfr_renamed_1, cfr_renamed_10, 24.0) || ((df)cfr_renamed_17).c(cfr_renamed_9, cfr_renamed_1, cfr_renamed_10) < 576.0) continue;
                        if (c2 == null && (c2 = le2.a(pt2, cj3)) == null) continue block7;
                        if (!le2.a(pt2, c2, cj3) || !adt.a(pv.a(c2.b), le2, cj3)) continue;
                        try {
                            ps ps2 = c2.b.getConstructor(adm.class).newInstance(le2);
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                            return n4;
                        }
                        ps2.b(cfr_renamed_9, cfr_renamed_1, cfr_renamed_10, le2.s.nextFloat() * 360.0f, 0.0f);
                        if (ps2.bR() && ps2.bS()) {
                            cfr_renamed_8 = ps2.a(le2.E(new cj(ps2)), cfr_renamed_8);
                            if (ps2.bS()) {
                                ++cfr_renamed_7;
                                le2.d(ps2);
                            }
                            if (cfr_renamed_7 >= ps2.bV()) continue block6;
                        }
                        n4 += cfr_renamed_7;
                    }
                }
            }
        }
        return n4;
    }

    protected static cj a(adm adm2, int n2, int n3) {
        amy amy2 = adm2.a(n2, n3);
        int cfr_renamed_0 = n2 * 16 + adm2.s.nextInt(16);
        int cfr_renamed_2 = n3 * 16 + adm2.s.nextInt(16);
        int cfr_renamed_4 = ns.c(amy2.f(new cj(cfr_renamed_0, 0, cfr_renamed_2)) + 1, 16);
        int cfr_renamed_5 = adm2.s.nextInt(cfr_renamed_4 > 0 ? cfr_renamed_4 : amy2.g() + 16 - 1);
        return new cj(cfr_renamed_0, cfr_renamed_5, cfr_renamed_2);
    }

    public static boolean a(ps.a a2, adm adm2, cj cj2) {
        if (adm2.af().a(cj2)) {
            afh afh2 = adm2.p(cj2).c();
            if (a2 == ps.a.c) {
                return afh2.t().d() && adm2.p(cj2.b()).c().t().d() && !adm2.p(cj2.a()).c().v();
            }
            cj cfr_renamed_0 = cj2.b();
            if (!adm.a(adm2, cfr_renamed_0)) {
                return false;
            }
            cfr_renamed_1 = adm2.p(cfr_renamed_0).c();
            boolean cfr_renamed_2 = cfr_renamed_1 != afi.h && cfr_renamed_1 != afi.cv;
            return cfr_renamed_2 && !afh2.v() && !afh2.t().d() && !adm2.p(cj2.a()).c().v();
        }
        return false;
    }

    public static void a(adm adm2, ady ady2, int n2, int n3, int n4, int n5, Random random2) {
        List<ady.c> list = ady2.a(pt.b);
        if (list.isEmpty()) {
            return;
        }
        while (random2.nextFloat() < ady2.g()) {
            ady.c c2 = oa.a(adm2.s, list);
            int cfr_renamed_0 = c2.c + random2.nextInt(1 + c2.d - c2.c);
            pu cfr_renamed_2 = null;
            int cfr_renamed_4 = n2 + random2.nextInt(n4);
            int cfr_renamed_5 = n3 + random2.nextInt(n5);
            int cfr_renamed_6 = cfr_renamed_4;
            int cfr_renamed_7 = cfr_renamed_5;
            for (int i2 = 0; i2 < cfr_renamed_0; ++i2) {
                boolean bl2 = false;
                for (int i3 = 0; !bl2 && i3 < 4; ++i3) {
                    Random random2;
                    cj cj2 = adm2.r(new cj(cfr_renamed_4, 0, cfr_renamed_5));
                    if (adt.a(ps.a.a, adm2, cj2)) {
                        try {
                            ps ps2 = c2.b.getConstructor(adm.class).newInstance(adm2);
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                            continue;
                        }
                        ps2.b((float)cfr_renamed_4 + 0.5f, cj2.o(), (float)cfr_renamed_5 + 0.5f, random2.nextFloat() * 360.0f, 0.0f);
                        adm2.d(ps2);
                        cfr_renamed_2 = ps2.a(adm2.E(new cj(ps2)), cfr_renamed_2);
                        bl2 = true;
                    }
                    cfr_renamed_4 += random2.nextInt(5) - random2.nextInt(5);
                    cfr_renamed_5 += random2.nextInt(5) - random2.nextInt(5);
                    while (cfr_renamed_4 < n2 || cfr_renamed_4 >= n2 + n4 || cfr_renamed_5 < n3 || cfr_renamed_5 >= n3 + n4) {
                        cfr_renamed_4 = cfr_renamed_6 + random2.nextInt(5) - random2.nextInt(5);
                        cfr_renamed_5 = cfr_renamed_7 + random2.nextInt(5) - random2.nextInt(5);
                    }
                }
            }
        }
    }
}

