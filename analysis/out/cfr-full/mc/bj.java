/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import net.minecraft.server.MinecraftServer;

public class bj
extends i {
    @Override
    public String c() {
        return "spreadplayers";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.spreadplayers.usage";
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        if (stringArray.length < 6) {
            throw new cf("commands.spreadplayers.usage", new Object[0]);
        }
        int n2 = 0;
        cj cfr_renamed_0 = m2.c();
        double cfr_renamed_2 = bj.b(cfr_renamed_0.n(), stringArray[n2++], true);
        double cfr_renamed_4 = bj.b(cfr_renamed_0.p(), stringArray[n2++], true);
        double cfr_renamed_5 = bj.a(stringArray[n2++], 0.0);
        double cfr_renamed_6 = bj.a(stringArray[n2++], cfr_renamed_5 + 1.0);
        boolean cfr_renamed_7 = bj.d(stringArray[n2++]);
        ArrayList cfr_renamed_8 = Lists.newArrayList();
        while (n2 < stringArray.length) {
            String string;
            Object cfr_renamed_9;
            if (o.b(string = stringArray[n2++])) {
                cfr_renamed_9 = o.b(m2, string, pk.class);
                if (cfr_renamed_9.size() == 0) {
                    throw new ca();
                }
                cfr_renamed_8.addAll(cfr_renamed_9);
                continue;
            }
            cfr_renamed_9 = MinecraftServer.N().ap().a(string);
            if (cfr_renamed_9 == null) {
                throw new cd();
            }
            cfr_renamed_8.add(cfr_renamed_9);
        }
        m2.a(n.a.c, cfr_renamed_8.size());
        if (cfr_renamed_8.isEmpty()) {
            throw new ca();
        }
        m2.a(new fb("commands.spreadplayers.spreading." + (cfr_renamed_7 ? "teams" : "players"), cfr_renamed_8.size(), cfr_renamed_6, cfr_renamed_2, cfr_renamed_4, cfr_renamed_5));
        this.a(m2, cfr_renamed_8, new a(cfr_renamed_2, cfr_renamed_4), cfr_renamed_5, cfr_renamed_6, ((pk)cfr_renamed_8.get((int)0)).o, cfr_renamed_7);
    }

    private void a(m m2, List<pk> list, a a2, double d2, double d3, adm adm2, boolean bl2) throws bz {
        Random random = new Random();
        double cfr_renamed_0 = a2.a - d3;
        double cfr_renamed_2 = a2.b - d3;
        double cfr_renamed_4 = a2.a + d3;
        double cfr_renamed_5 = a2.b + d3;
        a[] cfr_renamed_6 = this.a(random, bl2 ? this.b(list) : list.size(), cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, cfr_renamed_5);
        int cfr_renamed_7 = this.a(a2, d2, adm2, random, cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, cfr_renamed_5, cfr_renamed_6, bl2);
        double cfr_renamed_8 = this.a(list, adm2, cfr_renamed_6, bl2);
        bj.a(m2, (k)this, "commands.spreadplayers.success." + (bl2 ? "teams" : "players"), cfr_renamed_6.length, a2.a, a2.b);
        if (cfr_renamed_6.length > 1) {
            m2.a(new fb("commands.spreadplayers.info." + (bl2 ? "teams" : "players"), String.format("%.2f", cfr_renamed_8), cfr_renamed_7));
        }
    }

    private int b(List<pk> list) {
        HashSet hashSet = Sets.newHashSet();
        for (pk pk2 : list) {
            if (pk2 instanceof wn) {
                hashSet.add(((wn)pk2).bO());
                continue;
            }
            hashSet.add(null);
        }
        return hashSet.size();
    }

    private int a(a a2, double d2, adm adm2, Random random, double d3, double d4, double d5, double d6, a[] aArray, boolean bl2) throws bz {
        int n2;
        cfr_renamed_5 = true;
        double cfr_renamed_0 = 3.4028234663852886E38;
        for (n2 = 0; n2 < 10000 && cfr_renamed_5; ++n2) {
            boolean cfr_renamed_5 = false;
            cfr_renamed_0 = 3.4028234663852886E38;
            for (int i2 = 0; i2 < aArray.length; ++i2) {
                a a3 = aArray[i2];
                int cfr_renamed_2 = 0;
                a5 = new a();
                for (int i3 = 0; i3 < aArray.length; ++i3) {
                    if (i2 == i3) continue;
                    a a4 = aArray[i3];
                    double cfr_renamed_4 = a3.a(a4);
                    cfr_renamed_0 = Math.min(cfr_renamed_4, cfr_renamed_0);
                    if (!(cfr_renamed_4 < d2)) continue;
                    ++cfr_renamed_2;
                    a5.a += a4.a - a3.a;
                    a5.b += a4.b - a3.b;
                }
                if (cfr_renamed_2 > 0) {
                    a5.a /= (double)cfr_renamed_2;
                    a5.b /= (double)cfr_renamed_2;
                    double d7 = a5.b();
                    if (d7 > 0.0) {
                        a5.a();
                        a3.b(a5);
                    } else {
                        a3.a(random, d3, d4, d5, d6);
                    }
                    cfr_renamed_5 = true;
                }
                if (!a3.a(d3, d4, d5, d6)) continue;
                cfr_renamed_5 = true;
            }
            if (cfr_renamed_5) continue;
            for (a a5 : aArray) {
                if (a5.b(adm2)) continue;
                a5.a(random, d3, d4, d5, d6);
                cfr_renamed_5 = true;
            }
        }
        if (n2 >= 10000) {
            throw new bz("commands.spreadplayers.failure." + (bl2 ? "teams" : "players"), aArray.length, a2.a, a2.b, String.format("%.2f", cfr_renamed_0));
        }
        return n2;
    }

    private double a(List<pk> list2, adm adm2, a[] aArray2, boolean bl2) {
        List<pk> list2;
        double d2 = 0.0;
        int cfr_renamed_0 = 0;
        HashMap cfr_renamed_2 = Maps.newHashMap();
        for (int i2 = 0; i2 < list2.size(); ++i2) {
            a cfr_renamed_4;
            pk pk2 = list2.get(i2);
            if (bl2) {
                auq auq2 = cfr_renamed_1 = pk2 instanceof wn ? ((wn)pk2).bO() : null;
                if (!cfr_renamed_2.containsKey(cfr_renamed_1)) {
                    cfr_renamed_2.put(cfr_renamed_1, aArray2[cfr_renamed_0++]);
                }
                cfr_renamed_4 = (a)cfr_renamed_2.get(cfr_renamed_1);
            } else {
                a[] aArray2;
                cfr_renamed_4 = aArray2[cfr_renamed_0++];
            }
            pk2.a((double)((float)ns.c(cfr_renamed_4.a) + 0.5f), (double)cfr_renamed_4.a(adm2), (double)ns.c(cfr_renamed_4.b) + 0.5);
            double d3 = Double.MAX_VALUE;
            for (int i3 = 0; i3 < aArray2.length; ++i3) {
                if (cfr_renamed_4 == aArray2[i3]) continue;
                double d4 = cfr_renamed_4.a(aArray2[i3]);
                d3 = Math.min(d4, d3);
            }
            d2 += d3;
        }
        return d2 /= (double)list2.size();
    }

    private a[] a(Random random, int n2, double d2, double d3, double d4, double d5) {
        a[] aArray = new a[n2];
        for (int i2 = 0; i2 < aArray.length; ++i2) {
            a a2 = new a();
            a2.a(random, d2, d3, d4, d5);
            aArray[i2] = a2;
        }
        return aArray;
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length >= 1 && stringArray.length <= 2) {
            return bj.b(stringArray, 0, cj2);
        }
        return null;
    }

    static class a {
        double a;
        double b;

        a() {
        }

        a(double d2, double d3) {
            this.a = d2;
            this.b = d3;
        }

        double a(a a2) {
            double d2 = this.a - a2.a;
            cfr_renamed_1 = this.b - a2.b;
            return Math.sqrt(d2 * d2 + cfr_renamed_1 * cfr_renamed_1);
        }

        void a() {
            double d2 = this.b();
            this.a /= d2;
            this.b /= d2;
        }

        float b() {
            return ns.a(this.a * this.a + this.b * this.b);
        }

        public void b(a a2) {
            this.a -= a2.a;
            this.b -= a2.b;
        }

        public boolean a(double d2, double d3, double d4, double d5) {
            boolean bl2 = false;
            if (this.a < d2) {
                this.a = d2;
                bl2 = true;
            } else if (this.a > d4) {
                this.a = d4;
                bl2 = true;
            }
            if (this.b < d3) {
                this.b = d3;
                bl2 = true;
            } else if (this.b > d5) {
                this.b = d5;
                bl2 = true;
            }
            return bl2;
        }

        public int a(adm adm2) {
            cj cj2 = new cj(this.a, 256.0, this.b);
            while (cj2.o() > 0) {
                if (adm2.p(cj2 = cj2.b()).c().t() == arm.a) continue;
                return cj2.o() + 1;
            }
            return 257;
        }

        public boolean b(adm adm2) {
            cj cj2 = new cj(this.a, 256.0, this.b);
            while (cj2.o() > 0) {
                arm arm2 = adm2.p(cj2 = cj2.b()).c().t();
                if (arm2 == arm.a) continue;
                return !arm2.d() && arm2 != arm.o;
            }
            return false;
        }

        public void a(Random random, double d2, double d3, double d4, double d5) {
            this.a = ns.a(random, d2, d4);
            this.b = ns.a(random, d3, d5);
        }
    }
}

