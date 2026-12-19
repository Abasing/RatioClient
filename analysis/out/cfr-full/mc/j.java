/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class j
implements l {
    private static final Logger a = LogManager.getLogger();
    private final Map<String, k> b = Maps.newHashMap();
    private final Set<k> c = Sets.newHashSet();

    @Override
    public int a(m m22, String string) {
        m m22;
        if ((string = string.trim()).startsWith("/")) {
            string = string.substring(1);
        }
        String[] stringArray = string.split(" ");
        String cfr_renamed_0 = stringArray[0];
        stringArray = j.a(stringArray);
        k cfr_renamed_2 = this.b.get(cfr_renamed_0);
        int cfr_renamed_4 = this.a(cfr_renamed_2, stringArray);
        int cfr_renamed_5 = 0;
        if (cfr_renamed_2 == null) {
            fb fb2 = new fb("commands.generic.notFound", new Object[0]);
            fb2.b().a(a.m);
            m22.a(fb2);
        } else if (cfr_renamed_2.a(m22)) {
            if (cfr_renamed_4 > -1) {
                List<pk> list = o.b(m22, stringArray[cfr_renamed_4], pk.class);
                String cfr_renamed_6 = stringArray[cfr_renamed_4];
                m22.a(n.a.c, list.size());
                for (pk pk2 : list) {
                    stringArray[cfr_renamed_4] = pk2.aK().toString();
                    if (!this.a(m22, stringArray, cfr_renamed_2, string)) continue;
                    ++cfr_renamed_5;
                }
                stringArray[cfr_renamed_4] = cfr_renamed_6;
            } else {
                m22.a(n.a.c, 1);
                if (this.a(m22, stringArray, cfr_renamed_2, string)) {
                    ++cfr_renamed_5;
                }
            }
        } else {
            fb fb3 = new fb("commands.generic.permission", new Object[0]);
            fb3.b().a(a.m);
            m22.a(fb3);
        }
        m22.a(n.a.a, cfr_renamed_5);
        return cfr_renamed_5;
    }

    protected boolean a(m m2, String[] stringArray, k k2, String string) {
        try {
            k2.a(m2, stringArray);
            return true;
        }
        catch (cf cf2) {
            fb fb2 = new fb("commands.generic.usage", new fb(cf2.getMessage(), cf2.a()));
            fb2.b().a(a.m);
            m2.a(fb2);
        }
        catch (bz bz2) {
            fb fb3 = new fb(bz2.getMessage(), bz2.a());
            fb3.b().a(a.m);
            m2.a(fb3);
        }
        catch (Throwable throwable) {
            fb fb4 = new fb("commands.generic.exception", new Object[0]);
            fb4.b().a(a.m);
            m2.a(fb4);
            a.warn("Couldn't process command: '" + string + "'");
        }
        return false;
    }

    public k a(k k22) {
        k k22;
        this.b.put(k22.c(), k22);
        this.c.add(k22);
        for (String string : k22.b()) {
            k k3 = this.b.get(string);
            if (k3 != null && k3.c().equals(string)) continue;
            this.b.put(string, k22);
        }
        return k22;
    }

    private static String[] a(String[] stringArray) {
        cfr_renamed_1 = new String[stringArray.length - 1];
        System.arraycopy(stringArray, 1, cfr_renamed_1, 0, stringArray.length - 1);
        return cfr_renamed_1;
    }

    @Override
    public List<String> a(m m2, String string, cj cj2) {
        String[] stringArray = string.split(" ", -1);
        String cfr_renamed_0 = stringArray[0];
        if (stringArray.length == 1) {
            ArrayList arrayList = Lists.newArrayList();
            for (Map.Entry<String, k> entry : this.b.entrySet()) {
                if (!i.a(cfr_renamed_0, entry.getKey()) || !entry.getValue().a(m2)) continue;
                arrayList.add(entry.getKey());
            }
            return arrayList;
        }
        if (stringArray.length > 1 && (cfr_renamed_1 = this.b.get(cfr_renamed_0)) != null && cfr_renamed_1.a(m2)) {
            return cfr_renamed_1.a(m2, j.a(stringArray), cj2);
        }
        return null;
    }

    @Override
    public List<k> a(m m2) {
        ArrayList arrayList = Lists.newArrayList();
        for (k k2 : this.c) {
            if (!k2.a(m2)) continue;
            arrayList.add(k2);
        }
        return arrayList;
    }

    @Override
    public Map<String, k> a() {
        return this.b;
    }

    private int a(k k2, String[] stringArray) {
        if (k2 == null) {
            return -1;
        }
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (!k2.b(stringArray, i2) || !o.a(stringArray[i2])) continue;
            return i2;
        }
        return -1;
    }
}

