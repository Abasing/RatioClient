/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ab
extends i {
    @Override
    public String c() {
        return "enchant";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.enchant.usage";
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        Object cfr_renamed_2;
        int cfr_renamed_0;
        if (stringArray.length < 2) {
            throw new cf("commands.enchant.usage", new Object[0]);
        }
        lf lf2 = ab.a(m2, stringArray[0]);
        m2.a(n.a.d, 0);
        try {
            cfr_renamed_0 = ab.a(stringArray[1], 0);
        }
        catch (cb cb2) {
            cfr_renamed_2 = aci.b(stringArray[1]);
            if (cfr_renamed_2 == null) {
                throw cb2;
            }
            cfr_renamed_0 = ((aci)cfr_renamed_2).B;
        }
        int n2 = 1;
        cfr_renamed_2 = lf2.bZ();
        if (cfr_renamed_2 == null) {
            throw new bz("commands.enchant.noItem", new Object[0]);
        }
        aci cfr_renamed_4 = aci.c(cfr_renamed_0);
        if (cfr_renamed_4 == null) {
            throw new cb("commands.enchant.notFound", cfr_renamed_0);
        }
        if (!cfr_renamed_4.a((zx)cfr_renamed_2)) {
            throw new bz("commands.enchant.cantEnchant", new Object[0]);
        }
        if (stringArray.length >= 3) {
            n2 = ab.a(stringArray[2], cfr_renamed_4.e(), cfr_renamed_4.b());
        }
        if (((zx)cfr_renamed_2).n() && (cfr_renamed_1 = ((zx)cfr_renamed_2).p()) != null) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_1.c(); ++cfr_renamed_1) {
                short s2 = cfr_renamed_1.b(cfr_renamed_1).e("id");
                if (aci.c(s2) == null || (cfr_renamed_1 = aci.c(s2)).a(cfr_renamed_4)) continue;
                throw new bz("commands.enchant.cantCombine", cfr_renamed_4.d(n2), cfr_renamed_1.d(cfr_renamed_1.b(cfr_renamed_1).e("lvl")));
            }
        }
        ((zx)cfr_renamed_2).a(cfr_renamed_4, n2);
        ab.a(m2, (k)this, "commands.enchant.success", new Object[0]);
        m2.a(n.a.d, 1);
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length == 1) {
            return ab.a(stringArray, this.d());
        }
        if (stringArray.length == 2) {
            return ab.a(stringArray, aci.c());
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

