/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.Agent
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.ProfileLookupCallback
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.mojang.authlib.Agent;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class lw {
    private static final Logger e = LogManager.getLogger();
    public static final File a = new File("banned-ips.txt");
    public static final File b = new File("banned-players.txt");
    public static final File c = new File("ops.txt");
    public static final File d = new File("white-list.txt");

    private static void a(MinecraftServer minecraftServer, Collection<String> collection, ProfileLookupCallback profileLookupCallback) {
        String[] stringArray = (String[])Iterators.toArray((Iterator)Iterators.filter(collection.iterator(), (Predicate)new Predicate<String>(){

            public boolean a(String string) {
                return !nx.b(string);
            }

            public /* synthetic */ boolean apply(Object object) {
                return this.a((String)object);
            }
        }), String.class);
        if (minecraftServer.af()) {
            minecraftServer.aE().findProfilesByNames(stringArray, Agent.MINECRAFT, profileLookupCallback);
        } else {
            for (String string : stringArray) {
                UUID uUID = wn.a(new GameProfile(null, string));
                GameProfile cfr_renamed_0 = new GameProfile(uUID, string);
                profileLookupCallback.onProfileLookupSucceeded(cfr_renamed_0);
            }
        }
    }

    public static String a(String string) {
        if (nx.b(string) || string.length() > 16) {
            return string;
        }
        final MinecraftServer minecraftServer = MinecraftServer.N();
        GameProfile cfr_renamed_0 = minecraftServer.aF().a(string);
        if (cfr_renamed_0 != null && cfr_renamed_0.getId() != null) {
            return cfr_renamed_0.getId().toString();
        }
        if (minecraftServer.T() || !minecraftServer.af()) {
            return wn.a(new GameProfile(null, string)).toString();
        }
        final ArrayList cfr_renamed_2 = Lists.newArrayList();
        ProfileLookupCallback cfr_renamed_4 = new ProfileLookupCallback(){

            public void onProfileLookupSucceeded(GameProfile gameProfile) {
                minecraftServer.aF().a(gameProfile);
                cfr_renamed_2.add(gameProfile);
            }

            public void onProfileLookupFailed(GameProfile gameProfile, Exception exception) {
                e.warn("Could not lookup user whitelist entry for " + gameProfile.getName(), (Throwable)exception);
            }
        };
        lw.a(minecraftServer, Lists.newArrayList((Object[])new String[]{string}), cfr_renamed_4);
        if (cfr_renamed_2.size() > 0 && ((GameProfile)cfr_renamed_2.get(0)).getId() != null) {
            return ((GameProfile)cfr_renamed_2.get(0)).getId().toString();
        }
        return "";
    }
}

