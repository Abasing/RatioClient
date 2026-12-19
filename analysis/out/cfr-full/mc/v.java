/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class v
extends i {
    @Override
    public String c() {
        return "testforblocks";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.compare.usage";
    }

    @Override
    public void a(m m22, String[] stringArray) throws bz {
        m m22;
        if (stringArray.length < 9) {
            throw new cf("commands.compare.usage", new Object[0]);
        }
        m22.a(n.a.b, 0);
        cj cj2 = v.a(m22, stringArray, 0, false);
        cfr_renamed_1 = v.a(m22, stringArray, 3, false);
        cfr_renamed_1 = v.a(m22, stringArray, 6, false);
        aqe cfr_renamed_0 = new aqe(cj2, cfr_renamed_1);
        aqe cfr_renamed_2 = new aqe(cfr_renamed_1, cfr_renamed_1.a(cfr_renamed_0.b()));
        int cfr_renamed_4 = cfr_renamed_0.c() * cfr_renamed_0.d() * cfr_renamed_0.e();
        if (cfr_renamed_4 > 524288) {
            throw new bz("commands.compare.tooManyBlocks", cfr_renamed_4, 524288);
        }
        if (cfr_renamed_0.b < 0 || cfr_renamed_0.e >= 256 || cfr_renamed_2.b < 0 || cfr_renamed_2.e >= 256) {
            throw new bz("commands.compare.outOfWorld", new Object[0]);
        }
        adm cfr_renamed_5 = m22.e();
        if (!cfr_renamed_5.a(cfr_renamed_0) || !cfr_renamed_5.a(cfr_renamed_2)) {
            throw new bz("commands.compare.outOfWorld", new Object[0]);
        }
        boolean cfr_renamed_6 = false;
        if (stringArray.length > 9 && stringArray[9].equals("masked")) {
            cfr_renamed_6 = true;
        }
        cfr_renamed_4 = 0;
        cfr_renamed_1 = new cj(cfr_renamed_2.a - cfr_renamed_0.a, cfr_renamed_2.b - cfr_renamed_0.b, cfr_renamed_2.c - cfr_renamed_0.c);
        cj.a cfr_renamed_7 = new cj.a();
        cj.a cfr_renamed_8 = new cj.a();
        for (int i2 = cfr_renamed_0.c; i2 <= cfr_renamed_0.f; ++i2) {
            for (cfr_renamed_1 = cfr_renamed_0.b; cfr_renamed_1 <= cfr_renamed_0.e; ++cfr_renamed_1) {
                for (cfr_renamed_1 = cfr_renamed_0.a; cfr_renamed_1 <= cfr_renamed_0.d; ++cfr_renamed_1) {
                    cfr_renamed_7.c(cfr_renamed_1, cfr_renamed_1, i2);
                    cfr_renamed_8.c(cfr_renamed_1 + cfr_renamed_1.n(), cfr_renamed_1 + cfr_renamed_1.o(), i2 + cfr_renamed_1.p());
                    boolean bl2 = false;
                    alz cfr_renamed_9 = cfr_renamed_5.p(cfr_renamed_7);
                    if (cfr_renamed_6 && cfr_renamed_9.c() == afi.a) continue;
                    if (cfr_renamed_9 == cfr_renamed_5.p(cfr_renamed_8)) {
                        akw akw2 = cfr_renamed_5.s(cfr_renamed_7);
                        cfr_renamed_1 = cfr_renamed_5.s(cfr_renamed_8);
                        if (akw2 != null && cfr_renamed_1 != null) {
                            dn dn2 = new dn();
                            akw2.b(dn2);
                            dn2.o("x");
                            dn2.o("y");
                            dn2.o("z");
                            cfr_renamed_1 = new dn();
                            cfr_renamed_1.b(cfr_renamed_1);
                            cfr_renamed_1.o("x");
                            cfr_renamed_1.o("y");
                            cfr_renamed_1.o("z");
                            if (!dn2.equals(cfr_renamed_1)) {
                                bl2 = true;
                            }
                        } else if (akw2 != null) {
                            bl2 = true;
                        }
                    } else {
                        bl2 = true;
                    }
                    ++cfr_renamed_4;
                    if (!bl2) continue;
                    throw new bz("commands.compare.failed", new Object[0]);
                }
            }
        }
        m22.a(n.a.b, cfr_renamed_4);
        v.a(m22, (k)this, "commands.compare.success", cfr_renamed_4);
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length > 0 && stringArray.length <= 3) {
            return v.a(stringArray, 0, cj2);
        }
        if (stringArray.length > 3 && stringArray.length <= 6) {
            return v.a(stringArray, 3, cj2);
        }
        if (stringArray.length > 6 && stringArray.length <= 9) {
            return v.a(stringArray, 6, cj2);
        }
        if (stringArray.length == 10) {
            return v.a(stringArray, "masked", "all");
        }
        return null;
    }
}

