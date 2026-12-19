package mc;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afh
 *  alz
 *  amo
 *  bgy
 *  bov
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

public abstract class bgu
implements bgy {
    protected Map<alz, bov> b = Maps.newIdentityHashMap();

    public String getPropertyString(Map<amo, Comparable> map, Collection<amo<?>> collection, amo<?> amo2) {
        amo amo3;
        Map.Entry<amo, Comparable> entry;
        StringBuilder stringBuilder = new StringBuilder();
        Iterator<Map.Entry<amo, Comparable>> iterator = map.entrySet().iterator();
        while (iterator.hasNext()) {
            entry = iterator.next();
            amo3 = entry.getKey();
            if (collection.contains(amo3) || amo3.equals(amo2)) continue;
            bgu.appendEntry(amo3, entry.getValue(), stringBuilder);
            break;
        }
        if (stringBuilder.length() == 0) {
            return "normal";
        }
        while (iterator.hasNext()) {
            entry = iterator.next();
            amo3 = entry.getKey();
            if (collection.contains(amo3) || amo3.equals(amo2)) continue;
            stringBuilder.append(',');
            bgu.appendEntry(amo3, entry.getValue(), stringBuilder);
        }
        return stringBuilder.toString();
    }

    public String a(Map<amo, Comparable> map) {
        return this.getPropertyString(map, Collections.emptyList(), null);
    }

    public Map<alz, bov> a(afh afh2) {
        this.putStateModelLocations(this.b, afh2);
        return this.b;
    }

    protected abstract bov a(alz var1);

    private static void appendEntry(amo amo2, Comparable comparable, StringBuilder stringBuilder) {
        String string = amo2.a(comparable);
        stringBuilder.append(amo2.a()).append('=').append(string);
    }

    public void putStateModelLocations(Map<alz, bov> map, afh afh2) {
        for (alz alz2 : afh2.P().a()) {
            bov bov2 = this.a(alz2);
            if (alz2.c().c()) {
                bov2.xrayVulnerable = true;
            }
            map.put(alz2, bov2);
        }
    }
}
