/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ah
extends i {
    @Override
    public String c() {
        return "gamemode";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.gamemode.usage";
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        if (stringArray.length <= 0) {
            throw new cf("commands.gamemode.usage", new Object[0]);
        }
        adp.a a2 = this.h(m2, stringArray[0]);
        lf cfr_renamed_0 = stringArray.length >= 2 ? ah.a(m2, stringArray[1]) : ah.b(m2);
        ((wn)cfr_renamed_0).a(a2);
        cfr_renamed_0.O = 0.0f;
        if (m2.e().Q().b("sendCommandFeedback")) {
            ((pk)cfr_renamed_0).a(new fb("gameMode.changed", new Object[0]));
        }
        fb cfr_renamed_2 = new fb("gameMode." + a2.b(), new Object[0]);
        if (cfr_renamed_0 != m2) {
            ah.a(m2, (k)this, 1, "commands.gamemode.success.other", cfr_renamed_0.e_(), cfr_renamed_2);
        } else {
            ah.a(m2, (k)this, 1, "commands.gamemode.success.self", cfr_renamed_2);
        }
    }

    protected adp.a h(m m2, String string) throws cb {
        if (string.equalsIgnoreCase(adp.a.b.b()) || string.equalsIgnoreCase("s")) {
            return adp.a.b;
        }
        if (string.equalsIgnoreCase(adp.a.c.b()) || string.equalsIgnoreCase("c")) {
            return adp.a.c;
        }
        if (string.equalsIgnoreCase(adp.a.d.b()) || string.equalsIgnoreCase("a")) {
            return adp.a.d;
        }
        if (string.equalsIgnoreCase(adp.a.e.b()) || string.equalsIgnoreCase("sp")) {
            return adp.a.e;
        }
        return adp.a(ah.a(string, 0, adp.a.values().length - 2));
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length == 1) {
            return ah.a(stringArray, "survival", "creative", "adventure", "spectator");
        }
        if (stringArray.length == 2) {
            return ah.a(stringArray, this.d());
        }
        return null;
    }

    protected String[] d() {
        return MinecraftServer.N().K();
    }

    @Override
    public boolean b(String[] stringArray, int n2) {
        return n2 == 1;
    }
}

