/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.HashMultiset
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Multiset
 *  com.google.common.collect.Multisets
 */
import com.google.common.collect.HashMultiset;
import com.google.common.collect.Iterables;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import java.util.List;

public class aab
extends yy {
    protected aab() {
        this.a(true);
    }

    public static atg a(int n2, adm adm2) {
        String string = "map_" + n2;
        atg cfr_renamed_0 = (atg)adm2.a(atg.class, string);
        if (cfr_renamed_0 == null) {
            cfr_renamed_0 = new atg(string);
            adm2.a(string, cfr_renamed_0);
        }
        return cfr_renamed_0;
    }

    public atg a(zx zx2, adm adm2) {
        String string = "map_" + zx2.i();
        atg cfr_renamed_0 = (atg)adm2.a(atg.class, string);
        if (cfr_renamed_0 == null && !adm2.D) {
            zx2.b(adm2.b("map"));
            string = "map_" + zx2.i();
            cfr_renamed_0 = new atg(string);
            cfr_renamed_0.e = (byte)3;
            cfr_renamed_0.a(adm2.P().c(), adm2.P().e(), cfr_renamed_0.e);
            cfr_renamed_0.d = (byte)adm2.t.q();
            cfr_renamed_0.c();
            adm2.a(string, cfr_renamed_0);
        }
        return cfr_renamed_0;
    }

    public void a(adm adm2, pk pk2, atg atg2) {
        if (adm2.t.q() != atg2.d || !(pk2 instanceof wn)) {
            return;
        }
        int n2 = 1 << atg2.e;
        cfr_renamed_1 = atg2.b;
        cfr_renamed_1 = atg2.c;
        cfr_renamed_1 = ns.c(pk2.s - (double)cfr_renamed_1) / n2 + 64;
        cfr_renamed_1 = ns.c(pk2.u - (double)cfr_renamed_1) / n2 + 64;
        cfr_renamed_1 = 128 / n2;
        if (adm2.t.o()) {
            cfr_renamed_1 /= 2;
        }
        atg.a cfr_renamed_0 = atg2.a((wn)pk2);
        ++cfr_renamed_0.b;
        boolean cfr_renamed_2 = false;
        for (cfr_renamed_1 = cfr_renamed_1 - cfr_renamed_1 + 1; cfr_renamed_1 < cfr_renamed_1 + cfr_renamed_1; ++cfr_renamed_1) {
            if ((cfr_renamed_1 & 0xF) != (cfr_renamed_0.b & 0xF) && !cfr_renamed_2) continue;
            cfr_renamed_2 = false;
            double cfr_renamed_3 = 0.0;
            for (int i2 = cfr_renamed_1 - cfr_renamed_1 - 1; i2 < cfr_renamed_1 + cfr_renamed_1; ++i2) {
                if (cfr_renamed_1 < 0 || i2 < -1 || cfr_renamed_1 >= 128 || i2 >= 128) continue;
                cfr_renamed_1 = cfr_renamed_1 - cfr_renamed_1;
                cfr_renamed_1 = i2 - cfr_renamed_1;
                boolean bl2 = cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 > (cfr_renamed_1 - 2) * (cfr_renamed_1 - 2);
                int cfr_renamed_4 = (cfr_renamed_1 / n2 + cfr_renamed_1 - 64) * n2;
                int cfr_renamed_5 = (cfr_renamed_1 / n2 + i2 - 64) * n2;
                HashMultiset cfr_renamed_6 = HashMultiset.create();
                amy cfr_renamed_7 = adm2.f(new cj(cfr_renamed_4, 0, cfr_renamed_5));
                if (cfr_renamed_7.f()) continue;
                int cfr_renamed_8 = cfr_renamed_4 & 0xF;
                int cfr_renamed_9 = cfr_renamed_5 & 0xF;
                int cfr_renamed_10 = 0;
                double cfr_renamed_11 = 0.0;
                if (adm2.t.o()) {
                    int n3 = cfr_renamed_4 + cfr_renamed_5 * 231871;
                    if (((n3 = n3 * n3 * 31287121 + n3 * 11) >> 20 & 1) == 0) {
                        cfr_renamed_6.add((Object)afi.d.g(afi.d.Q().a(agf.a, agf.a.a)), 10);
                    } else {
                        cfr_renamed_6.add((Object)afi.b.g(afi.b.Q().a(ajy.a, ajy.a.a)), 100);
                    }
                    cfr_renamed_11 = 100.0;
                } else {
                    cj.a a2 = new cj.a();
                    for (int i3 = 0; i3 < n2; ++i3) {
                        for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
                            int n4;
                            n4 = cfr_renamed_7.b(i3 + cfr_renamed_8, cfr_renamed_1 + cfr_renamed_9) + 1;
                            alz alz2 = afi.a.Q();
                            if (n4 > 1) {
                                while ((alz2 = cfr_renamed_7.g(a2.c(i3 + cfr_renamed_8, --n4, cfr_renamed_1 + cfr_renamed_9))).c().g(alz2) == arn.b && n4 > 0) {
                                }
                                if (n4 > 0 && alz2.c().t().d()) {
                                    int n5 = n4 - 1;
                                    do {
                                        afh afh2 = cfr_renamed_7.a(i3 + cfr_renamed_8, n5--, cfr_renamed_1 + cfr_renamed_9);
                                        ++cfr_renamed_10;
                                    } while (n5 > 0 && afh2.t().d());
                                }
                            }
                            cfr_renamed_11 += (double)n4 / (double)(n2 * n2);
                            cfr_renamed_6.add((Object)alz2.c().g(alz2));
                        }
                    }
                }
                cfr_renamed_10 /= n2 * n2;
                double cfr_renamed_12 = (cfr_renamed_11 - cfr_renamed_3) * 4.0 / (double)(n2 + 4) + ((double)(cfr_renamed_1 + i2 & 1) - 0.5) * 0.4;
                cfr_renamed_1 = 1;
                if (cfr_renamed_12 > 0.6) {
                    cfr_renamed_1 = 2;
                }
                if (cfr_renamed_12 < -0.6) {
                    cfr_renamed_1 = 0;
                }
                if ((cfr_renamed_1 = (arn)Iterables.getFirst((Iterable)Multisets.copyHighestCountFirst((Multiset)cfr_renamed_6), (Object)arn.b)) == arn.n) {
                    cfr_renamed_12 = (double)cfr_renamed_10 * 0.1 + (double)(cfr_renamed_1 + i2 & 1) * 0.2;
                    cfr_renamed_1 = 1;
                    if (cfr_renamed_12 < 0.5) {
                        cfr_renamed_1 = 2;
                    }
                    if (cfr_renamed_12 > 0.9) {
                        cfr_renamed_1 = 0;
                    }
                }
                cfr_renamed_3 = cfr_renamed_11;
                if (i2 < 0 || cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 >= cfr_renamed_1 * cfr_renamed_1 || bl2 && (cfr_renamed_1 + i2 & 1) == 0 || (cfr_renamed_1 = atg2.f[cfr_renamed_1 + i2 * 128]) == (n5 = (int)((byte)(cfr_renamed_1.M * 4 + cfr_renamed_1)))) continue;
                atg2.f[cfr_renamed_1 + i2 * 128] = n5;
                atg2.a(cfr_renamed_1, i2);
                cfr_renamed_2 = true;
            }
        }
    }

    @Override
    public void a(zx zx2, adm adm2, pk pk2, int n2, boolean bl22) {
        boolean bl22;
        if (adm2.D) {
            return;
        }
        atg atg2 = this.a(zx2, adm2);
        if (pk2 instanceof wn) {
            wn wn2 = (wn)pk2;
            atg2.a(wn2, zx2);
        }
        if (bl22) {
            this.a(adm2, pk2, atg2);
        }
    }

    @Override
    public ff c(zx zx2, adm adm2, wn wn2) {
        return this.a(zx2, adm2).a(zx2, adm2, wn2);
    }

    @Override
    public void d(zx zx2, adm adm2, wn wn2) {
        if (zx2.n() && zx2.o().n("map_is_scaling")) {
            atg atg2 = zy.bd.a(zx2, adm2);
            zx2.b(adm2.b("map"));
            cfr_renamed_1 = new atg("map_" + zx2.i());
            cfr_renamed_1.e = (byte)(atg2.e + 1);
            if (cfr_renamed_1.e > 4) {
                cfr_renamed_1.e = (byte)4;
            }
            cfr_renamed_1.a(atg2.b, atg2.c, cfr_renamed_1.e);
            cfr_renamed_1.d = atg2.d;
            cfr_renamed_1.c();
            adm2.a("map_" + zx2.i(), cfr_renamed_1);
        }
    }

    @Override
    public void a(zx zx2, wn wn2, List<String> list, boolean bl2) {
        atg atg2 = this.a(zx2, wn2.o);
        if (bl2) {
            if (atg2 == null) {
                list.add("Unknown map");
            } else {
                list.add("Scaling at 1:" + (1 << atg2.e));
                list.add("(Level " + atg2.e + "/" + 4 + ")");
            }
        }
    }
}

