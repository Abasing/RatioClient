/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class api
extends aot {
    private static final Logger a = LogManager.getLogger();
    private static final String[] b = new String[]{"Skeleton", "Zombie", "Zombie", "Spider"};
    private static final List<ob> c = Lists.newArrayList((Object[])new ob[]{new ob(zy.aA, 0, 1, 1, 10), new ob(zy.j, 0, 1, 4, 10), new ob(zy.P, 0, 1, 1, 10), new ob(zy.O, 0, 1, 4, 10), new ob(zy.H, 0, 1, 4, 10), new ob(zy.F, 0, 1, 4, 10), new ob(zy.aw, 0, 1, 1, 10), new ob(zy.ao, 0, 1, 1, 1), new ob(zy.aC, 0, 1, 4, 10), new ob(zy.cq, 0, 1, 1, 4), new ob(zy.cr, 0, 1, 1, 4), new ob(zy.co, 0, 1, 1, 10), new ob(zy.cl, 0, 1, 1, 2), new ob(zy.ck, 0, 1, 1, 5), new ob(zy.cm, 0, 1, 1, 1)});

    @Override
    public boolean b(adm adm22, Random random, cj cj2) {
        int n2;
        cj cj3;
        int n3 = 3;
        cfr_renamed_1 = random.nextInt(2) + 2;
        cfr_renamed_1 = -cfr_renamed_1 - 1;
        cfr_renamed_1 = cfr_renamed_1 + 1;
        cfr_renamed_1 = -1;
        cfr_renamed_1 = 4;
        cfr_renamed_1 = random.nextInt(2) + 2;
        cfr_renamed_1 = -cfr_renamed_1 - 1;
        cfr_renamed_1 = cfr_renamed_1 + 1;
        cfr_renamed_1 = 0;
        for (n2 = cfr_renamed_1; n2 <= cfr_renamed_1; ++n2) {
            for (cfr_renamed_1 = -1; cfr_renamed_1 <= 4; ++cfr_renamed_1) {
                for (cfr_renamed_1 = cfr_renamed_1; cfr_renamed_1 <= cfr_renamed_1; ++cfr_renamed_1) {
                    cj3 = cj2.a(n2, cfr_renamed_1, cfr_renamed_1);
                    arm cfr_renamed_0 = adm22.p(cj3).c().t();
                    boolean cfr_renamed_2 = cfr_renamed_0.a();
                    if (cfr_renamed_1 == -1 && !cfr_renamed_2) {
                        return false;
                    }
                    if (cfr_renamed_1 == 4 && !cfr_renamed_2) {
                        return false;
                    }
                    if (n2 != cfr_renamed_1 && n2 != cfr_renamed_1 && cfr_renamed_1 != cfr_renamed_1 && cfr_renamed_1 != cfr_renamed_1 || cfr_renamed_1 != 0 || !adm22.d(cj3) || !adm22.d(cj3.a())) continue;
                    ++cfr_renamed_1;
                }
            }
        }
        if (cfr_renamed_1 < 1 || cfr_renamed_1 > 5) {
            return false;
        }
        for (n2 = cfr_renamed_1; n2 <= cfr_renamed_1; ++n2) {
            for (cfr_renamed_1 = 3; cfr_renamed_1 >= -1; --cfr_renamed_1) {
                for (cfr_renamed_1 = cfr_renamed_1; cfr_renamed_1 <= cfr_renamed_1; ++cfr_renamed_1) {
                    cj3 = cj2.a(n2, cfr_renamed_1, cfr_renamed_1);
                    if (n2 == cfr_renamed_1 || cfr_renamed_1 == -1 || cfr_renamed_1 == cfr_renamed_1 || n2 == cfr_renamed_1 || cfr_renamed_1 == 4 || cfr_renamed_1 == cfr_renamed_1) {
                        if (cj3.o() >= 0 && !adm22.p(cj3.b()).c().t().a()) {
                            adm22.g(cj3);
                            continue;
                        }
                        if (!adm22.p(cj3).c().t().a() || adm22.p(cj3).c() == afi.ae) continue;
                        if (cfr_renamed_1 == -1 && random.nextInt(4) != 0) {
                            adm22.a(cj3, afi.Y.Q(), 2);
                            continue;
                        }
                        adm22.a(cj3, afi.e.Q(), 2);
                        continue;
                    }
                    if (adm22.p(cj3).c() == afi.ae) continue;
                    adm22.g(cj3);
                }
            }
        }
        block6: for (n2 = 0; n2 < 2; ++n2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 3; ++cfr_renamed_1) {
                adm adm22;
                Object cfr_renamed_20;
                cfr_renamed_1 = cj2.n() + random.nextInt(cfr_renamed_1 * 2 + 1) - cfr_renamed_1;
                cj cj4 = new cj(cfr_renamed_1, cfr_renamed_1 = cj2.o(), cfr_renamed_1 = cj2.p() + random.nextInt(cfr_renamed_1 * 2 + 1) - cfr_renamed_1);
                if (!adm22.d(cj4)) continue;
                int cfr_renamed_4 = 0;
                for (Object cfr_renamed_20 : cq.c.a) {
                    if (!adm22.p(cj4.a((cq)cfr_renamed_20)).c().t().a()) continue;
                    ++cfr_renamed_4;
                }
                if (cfr_renamed_4 != 1) continue;
                adm22.a(cj4, afi.ae.f(adm22, cj4, afi.ae.Q()), 2);
                List<ob> cfr_renamed_5 = ob.a(c, zy.cd.b(random));
                cfr_renamed_20 = adm22.s(cj4);
                if (!(cfr_renamed_20 instanceof aky)) continue block6;
                ob.a(random, cfr_renamed_5, (aky)cfr_renamed_20, 8);
                continue block6;
            }
        }
        adm22.a(cj2, afi.ac.Q(), 2);
        akw akw2 = adm22.s(cj2);
        if (akw2 instanceof all) {
            ((all)akw2).b().a(this.a(random));
        } else {
            a.error("Failed to fetch mob spawner entity at (" + cj2.n() + ", " + cj2.o() + ", " + cj2.p() + ")");
        }
        return true;
    }

    private String a(Random random) {
        return b[random.nextInt(b.length)];
    }
}

