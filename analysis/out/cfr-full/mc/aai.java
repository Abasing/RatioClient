/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class aai
extends zw {
    private Map<Integer, List<pf>> a = Maps.newHashMap();
    private static final Map<List<pf>, Integer> b = Maps.newLinkedHashMap();

    public aai() {
        this.c(1);
        this.a(true);
        this.d(0);
        this.a(yz.k);
    }

    public List<pf> h(zx zx2) {
        if (!zx2.n() || !zx2.o().b("CustomPotionEffects", 9)) {
            List<pf> list = this.a.get(zx2.i());
            if (list == null) {
                list = abe.b(zx2.i(), false);
                this.a.put(zx2.i(), list);
            }
            return list;
        }
        ArrayList arrayList = Lists.newArrayList();
        du cfr_renamed_0 = zx2.o().c("CustomPotionEffects", 10);
        for (int i2 = 0; i2 < cfr_renamed_0.c(); ++i2) {
            dn dn2 = cfr_renamed_0.b(i2);
            pf cfr_renamed_2 = pf.b(dn2);
            if (cfr_renamed_2 == null) continue;
            arrayList.add(cfr_renamed_2);
        }
        return arrayList;
    }

    public List<pf> e(int n2) {
        List<pf> list = this.a.get(n2);
        if (list == null) {
            list = abe.b(n2, false);
            this.a.put(n2, list);
        }
        return list;
    }

    @Override
    public zx b(zx zx2, adm adm2, wn wn22) {
        wn wn22;
        if (!wn22.bA.d) {
            --zx2.b;
        }
        if (!adm2.D && (cfr_renamed_1 = this.h(zx2)) != null) {
            for (pf pf2 : cfr_renamed_1) {
                wn22.c(new pf(pf2));
            }
        }
        wn22.b(na.ad[zw.b(this)]);
        if (!wn22.bA.d) {
            if (zx2.b <= 0) {
                return new zx(zy.bA);
            }
            wn22.bi.a(new zx(zy.bA));
        }
        return zx2;
    }

    @Override
    public int d(zx zx2) {
        return 32;
    }

    @Override
    public aba e(zx zx2) {
        return aba.c;
    }

    @Override
    public zx a(zx zx2, adm adm2, wn wn2) {
        if (aai.f(zx2.i())) {
            if (!wn2.bA.d) {
                --zx2.b;
            }
            adm2.a((pk)wn2, "random.bow", 0.5f, 0.4f / (g.nextFloat() * 0.4f + 0.8f));
            if (!adm2.D) {
                adm2.d(new xc(adm2, (pr)wn2, zx2));
            }
            wn2.b(na.ad[zw.b(this)]);
            return zx2;
        }
        wn2.a(zx2, this.d(zx2));
        return zx2;
    }

    public static boolean f(int n2) {
        return (n2 & 0x4000) != 0;
    }

    public int g(int n2) {
        return abe.a(n2, false);
    }

    @Override
    public int a(zx zx2, int n2) {
        if (n2 > 0) {
            return 0xFFFFFF;
        }
        return this.g(zx2.i());
    }

    public boolean h(int n2) {
        List<pf> list = this.e(n2);
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (pf pf2 : list) {
            if (!pe.a[pf2.a()].b()) continue;
            return true;
        }
        return false;
    }

    @Override
    public String a(zx zx2) {
        if (zx2.i() == 0) {
            return di.a("item.emptyPotion.name").trim();
        }
        String string = "";
        if (aai.f(zx2.i())) {
            string = di.a("potion.prefix.grenade").trim() + " ";
        }
        if ((cfr_renamed_1 = zy.bz.h(zx2)) != null && !cfr_renamed_1.isEmpty()) {
            cfr_renamed_1 = cfr_renamed_1.get(0).g();
            cfr_renamed_1 = cfr_renamed_1 + ".postfix";
            return string + di.a(cfr_renamed_1).trim();
        }
        cfr_renamed_1 = abe.c(zx2.i());
        return di.a(cfr_renamed_1).trim() + " " + super.a(zx2);
    }

    @Override
    public void a(zx zx2, wn wn2, List<String> list3, boolean bl2) {
        Object object;
        if (zx2.i() == 0) {
            return;
        }
        List<pf> list2 = zy.bz.h(zx2);
        HashMultimap cfr_renamed_0 = HashMultimap.create();
        if (list2 != null && !list2.isEmpty()) {
            for (pf pf2 : list2) {
                object = di.a(pf2.g()).trim();
                pe pe2 = pe.a[pf2.a()];
                Map<qb, qd> cfr_renamed_2 = pe2.l();
                if (cfr_renamed_2 != null && cfr_renamed_2.size() > 0) {
                    for (Map.Entry<qb, qd> entry : cfr_renamed_2.entrySet()) {
                        qd qd2 = entry.getValue();
                        qd qd3 = new qd(qd2.b(), pe2.a(pf2.c(), qd2), qd2.c());
                        cfr_renamed_0.put((Object)entry.getKey().a(), (Object)qd3);
                    }
                }
                if (pf2.c() > 0) {
                    object = (String)object + " " + di.a("potion.potency." + pf2.c()).trim();
                }
                if (pf2.b() > 20) {
                    object = (String)object + " (" + pe.a(pf2) + ")";
                }
                if (pe2.g()) {
                    list3.add((Object)((Object)a.m) + (String)object);
                    continue;
                }
                list3.add((Object)((Object)a.h) + (String)object);
            }
        } else {
            String iterator = di.a("potion.empty").trim();
            list3.add((Object)((Object)a.h) + iterator);
        }
        if (!cfr_renamed_0.isEmpty()) {
            list3.add("");
            list3.add((Object)((Object)a.f) + di.a("potion.effects.whenDrank"));
            for (Map.Entry entry : cfr_renamed_0.entries()) {
                object = (qd)entry.getValue();
                double d2 = ((qd)object).d();
                double cfr_renamed_4 = ((qd)object).c() == 1 || ((qd)object).c() == 2 ? ((qd)object).d() * 100.0 : ((qd)object).d();
                if (d2 > 0.0) {
                    list3.add((Object)((Object)a.j) + di.a("attribute.modifier.plus." + ((qd)object).c(), zx.a.format(cfr_renamed_4), di.a("attribute.name." + (String)entry.getKey())));
                    continue;
                }
                if (!(d2 < 0.0)) continue;
                list3.add((Object)((Object)a.m) + di.a("attribute.modifier.take." + ((qd)object).c(), zx.a.format(cfr_renamed_4 *= -1.0), di.a("attribute.name." + (String)entry.getKey())));
            }
        }
    }

    @Override
    public boolean f(zx zx2) {
        List<pf> list = this.h(zx2);
        return list != null && !list.isEmpty();
    }

    @Override
    public void a(zw zw2, yz yz2, List<zx> list) {
        super.a(zw2, yz2, list);
        if (b.isEmpty()) {
            for (int i2 = 0; i2 <= 15; ++i2) {
                for (n2 = 0; n2 <= 1; ++n2) {
                    cfr_renamed_1 = i2;
                    cfr_renamed_1 = n2 == 0 ? (cfr_renamed_1 |= 0x2000) : (cfr_renamed_1 |= 0x4000);
                    for (cfr_renamed_1 = 0; cfr_renamed_1 <= 2; ++cfr_renamed_1) {
                        cfr_renamed_1 = cfr_renamed_1;
                        if (cfr_renamed_1 != 0) {
                            if (cfr_renamed_1 == 1) {
                                cfr_renamed_1 |= 0x20;
                            } else if (cfr_renamed_1 == 2) {
                                cfr_renamed_1 |= 0x40;
                            }
                        }
                        if ((cfr_renamed_1 = abe.b(cfr_renamed_1, false)) == null || cfr_renamed_1.isEmpty()) continue;
                        b.put(cfr_renamed_1, cfr_renamed_1);
                    }
                }
            }
        }
        for (int n2 : b.values()) {
            list.add(new zx(zw2, 1, n2));
        }
    }
}

