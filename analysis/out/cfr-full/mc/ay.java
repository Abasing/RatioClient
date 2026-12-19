/*
 * Decompiled with CFR 0.152.
 */
import net.minecraft.server.MinecraftServer;

public class ay
extends i {
    @Override
    public String c() {
        return "save-all";
    }

    @Override
    public String c(m m2) {
        return "commands.save.usage";
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        MinecraftServer minecraftServer = MinecraftServer.N();
        m2.a(new fb("commands.save.start", new Object[0]));
        if (minecraftServer.ap() != null) {
            minecraftServer.ap().j();
        }
        try {
            boolean cfr_renamed_0;
            int cfr_renamed_2;
            for (cfr_renamed_2 = 0; cfr_renamed_2 < minecraftServer.d.length; ++cfr_renamed_2) {
                if (minecraftServer.d[cfr_renamed_2] == null) continue;
                le le2 = minecraftServer.d[cfr_renamed_2];
                cfr_renamed_0 = le2.c;
                le2.c = false;
                le2.a(true, null);
                le2.c = cfr_renamed_0;
            }
            if (stringArray.length > 0 && "flush".equals(stringArray[0])) {
                m2.a(new fb("commands.save.flushStart", new Object[0]));
                for (cfr_renamed_2 = 0; cfr_renamed_2 < minecraftServer.d.length; ++cfr_renamed_2) {
                    if (minecraftServer.d[cfr_renamed_2] == null) continue;
                    le2 = minecraftServer.d[cfr_renamed_2];
                    cfr_renamed_0 = le2.c;
                    le2.c = false;
                    le2.n();
                    le2.c = cfr_renamed_0;
                }
                m2.a(new fb("commands.save.flushEnd", new Object[0]));
            }
        }
        catch (adn adn2) {
            ay.a(m2, (k)this, "commands.save.failed", adn2.getMessage());
            return;
        }
        ay.a(m2, (k)this, "commands.save.success", new Object[0]);
    }
}

