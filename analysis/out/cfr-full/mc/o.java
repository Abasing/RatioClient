/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  com.google.common.collect.ComparisonChain
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 */
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.server.MinecraftServer;

public class o {
    private static final Pattern a = Pattern.compile("^@([pare])(?:\\[([\\w=,!-]*)\\])?$");
    private static final Pattern b = Pattern.compile("\\G([-!]?[\\w-]*)(?:$|,)");
    private static final Pattern c = Pattern.compile("\\G(\\w+)=([-!]?[\\w-]*)(?:$|,)");
    private static final Set<String> d = Sets.newHashSet((Object[])new String[]{"x", "y", "z", "dx", "dy", "dz", "rm", "r"});

    public static lf a(m m2, String string) {
        return o.a(m2, string, lf.class);
    }

    public static <T extends pk> T a(m m2, String string, Class<? extends T> clazz) {
        List<T> list = o.b(m2, string, clazz);
        return (T)(list.size() == 1 ? (pk)list.get(0) : null);
    }

    public static eu b(m m2, String string) {
        List<pk> list = o.b(m2, string, pk.class);
        if (list.isEmpty()) {
            return null;
        }
        ArrayList cfr_renamed_0 = Lists.newArrayList();
        for (pk pk2 : list) {
            cfr_renamed_0.add(pk2.f_());
        }
        return i.a(cfr_renamed_0);
    }

    public static <T extends pk> List<T> b(m m2, String string, Class<? extends T> clazz) {
        Matcher matcher = a.matcher(string);
        if (matcher.matches() && m2.a(1, "@")) {
            Map<String, String> map = o.c(matcher.group(2));
            if (!o.b(m2, map)) {
                return Collections.emptyList();
            }
            String cfr_renamed_0 = matcher.group(1);
            cj cfr_renamed_2 = o.b(map, m2.c());
            List<adm> cfr_renamed_4 = o.a(m2, map);
            ArrayList cfr_renamed_5 = Lists.newArrayList();
            for (adm adm2 : cfr_renamed_4) {
                if (adm2 == null) continue;
                ArrayList arrayList = Lists.newArrayList();
                arrayList.addAll(o.a(map, cfr_renamed_0));
                arrayList.addAll(o.b(map));
                arrayList.addAll(o.c(map));
                arrayList.addAll(o.d(map));
                arrayList.addAll(o.e(map));
                arrayList.addAll(o.f(map));
                arrayList.addAll(o.a(map, cfr_renamed_2));
                arrayList.addAll(o.g(map));
                cfr_renamed_5.addAll(o.a(map, clazz, arrayList, cfr_renamed_0, adm2, cfr_renamed_2));
            }
            return o.a(cfr_renamed_5, map, m2, clazz, cfr_renamed_0, cfr_renamed_2);
        }
        return Collections.emptyList();
    }

    private static List<adm> a(m m2, Map<String, String> map) {
        ArrayList arrayList = Lists.newArrayList();
        if (o.h(map)) {
            arrayList.add(m2.e());
        } else {
            Collections.addAll(arrayList, MinecraftServer.N().d);
        }
        return arrayList;
    }

    private static <T extends pk> boolean b(m m2, Map<String, String> map) {
        String string = o.b(map, "type");
        String string2 = string = string != null && string.startsWith("!") ? string.substring(1) : string;
        if (string != null && !pm.b(string)) {
            fb fb2 = new fb("commands.generic.entity.invalidType", string);
            fb2.b().a(a.m);
            m2.a(fb2);
            return false;
        }
        return true;
    }

    private static List<Predicate<pk>> a(Map<String, String> map, String string) {
        ArrayList arrayList = Lists.newArrayList();
        String cfr_renamed_0 = o.b(map, "type");
        boolean bl2 = cfr_renamed_1 = cfr_renamed_0 != null && cfr_renamed_0.startsWith("!");
        if (cfr_renamed_1) {
            cfr_renamed_0 = cfr_renamed_0.substring(1);
        }
        final String cfr_renamed_2 = cfr_renamed_0;
        boolean cfr_renamed_4 = !string.equals("e");
        boolean bl3 = cfr_renamed_1 = string.equals("r") && cfr_renamed_0 != null;
        if (cfr_renamed_0 != null && string.equals("e") || cfr_renamed_1) {
            arrayList.add(new Predicate<pk>(){

                public boolean a(pk pk2) {
                    return pm.a(pk2, cfr_renamed_2) != cfr_renamed_1;
                }

                public /* synthetic */ boolean apply(Object object) {
                    return this.a((pk)object);
                }
            });
        } else if (cfr_renamed_4) {
            arrayList.add(new Predicate<pk>(){

                public boolean a(pk pk2) {
                    return pk2 instanceof wn;
                }

                public /* synthetic */ boolean apply(Object object) {
                    return this.a((pk)object);
                }
            });
        }
        return arrayList;
    }

    private static List<Predicate<pk>> b(Map<String, String> map) {
        ArrayList arrayList = Lists.newArrayList();
        final int cfr_renamed_0 = o.a(map, "lm", -1);
        final int cfr_renamed_2 = o.a(map, "l", -1);
        if (cfr_renamed_0 > -1 || cfr_renamed_2 > -1) {
            arrayList.add(new Predicate<pk>(){

                public boolean a(pk pk2) {
                    if (!(pk2 instanceof lf)) {
                        return false;
                    }
                    lf lf2 = (lf)pk2;
                    return !(cfr_renamed_0 > -1 && lf2.bB < cfr_renamed_0 || cfr_renamed_2 > -1 && lf2.bB > cfr_renamed_2);
                }

                public /* synthetic */ boolean apply(Object object) {
                    return this.a((pk)object);
                }
            });
        }
        return arrayList;
    }

    private static List<Predicate<pk>> c(Map<String, String> map) {
        ArrayList arrayList = Lists.newArrayList();
        final int cfr_renamed_0 = o.a(map, "m", adp.a.a.a());
        if (cfr_renamed_0 != adp.a.a.a()) {
            arrayList.add(new Predicate<pk>(){

                public boolean a(pk pk2) {
                    if (!(pk2 instanceof lf)) {
                        return false;
                    }
                    lf lf2 = (lf)pk2;
                    return lf2.c.b().a() == cfr_renamed_0;
                }

                public /* synthetic */ boolean apply(Object object) {
                    return this.a((pk)object);
                }
            });
        }
        return arrayList;
    }

    private static List<Predicate<pk>> d(Map<String, String> map) {
        ArrayList arrayList = Lists.newArrayList();
        String cfr_renamed_0 = o.b(map, "team");
        boolean bl2 = cfr_renamed_1 = cfr_renamed_0 != null && cfr_renamed_0.startsWith("!");
        if (cfr_renamed_1) {
            cfr_renamed_0 = cfr_renamed_0.substring(1);
        }
        final String cfr_renamed_2 = cfr_renamed_0;
        if (cfr_renamed_0 != null) {
            arrayList.add(new Predicate<pk>(){

                public boolean a(pk pk2) {
                    if (!(pk2 instanceof pr)) {
                        return false;
                    }
                    pr pr2 = (pr)pk2;
                    auq cfr_renamed_0 = pr2.bO();
                    String cfr_renamed_19 = cfr_renamed_0 == null ? "" : cfr_renamed_0.b();
                    return cfr_renamed_19.equals(cfr_renamed_2) != cfr_renamed_1;
                }

                public /* synthetic */ boolean apply(Object object) {
                    return this.a((pk)object);
                }
            });
        }
        return arrayList;
    }

    private static List<Predicate<pk>> e(Map<String, String> map) {
        ArrayList arrayList = Lists.newArrayList();
        final Map<String, Integer> cfr_renamed_0 = o.a(map);
        if (cfr_renamed_0 != null && cfr_renamed_0.size() > 0) {
            arrayList.add(new Predicate<pk>(){

                public boolean a(pk pk2) {
                    auo auo2 = MinecraftServer.N().a(0).Z();
                    for (Map.Entry entry : cfr_renamed_0.entrySet()) {
                        String string = (String)entry.getKey();
                        boolean cfr_renamed_17 = false;
                        if (string.endsWith("_min") && string.length() > 4) {
                            cfr_renamed_17 = true;
                            string = string.substring(0, string.length() - 4);
                        }
                        if ((cfr_renamed_1 = auo2.b(string)) == null) {
                            return false;
                        }
                        String string2 = cfr_renamed_1 = pk2 instanceof lf ? pk2.e_() : pk2.aK().toString();
                        if (!auo2.b(cfr_renamed_1, cfr_renamed_1)) {
                            return false;
                        }
                        aum cfr_renamed_2 = auo2.c(cfr_renamed_1, cfr_renamed_1);
                        int cfr_renamed_4 = cfr_renamed_2.c();
                        if (cfr_renamed_4 < (Integer)entry.getValue() && cfr_renamed_17) {
                            return false;
                        }
                        if (cfr_renamed_4 <= (Integer)entry.getValue() || cfr_renamed_17) continue;
                        return false;
                    }
                    return true;
                }

                public /* synthetic */ boolean apply(Object object) {
                    return this.a((pk)object);
                }
            });
        }
        return arrayList;
    }

    private static List<Predicate<pk>> f(Map<String, String> map) {
        ArrayList arrayList = Lists.newArrayList();
        String cfr_renamed_0 = o.b(map, "name");
        boolean bl2 = cfr_renamed_1 = cfr_renamed_0 != null && cfr_renamed_0.startsWith("!");
        if (cfr_renamed_1) {
            cfr_renamed_0 = cfr_renamed_0.substring(1);
        }
        final String cfr_renamed_2 = cfr_renamed_0;
        if (cfr_renamed_0 != null) {
            arrayList.add(new Predicate<pk>(){

                public boolean a(pk pk2) {
                    return pk2.e_().equals(cfr_renamed_2) != cfr_renamed_1;
                }

                public /* synthetic */ boolean apply(Object object) {
                    return this.a((pk)object);
                }
            });
        }
        return arrayList;
    }

    private static List<Predicate<pk>> a(Map<String, String> map, final cj cj2) {
        ArrayList arrayList = Lists.newArrayList();
        final int cfr_renamed_0 = o.a(map, "rm", -1);
        final int cfr_renamed_2 = o.a(map, "r", -1);
        if (cj2 != null && (cfr_renamed_0 >= 0 || cfr_renamed_2 >= 0)) {
            final int n2 = cfr_renamed_0 * cfr_renamed_0;
            cfr_renamed_1 = cfr_renamed_2 * cfr_renamed_2;
            arrayList.add(new Predicate<pk>(){

                public boolean a(pk pk2) {
                    int n22 = (int)pk2.c(cj2);
                    return !(cfr_renamed_0 >= 0 && n22 < n2 || cfr_renamed_2 >= 0 && n22 > cfr_renamed_1);
                }

                public /* synthetic */ boolean apply(Object object) {
                    return this.a((pk)object);
                }
            });
        }
        return arrayList;
    }

    private static List<Predicate<pk>> g(Map<String, String> map2) {
        Map<String, String> map2;
        int n2;
        ArrayList arrayList = Lists.newArrayList();
        if (map2.containsKey("rym") || map2.containsKey("ry")) {
            n2 = o.a(o.a(map2, "rym", 0));
            cfr_renamed_1 = o.a(o.a(map2, "ry", 359));
            arrayList.add(new Predicate<pk>(){

                public boolean a(pk pk2) {
                    int n22 = o.a((int)Math.floor(pk2.y));
                    if (n2 > cfr_renamed_1) {
                        return n22 >= n2 || n22 <= cfr_renamed_1;
                    }
                    return n22 >= n2 && n22 <= cfr_renamed_1;
                }

                public /* synthetic */ boolean apply(Object object) {
                    return this.a((pk)object);
                }
            });
        }
        if (map2.containsKey("rxm") || map2.containsKey("rx")) {
            n2 = o.a(o.a(map2, "rxm", 0));
            cfr_renamed_1 = o.a(o.a(map2, "rx", 359));
            arrayList.add(new Predicate<pk>(){

                public boolean a(pk pk2) {
                    int n22 = o.a((int)Math.floor(pk2.z));
                    if (n2 > cfr_renamed_1) {
                        return n22 >= n2 || n22 <= cfr_renamed_1;
                    }
                    return n22 >= n2 && n22 <= cfr_renamed_1;
                }

                public /* synthetic */ boolean apply(Object object) {
                    return this.a((pk)object);
                }
            });
        }
        return arrayList;
    }

    private static <T extends pk> List<T> a(Map<String, String> map, Class<? extends T> clazz, List<Predicate<pk>> list, String string, adm adm2, cj cj22) {
        ArrayList arrayList = Lists.newArrayList();
        String cfr_renamed_0 = o.b(map, "type");
        cfr_renamed_0 = cfr_renamed_0 != null && cfr_renamed_0.startsWith("!") ? cfr_renamed_0.substring(1) : cfr_renamed_0;
        boolean cfr_renamed_2 = !string.equals("e");
        boolean cfr_renamed_4 = string.equals("r") && cfr_renamed_0 != null;
        int cfr_renamed_5 = o.a(map, "dx", 0);
        int cfr_renamed_6 = o.a(map, "dy", 0);
        int cfr_renamed_7 = o.a(map, "dz", 0);
        int cfr_renamed_8 = o.a(map, "r", -1);
        Predicate cfr_renamed_9 = Predicates.and(list);
        Predicate cfr_renamed_10 = Predicates.and(po.a, (Predicate)cfr_renamed_9);
        if (cj22 != null) {
            int n2 = adm2.j.size();
            boolean bl2 = cfr_renamed_1 = n2 < (cfr_renamed_1 = adm2.f.size()) / 16;
            if (map.containsKey("dx") || map.containsKey("dy") || map.containsKey("dz")) {
                final aug aug2 = o.a(cj22, cfr_renamed_5, cfr_renamed_6, cfr_renamed_7);
                if (cfr_renamed_2 && cfr_renamed_1 && !cfr_renamed_4) {
                    Predicate<pk> predicate = new Predicate<pk>(){

                        public boolean a(pk pk2) {
                            if (pk2.s < aug2.a || pk2.t < aug2.b || pk2.u < aug2.c) {
                                return false;
                            }
                            return !(pk2.s >= aug2.d) && !(pk2.t >= aug2.e) && !(pk2.u >= aug2.f);
                        }

                        public /* synthetic */ boolean apply(Object object) {
                            return this.a((pk)object);
                        }
                    };
                    arrayList.addAll(adm2.b(clazz, Predicates.and((Predicate)cfr_renamed_10, (Predicate)predicate)));
                } else {
                    arrayList.addAll(adm2.a(clazz, aug2, cfr_renamed_10));
                }
            } else if (cfr_renamed_8 >= 0) {
                cj cj22;
                aug cfr_renamed_11 = new aug(cj22.n() - cfr_renamed_8, cj22.o() - cfr_renamed_8, cj22.p() - cfr_renamed_8, cj22.n() + cfr_renamed_8 + 1, cj22.o() + cfr_renamed_8 + 1, cj22.p() + cfr_renamed_8 + 1);
                if (cfr_renamed_2 && cfr_renamed_1 && !cfr_renamed_4) {
                    arrayList.addAll(adm2.b(clazz, cfr_renamed_10));
                } else {
                    arrayList.addAll(adm2.a(clazz, cfr_renamed_11, cfr_renamed_10));
                }
            } else if (string.equals("a")) {
                arrayList.addAll(adm2.b(clazz, cfr_renamed_9));
            } else if (string.equals("p") || string.equals("r") && !cfr_renamed_4) {
                arrayList.addAll(adm2.b(clazz, cfr_renamed_10));
            } else {
                arrayList.addAll(adm2.a(clazz, cfr_renamed_10));
            }
        } else if (string.equals("a")) {
            arrayList.addAll(adm2.b(clazz, cfr_renamed_9));
        } else if (string.equals("p") || string.equals("r") && !cfr_renamed_4) {
            arrayList.addAll(adm2.b(clazz, cfr_renamed_10));
        } else {
            arrayList.addAll(adm2.a(clazz, cfr_renamed_10));
        }
        return arrayList;
    }

    private static <T extends pk> List<T> a(List<T> arrayList2, Map<String, String> map, m m2, Class<? extends T> clazz, String string, final cj cj2) {
        ArrayList arrayList2;
        int n2 = o.a(map, "c", string.equals("a") || string.equals("e") ? 0 : 1);
        if (string.equals("p") || string.equals("a") || string.equals("e")) {
            if (cj2 != null) {
                Collections.sort(arrayList2, new Comparator<pk>(){

                    public int a(pk pk2, pk pk3) {
                        return ComparisonChain.start().compare(pk2.b(cj2), pk3.b(cj2)).result();
                    }

                    @Override
                    public /* synthetic */ int compare(Object object, Object object2) {
                        return this.a((pk)object, (pk)object2);
                    }
                });
            }
        } else if (string.equals("r")) {
            Collections.shuffle(arrayList2);
        }
        if ((cfr_renamed_1 = m2.f()) != null && clazz.isAssignableFrom(cfr_renamed_1.getClass()) && n2 == 1 && arrayList2.contains(cfr_renamed_1) && !"r".equals(string)) {
            arrayList2 = Lists.newArrayList((Object[])new pk[]{cfr_renamed_1});
        }
        if (n2 != 0) {
            if (n2 < 0) {
                Collections.reverse(arrayList2);
            }
            arrayList2 = arrayList2.subList(0, Math.min(Math.abs(n2), arrayList2.size()));
        }
        return arrayList2;
    }

    private static aug a(cj cj2, int n2, int n3, int n4) {
        boolean bl2 = n2 < 0;
        cfr_renamed_1 = n3 < 0;
        cfr_renamed_1 = n4 < 0;
        int cfr_renamed_0 = cj2.n() + (bl2 ? n2 : 0);
        int cfr_renamed_2 = cj2.o() + (cfr_renamed_1 ? n3 : 0);
        int cfr_renamed_4 = cj2.p() + (cfr_renamed_1 ? n4 : 0);
        int cfr_renamed_5 = cj2.n() + (bl2 ? 0 : n2) + 1;
        int cfr_renamed_6 = cj2.o() + (cfr_renamed_1 ? 0 : n3) + 1;
        int cfr_renamed_7 = cj2.p() + (cfr_renamed_1 ? 0 : n4) + 1;
        return new aug(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, cfr_renamed_5, cfr_renamed_6, cfr_renamed_7);
    }

    public static int a(int n2) {
        if ((n2 %= 360) >= 160) {
            n2 -= 360;
        }
        if (n2 < 0) {
            n2 += 360;
        }
        return n2;
    }

    private static cj b(Map<String, String> map, cj cj2) {
        return new cj(o.a(map, "x", cj2.n()), o.a(map, "y", cj2.o()), o.a(map, "z", cj2.p()));
    }

    private static boolean h(Map<String, String> map) {
        for (String string : d) {
            if (!map.containsKey(string)) continue;
            return true;
        }
        return false;
    }

    private static int a(Map<String, String> map, String string, int n2) {
        return map.containsKey(string) ? ns.a(map.get(string), n2) : n2;
    }

    private static String b(Map<String, String> map, String string) {
        return map.get(string);
    }

    public static Map<String, Integer> a(Map<String, String> map) {
        HashMap hashMap = Maps.newHashMap();
        for (String string : map.keySet()) {
            if (!string.startsWith("score_") || string.length() <= "score_".length()) continue;
            hashMap.put(string.substring("score_".length()), ns.a(map.get(string), 1));
        }
        return hashMap;
    }

    public static boolean a(String string) {
        Matcher matcher = a.matcher(string);
        if (matcher.matches()) {
            Map<String, String> map = o.c(matcher.group(2));
            String cfr_renamed_0 = matcher.group(1);
            int cfr_renamed_2 = "a".equals(cfr_renamed_0) || "e".equals(cfr_renamed_0) ? 0 : 1;
            return o.a(map, "c", cfr_renamed_2) != 1;
        }
        return false;
    }

    public static boolean b(String string) {
        return a.matcher(string).matches();
    }

    private static Map<String, String> c(String string2) {
        String string2;
        Object object;
        HashMap hashMap = Maps.newHashMap();
        if (string2 == null) {
            return hashMap;
        }
        int cfr_renamed_0 = 0;
        int cfr_renamed_2 = -1;
        Matcher cfr_renamed_4 = b.matcher(string2);
        while (cfr_renamed_4.find()) {
            object = null;
            switch (cfr_renamed_0++) {
                case 0: {
                    object = "x";
                    break;
                }
                case 1: {
                    object = "y";
                    break;
                }
                case 2: {
                    object = "z";
                    break;
                }
                case 3: {
                    object = "r";
                }
            }
            if (object != null && cfr_renamed_4.group(1).length() > 0) {
                hashMap.put(object, cfr_renamed_4.group(1));
            }
            cfr_renamed_2 = cfr_renamed_4.end();
        }
        if (cfr_renamed_2 < string2.length()) {
            object = c.matcher(cfr_renamed_2 == -1 ? string2 : string2.substring(cfr_renamed_2));
            while (((Matcher)object).find()) {
                hashMap.put(((Matcher)object).group(1), ((Matcher)object).group(2));
            }
        }
        return hashMap;
    }
}

