/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  aly
 *  alz
 *  amo
 *  com.google.common.base.Function
 *  com.google.common.base.Joiner
 *  com.google.common.base.Objects
 *  com.google.common.collect.HashBasedTable
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Table
 *  cw
 */
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Table;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.cG;

public class ama {
    private static final Joiner a = Joiner.on((String)", ");
    private static final Function<amo, String> b = new Function<amo, String>(){

        public String a(amo amo2) {
            return amo2 == null ? "<NULL>" : amo2.a();
        }

        public /* synthetic */ Object apply(Object object) {
            return this.a((amo)object);
        }
    };
    private final afh c;
    private final List<amo> properties;
    private final ImmutableList<alz> e;

    public ama(afh afh2, amo ... amoArray) {
        this.c = afh2;
        Arrays.sort(amoArray, new Comparator<amo>(){

            public int a(amo amo2, amo amo3) {
                return amo2.a().compareTo(amo3.a());
            }

            @Override
            public /* synthetic */ int compare(Object object, Object object2) {
                return this.a((amo)object, (amo)object2);
            }
        });
        this.properties = Arrays.asList(amoArray);
        HashMap hashMap = Maps.newHashMap();
        ArrayList arrayList = Lists.newArrayList();
        for (List<Comparable> object : cm.a(this.e())) {
            Map map = cw.b(this.properties, object);
            a a2 = new a(afh2, map);
            hashMap.put(map, a2);
            arrayList.add(a2);
        }
        for (a a3 : arrayList) {
            a3.a(hashMap);
        }
        this.e = ImmutableList.copyOf((Collection)arrayList);
    }

    public ImmutableList<alz> a() {
        return this.e;
    }

    private List<Iterable<Comparable>> e() {
        return cG.c(this.properties);
    }

    public alz b() {
        return (alz)this.e.get(0);
    }

    public afh c() {
        return this.c;
    }

    public Collection<amo> d() {
        return this.properties;
    }

    public String toString() {
        return Objects.toStringHelper((Object)this).add("block", afh.c.c((Object)this.c)).add("properties", (Object)Iterables.transform(this.properties, b)).toString();
    }

    public static class a
    extends aly {
        private final afh a;
        private final Map<amo, Comparable> properties;
        private ImmutableMap<amo, Comparable> immutableProperties;
        private Table<amo, Comparable, alz> propertyValueTable;
        private final Map<amo, Comparable> hashProperties;

        private a(afh afh2, Map<amo, Comparable> map) {
            this.a = afh2;
            this.properties = map;
            this.hashProperties = new HashMap<amo, Comparable>(map);
        }

        public Collection<amo> a() {
            return Collections.unmodifiableCollection(this.properties.keySet());
        }

        public <T extends Comparable<T>> T b(amo<T> amo2) {
            if (!this.hashProperties.containsKey(amo2)) {
                return (T)((Comparable)amo2.c().toArray()[0]);
            }
            return (T)((Comparable)amo2.b().cast(this.hashProperties.get(amo2)));
        }

        public <T extends Comparable<T>, V extends T> alz a(amo<T> amo2, V v2) {
            if (!this.hashProperties.containsKey(amo2)) {
                return this;
            }
            if (!amo2.c().contains(v2)) {
                return this;
            }
            return this.hashProperties.get(amo2) == v2 ? this : (alz)this.propertyValueTable.get(amo2, v2);
        }

        public Map<amo, Comparable> getRawProperties() {
            return this.properties;
        }

        public Map<amo, Comparable> getHashProperties() {
            return this.hashProperties;
        }

        public ImmutableMap<amo, Comparable> b() {
            ImmutableMap<amo, Comparable> immutableMap = this.immutableProperties;
            if (immutableMap == null) {
                this.immutableProperties = ImmutableMap.copyOf(this.properties);
                return this.immutableProperties;
            }
            return immutableMap;
        }

        public afh c() {
            return this.a;
        }

        public boolean equals(Object object) {
            return this == object;
        }

        public int hashCode() {
            return this.properties.hashCode();
        }

        public void a(Map<Map<amo, Comparable>, a> map) {
            if (this.propertyValueTable != null) {
                throw new IllegalStateException();
            }
            Map<amo, Comparable> map2 = this.properties;
            HashBasedTable hashBasedTable = HashBasedTable.create((int)map2.size(), (int)2);
            for (Map.Entry<amo, Comparable> entry : map2.entrySet()) {
                amo amo2 = entry.getKey();
                Comparable comparable = entry.getValue();
                for (Comparable comparable2 : amo2.c()) {
                    if (comparable2 == comparable) continue;
                    Comparable comparable3 = map2.put(amo2, comparable2);
                    hashBasedTable.put((Object)amo2, (Object)comparable2, (Object)map.get(map2));
                    map2.put(amo2, comparable3);
                }
            }
            this.propertyValueTable = hashBasedTable;
        }

        private Map<amo, Comparable> b(amo amo2, Comparable comparable) {
            HashMap hashMap = Maps.newHashMap(this.properties);
            hashMap.put(amo2, comparable);
            return hashMap;
        }
    }
}

