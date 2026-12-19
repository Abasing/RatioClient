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
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class bha
extends bhd<aku> {
    private static final Map<String, a> c = Maps.newHashMap();
    private static final jy d = new jy("textures/entity/banner_base.png");
    private bau e = new bau();

    @Override
    public void a(aku aku2, double d2, double d3, double d4, float f2, int n2) {
        float cfr_renamed_5;
        boolean bl2 = aku2.z() != null;
        cfr_renamed_1 = !bl2 || aku2.w() == afi.cK;
        int cfr_renamed_0 = bl2 ? aku2.u() : 0;
        long cfr_renamed_2 = bl2 ? aku2.z().K() : 0L;
        bfl.E();
        float cfr_renamed_4 = 0.6666667f;
        if (cfr_renamed_1) {
            bfl.b((float)d2 + 0.5f, (float)d3 + 0.75f * cfr_renamed_4, (float)d4 + 0.5f);
            float f3 = (float)(cfr_renamed_0 * 360) / 16.0f;
            bfl.b(-f3, 0.0f, 1.0f, 0.0f);
            this.e.b.j = true;
        } else {
            int n3 = cfr_renamed_0;
            cfr_renamed_5 = 0.0f;
            if (n3 == 2) {
                cfr_renamed_5 = 180.0f;
            }
            if (n3 == 4) {
                cfr_renamed_5 = 90.0f;
            }
            if (n3 == 5) {
                cfr_renamed_5 = -90.0f;
            }
            bfl.b((float)d2 + 0.5f, (float)d3 - 0.25f * cfr_renamed_4, (float)d4 + 0.5f);
            bfl.b(-cfr_renamed_5, 0.0f, 1.0f, 0.0f);
            bfl.b(0.0f, -0.3125f, -0.4375f);
            this.e.b.j = false;
        }
        cj cj2 = aku2.v();
        cfr_renamed_5 = (float)(cj2.n() * 7 + cj2.o() * 9 + cj2.p() * 13) + (float)cfr_renamed_2 + f2;
        this.e.a.f = (-0.0125f + 0.01f * ns.b(cfr_renamed_5 * (float)Math.PI * 0.02f)) * (float)Math.PI;
        bfl.B();
        jy cfr_renamed_6 = this.a(aku2);
        if (cfr_renamed_6 != null) {
            this.a(cfr_renamed_6);
            bfl.E();
            bfl.a(cfr_renamed_4, -cfr_renamed_4, -cfr_renamed_4);
            this.e.a();
            bfl.F();
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.F();
    }

    private jy a(aku aku2) {
        String string = aku2.g();
        if (string.isEmpty()) {
            return null;
        }
        a cfr_renamed_0 = c.get(string);
        if (cfr_renamed_0 == null) {
            if (c.size() >= 256) {
                long l2 = System.currentTimeMillis();
                Iterator<String> cfr_renamed_2 = c.keySet().iterator();
                while (cfr_renamed_2.hasNext()) {
                    String string2 = cfr_renamed_2.next();
                    a a2 = c.get(string2);
                    if (l2 - a2.a <= 60000L) continue;
                    ave.A().P().c(a2.b);
                    cfr_renamed_2.remove();
                }
                if (c.size() >= 256) {
                    return null;
                }
            }
            List<aku.a> list = aku2.c();
            List<zd> cfr_renamed_5 = aku2.e();
            ArrayList arrayList = Lists.newArrayList();
            for (aku.a a3 : list) {
                arrayList.add("textures/entity/banner/" + a3.a() + ".png");
            }
            cfr_renamed_0 = new a();
            cfr_renamed_0.b = new jy(string);
            ave.A().P().a(cfr_renamed_0.b, new bmc(d, arrayList, cfr_renamed_5));
            c.put(string, cfr_renamed_0);
        }
        cfr_renamed_0.a = System.currentTimeMillis();
        return cfr_renamed_0.b;
    }

    static class a {
        public long a;
        public jy b;

        private a() {
        }
    }
}

