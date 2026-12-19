/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class nt {
    private static final Logger b = LogManager.getLogger();
    private final List<String> c = Lists.newArrayList();
    private final List<Long> d = Lists.newArrayList();
    public boolean a;
    private String e = "";
    private final Map<String, Long> f = Maps.newHashMap();

    public void a() {
        this.f.clear();
        this.e = "";
        this.c.clear();
    }

    public void a(String string) {
        if (!db.minecraft.isMainThread()) {
            return;
        }
        if (this.a) {
            if (this.e.length() > 0) {
                this.e = this.e + ".";
            }
            this.e = this.e + string;
            this.c.add(this.e);
            this.d.add(System.nanoTime());
        }
    }

    public void b() {
        if (!db.minecraft.isMainThread()) {
            return;
        }
        if (this.a) {
            long l2 = System.nanoTime();
            long l3 = this.d.remove(this.d.size() - 1);
            this.c.remove(this.c.size() - 1);
            long l4 = l2 - l3;
            if (this.f.containsKey(this.e)) {
                this.f.put(this.e, this.f.get(this.e) + l4);
            } else {
                this.f.put(this.e, l4);
            }
            if (l4 > 100000000L) {
                b.warn("Something's taking too long! '" + this.e + "' took aprox " + (double)l4 / 1000000.0 + " ms");
            }
            this.e = !this.c.isEmpty() ? this.c.get(this.c.size() - 1) : "";
        }
    }

    public List<a> b(String string) {
        if (!this.a) {
            return null;
        }
        long l2 = this.f.containsKey("root") ? this.f.get("root") : 0L;
        long l3 = this.f.containsKey(string) ? this.f.get(string) : -1L;
        ArrayList arrayList = Lists.newArrayList();
        if (string.length() > 0) {
            string = string + ".";
        }
        long l4 = 0L;
        for (String object : this.f.keySet()) {
            if (object.length() <= string.length() || !object.startsWith(string) || object.indexOf(".", string.length() + 1) >= 0) continue;
            l4 += this.f.get(object).longValue();
        }
        float f2 = l4;
        if (l4 < l3) {
            l4 = l3;
        }
        if (l2 < l4) {
            l2 = l4;
        }
        for (String string2 : this.f.keySet()) {
            if (string2.length() <= string.length() || !string2.startsWith(string) || string2.indexOf(".", string.length() + 1) >= 0) continue;
            long l5 = this.f.get(string2);
            double d2 = (double)l5 * 100.0 / (double)l4;
            double d3 = (double)l5 * 100.0 / (double)l2;
            String string3 = string2.substring(string.length());
            arrayList.add(new a(string3, d2, d3));
        }
        for (String string2 : this.f.keySet()) {
            this.f.put(string2, this.f.get(string2) * 999L / 1000L);
        }
        if ((float)l4 > f2) {
            arrayList.add(new a("unspecified", (double)((float)l4 - f2) * 100.0 / (double)l4, (double)((float)l4 - f2) * 100.0 / (double)l2));
        }
        Collections.sort(arrayList);
        arrayList.add(0, new a(string, 100.0, (double)l4 * 100.0 / (double)l2));
        return arrayList;
    }

    public void c(String string) {
        this.b();
        this.a(string);
    }

    public String c() {
        return this.c.size() == 0 ? "[UNKNOWN]" : this.c.get(this.c.size() - 1);
    }

    public static final class a
    implements Comparable<a> {
        public double a;
        public double b;
        public String c;

        public a(String string, double d2, double d3) {
            this.c = string;
            this.a = d2;
            this.b = d3;
        }

        public int a(a a2) {
            return a2.a < this.a ? -1 : (a2.a > this.a ? 1 : a2.c.compareTo(this.c));
        }

        public int a() {
            return (this.c.hashCode() & 0xAAAAAA) + 0x444444;
        }

        @Override
        public /* synthetic */ int compareTo(Object object) {
            return this.a((a)object);
        }
    }
}

