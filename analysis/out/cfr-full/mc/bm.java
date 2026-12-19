/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class bm
extends i {
    @Override
    public String c() {
        return "summon";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.summon.usage";
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        if (stringArray.length < 1) {
            throw new cf("commands.summon.usage", new Object[0]);
        }
        String string = stringArray[0];
        cj cfr_renamed_0 = m2.c();
        aui cfr_renamed_2 = m2.d();
        double cfr_renamed_4 = cfr_renamed_2.a;
        double cfr_renamed_5 = cfr_renamed_2.b;
        double cfr_renamed_6 = cfr_renamed_2.c;
        if (stringArray.length >= 4) {
            cfr_renamed_4 = bm.b(cfr_renamed_4, stringArray[1], true);
            cfr_renamed_5 = bm.b(cfr_renamed_5, stringArray[2], false);
            cfr_renamed_6 = bm.b(cfr_renamed_6, stringArray[3], true);
            cfr_renamed_0 = new cj(cfr_renamed_4, cfr_renamed_5, cfr_renamed_6);
        }
        if (!(cfr_renamed_1 = m2.e()).e(cfr_renamed_0)) {
            throw new bz("commands.summon.outOfWorld", new Object[0]);
        }
        if ("LightningBolt".equals(string)) {
            cfr_renamed_1.c(new uv(cfr_renamed_1, cfr_renamed_4, cfr_renamed_5, cfr_renamed_6));
            bm.a(m2, (k)this, "commands.summon.success", new Object[0]);
            return;
        }
        dn cfr_renamed_7 = new dn();
        boolean cfr_renamed_8 = false;
        if (stringArray.length >= 5) {
            Object object = bm.a(m2, stringArray, 4);
            try {
                cfr_renamed_7 = ed.a(object.c());
                cfr_renamed_8 = true;
            }
            catch (ec cfr_renamed_9) {
                throw new bz("commands.summon.tagError", cfr_renamed_9.getMessage());
            }
        }
        cfr_renamed_7.a("id", string);
        try {
            object = pm.a(cfr_renamed_7, cfr_renamed_1);
        }
        catch (RuntimeException runtimeException) {
            throw new bz("commands.summon.failed", new Object[0]);
        }
        if (object == null) {
            throw new bz("commands.summon.failed", new Object[0]);
        }
        ((pk)object).b(cfr_renamed_4, cfr_renamed_5, cfr_renamed_6, ((pk)object).y, ((pk)object).z);
        if (!cfr_renamed_8 && object instanceof ps) {
            ((ps)object).a(cfr_renamed_1.E(new cj((pk)object)), null);
        }
        cfr_renamed_1.d((pk)object);
        Object cfr_renamed_11 = object;
        dn cfr_renamed_10 = cfr_renamed_7;
        while (cfr_renamed_11 != null && cfr_renamed_10.b("Riding", 10)) {
            pk pk2 = pm.a(cfr_renamed_10.m("Riding"), cfr_renamed_1);
            if (pk2 != null) {
                pk2.b(cfr_renamed_4, cfr_renamed_5, cfr_renamed_6, pk2.y, pk2.z);
                cfr_renamed_1.d(pk2);
                ((pk)cfr_renamed_11).a(pk2);
            }
            cfr_renamed_11 = pk2;
            cfr_renamed_10 = cfr_renamed_10.m("Riding");
        }
        bm.a(m2, (k)this, "commands.summon.success", new Object[0]);
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length == 1) {
            return bm.a(stringArray, pm.b());
        }
        if (stringArray.length > 1 && stringArray.length <= 4) {
            return bm.a(stringArray, 1, cj2);
        }
        return null;
    }
}

