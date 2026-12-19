/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class u
extends i {
    @Override
    public String c() {
        return "clone";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.clone.usage";
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        if (stringArray.length < 9) {
            throw new cf("commands.clone.usage", new Object[0]);
        }
        m2.a(n.a.b, 0);
        cj cj2 = u.a(m2, stringArray, 0, false);
        cj cj3 = u.a(m2, stringArray, 3, false);
        cfr_renamed_1 = u.a(m2, stringArray, 6, false);
        aqe cfr_renamed_0 = new aqe(cj2, cj3);
        aqe cfr_renamed_2 = new aqe(cfr_renamed_1, cfr_renamed_1.a(cfr_renamed_0.b()));
        int cfr_renamed_4 = cfr_renamed_0.c() * cfr_renamed_0.d() * cfr_renamed_0.e();
        if (cfr_renamed_4 > 32768) {
            throw new bz("commands.clone.tooManyBlocks", cfr_renamed_4, 32768);
        }
        boolean cfr_renamed_5 = false;
        afh cfr_renamed_6 = null;
        int cfr_renamed_7 = -1;
        if ((stringArray.length < 11 || !stringArray[10].equals("force") && !stringArray[10].equals("move")) && cfr_renamed_0.a(cfr_renamed_2)) {
            throw new bz("commands.clone.noOverlap", new Object[0]);
        }
        if (stringArray.length >= 11 && stringArray[10].equals("move")) {
            cfr_renamed_5 = true;
        }
        if (cfr_renamed_0.b < 0 || cfr_renamed_0.e >= 256 || cfr_renamed_2.b < 0 || cfr_renamed_2.e >= 256) {
            throw new bz("commands.clone.outOfWorld", new Object[0]);
        }
        adm cfr_renamed_8 = m2.e();
        if (!cfr_renamed_8.a(cfr_renamed_0) || !cfr_renamed_8.a(cfr_renamed_2)) {
            throw new bz("commands.clone.outOfWorld", new Object[0]);
        }
        boolean cfr_renamed_9 = false;
        if (stringArray.length >= 10) {
            if (stringArray[9].equals("masked")) {
                cfr_renamed_9 = true;
            } else if (stringArray[9].equals("filtered")) {
                if (stringArray.length < 12) {
                    throw new cf("commands.clone.usage", new Object[0]);
                }
                cfr_renamed_6 = u.g(m2, stringArray[11]);
                if (stringArray.length >= 13) {
                    cfr_renamed_7 = u.a(stringArray[12], 0, 15);
                }
            }
        }
        ArrayList cfr_renamed_10 = Lists.newArrayList();
        ArrayList cfr_renamed_11 = Lists.newArrayList();
        ArrayList cfr_renamed_12 = Lists.newArrayList();
        LinkedList cfr_renamed_3 = Lists.newLinkedList();
        cfr_renamed_1 = new cj(cfr_renamed_2.a - cfr_renamed_0.a, cfr_renamed_2.b - cfr_renamed_0.b, cfr_renamed_2.c - cfr_renamed_0.c);
        for (int i2 = cfr_renamed_0.c; i2 <= cfr_renamed_0.f; ++i2) {
            for (int i3 = cfr_renamed_0.b; i3 <= cfr_renamed_0.e; ++i3) {
                for (cfr_renamed_1 = cfr_renamed_0.a; cfr_renamed_1 <= cfr_renamed_0.d; ++cfr_renamed_1) {
                    cj cfr_renamed_22 = new cj(cfr_renamed_1, i3, i2);
                    cj cj4 = cfr_renamed_22.a(cfr_renamed_1);
                    alz cfr_renamed_14 = cfr_renamed_8.p(cfr_renamed_22);
                    if (cfr_renamed_9 && cfr_renamed_14.c() == afi.a || cfr_renamed_6 != null && (cfr_renamed_14.c() != cfr_renamed_6 || cfr_renamed_7 >= 0 && cfr_renamed_14.c().c(cfr_renamed_14) != cfr_renamed_7)) continue;
                    akw cfr_renamed_15 = cfr_renamed_8.s(cfr_renamed_22);
                    if (cfr_renamed_15 != null) {
                        dn dn2 = new dn();
                        cfr_renamed_15.b(dn2);
                        cfr_renamed_11.add(new a(cj4, cfr_renamed_14, dn2));
                        cfr_renamed_3.addLast(cfr_renamed_22);
                        continue;
                    }
                    if (cfr_renamed_14.c().o() || cfr_renamed_14.c().d()) {
                        cfr_renamed_10.add(new a(cj4, cfr_renamed_14, null));
                        cfr_renamed_3.addLast(cfr_renamed_22);
                        continue;
                    }
                    cfr_renamed_12.add(new a(cj4, cfr_renamed_14, null));
                    cfr_renamed_3.addFirst(cfr_renamed_22);
                }
            }
        }
        if (cfr_renamed_5) {
            for (cj cj32 : cfr_renamed_3) {
                akw akw2 = cfr_renamed_8.s(cj32);
                if (akw2 instanceof og) {
                    ((og)((Object)akw2)).l();
                }
                cfr_renamed_8.a(cj32, afi.cv.Q(), 2);
            }
            for (cj cj4 : cfr_renamed_3) {
                cfr_renamed_8.a(cj4, afi.a.Q(), 3);
            }
        }
        ArrayList arrayList = Lists.newArrayList();
        arrayList.addAll(cfr_renamed_10);
        arrayList.addAll(cfr_renamed_11);
        arrayList.addAll(cfr_renamed_12);
        List cfr_renamed_21 = Lists.reverse((List)arrayList);
        for (Object object : cfr_renamed_21) {
            akw akw2 = cfr_renamed_8.s(((a)object).a);
            if (akw2 instanceof og) {
                ((og)((Object)akw2)).l();
            }
            cfr_renamed_8.a(((a)object).a, afi.cv.Q(), 2);
        }
        cfr_renamed_4 = 0;
        for (Object object : arrayList) {
            if (!cfr_renamed_8.a(((a)object).a, ((a)object).b, 2)) continue;
            ++cfr_renamed_4;
        }
        for (Object object : cfr_renamed_11) {
            akw akw3 = cfr_renamed_8.s(((a)object).a);
            if (((a)object).c != null && akw3 != null) {
                ((a)object).c.a("x", ((a)object).a.n());
                ((a)object).c.a("y", ((a)object).a.o());
                ((a)object).c.a("z", ((a)object).a.p());
                akw3.a(((a)object).c);
                akw3.p_();
            }
            cfr_renamed_8.a(((a)object).a, ((a)object).b, 2);
        }
        for (Object object : cfr_renamed_21) {
            cfr_renamed_8.b(((a)object).a, ((a)object).b.c());
        }
        List<adw> list = cfr_renamed_8.a(cfr_renamed_0, false);
        if (list != null) {
            for (adw adw2 : list) {
                if (!cfr_renamed_0.b(adw2.a)) continue;
                cj cj5 = adw2.a.a(cfr_renamed_1);
                cfr_renamed_8.b(cj5, adw2.a(), (int)(adw2.b - cfr_renamed_8.P().f()), adw2.c);
            }
        }
        if (cfr_renamed_4 <= 0) {
            throw new bz("commands.clone.failed", new Object[0]);
        }
        m2.a(n.a.b, cfr_renamed_4);
        u.a(m2, (k)this, "commands.clone.success", cfr_renamed_4);
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length > 0 && stringArray.length <= 3) {
            return u.a(stringArray, 0, cj2);
        }
        if (stringArray.length > 3 && stringArray.length <= 6) {
            return u.a(stringArray, 3, cj2);
        }
        if (stringArray.length > 6 && stringArray.length <= 9) {
            return u.a(stringArray, 6, cj2);
        }
        if (stringArray.length == 10) {
            return u.a(stringArray, "replace", "masked", "filtered");
        }
        if (stringArray.length == 11) {
            return u.a(stringArray, "normal", "force", "move");
        }
        if (stringArray.length == 12 && "filtered".equals(stringArray[9])) {
            return u.a(stringArray, afh.c.c());
        }
        return null;
    }

    static class a {
        public final cj a;
        public final alz b;
        public final dn c;

        public a(cj cj2, alz alz2, dn dn2) {
            this.a = cj2;
            this.b = alz2;
            this.c = dn2;
        }
    }
}

