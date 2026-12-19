/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  auk
 *  auu
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.apache.logging.log4j.LogManager
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;

public class auo {
    private final Map<String, auk> a = Maps.newHashMap();
    private final Map<auu, List<auk>> b = Maps.newHashMap();
    private final Map<String, Map<auk, aum>> c = Maps.newHashMap();
    private final auk[] d = new auk[19];
    private final Map<String, aul> e = Maps.newHashMap();
    private final Map<String, aul> f = Maps.newHashMap();
    private static String[] g = null;

    public auk b(String string) {
        return this.a.get(string);
    }

    public auk a(String string, auu auu2) {
        if (string.length() > 16) {
            throw new IllegalArgumentException("The objective name '" + string + "' is too long!");
        }
        auk auk2 = this.b(string);
        if (auk2 != null) {
            throw new IllegalArgumentException("An objective with the name '" + string + "' already exists!");
        }
        auk2 = new auk(this, string, auu2);
        ArrayList arrayList = this.b.get(auu2);
        if (arrayList == null) {
            arrayList = Lists.newArrayList();
            this.b.put(auu2, arrayList);
        }
        arrayList.add(auk2);
        this.a.put(string, auk2);
        this.a(auk2);
        return auk2;
    }

    public Collection<auk> a(auu auu2) {
        Collection collection = this.b.get(auu2);
        return collection == null ? Lists.newArrayList() : Lists.newArrayList((Iterable)collection);
    }

    public boolean b(String string, auk auk2) {
        Map<auk, aum> map = this.c.get(string);
        if (map == null) {
            return false;
        }
        aum aum2 = map.get(auk2);
        return aum2 != null;
    }

    public aum c(String string, auk auk2) {
        aum aum2;
        if (string.length() > 40) {
            throw new IllegalArgumentException("The player name '" + string + "' is too long!");
        }
        HashMap hashMap = this.c.get(string);
        if (hashMap == null) {
            hashMap = Maps.newHashMap();
            this.c.put(string, hashMap);
        }
        if ((aum2 = (aum)hashMap.get(auk2)) == null) {
            aum2 = new aum(this, auk2, string);
            hashMap.put(auk2, aum2);
        }
        return aum2;
    }

    public Collection<aum> i(auk auk2) {
        ArrayList arrayList = Lists.newArrayList();
        for (Map.Entry<String, Map<auk, aum>> entry : this.c.entrySet()) {
            if (entry.getValue() == null) {
                LogManager.getLogger().warn("Null score set encountered for entity '{}'.", (Object)entry.getKey());
                continue;
            }
            aum aum2 = entry.getValue().get(auk2);
            if (aum2 == null) continue;
            arrayList.add(aum2);
        }
        Collections.sort(arrayList, aum.a);
        return arrayList;
    }

    public Collection<auk> c() {
        return this.a.values();
    }

    public Collection<String> d() {
        return this.c.keySet();
    }

    public void d(String string, auk auk2) {
        if (auk2 == null) {
            Map<auk, aum> map = this.c.remove(string);
            if (map != null) {
                this.a(string);
            }
        } else {
            Map<auk, aum> map = this.c.get(string);
            if (map != null) {
                aum aum2 = map.remove(auk2);
                if (map.size() < 1) {
                    Map<auk, aum> map2 = this.c.remove(string);
                    if (map2 != null) {
                        this.a(string);
                    }
                } else if (aum2 != null) {
                    this.a(string, auk2);
                }
            }
        }
    }

    public Collection<aum> e() {
        ArrayList arrayList = Lists.newArrayList();
        for (Map.Entry<String, Map<auk, aum>> entry : this.c.entrySet()) {
            if (entry.getValue() == null) {
                LogManager.getLogger().warn("Null score set encountered for entity '{}'.", (Object)entry.getKey());
                continue;
            }
            arrayList.addAll(entry.getValue().values());
        }
        return arrayList;
    }

    public Map<auk, aum> c(String string) {
        HashMap hashMap = this.c.get(string);
        if (hashMap == null) {
            hashMap = Maps.newHashMap();
        }
        return hashMap;
    }

    public void k(auk auk2) {
        if (auk2 == null) {
            return;
        }
        this.a.remove(auk2.b());
        for (int i2 = 0; i2 < 19; ++i2) {
            if (this.a(i2) != auk2) continue;
            this.a(i2, (auk)null);
        }
        List<auk> list = this.b.get(auk2.c());
        if (list != null) {
            list.remove(auk2);
        }
        for (Map<auk, aum> map : this.c.values()) {
            map.remove(auk2);
        }
        this.c(auk2);
    }

    public void a(int n2, auk auk2) {
        this.d[n2] = auk2;
    }

    public auk a(int n2) {
        return this.d[n2];
    }

    public aul d(String string) {
        return this.e.get(string);
    }

    public aul e(String string) {
        if (string.length() > 16) {
            throw new IllegalArgumentException("The team name '" + string + "' is too long!");
        }
        aul aul2 = this.d(string);
        if (aul2 != null) {
            throw new IllegalArgumentException("A team with the name '" + string + "' already exists!");
        }
        aul2 = new aul(this, string);
        this.e.put(string, aul2);
        this.a(aul2);
        return aul2;
    }

    public void d(aul aul2) {
        this.e.remove(aul2.b());
        for (String string : aul2.d()) {
            this.f.remove(string);
        }
        this.c(aul2);
    }

    public boolean a(String string, String string2) {
        if (string.length() > 40) {
            throw new IllegalArgumentException("The player name '" + string + "' is too long!");
        }
        if (!this.e.containsKey(string2)) {
            return false;
        }
        aul aul2 = this.d(string2);
        if (this.h(string) != null) {
            this.f(string);
        }
        this.f.put(string, aul2);
        aul2.d().add(string);
        return true;
    }

    public boolean f(String string) {
        aul aul2 = this.h(string);
        if (aul2 != null) {
            this.a(string, aul2);
            return true;
        }
        return false;
    }

    public void a(String string, aul aul2) {
        if (this.h(string) != aul2) {
            new IllegalStateException("Player is either on another team or not on any team. Cannot remove from team '" + aul2.b() + "'.").printStackTrace();
        } else {
            this.f.remove(string);
            aul2.d().remove(string);
        }
    }

    public Collection<String> f() {
        return this.e.keySet();
    }

    public Collection<aul> g() {
        return this.e.values();
    }

    public aul h(String string) {
        return this.f.get(string);
    }

    public void a(auk auk2) {
    }

    public void b(auk auk2) {
    }

    public void c(auk auk2) {
    }

    public void a(aum aum2) {
    }

    public void a(String string) {
    }

    public void a(String string, auk auk2) {
    }

    public void a(aul aul2) {
    }

    public void b(aul aul2) {
    }

    public void c(aul aul2) {
    }

    public static String b(int n2) {
        a a2;
        switch (n2) {
            case 0: {
                return "list";
            }
            case 1: {
                return "sidebar";
            }
            case 2: {
                return "belowName";
            }
        }
        if (n2 >= 3 && n2 <= 18 && (a2 = a.a((int)(n2 - 3))) != null && a2 != a.v) {
            return "sidebar.team." + a2.e();
        }
        return null;
    }

    public static int i(String string) {
        String string2;
        a a2;
        if (string.equalsIgnoreCase("list")) {
            return 0;
        }
        if (string.equalsIgnoreCase("sidebar")) {
            return 1;
        }
        if (string.equalsIgnoreCase("belowName")) {
            return 2;
        }
        if (string.startsWith("sidebar.team.") && (a2 = a.b((String)(string2 = string.substring("sidebar.team.".length())))) != null && a2.b() >= 0) {
            return a2.b() + 3;
        }
        return -1;
    }

    public static String[] h() {
        if (g == null) {
            g = new String[19];
            for (int i2 = 0; i2 < 19; ++i2) {
                auo.g[i2] = auo.b(i2);
            }
        }
        return g;
    }

    public void a(pk pk2) {
        if (pk2 != null && !(pk2 instanceof wn) && !pk2.ai()) {
            String string = pk2.aK().toString();
            this.d(string, null);
            this.f(string);
        }
    }
}

