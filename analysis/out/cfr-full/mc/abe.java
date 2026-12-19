/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class abe {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    private static final Map<Integer, String> o;
    private static final Map<Integer, String> p;
    private static final Map<Integer, Integer> q;
    private static final String[] r;

    public static boolean a(int n2, int n3) {
        return (n2 & 1 << n3) != 0;
    }

    private static int c(int n2, int n3) {
        return abe.a(n2, n3) ? 1 : 0;
    }

    private static int d(int n2, int n3) {
        return abe.a(n2, n3) ? 0 : 1;
    }

    public static int a(int n2) {
        return abe.a(n2, 5, 4, 3, 2, 1);
    }

    public static int a(Collection<pf> collection) {
        int n2 = 3694022;
        if (collection == null || collection.isEmpty()) {
            return n2;
        }
        float cfr_renamed_0 = 0.0f;
        float cfr_renamed_2 = 0.0f;
        float cfr_renamed_4 = 0.0f;
        float cfr_renamed_5 = 0.0f;
        for (pf pf2 : collection) {
            if (!pf2.f()) continue;
            int n3 = pe.a[pf2.a()].k();
            for (cfr_renamed_1 = 0; cfr_renamed_1 <= pf2.c(); ++cfr_renamed_1) {
                cfr_renamed_0 += (float)(n3 >> 16 & 0xFF) / 255.0f;
                cfr_renamed_2 += (float)(n3 >> 8 & 0xFF) / 255.0f;
                cfr_renamed_4 += (float)(n3 >> 0 & 0xFF) / 255.0f;
                cfr_renamed_5 += 1.0f;
            }
        }
        if (cfr_renamed_5 == 0.0f) {
            return 0;
        }
        cfr_renamed_0 = cfr_renamed_0 / cfr_renamed_5 * 255.0f;
        cfr_renamed_2 = cfr_renamed_2 / cfr_renamed_5 * 255.0f;
        cfr_renamed_4 = cfr_renamed_4 / cfr_renamed_5 * 255.0f;
        return (int)cfr_renamed_0 << 16 | (int)cfr_renamed_2 << 8 | (int)cfr_renamed_4;
    }

    public static boolean b(Collection<pf> collection) {
        for (pf pf2 : collection) {
            if (pf2.e()) continue;
            return false;
        }
        return true;
    }

    public static int a(int n2, boolean bl2) {
        Integer n3 = nl.a(n2);
        if (!bl2) {
            if (q.containsKey(n3)) {
                return q.get(n3);
            }
            int n4 = abe.a(abe.b(n3, false));
            q.put(n3, n4);
            return n4;
        }
        return abe.a(abe.b(n3, true));
    }

    public static String c(int n2) {
        cfr_renamed_1 = abe.a(n2);
        return r[cfr_renamed_1];
    }

    private static int a(boolean bl2, boolean bl3, boolean bl4, int n2, int n3, int n4, int n5) {
        cfr_renamed_1 = 0;
        if (bl2) {
            cfr_renamed_1 = abe.d(n5, n3);
        } else if (n2 != -1) {
            if (n2 == 0 && abe.h(n5) == n3) {
                cfr_renamed_1 = 1;
            } else if (n2 == 1 && abe.h(n5) > n3) {
                cfr_renamed_1 = 1;
            } else if (n2 == 2 && abe.h(n5) < n3) {
                cfr_renamed_1 = 1;
            }
        } else {
            cfr_renamed_1 = abe.c(n5, n3);
        }
        if (bl3) {
            cfr_renamed_1 *= n4;
        }
        if (bl4) {
            cfr_renamed_1 *= -1;
        }
        return cfr_renamed_1;
    }

    private static int h(int n2) {
        cfr_renamed_1 = 0;
        while (n2 > 0) {
            n2 &= n2 - 1;
            ++cfr_renamed_1;
        }
        return cfr_renamed_1;
    }

    private static int a(String string, int n2, int n3, int n4) {
        boolean cfr_renamed_9;
        boolean cfr_renamed_8;
        boolean cfr_renamed_6;
        boolean cfr_renamed_10;
        if (n2 >= string.length() || n3 < 0 || n2 >= n3) {
            return 0;
        }
        cfr_renamed_1 = string.indexOf(124, n2);
        if (cfr_renamed_1 >= 0 && cfr_renamed_1 < n3) {
            cfr_renamed_1 = abe.a(string, n2, cfr_renamed_1 - 1, n4);
            if (cfr_renamed_1 > 0) {
                return cfr_renamed_1;
            }
            cfr_renamed_1 = abe.a(string, cfr_renamed_1 + 1, n3, n4);
            if (cfr_renamed_1 > 0) {
                return cfr_renamed_1;
            }
            return 0;
        }
        cfr_renamed_1 = string.indexOf(38, n2);
        if (cfr_renamed_1 >= 0 && cfr_renamed_1 < n3) {
            cfr_renamed_1 = abe.a(string, n2, cfr_renamed_1 - 1, n4);
            if (cfr_renamed_1 <= 0) {
                return 0;
            }
            cfr_renamed_1 = abe.a(string, cfr_renamed_1 + 1, n3, n4);
            if (cfr_renamed_1 <= 0) {
                return 0;
            }
            if (cfr_renamed_1 > cfr_renamed_1) {
                return cfr_renamed_1;
            }
            return cfr_renamed_1;
        }
        boolean cfr_renamed_7 = false;
        cfr_renamed_10 = false;
        cfr_renamed_6 = false;
        cfr_renamed_8 = false;
        cfr_renamed_9 = false;
        int cfr_renamed_0 = -1;
        int cfr_renamed_2 = 0;
        int cfr_renamed_4 = 0;
        int cfr_renamed_5 = 0;
        for (int i2 = n2; i2 < n3; ++i2) {
            char c2 = string.charAt(i2);
            if (c2 >= '0' && c2 <= '9') {
                if (cfr_renamed_7) {
                    cfr_renamed_4 = c2 - 48;
                    cfr_renamed_10 = true;
                    continue;
                }
                cfr_renamed_2 *= 10;
                cfr_renamed_2 += c2 - 48;
                cfr_renamed_6 = true;
                continue;
            }
            if (c2 == '*') {
                cfr_renamed_7 = true;
                continue;
            }
            if (c2 == '!') {
                if (cfr_renamed_6) {
                    cfr_renamed_5 += abe.a(cfr_renamed_8, cfr_renamed_10, cfr_renamed_9, cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, n4);
                    cfr_renamed_8 = false;
                    cfr_renamed_9 = false;
                    cfr_renamed_7 = false;
                    cfr_renamed_10 = false;
                    cfr_renamed_6 = false;
                    cfr_renamed_4 = 0;
                    cfr_renamed_2 = 0;
                    cfr_renamed_0 = -1;
                }
                cfr_renamed_8 = true;
                continue;
            }
            if (c2 == '-') {
                if (cfr_renamed_6) {
                    cfr_renamed_5 += abe.a(cfr_renamed_8, cfr_renamed_10, cfr_renamed_9, cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, n4);
                    cfr_renamed_8 = false;
                    cfr_renamed_9 = false;
                    cfr_renamed_7 = false;
                    cfr_renamed_10 = false;
                    cfr_renamed_6 = false;
                    cfr_renamed_4 = 0;
                    cfr_renamed_2 = 0;
                    cfr_renamed_0 = -1;
                }
                cfr_renamed_9 = true;
                continue;
            }
            if (c2 == '=' || c2 == '<' || c2 == '>') {
                if (cfr_renamed_6) {
                    cfr_renamed_5 += abe.a(cfr_renamed_8, cfr_renamed_10, cfr_renamed_9, cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, n4);
                    cfr_renamed_8 = false;
                    cfr_renamed_9 = false;
                    cfr_renamed_7 = false;
                    cfr_renamed_10 = false;
                    cfr_renamed_6 = false;
                    cfr_renamed_4 = 0;
                    cfr_renamed_2 = 0;
                    cfr_renamed_0 = -1;
                }
                if (c2 == '=') {
                    cfr_renamed_0 = 0;
                    continue;
                }
                if (c2 == '<') {
                    cfr_renamed_0 = 2;
                    continue;
                }
                if (c2 != '>') continue;
                cfr_renamed_0 = 1;
                continue;
            }
            if (c2 != '+' || !cfr_renamed_6) continue;
            cfr_renamed_5 += abe.a(cfr_renamed_8, cfr_renamed_10, cfr_renamed_9, cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, n4);
            cfr_renamed_8 = false;
            cfr_renamed_9 = false;
            cfr_renamed_7 = false;
            cfr_renamed_10 = false;
            cfr_renamed_6 = false;
            cfr_renamed_4 = 0;
            cfr_renamed_2 = 0;
            cfr_renamed_0 = -1;
        }
        if (cfr_renamed_6) {
            cfr_renamed_5 += abe.a(cfr_renamed_8, cfr_renamed_10, cfr_renamed_9, cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, n4);
        }
        return cfr_renamed_5;
    }

    public static List<pf> b(int n2, boolean bl2) {
        ArrayList arrayList = null;
        for (pe pe22 : pe.a) {
            pe pe22;
            if (pe22 == null || pe22.j() && !bl2 || (cfr_renamed_1 = o.get(pe22.d())) == null || (cfr_renamed_1 = abe.a(cfr_renamed_1, 0, cfr_renamed_1.length(), n2)) <= 0) continue;
            int n3 = 0;
            String cfr_renamed_0 = p.get(pe22.d());
            if (cfr_renamed_0 != null && (n3 = abe.a(cfr_renamed_0, 0, cfr_renamed_0.length(), n2)) < 0) {
                n3 = 0;
            }
            if (pe22.b()) {
                cfr_renamed_1 = 1;
            } else {
                cfr_renamed_1 = 1200 * (cfr_renamed_1 * 3 + (cfr_renamed_1 - 1) * 2);
                cfr_renamed_1 >>= n3;
                cfr_renamed_1 = (int)Math.round((double)cfr_renamed_1 * pe22.h());
                if ((n2 & 0x4000) != 0) {
                    cfr_renamed_1 = (int)Math.round((double)cfr_renamed_1 * 0.75 + 0.5);
                }
            }
            if (arrayList == null) {
                arrayList = Lists.newArrayList();
            }
            pf cfr_renamed_2 = new pf(pe22.d(), cfr_renamed_1, n3);
            if ((n2 & 0x4000) != 0) {
                cfr_renamed_2.a(true);
            }
            arrayList.add(cfr_renamed_2);
        }
        return arrayList;
    }

    private static int a(int n22, int n3, boolean bl2, boolean bl3, boolean bl4) {
        int n22;
        if (bl4) {
            if (!abe.a(n22, n3)) {
                return 0;
            }
        } else {
            n22 = bl2 ? (n22 &= ~(1 << n3)) : (bl3 ? ((n22 & 1 << n3) == 0 ? (n22 |= 1 << n3) : (n22 &= ~(1 << n3))) : (n22 |= 1 << n3));
        }
        return n22;
    }

    public static int a(int n22, String string) {
        int n22;
        int n3 = 0;
        cfr_renamed_1 = string.length();
        boolean cfr_renamed_0 = false;
        boolean cfr_renamed_2 = false;
        boolean cfr_renamed_4 = false;
        boolean cfr_renamed_5 = false;
        cfr_renamed_1 = 0;
        for (cfr_renamed_1 = n3; cfr_renamed_1 < cfr_renamed_1; ++cfr_renamed_1) {
            char c2 = string.charAt(cfr_renamed_1);
            if (c2 >= '0' && c2 <= '9') {
                cfr_renamed_1 *= 10;
                cfr_renamed_1 += c2 - 48;
                cfr_renamed_0 = true;
                continue;
            }
            if (c2 == '!') {
                if (cfr_renamed_0) {
                    n22 = abe.a(n22, cfr_renamed_1, cfr_renamed_4, cfr_renamed_2, cfr_renamed_5);
                    cfr_renamed_5 = false;
                    cfr_renamed_2 = false;
                    cfr_renamed_4 = false;
                    cfr_renamed_0 = false;
                    cfr_renamed_1 = 0;
                }
                cfr_renamed_2 = true;
                continue;
            }
            if (c2 == '-') {
                if (cfr_renamed_0) {
                    n22 = abe.a(n22, cfr_renamed_1, cfr_renamed_4, cfr_renamed_2, cfr_renamed_5);
                    cfr_renamed_5 = false;
                    cfr_renamed_2 = false;
                    cfr_renamed_4 = false;
                    cfr_renamed_0 = false;
                    cfr_renamed_1 = 0;
                }
                cfr_renamed_4 = true;
                continue;
            }
            if (c2 == '+') {
                if (!cfr_renamed_0) continue;
                n22 = abe.a(n22, cfr_renamed_1, cfr_renamed_4, cfr_renamed_2, cfr_renamed_5);
                cfr_renamed_5 = false;
                cfr_renamed_2 = false;
                cfr_renamed_4 = false;
                cfr_renamed_0 = false;
                cfr_renamed_1 = 0;
                continue;
            }
            if (c2 != '&') continue;
            if (cfr_renamed_0) {
                n22 = abe.a(n22, cfr_renamed_1, cfr_renamed_4, cfr_renamed_2, cfr_renamed_5);
                cfr_renamed_5 = false;
                cfr_renamed_2 = false;
                cfr_renamed_4 = false;
                cfr_renamed_0 = false;
                cfr_renamed_1 = 0;
            }
            cfr_renamed_5 = true;
        }
        if (cfr_renamed_0) {
            n22 = abe.a(n22, cfr_renamed_1, cfr_renamed_4, cfr_renamed_2, cfr_renamed_5);
        }
        return n22 & Short.MAX_VALUE;
    }

    public static int a(int n2, int n3, int n4, int n5, int n6, int n7) {
        return (abe.a(n2, n3) ? 16 : 0) | (abe.a(n2, n4) ? 8 : 0) | (abe.a(n2, n5) ? 4 : 0) | (abe.a(n2, n6) ? 2 : 0) | (abe.a(n2, n7) ? 1 : 0);
    }

    static {
        o = Maps.newHashMap();
        p = Maps.newHashMap();
        a = null;
        c = "+0-1-2-3&4-4+13";
        o.put(pe.l.d(), "0 & !1 & !2 & !3 & 0+6");
        b = "-0+1-2-3&4-4+13";
        o.put(pe.c.d(), "!0 & 1 & !2 & !3 & 1+6");
        h = "+0+1-2-3&4-4+13";
        o.put(pe.n.d(), "0 & 1 & !2 & !3 & 0+6");
        f = "+0-1+2-3&4-4+13";
        o.put(pe.h.d(), "0 & !1 & 2 & !3");
        d = "-0-1+2-3&4-4+13";
        o.put(pe.u.d(), "!0 & !1 & 2 & !3 & 2+6");
        e = "-0+3-4+13";
        o.put(pe.t.d(), "!0 & !1 & !2 & 3 & 3+6");
        o.put(pe.i.d(), "!0 & !1 & 2 & 3");
        o.put(pe.d.d(), "!0 & 1 & !2 & 3 & 3+6");
        g = "+0-1-2+3&4-4+13";
        o.put(pe.g.d(), "0 & !1 & !2 & 3 & 3+6");
        l = "-0+1+2-3+13&4-4";
        o.put(pe.r.d(), "!0 & 1 & 2 & !3 & 2+6");
        o.put(pe.p.d(), "!0 & 1 & 2 & 3 & 2+6");
        m = "+0-1+2+3+13&4-4";
        o.put(pe.o.d(), "0 & !1 & 2 & 3 & 2+6");
        n = "+0+1-2+3&4-4+13";
        o.put(pe.j.d(), "0 & 1 & !2 & 3 & 3+6");
        j = "+5-6-7";
        p.put(pe.c.d(), "5");
        p.put(pe.e.d(), "5");
        p.put(pe.g.d(), "5");
        p.put(pe.l.d(), "5");
        p.put(pe.i.d(), "5");
        p.put(pe.h.d(), "5");
        p.put(pe.m.d(), "5");
        p.put(pe.u.d(), "5");
        p.put(pe.j.d(), "5");
        i = "-5+6-7";
        k = "+14&13-13";
        q = Maps.newHashMap();
        r = new String[]{"potion.prefix.mundane", "potion.prefix.uninteresting", "potion.prefix.bland", "potion.prefix.clear", "potion.prefix.milky", "potion.prefix.diffuse", "potion.prefix.artless", "potion.prefix.thin", "potion.prefix.awkward", "potion.prefix.flat", "potion.prefix.bulky", "potion.prefix.bungling", "potion.prefix.buttered", "potion.prefix.smooth", "potion.prefix.suave", "potion.prefix.debonair", "potion.prefix.thick", "potion.prefix.elegant", "potion.prefix.fancy", "potion.prefix.charming", "potion.prefix.dashing", "potion.prefix.refined", "potion.prefix.cordial", "potion.prefix.sparkling", "potion.prefix.potent", "potion.prefix.foul", "potion.prefix.odorless", "potion.prefix.rank", "potion.prefix.harsh", "potion.prefix.acrid", "potion.prefix.gross", "potion.prefix.stinky"};
    }
}

