/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class aj
extends i {
    @Override
    public String c() {
        return "give";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.give.usage";
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        if (stringArray.length < 2) {
            throw new cf("commands.give.usage", new Object[0]);
        }
        lf lf2 = aj.a(m2, stringArray[0]);
        zw cfr_renamed_0 = aj.f(m2, stringArray[1]);
        int cfr_renamed_2 = stringArray.length >= 3 ? aj.a(stringArray[2], 1, 64) : 1;
        int cfr_renamed_4 = stringArray.length >= 4 ? aj.a(stringArray[3]) : 0;
        zx cfr_renamed_5 = new zx(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4);
        if (stringArray.length >= 5) {
            String string = aj.a(m2, stringArray, 4).c();
            try {
                cfr_renamed_5.d(ed.a(string));
            }
            catch (ec cfr_renamed_6) {
                throw new bz("commands.give.tagError", cfr_renamed_6.getMessage());
            }
        }
        if (cfr_renamed_1 = lf2.bi.a(cfr_renamed_5)) {
            lf2.o.a((pk)lf2, "random.pop", 0.2f, ((lf2.bc().nextFloat() - lf2.bc().nextFloat()) * 0.7f + 1.0f) * 2.0f);
            lf2.bj.b();
        }
        if (!cfr_renamed_1 || cfr_renamed_5.b > 0) {
            m2.a(n.a.d, cfr_renamed_2 - cfr_renamed_5.b);
            uz cfr_renamed_7 = lf2.a(cfr_renamed_5, false);
            if (cfr_renamed_7 != null) {
                cfr_renamed_7.q();
                cfr_renamed_7.b(lf2.e_());
            }
        } else {
            cfr_renamed_5.b = 1;
            m2.a(n.a.d, cfr_renamed_2);
            uz cfr_renamed_8 = lf2.a(cfr_renamed_5, false);
            if (cfr_renamed_8 != null) {
                cfr_renamed_8.v();
            }
        }
        aj.a(m2, (k)this, "commands.give.success", cfr_renamed_5.C(), cfr_renamed_2, lf2.e_());
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length == 1) {
            return aj.a(stringArray, this.d());
        }
        if (stringArray.length == 2) {
            return aj.a(stringArray, zw.e.c());
        }
        return null;
    }

    protected String[] d() {
        return MinecraftServer.N().K();
    }

    @Override
    public boolean b(String[] stringArray, int n2) {
        return n2 == 0;
    }
}

