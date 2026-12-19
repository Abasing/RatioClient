/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class bp
extends i {
    @Override
    public String c() {
        return "testforblock";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.testforblock.usage";
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        if (stringArray.length < 4) {
            throw new cf("commands.testforblock.usage", new Object[0]);
        }
        m2.a(n.a.b, 0);
        cj cj2 = bp.a(m2, stringArray, 0, false);
        afh cfr_renamed_0 = afh.b(stringArray[3]);
        if (cfr_renamed_0 == null) {
            throw new cb("commands.setblock.notFound", stringArray[3]);
        }
        int cfr_renamed_2 = -1;
        if (stringArray.length >= 5) {
            cfr_renamed_2 = bp.a(stringArray[4], -1, 15);
        }
        if (!(cfr_renamed_1 = m2.e()).e(cj2)) {
            throw new bz("commands.testforblock.outOfWorld", new Object[0]);
        }
        dn cfr_renamed_4 = new dn();
        boolean cfr_renamed_5 = false;
        if (stringArray.length >= 6 && cfr_renamed_0.z()) {
            Object object = bp.a(m2, stringArray, 5).c();
            try {
                cfr_renamed_4 = ed.a((String)object);
                cfr_renamed_5 = true;
            }
            catch (ec cfr_renamed_6) {
                throw new bz("commands.setblock.tagError", cfr_renamed_6.getMessage());
            }
        }
        if ((cfr_renamed_1 = (object = cfr_renamed_1.p(cj2)).c()) != cfr_renamed_0) {
            throw new bz("commands.testforblock.failed.tile", cj2.n(), cj2.o(), cj2.p(), cfr_renamed_1.f(), cfr_renamed_0.f());
        }
        if (cfr_renamed_2 > -1 && (cfr_renamed_1 = object.c().c((alz)object)) != cfr_renamed_2) {
            throw new bz("commands.testforblock.failed.data", cj2.n(), cj2.o(), cj2.p(), cfr_renamed_1, cfr_renamed_2);
        }
        if (cfr_renamed_5) {
            akw cfr_renamed_7 = cfr_renamed_1.s(cj2);
            if (cfr_renamed_7 == null) {
                throw new bz("commands.testforblock.failed.tileEntity", cj2.n(), cj2.o(), cj2.p());
            }
            dn cfr_renamed_8 = new dn();
            cfr_renamed_7.b(cfr_renamed_8);
            if (!dy.a(cfr_renamed_4, cfr_renamed_8, true)) {
                throw new bz("commands.testforblock.failed.nbt", cj2.n(), cj2.o(), cj2.p());
            }
        }
        m2.a(n.a.b, 1);
        bp.a(m2, (k)this, "commands.testforblock.success", cj2.n(), cj2.o(), cj2.p());
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length > 0 && stringArray.length <= 3) {
            return bp.a(stringArray, 0, cj2);
        }
        if (stringArray.length == 4) {
            return bp.a(stringArray, afh.c.c());
        }
        return null;
    }
}

