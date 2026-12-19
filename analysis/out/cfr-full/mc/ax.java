/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.server.MinecraftServer;

public class ax
extends i {
    private static final Map<String, Integer> a;

    @Override
    public String c() {
        return "replaceitem";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.replaceitem.usage";
    }

    @Override
    public void a(m m2, String[] stringArray2) throws bz {
        zw zw2;
        int cfr_renamed_0;
        String[] stringArray2;
        boolean bl2;
        if (stringArray2.length < 1) {
            throw new cf("commands.replaceitem.usage", new Object[0]);
        }
        if (stringArray2[0].equals("entity")) {
            bl2 = false;
        } else if (stringArray2[0].equals("block")) {
            bl2 = true;
        } else {
            throw new cf("commands.replaceitem.usage", new Object[0]);
        }
        if (bl2) {
            if (stringArray2.length < 6) {
                throw new cf("commands.replaceitem.block.usage", new Object[0]);
            }
            cfr_renamed_0 = 4;
        } else {
            if (stringArray2.length < 4) {
                throw new cf("commands.replaceitem.entity.usage", new Object[0]);
            }
            cfr_renamed_0 = 2;
        }
        int n2 = this.e(stringArray2[cfr_renamed_0++]);
        try {
            zw2 = ax.f(m2, stringArray2[cfr_renamed_0]);
        }
        catch (cb cb2) {
            if (afh.b(stringArray2[cfr_renamed_0]) == afi.a) {
                zw2 = null;
            }
            throw cb2;
        }
        int cfr_renamed_2 = stringArray2.length > ++cfr_renamed_0 ? ax.a(stringArray2[cfr_renamed_0++], 1, 64) : 1;
        int cfr_renamed_4 = stringArray2.length > cfr_renamed_0 ? ax.a(stringArray2[cfr_renamed_0++]) : 0;
        zx cfr_renamed_5 = new zx(zw2, cfr_renamed_2, cfr_renamed_4);
        if (stringArray2.length > cfr_renamed_0) {
            Object object = ax.a(m2, stringArray2, cfr_renamed_0).c();
            try {
                cfr_renamed_5.d(ed.a((String)object));
            }
            catch (ec cfr_renamed_6) {
                throw new bz("commands.replaceitem.tagError", cfr_renamed_6.getMessage());
            }
        }
        if (cfr_renamed_5.b() == null) {
            cfr_renamed_5 = null;
        }
        if (bl2) {
            m2.a(n.a.d, 0);
            object = ax.a(m2, stringArray2, 1, false);
            adm cfr_renamed_7 = m2.e();
            akw cfr_renamed_8 = cfr_renamed_7.s((cj)object);
            if (cfr_renamed_8 == null || !(cfr_renamed_8 instanceof og)) {
                throw new bz("commands.replaceitem.noContainer", ((df)object).n(), ((df)object).o(), ((df)object).p());
            }
            og cfr_renamed_9 = (og)((Object)cfr_renamed_8);
            if (n2 >= 0 && n2 < cfr_renamed_9.o_()) {
                cfr_renamed_9.a(n2, cfr_renamed_5);
            }
        } else {
            object = ax.b(m2, stringArray2[1]);
            m2.a(n.a.d, 0);
            if (object instanceof wn) {
                ((wn)object).bj.b();
            }
            if (!((pk)object).d(n2, cfr_renamed_5)) {
                throw new bz("commands.replaceitem.failed", n2, cfr_renamed_2, cfr_renamed_5 == null ? "Air" : cfr_renamed_5.C());
            }
            if (object instanceof wn) {
                ((wn)object).bj.b();
            }
        }
        m2.a(n.a.d, cfr_renamed_2);
        ax.a(m2, (k)this, "commands.replaceitem.success", n2, cfr_renamed_2, cfr_renamed_5 == null ? "Air" : cfr_renamed_5.C());
    }

    private int e(String string) throws bz {
        if (!a.containsKey(string)) {
            throw new bz("commands.generic.parameter.invalid", string);
        }
        return a.get(string);
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length == 1) {
            return ax.a(stringArray, "entity", "block");
        }
        if (stringArray.length == 2 && stringArray[0].equals("entity")) {
            return ax.a(stringArray, this.d());
        }
        if (stringArray.length >= 2 && stringArray.length <= 4 && stringArray[0].equals("block")) {
            return ax.a(stringArray, 1, cj2);
        }
        if (stringArray.length == 3 && stringArray[0].equals("entity") || stringArray.length == 5 && stringArray[0].equals("block")) {
            return ax.a(stringArray, a.keySet());
        }
        if (stringArray.length == 4 && stringArray[0].equals("entity") || stringArray.length == 6 && stringArray[0].equals("block")) {
            return ax.a(stringArray, zw.e.c());
        }
        return null;
    }

    protected String[] d() {
        return MinecraftServer.N().K();
    }

    @Override
    public boolean b(String[] stringArray, int n2) {
        return stringArray.length > 0 && stringArray[0].equals("entity") && n2 == 1;
    }

    static {
        int n2;
        a = Maps.newHashMap();
        for (n2 = 0; n2 < 54; ++n2) {
            a.put("slot.container." + n2, n2);
        }
        for (n2 = 0; n2 < 9; ++n2) {
            a.put("slot.hotbar." + n2, n2);
        }
        for (n2 = 0; n2 < 27; ++n2) {
            a.put("slot.inventory." + n2, 9 + n2);
        }
        for (n2 = 0; n2 < 27; ++n2) {
            a.put("slot.enderchest." + n2, 200 + n2);
        }
        for (n2 = 0; n2 < 8; ++n2) {
            a.put("slot.villager." + n2, 300 + n2);
        }
        for (n2 = 0; n2 < 15; ++n2) {
            a.put("slot.horse." + n2, 500 + n2);
        }
        a.put("slot.weapon", 99);
        a.put("slot.armor.head", 103);
        a.put("slot.armor.chest", 102);
        a.put("slot.armor.legs", 101);
        a.put("slot.armor.feet", 100);
        a.put("slot.horse.saddle", 400);
        a.put("slot.horse.armor", 401);
        a.put("slot.horse.chest", 499);
    }
}

