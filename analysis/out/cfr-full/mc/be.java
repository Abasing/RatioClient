/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class be
extends i {
    @Override
    public String c() {
        return "setblock";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.setblock.usage";
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        if (stringArray.length < 4) {
            throw new cf("commands.setblock.usage", new Object[0]);
        }
        m2.a(n.a.b, 0);
        cj cj2 = be.a(m2, stringArray, 0, false);
        afh cfr_renamed_0 = i.g(m2, stringArray[3]);
        int cfr_renamed_2 = 0;
        if (stringArray.length >= 5) {
            cfr_renamed_2 = be.a(stringArray[4], 0, 15);
        }
        if (!(cfr_renamed_1 = m2.e()).e(cj2)) {
            throw new bz("commands.setblock.outOfWorld", new Object[0]);
        }
        dn cfr_renamed_4 = new dn();
        boolean cfr_renamed_5 = false;
        if (stringArray.length >= 7 && cfr_renamed_0.z()) {
            Object object = be.a(m2, stringArray, 6).c();
            try {
                cfr_renamed_4 = ed.a((String)object);
                cfr_renamed_5 = true;
            }
            catch (ec cfr_renamed_6) {
                throw new bz("commands.setblock.tagError", cfr_renamed_6.getMessage());
            }
        }
        if (stringArray.length >= 6) {
            if (stringArray[5].equals("destroy")) {
                cfr_renamed_1.b(cj2, true);
                if (cfr_renamed_0 == afi.a) {
                    be.a(m2, (k)this, "commands.setblock.success", new Object[0]);
                    return;
                }
            } else if (stringArray[5].equals("keep") && !cfr_renamed_1.d(cj2)) {
                throw new bz("commands.setblock.noChange", new Object[0]);
            }
        }
        if ((object = cfr_renamed_1.s(cj2)) != null) {
            if (object instanceof og) {
                ((og)object).l();
            }
            cfr_renamed_1.a(cj2, afi.a.Q(), cfr_renamed_0 == afi.a ? 2 : 4);
        }
        if (!cfr_renamed_1.a(cj2, cfr_renamed_1 = cfr_renamed_0.a(cfr_renamed_2), 2)) {
            throw new bz("commands.setblock.noChange", new Object[0]);
        }
        if (cfr_renamed_5 && (cfr_renamed_1 = cfr_renamed_1.s(cj2)) != null) {
            cfr_renamed_4.a("x", cj2.n());
            cfr_renamed_4.a("y", cj2.o());
            cfr_renamed_4.a("z", cj2.p());
            cfr_renamed_1.a(cfr_renamed_4);
        }
        cfr_renamed_1.b(cj2, cfr_renamed_1.c());
        m2.a(n.a.b, 1);
        be.a(m2, (k)this, "commands.setblock.success", new Object[0]);
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length > 0 && stringArray.length <= 3) {
            return be.a(stringArray, 0, cj2);
        }
        if (stringArray.length == 4) {
            return be.a(stringArray, afh.c.c());
        }
        if (stringArray.length == 6) {
            return be.a(stringArray, "replace", "destroy", "keep");
        }
        return null;
    }
}

