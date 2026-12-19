/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class bn
extends i {
    @Override
    public String c() {
        return "tp";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.tp.usage";
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        if (stringArray.length < 1) {
            throw new cf("commands.tp.usage", new Object[0]);
        }
        int cfr_renamed_0 = 0;
        if (stringArray.length == 2 || stringArray.length == 4 || stringArray.length == 6) {
            pk pk2 = bn.b(m2, stringArray[0]);
            cfr_renamed_0 = 1;
        } else {
            pk2 = bn.b(m2);
        }
        if (stringArray.length == 1 || stringArray.length == 2) {
            cfr_renamed_1 = bn.b(m2, stringArray[stringArray.length - 1]);
            if (cfr_renamed_1.o != pk2.o) {
                throw new bz("commands.tp.notSameDimension", new Object[0]);
            }
            pk2.a((pk)null);
            if (pk2 instanceof lf) {
                ((lf)pk2).a.a(cfr_renamed_1.s, cfr_renamed_1.t, cfr_renamed_1.u, cfr_renamed_1.y, cfr_renamed_1.z);
            } else {
                pk2.b(cfr_renamed_1.s, cfr_renamed_1.t, cfr_renamed_1.u, cfr_renamed_1.y, cfr_renamed_1.z);
            }
            bn.a(m2, (k)this, "commands.tp.success", pk2.e_(), cfr_renamed_1.e_());
            return;
        }
        if (stringArray.length < cfr_renamed_0 + 3) {
            throw new cf("commands.tp.usage", new Object[0]);
        }
        if (pk2.o == null) {
            return;
        }
        int n2 = cfr_renamed_0;
        i.a cfr_renamed_2 = bn.a(pk2.s, stringArray[n2++], true);
        i.a cfr_renamed_4 = bn.a(pk2.t, stringArray[n2++], 0, 0, false);
        i.a cfr_renamed_5 = bn.a(pk2.u, stringArray[n2++], true);
        i.a cfr_renamed_6 = bn.a(pk2.y, stringArray.length > n2 ? stringArray[n2++] : "~", false);
        i.a cfr_renamed_7 = bn.a(pk2.z, stringArray.length > n2 ? stringArray[n2] : "~", false);
        if (pk2 instanceof lf) {
            EnumSet<fi.a> enumSet = EnumSet.noneOf(fi.a.class);
            if (cfr_renamed_2.c()) {
                enumSet.add(fi.a.a);
            }
            if (cfr_renamed_4.c()) {
                enumSet.add(fi.a.b);
            }
            if (cfr_renamed_5.c()) {
                enumSet.add(fi.a.c);
            }
            if (cfr_renamed_7.c()) {
                enumSet.add(fi.a.e);
            }
            if (cfr_renamed_6.c()) {
                enumSet.add(fi.a.d);
            }
            float cfr_renamed_8 = (float)cfr_renamed_6.b();
            if (!cfr_renamed_6.c()) {
                cfr_renamed_8 = ns.g(cfr_renamed_8);
            }
            float cfr_renamed_9 = (float)cfr_renamed_7.b();
            if (!cfr_renamed_7.c()) {
                cfr_renamed_9 = ns.g(cfr_renamed_9);
            }
            if (cfr_renamed_9 > 90.0f || cfr_renamed_9 < -90.0f) {
                cfr_renamed_9 = ns.g(180.0f - cfr_renamed_9);
                cfr_renamed_8 = ns.g(cfr_renamed_8 + 180.0f);
            }
            pk2.a((pk)null);
            ((lf)pk2).a.a(cfr_renamed_2.b(), cfr_renamed_4.b(), cfr_renamed_5.b(), cfr_renamed_8, cfr_renamed_9, enumSet);
            pk2.f(cfr_renamed_8);
        } else {
            float cfr_renamed_10 = (float)ns.g(cfr_renamed_6.a());
            float cfr_renamed_11 = (float)ns.g(cfr_renamed_7.a());
            if (cfr_renamed_11 > 90.0f || cfr_renamed_11 < -90.0f) {
                cfr_renamed_11 = ns.g(180.0f - cfr_renamed_11);
                cfr_renamed_10 = ns.g(cfr_renamed_10 + 180.0f);
            }
            pk2.b(cfr_renamed_2.a(), cfr_renamed_4.a(), cfr_renamed_5.a(), cfr_renamed_10, cfr_renamed_11);
            pk2.f(cfr_renamed_10);
        }
        bn.a(m2, (k)this, "commands.tp.success.coordinates", pk2.e_(), cfr_renamed_2.a(), cfr_renamed_4.a(), cfr_renamed_5.a());
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length == 1 || stringArray.length == 2) {
            return bn.a(stringArray, MinecraftServer.N().K());
        }
        return null;
    }

    @Override
    public boolean b(String[] stringArray, int n2) {
        return n2 == 0;
    }
}

