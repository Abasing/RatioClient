/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Maps;
import java.util.Map;

public abstract class bgu
implements bgy {
    protected Map<alz, bov> b = Maps.newLinkedHashMap();

    public String a(Map<amo, Comparable> map) {
        StringBuilder stringBuilder = new StringBuilder();
        for (Map.Entry<amo, Comparable> entry : map.entrySet()) {
            if (stringBuilder.length() != 0) {
                stringBuilder.append(",");
            }
            amo amo2 = entry.getKey();
            Comparable cfr_renamed_0 = entry.getValue();
            stringBuilder.append(amo2.a());
            stringBuilder.append("=");
            stringBuilder.append(amo2.a(cfr_renamed_0));
        }
        if (stringBuilder.length() == 0) {
            stringBuilder.append("normal");
        }
        return stringBuilder.toString();
    }

    @Override
    public Map<alz, bov> a(afh afh2) {
        for (alz alz2 : afh2.P().a()) {
            this.b.put(alz2, this.a(alz2));
        }
        return this.b;
    }

    protected abstract bov a(alz var1);
}

