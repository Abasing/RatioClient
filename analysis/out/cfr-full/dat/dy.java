/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.properties.Property
 *  du
 *  eb
 *  nx
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class dy {
    private static final Logger LOGGER = LogManager.getLogger(dy.class);

    public static GameProfile a(dn dn2) {
        UUID uUID;
        String string = null;
        String string2 = null;
        if (dn2.b("Name", 8)) {
            string = dn2.j("Name");
        }
        if (dn2.b("Id", 8)) {
            string2 = dn2.j("Id");
        }
        if (nx.b((String)string) && nx.b((String)string2)) {
            return null;
        }
        try {
            uUID = UUID.fromString(string2);
        }
        catch (Throwable throwable) {
            uUID = null;
        }
        try {
            GameProfile gameProfile = new GameProfile(uUID, string);
            if (dn2.b("Properties", 10)) {
                dn dn3 = dn2.m("Properties");
                for (String string3 : dn3.c()) {
                    du du2 = dn3.c(string3, 10);
                    for (int i2 = 0; i2 < du2.c(); ++i2) {
                        dn dn4 = du2.b(i2);
                        String string4 = dn4.j("Value");
                        if (dn4.b("Signature", 8)) {
                            gameProfile.getProperties().put((Object)string3, (Object)new Property(string3, string4, dn4.j("Signature")));
                            continue;
                        }
                        gameProfile.getProperties().put((Object)string3, (Object)new Property(string3, string4));
                    }
                }
            }
            return gameProfile;
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to get a GameProfile from NBT: {} {} ", (Object)dn2, (Object)throwable);
            return null;
        }
    }

    public static dn a(dn dn2, GameProfile gameProfile) {
        if (!nx.b((String)gameProfile.getName())) {
            dn2.a("Name", gameProfile.getName());
        }
        if (gameProfile.getId() != null) {
            dn2.a("Id", gameProfile.getId().toString());
        }
        if (!gameProfile.getProperties().isEmpty()) {
            dn dn3 = new dn();
            for (String string : gameProfile.getProperties().keySet()) {
                du du2 = new du();
                for (Property property : gameProfile.getProperties().get((Object)string)) {
                    dn dn4 = new dn();
                    dn4.a("Value", property.getValue());
                    if (property.hasSignature()) {
                        dn4.a("Signature", property.getSignature());
                    }
                    du2.a((eb)dn4);
                }
                dn3.a(string, (eb)du2);
            }
            dn2.a("Properties", dn3);
        }
        return dn2;
    }

    public static boolean a(eb eb2, eb eb3, boolean bl2) {
        if (eb2 == eb3) {
            return true;
        }
        if (eb2 == null) {
            return true;
        }
        if (eb3 == null) {
            return false;
        }
        if (!eb2.getClass().equals(eb3.getClass())) {
            return false;
        }
        if (eb2 instanceof dn) {
            dn dn2 = (dn)eb2;
            dn dn3 = (dn)eb3;
            for (String string : dn2.c()) {
                eb eb4 = dn2.a(string);
                if (dy.a(eb4, dn3.a(string), bl2)) continue;
                return false;
            }
            return true;
        }
        if (eb2 instanceof du && bl2) {
            du du2 = (du)eb2;
            du du3 = (du)eb3;
            if (du2.c() == 0) {
                return du3.c() == 0;
            }
            for (int i2 = 0; i2 < du2.c(); ++i2) {
                eb eb5 = du2.g(i2);
                boolean bl3 = false;
                for (int i3 = 0; i3 < du3.c(); ++i3) {
                    if (!dy.a(eb5, du3.g(i3), bl2)) continue;
                    bl3 = true;
                    break;
                }
                if (bl3) continue;
                return false;
            }
            return true;
        }
        return eb2.equals((Object)eb3);
    }
}

