/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class ev {
    public static eu a(m m2, eu eu22, pk pk2) throws bz {
        Object object;
        eu cfr_renamed_2 = null;
        if (eu22 instanceof ex) {
            ex cfr_renamed_4 = (ex)eu22;
            String cfr_renamed_0 = cfr_renamed_4.g();
            if (o.b(cfr_renamed_0)) {
                List<pk> list = o.b(m2, cfr_renamed_0, pk.class);
                if (list.size() == 1) {
                    cfr_renamed_0 = list.get(0).e_();
                } else {
                    throw new ca();
                }
            }
            cfr_renamed_2 = pk2 != null && cfr_renamed_0.equals("*") ? new ex(pk2.e_(), cfr_renamed_4.h()) : new ex(cfr_renamed_0, cfr_renamed_4.h());
            ((ex)cfr_renamed_2).b(cfr_renamed_4.e());
        } else if (eu22 instanceof ey) {
            object = ((ey)eu22).g();
            cfr_renamed_2 = o.b(m2, (String)object);
            if (cfr_renamed_2 == null) {
                cfr_renamed_2 = new fa("");
            }
        } else if (eu22 instanceof fa) {
            cfr_renamed_2 = new fa(((fa)eu22).g());
        } else if (eu22 instanceof fb) {
            object = ((fb)eu22).j();
            for (int i2 = 0; i2 < ((Object[])object).length; ++i2) {
                Object object2 = object[i2];
                if (!(object2 instanceof eu)) continue;
                object[i2] = ev.a(m2, (eu)object2, pk2);
            }
            cfr_renamed_2 = new fb(((fb)eu22).i(), (Object[])object);
        } else {
            return eu22;
        }
        object = eu22.b();
        if (object != null) {
            cfr_renamed_2.a(((ez)object).m());
        }
        for (eu eu2 : eu22.a()) {
            cfr_renamed_2.a(ev.a(m2, eu2, pk2));
        }
        return cfr_renamed_2;
    }
}

