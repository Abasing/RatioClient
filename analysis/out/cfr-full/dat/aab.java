/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afi
 *  agf
 *  agf$a
 *  ajy
 *  ajy$a
 *  alz
 *  amo
 *  arn
 *  ate
 *  atg
 *  atg$a
 *  cj
 *  cj$a
 *  com.google.common.collect.HashMultiset
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Multiset
 *  com.google.common.collect.Multisets
 *  ff
 *  ns
 *  yy
 *  zy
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
        atg atg2 = (atg)adm2.a(atg.class, string);
        if (atg2 == null) {
            atg2 = new atg(string);
            adm2.a(string, (ate)atg2);
        }
        return atg2;
    }

    public atg a(zx zx2, adm adm2) {
        String string = "map_" + zx2.i();
        atg atg2 = (atg)adm2.a(atg.class, string);
        if (atg2 == null && !adm2.D) {
            zx2.b(adm2.b("map"));
            string = "map_" + zx2.i();
            atg2 = new atg(string);
            atg2.e = (byte)3;
            atg2.a((double)adm2.P().c(), (double)adm2.P().e(), (int)atg2.e);
            atg2.d = (byte)adm2.t.q();
            atg2.c();
            adm2.a(string, (ate)atg2);
        }
        return atg2;
    }

    public void updateMiniMapData(adm adm2, pk pk2, atg atg2) {
        if (adm2.t.q() == atg2.d && pk2 instanceof wn) {
            int n2 = 1 << atg2.e;
            int n3 = atg2.b;
            int n4 = atg2.c;
            int n5 = ns.c((double)(pk2.s - (double)n3)) / n2 + 64;
            int n6 = ns.c((double)(pk2.u - (double)n4)) / n2 + 64;
            int n7 = 128 / n2 / 2;
            atg.a a2 = atg2.a((wn)pk2);
            ++a2.b;
            boolean bl2 = false;
            for (int i2 = n5 - n7 + 1; i2 < n5 + n7; ++i2) {
                if ((i2 & 0xF) != (a2.b & 0xF) && !bl2) continue;
                bl2 = false;
                double d2 = 0.0;
                for (int i3 = n6 - n7 - 1; i3 < n6 + n7; ++i3) {
                    byte by2;
                    arn arn2;
                    int n8;
                    int n9;
                    if (i2 < 0 || i3 < -1 || i2 >= 128 || i3 >= 128) continue;
                    int n10 = i2 - n5;
                    int n11 = i3 - n6;
                    boolean bl3 = n10 * n10 + n11 * n11 > (n7 - 2) * (n7 - 2);
                    int n12 = (n3 / n2 + i2 - 64) * n2;
                    int n13 = (n4 / n2 + i3 - 64) * n2;
                    HashMultiset hashMultiset = HashMultiset.create();
                    amy amy2 = adm2.f(new cj(n12, 0, n13));
                    if (amy2.f()) continue;
                    int n14 = n12 & 0xF;
                    int n15 = n13 & 0xF;
                    int n16 = 0;
                    double d3 = 0.0;
                    if (adm2.t.o()) {
                        int n17 = n12 + n13 * 231871;
                        if (((n17 = n17 * n17 * 31287121 + n17 * 11) >> 20 & 1) == 0) {
                            hashMultiset.add((Object)afi.d.g(afi.d.Q().a((amo)agf.a, (Comparable)agf.a.a)), 10);
                        } else {
                            hashMultiset.add((Object)afi.b.g(afi.b.Q().a((amo)ajy.a, (Comparable)ajy.a.a)), 100);
                        }
                        d3 = 100.0;
                    } else {
                        cj.a a3 = new cj.a();
                        for (int i4 = 0; i4 < n2; ++i4) {
                            for (n9 = 0; n9 < n2; ++n9) {
                                int n18 = amy2.b(i4 + n14, n9 + n15) + 1;
                                alz alz2 = afi.a.Q();
                                if (n18 > 1) {
                                    while ((alz2 = amy2.g((cj)a3.c(i4 + n14, --n18, n9 + n15))).c().g(alz2) == arn.b && n18 > 0) {
                                    }
                                    if (n18 > 0 && alz2.c().t().d()) {
                                        afh afh2;
                                        n8 = n18 - 1;
                                        do {
                                            afh2 = amy2.a(i4 + n14, n8--, n9 + n15);
                                            ++n16;
                                        } while (n8 > 0 && afh2.t().d());
                                    }
                                }
                                d3 += (double)n18 / (double)(n2 * n2);
                                hashMultiset.add((Object)alz2.c().g(alz2));
                            }
                        }
                    }
                    n16 /= n2 * n2;
                    double d4 = (d3 - d2) * 4.0 / (double)(n2 + 4) + ((double)(i2 + i3 & 1) - 0.5) * 0.4;
                    n9 = 1;
                    if (d4 > 0.6) {
                        n9 = 2;
                    }
                    if (d4 < -0.6) {
                        n9 = 0;
                    }
                    if ((arn2 = (arn)Iterables.getFirst((Iterable)Multisets.copyHighestCountFirst((Multiset)hashMultiset), (Object)arn.b)) == arn.n) {
                        d4 = (double)n16 * 0.1 + (double)(i2 + i3 & 1) * 0.2;
                        n9 = 1;
                        if (d4 < 0.5) {
                            n9 = 2;
                        }
                        if (d4 > 0.9) {
                            n9 = 0;
                        }
                    }
                    d2 = d3;
                    if (i3 < 0 || n10 * n10 + n11 * n11 >= n7 * n7 || bl3 && (i2 + i3 & 1) == 0 || (by2 = atg2.f[i2 + i3 * 128]) == (n8 = (int)((byte)(arn2.M * 4 + n9)))) continue;
                    atg2.f[i2 + i3 * 128] = n8;
                    atg2.a(i2, i3);
                    bl2 = true;
                }
            }
        }
    }

    public void a(adm adm2, pk pk2, atg atg2) {
        if (adm2.t.q() == atg2.d && pk2 instanceof wn) {
            int n2 = 1 << atg2.e;
            int n3 = atg2.b;
            int n4 = atg2.c;
            int n5 = ns.c((double)(pk2.s - (double)n3)) / n2 + 64;
            int n6 = ns.c((double)(pk2.u - (double)n4)) / n2 + 64;
            int n7 = 128 / n2;
            if (adm2.t.o()) {
                n7 /= 2;
            }
            atg.a a2 = atg2.a((wn)pk2);
            ++a2.b;
            boolean bl2 = false;
            for (int i2 = n5 - n7 + 1; i2 < n5 + n7; ++i2) {
                if ((i2 & 0xF) != (a2.b & 0xF) && !bl2) continue;
                bl2 = false;
                double d2 = 0.0;
                for (int i3 = n6 - n7 - 1; i3 < n6 + n7; ++i3) {
                    byte by2;
                    arn arn2;
                    int n8;
                    int n9;
                    if (i2 < 0 || i3 < -1 || i2 >= 128 || i3 >= 128) continue;
                    int n10 = i2 - n5;
                    int n11 = i3 - n6;
                    boolean bl3 = n10 * n10 + n11 * n11 > (n7 - 2) * (n7 - 2);
                    int n12 = (n3 / n2 + i2 - 64) * n2;
                    int n13 = (n4 / n2 + i3 - 64) * n2;
                    HashMultiset hashMultiset = HashMultiset.create();
                    amy amy2 = adm2.f(new cj(n12, 0, n13));
                    if (amy2.f()) continue;
                    int n14 = n12 & 0xF;
                    int n15 = n13 & 0xF;
                    int n16 = 0;
                    double d3 = 0.0;
                    if (adm2.t.o()) {
                        int n17 = n12 + n13 * 231871;
                        if (((n17 = n17 * n17 * 31287121 + n17 * 11) >> 20 & 1) == 0) {
                            hashMultiset.add((Object)afi.d.g(afi.d.Q().a((amo)agf.a, (Comparable)agf.a.a)), 10);
                        } else {
                            hashMultiset.add((Object)afi.b.g(afi.b.Q().a((amo)ajy.a, (Comparable)ajy.a.a)), 100);
                        }
                        d3 = 100.0;
                    } else {
                        cj.a a3 = new cj.a();
                        for (int i4 = 0; i4 < n2; ++i4) {
                            for (n9 = 0; n9 < n2; ++n9) {
                                int n18 = amy2.b(i4 + n14, n9 + n15) + 1;
                                alz alz2 = afi.a.Q();
                                if (n18 > 1) {
                                    while ((alz2 = amy2.g((cj)a3.c(i4 + n14, --n18, n9 + n15))).c().g(alz2) == arn.b && n18 > 0) {
                                    }
                                    if (n18 > 0 && alz2.c().t().d()) {
                                        afh afh2;
                                        n8 = n18 - 1;
                                        do {
                                            afh2 = amy2.a(i4 + n14, n8--, n9 + n15);
                                            ++n16;
                                        } while (n8 > 0 && afh2.t().d());
                                    }
                                }
                                d3 += (double)n18 / (double)(n2 * n2);
                                hashMultiset.add((Object)alz2.c().g(alz2));
                            }
                        }
                    }
                    n16 /= n2 * n2;
                    double d4 = (d3 - d2) * 4.0 / (double)(n2 + 4) + ((double)(i2 + i3 & 1) - 0.5) * 0.4;
                    n9 = 1;
                    if (d4 > 0.6) {
                        n9 = 2;
                    }
                    if (d4 < -0.6) {
                        n9 = 0;
                    }
                    if ((arn2 = (arn)Iterables.getFirst((Iterable)Multisets.copyHighestCountFirst((Multiset)hashMultiset), (Object)arn.b)) == arn.n) {
                        d4 = (double)n16 * 0.1 + (double)(i2 + i3 & 1) * 0.2;
                        n9 = 1;
                        if (d4 < 0.5) {
                            n9 = 2;
                        }
                        if (d4 > 0.9) {
                            n9 = 0;
                        }
                    }
                    d2 = d3;
                    if (i3 < 0 || n10 * n10 + n11 * n11 >= n7 * n7 || bl3 && (i2 + i3 & 1) == 0 || (by2 = atg2.f[i2 + i3 * 128]) == (n8 = (int)((byte)(arn2.M * 4 + n9)))) continue;
                    atg2.f[i2 + i3 * 128] = n8;
                    atg2.a(i2, i3);
                    bl2 = true;
                }
            }
        }
    }

    public void a(zx zx2, adm adm2, pk pk2, int n2, boolean bl2) {
        if (!adm2.D) {
            atg atg2 = this.a(zx2, adm2);
            if (pk2 instanceof wn) {
                wn wn2 = (wn)pk2;
                atg2.a(wn2, zx2);
            }
            if (bl2) {
                this.a(adm2, pk2, atg2);
            }
        }
    }

    public ff c(zx zx2, adm adm2, wn wn2) {
        return this.a(zx2, adm2).a(zx2, adm2, wn2);
    }

    public void d(zx zx2, adm adm2, wn wn2) {
        if (zx2.n() && zx2.o().n("map_is_scaling")) {
            atg atg2 = zy.bd.a(zx2, adm2);
            zx2.b(adm2.b("map"));
            atg atg3 = new atg("map_" + zx2.i());
            atg3.e = (byte)(atg2.e + 1);
            if (atg3.e > 4) {
                atg3.e = (byte)4;
            }
            atg3.a((double)atg2.b, (double)atg2.c, (int)atg3.e);
            atg3.d = atg2.d;
            atg3.c();
            adm2.a("map_" + zx2.i(), (ate)atg3);
        }
    }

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

