/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class bu
extends i {
    @Override
    public String c() {
        return "trigger";
    }

    @Override
    public int a() {
        return 0;
    }

    @Override
    public String c(m m2) {
        return "commands.trigger.usage";
    }

    @Override
    public void a(m m22, String[] stringArray2) throws bz {
        String[] stringArray2;
        Object cfr_renamed_0;
        lf lf2;
        if (stringArray2.length < 3) {
            throw new cf("commands.trigger.usage", new Object[0]);
        }
        if (m22 instanceof lf) {
            lf2 = (lf)m22;
        } else {
            m m22;
            cfr_renamed_0 = m22.f();
            if (cfr_renamed_0 instanceof lf) {
                lf2 = (lf)cfr_renamed_0;
            } else {
                throw new bz("commands.trigger.invalidPlayer", new Object[0]);
            }
        }
        cfr_renamed_0 = MinecraftServer.N().a(0).Z();
        auk cfr_renamed_2 = ((auo)cfr_renamed_0).b(stringArray2[0]);
        if (cfr_renamed_2 == null || cfr_renamed_2.c() != auu.c) {
            throw new bz("commands.trigger.invalidObjective", stringArray2[0]);
        }
        int cfr_renamed_4 = bu.a(stringArray2[2]);
        if (!((auo)cfr_renamed_0).b(lf2.e_(), cfr_renamed_2)) {
            throw new bz("commands.trigger.invalidObjective", stringArray2[0]);
        }
        aum cfr_renamed_5 = ((auo)cfr_renamed_0).c(lf2.e_(), cfr_renamed_2);
        if (cfr_renamed_5.g()) {
            throw new bz("commands.trigger.disabled", stringArray2[0]);
        }
        if ("set".equals(stringArray2[1])) {
            cfr_renamed_5.c(cfr_renamed_4);
        } else if ("add".equals(stringArray2[1])) {
            cfr_renamed_5.a(cfr_renamed_4);
        } else {
            throw new bz("commands.trigger.invalidMode", stringArray2[1]);
        }
        cfr_renamed_5.a(true);
        if (lf2.c.d()) {
            bu.a(m22, (k)this, "commands.trigger.success", stringArray2[0], stringArray2[1], stringArray2[2]);
        }
    }

    @Override
    public List<String> a(m m2, String[] stringArray2, cj cj2) {
        String[] stringArray2;
        if (stringArray2.length == 1) {
            auo auo2 = MinecraftServer.N().a(0).Z();
            ArrayList cfr_renamed_0 = Lists.newArrayList();
            for (auk auk2 : auo2.c()) {
                if (auk2.c() != auu.c) continue;
                cfr_renamed_0.add(auk2.b());
            }
            return bu.a(stringArray2, cfr_renamed_0.toArray(new String[cfr_renamed_0.size()]));
        }
        if (stringArray2.length == 2) {
            return bu.a(stringArray2, "add", "set");
        }
        return null;
    }
}

