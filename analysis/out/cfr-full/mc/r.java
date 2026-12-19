/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
import com.mojang.authlib.GameProfile;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class r
extends i {
    @Override
    public String c() {
        return "ban";
    }

    @Override
    public int a() {
        return 3;
    }

    @Override
    public String c(m m2) {
        return "commands.ban.usage";
    }

    @Override
    public boolean a(m m2) {
        return MinecraftServer.N().ap().h().b() && super.a(m2);
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        if (stringArray.length < 1 || stringArray[0].length() <= 0) {
            throw new cf("commands.ban.usage", new Object[0]);
        }
        MinecraftServer minecraftServer = MinecraftServer.N();
        GameProfile cfr_renamed_0 = minecraftServer.aF().a(stringArray[0]);
        if (cfr_renamed_0 == null) {
            throw new bz("commands.ban.failed", stringArray[0]);
        }
        String cfr_renamed_2 = null;
        if (stringArray.length >= 2) {
            cfr_renamed_2 = r.a(m2, stringArray, 1).c();
        }
        md cfr_renamed_4 = new md(cfr_renamed_0, null, m2.e_(), null, cfr_renamed_2);
        minecraftServer.ap().h().a(cfr_renamed_4);
        lf cfr_renamed_5 = minecraftServer.ap().a(stringArray[0]);
        if (cfr_renamed_5 != null) {
            cfr_renamed_5.a.c("You are banned from this server.");
        }
        r.a(m2, (k)this, "commands.ban.success", stringArray[0]);
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length >= 1) {
            return r.a(stringArray, MinecraftServer.N().K());
        }
        return null;
    }
}

