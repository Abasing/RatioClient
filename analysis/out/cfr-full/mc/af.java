/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;

public class af
extends i {
    @Override
    public String c() {
        return "fill";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.fill.usage";
    }

    @Override
    public void a(m m2, String[] stringArray2) throws bz {
        Object object;
        if (stringArray2.length < 7) {
            throw new cf("commands.fill.usage", new Object[0]);
        }
        m2.a(n.a.b, 0);
        cj cj2 = af.a(m2, stringArray2, 0, false);
        cfr_renamed_1 = af.a(m2, stringArray2, 3, false);
        afh cfr_renamed_0 = i.g(m2, stringArray2[6]);
        int cfr_renamed_2 = 0;
        if (stringArray2.length >= 8) {
            cfr_renamed_2 = af.a(stringArray2[7], 0, 15);
        }
        cfr_renamed_1 = new cj(Math.min(cj2.n(), cfr_renamed_1.n()), Math.min(cj2.o(), cfr_renamed_1.o()), Math.min(cj2.p(), cfr_renamed_1.p()));
        cfr_renamed_1 = new cj(Math.max(cj2.n(), cfr_renamed_1.n()), Math.max(cj2.o(), cfr_renamed_1.o()), Math.max(cj2.p(), cfr_renamed_1.p()));
        int cfr_renamed_4 = (cfr_renamed_1.n() - cfr_renamed_1.n() + 1) * (cfr_renamed_1.o() - cfr_renamed_1.o() + 1) * (cfr_renamed_1.p() - cfr_renamed_1.p() + 1);
        if (cfr_renamed_4 > 32768) {
            throw new bz("commands.fill.tooManyBlocks", cfr_renamed_4, 32768);
        }
        if (cfr_renamed_1.o() < 0 || cfr_renamed_1.o() >= 256) {
            throw new bz("commands.fill.outOfWorld", new Object[0]);
        }
        adm cfr_renamed_5 = m2.e();
        for (int i2 = cfr_renamed_1.p(); i2 < cfr_renamed_1.p() + 16; i2 += 16) {
            for (cfr_renamed_6 = cfr_renamed_1.n(); cfr_renamed_6 < cfr_renamed_1.n() + 16; cfr_renamed_6 += 16) {
                if (cfr_renamed_5.e(new cj(cfr_renamed_6, cfr_renamed_1.o() - cfr_renamed_1.o(), i2))) continue;
                throw new bz("commands.fill.outOfWorld", new Object[0]);
            }
        }
        dn dn2 = new dn();
        int cfr_renamed_6 = 0;
        if (stringArray2.length >= 10 && cfr_renamed_0.z()) {
            object = af.a(m2, stringArray2, 9).c();
            try {
                dn2 = ed.a((String)object);
                cfr_renamed_6 = 1;
            }
            catch (ec ec2) {
                throw new bz("commands.fill.tagError", ec2.getMessage());
            }
        }
        object = Lists.newArrayList();
        cfr_renamed_4 = 0;
        for (int i3 = cfr_renamed_1.p(); i3 <= cfr_renamed_1.p(); ++i3) {
            for (cfr_renamed_1 = cfr_renamed_1.o(); cfr_renamed_1 <= cfr_renamed_1.o(); ++cfr_renamed_1) {
                for (cfr_renamed_1 = cfr_renamed_1.n(); cfr_renamed_1 <= cfr_renamed_1.n(); ++cfr_renamed_1) {
                    alz cfr_renamed_7;
                    cj cj3 = new cj(cfr_renamed_1, cfr_renamed_1, i3);
                    if (stringArray2.length >= 9) {
                        if (stringArray2[8].equals("outline") || stringArray2[8].equals("hollow")) {
                            if (cfr_renamed_1 != cfr_renamed_1.n() && cfr_renamed_1 != cfr_renamed_1.n() && cfr_renamed_1 != cfr_renamed_1.o() && cfr_renamed_1 != cfr_renamed_1.o() && i3 != cfr_renamed_1.p() && i3 != cfr_renamed_1.p()) {
                                if (!stringArray2[8].equals("hollow")) continue;
                                cfr_renamed_5.a(cj3, afi.a.Q(), 2);
                                object.add(cj3);
                                continue;
                            }
                        } else if (stringArray2[8].equals("destroy")) {
                            cfr_renamed_5.b(cj3, true);
                        } else if (stringArray2[8].equals("keep")) {
                            if (!cfr_renamed_5.d(cj3)) {
                                continue;
                            }
                        } else if (stringArray2[8].equals("replace") && !cfr_renamed_0.z()) {
                            String[] stringArray2;
                            if (stringArray2.length > 9) {
                                Object object2 = i.g(m2, stringArray2[9]);
                                if (cfr_renamed_5.p(cj3).c() != object2) continue;
                            }
                            if (stringArray2.length > 10) {
                                int n2 = i.a(stringArray2[10]);
                                cfr_renamed_7 = cfr_renamed_5.p(cj3);
                                if (cfr_renamed_7.c().c(cfr_renamed_7) != n2) continue;
                            }
                        }
                    }
                    if ((object2 = cfr_renamed_5.s(cj3)) != null) {
                        if (object2 instanceof og) {
                            ((og)object2).l();
                        }
                        cfr_renamed_5.a(cj3, afi.cv.Q(), cfr_renamed_0 == afi.cv ? 2 : 4);
                    }
                    if (!cfr_renamed_5.a(cj3, cfr_renamed_7 = cfr_renamed_0.a(cfr_renamed_2), 2)) continue;
                    object.add(cj3);
                    ++cfr_renamed_4;
                    if (cfr_renamed_6 == 0 || (cfr_renamed_1 = cfr_renamed_5.s(cj3)) == null) continue;
                    dn2.a("x", cj3.n());
                    dn2.a("y", cj3.o());
                    dn2.a("z", cj3.p());
                    cfr_renamed_1.a(dn2);
                }
            }
        }
        Iterator iterator = object.iterator();
        while (iterator.hasNext()) {
            cj cj4 = (cj)iterator.next();
            afh cfr_renamed_8 = cfr_renamed_5.p(cj4).c();
            cfr_renamed_5.b(cj4, cfr_renamed_8);
        }
        if (cfr_renamed_4 <= 0) {
            throw new bz("commands.fill.failed", new Object[0]);
        }
        m2.a(n.a.b, cfr_renamed_4);
        af.a(m2, (k)this, "commands.fill.success", cfr_renamed_4);
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length > 0 && stringArray.length <= 3) {
            return af.a(stringArray, 0, cj2);
        }
        if (stringArray.length > 3 && stringArray.length <= 6) {
            return af.a(stringArray, 3, cj2);
        }
        if (stringArray.length == 7) {
            return af.a(stringArray, afh.c.c());
        }
        if (stringArray.length == 9) {
            return af.a(stringArray, "replace", "destroy", "keep", "hollow", "outline");
        }
        if (stringArray.length == 10 && "replace".equals(stringArray[8])) {
            return af.a(stringArray, afh.c.c());
        }
        return null;
    }
}

