/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class zn
extends zw {
    @Override
    public int a(zx zx22, int n2) {
        zx zx22;
        if (n2 == 1) {
            eb eb2 = zn.a(zx22, "Colors");
            if (eb2 instanceof ds) {
                ds ds2 = (ds)eb2;
                int[] cfr_renamed_0 = ds2.c();
                if (cfr_renamed_0.length == 1) {
                    return cfr_renamed_0[0];
                }
                int cfr_renamed_2 = 0;
                int cfr_renamed_4 = 0;
                int cfr_renamed_5 = 0;
                for (int n3 : cfr_renamed_0) {
                    cfr_renamed_2 += (n3 & 0xFF0000) >> 16;
                    cfr_renamed_4 += (n3 & 0xFF00) >> 8;
                    cfr_renamed_5 += (n3 & 0xFF) >> 0;
                }
                return (cfr_renamed_2 /= cfr_renamed_0.length) << 16 | (cfr_renamed_4 /= cfr_renamed_0.length) << 8 | (cfr_renamed_5 /= cfr_renamed_0.length);
            }
            return 0x8A8A8A;
        }
        return super.a(zx22, n2);
    }

    public static eb a(zx zx2, String string) {
        if (zx2.n() && (cfr_renamed_1 = zx2.o().m("Explosion")) != null) {
            return cfr_renamed_1.a(string);
        }
        return null;
    }

    @Override
    public void a(zx zx2, wn wn2, List<String> list, boolean bl2) {
        if (zx2.n() && (cfr_renamed_1 = zx2.o().m("Explosion")) != null) {
            zn.a(cfr_renamed_1, list);
        }
    }

    /*
     * WARNING - void declaration
     */
    public static void a(dn dn2, List<String> list2) {
        boolean bl2;
        boolean bl22;
        int[] nArray;
        byte by = dn2.d("Type");
        if (by >= 0 && by <= 4) {
            list2.add(di.a("item.fireworksCharge.type." + by).trim());
        } else {
            list2.add(di.a("item.fireworksCharge.type").trim());
        }
        int[] cfr_renamed_0 = dn2.l("Colors");
        if (cfr_renamed_0.length > 0) {
            boolean bl3 = true;
            String cfr_renamed_2 = "";
            for (int n3 : cfr_renamed_0) {
                if (!bl3) {
                    cfr_renamed_2 = cfr_renamed_2 + ", ";
                }
                bl3 = false;
                boolean cfr_renamed_4 = false;
                for (int n2 = 0; n2 < ze.a.length; ++n2) {
                    if (n3 != ze.a[n2]) continue;
                    cfr_renamed_4 = true;
                    cfr_renamed_2 = cfr_renamed_2 + di.a("item.fireworksCharge." + zd.a(n2).d());
                    break;
                }
                if (cfr_renamed_4) continue;
                cfr_renamed_2 = cfr_renamed_2 + di.a("item.fireworksCharge.customColor");
            }
            list2.add(cfr_renamed_2);
        }
        if ((nArray = dn2.l("FadeColors")).length > 0) {
            void var6_11;
            boolean bl4 = true;
            String string = di.a("item.fireworksCharge.fadeTo") + " ";
            for (int n2 : nArray) {
                if (!bl4) {
                    String string2 = (String)var6_11 + ", ";
                }
                bl4 = false;
                boolean bl3 = false;
                for (int i2 = 0; i2 < 16; ++i2) {
                    if (n2 != ze.a[i2]) continue;
                    bl3 = true;
                    String string3 = (String)var6_11 + di.a("item.fireworksCharge." + zd.a(i2).d());
                    break;
                }
                if (bl3) continue;
                String string4 = (String)var6_11 + di.a("item.fireworksCharge.customColor");
            }
            list2.add((String)var6_11);
        }
        if (bl22 = dn2.n("Trail")) {
            list2.add(di.a("item.fireworksCharge.trail"));
        }
        if (bl2 = dn2.n("Flicker")) {
            list2.add(di.a("item.fireworksCharge.flicker"));
        }
    }
}

