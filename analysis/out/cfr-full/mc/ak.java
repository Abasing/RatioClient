/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.server.MinecraftServer;

public class ak
extends i {
    @Override
    public String c() {
        return "help";
    }

    @Override
    public int a() {
        return 0;
    }

    @Override
    public String c(m m2) {
        return "commands.help.usage";
    }

    @Override
    public List<String> b() {
        return Arrays.asList("?");
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        List<k> list = this.d(m2);
        int cfr_renamed_0 = 7;
        int cfr_renamed_2 = (list.size() - 1) / 7;
        int cfr_renamed_4 = 0;
        try {
            cfr_renamed_4 = stringArray.length == 0 ? 0 : ak.a(stringArray[0], 1, cfr_renamed_2 + 1) - 1;
        }
        catch (cb cfr_renamed_5) {
            Map<String, k> map = this.d();
            k cfr_renamed_6 = map.get(stringArray[0]);
            if (cfr_renamed_6 != null) {
                throw new cf(cfr_renamed_6.c(m2), new Object[0]);
            }
            if (ns.a(stringArray[0], -1) != -1) {
                throw cfr_renamed_5;
            }
            throw new ce();
        }
        int n2 = Math.min((cfr_renamed_4 + 1) * 7, list.size());
        fb cfr_renamed_7 = new fb("commands.help.header", cfr_renamed_4 + 1, cfr_renamed_2 + 1);
        cfr_renamed_7.b().a(a.c);
        m2.a(cfr_renamed_7);
        for (cfr_renamed_1 = cfr_renamed_4 * 7; cfr_renamed_1 < n2; ++cfr_renamed_1) {
            k k2 = list.get(cfr_renamed_1);
            fb cfr_renamed_8 = new fb(k2.c(m2), new Object[0]);
            cfr_renamed_8.b().a(new et(et.a.e, "/" + k2.c() + " "));
            m2.a(cfr_renamed_8);
        }
        if (cfr_renamed_4 == 0 && m2 instanceof wn) {
            fb fb2 = new fb("commands.help.footer", new Object[0]);
            fb2.b().a(a.k);
            m2.a(fb2);
        }
    }

    protected List<k> d(m m2) {
        List<k> list = MinecraftServer.N().P().a(m2);
        Collections.sort(list);
        return list;
    }

    protected Map<String, k> d() {
        return MinecraftServer.N().P().a();
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length == 1) {
            Set<String> set = this.d().keySet();
            return ak.a(stringArray, set.toArray(new String[set.size()]));
        }
        return null;
    }
}

