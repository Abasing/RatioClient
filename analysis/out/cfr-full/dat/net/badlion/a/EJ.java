/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import net.badlion.a.No;
import net.badlion.a.UP;
import net.badlion.a.aBu;
import net.badlion.a.aCU;
import net.badlion.a.aNH;
import net.badlion.a.db;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.type.cosmetics.request.e;
import net.badlion.clientcommon.type.cosmetics.response.a;
import net.badlion.clientcommon.type.cosmetics.response.g;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ej {
    private static final Logger LOGGER = LogManager.getLogger(ej.class);
    private static final Executor oL = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Emote Message Thread").build());
    private static int oM;
    private static long oN;

    private ej() {
    }

    public static boolean V(String string) {
        if ("default".equals(string)) {
            return true;
        }
        if ("AFK_start".equals(string) || "AFK_idle".equals(string)) {
            return false;
        }
        a a2 = db.getInstance().eY().bsc();
        if (a2 == null) {
            return false;
        }
        List<aCU> list = a2.i(aNH.EMOTE);
        for (aCU aCU2 : list) {
            Emote emote = db.getInstance().fk().Z(aCU2.bru());
            if (emote == null) {
                LOGGER.debug("Unknown emote found: {}", (Object)aCU2.bru());
                continue;
            }
            if (!emote.id.equals(string)) continue;
            return true;
        }
        return false;
    }

    public static boolean X(int n2) {
        if (n2 == 11) {
            return true;
        }
        a a2 = db.getInstance().eY().bsc();
        if (a2 == null) {
            return false;
        }
        List<aCU> list = a2.i(aNH.EMOTE);
        for (aCU aCU2 : list) {
            if (aCU2.bru() != n2) continue;
            return true;
        }
        return false;
    }

    public static int aa(String string) {
        return db.getInstance().fk().ac(string);
    }

    public static String Y(int n2) {
        Emote emote = db.getInstance().fk().Z(n2);
        return emote.id;
    }

    public static void d(int n2, boolean bl2) {
        ej.a(n2, bl2, 0);
    }

    public static void a(int n2, boolean bl2, int n3) {
        LOGGER.info("Send Emote Called: {}", (Object)n2);
        if (n2 == -1) {
            e e2 = new e(aNH.EMOTE, n2, new JsonObject());
            db.getInstance().eY().a(e2);
            return;
        }
        if (!ej.X(n2)) {
            LOGGER.info("User does not own emote: {}", (Object)n2);
            return;
        }
        LOGGER.info("Sending emote id: {}", (Object)n2);
        if (n2 > 0) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("infinite", Boolean.valueOf(bl2));
            jsonObject.addProperty("running", Boolean.valueOf(db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAllowRunningInEmotes().booleanValue()));
            jsonObject.addProperty("keepAlive", (Number)n3);
            e e3 = new e(aNH.EMOTE, n2, jsonObject);
            db.getInstance().eY().a(e3);
            LOGGER.info("Sent emote to server: {}, infinite: {}, keepAlive: {}", (Object)n2, (Object)bl2, (Object)n3);
            if (n3 == 2) {
                if (oN == -1L) {
                    oN = System.currentTimeMillis();
                }
                ++oM;
            } else if (n3 == 1) {
                long l2 = System.currentTimeMillis() - oN;
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("mc_version", db.minecraft.getVersionName());
                jsonObject2.addProperty("emote_id", (Number)n2);
                jsonObject2.addProperty("infinite_emote", Boolean.valueOf(bl2));
                jsonObject2.addProperty("times_played", (Number)oM);
                jsonObject2.addProperty("time_emoted", (Number)l2);
                db.getInstance().fn().a(No.CLIENT_EMOTE_PLAYED, jsonObject2);
                oM = 0;
                oN = -1L;
            }
        }
    }

    public static void a(UUID uUID, int n2, g g2) {
        if (!db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().isEnabled()) {
            return;
        }
        LOGGER.info("Play Emote Called: {} emoteId: {}  infinite: {}", (Object)uUID, (Object)n2, (Object)g2.isInfinite());
        if (db.minecraft.kA() != null) {
            LOGGER.debug("World is not null");
            UP uP2 = db.minecraft.kA().q(uUID);
            if (uP2 == null) {
                LOGGER.info("Received emote request for unknown player!");
                return;
            }
            if (g2.bwZ() == 1) {
                uP2.YZ();
                return;
            }
            if (g2.bwZ() == 2) {
                uP2.cC();
                return;
            }
            Emote emote = db.getInstance().fk().Z(n2);
            if (emote != null) {
                if (g2.isInfinite()) {
                    emote.setInfinite();
                } else {
                    emote.resetLoops();
                }
                emote.supportsRunning = g2.isRunning();
                uP2.a(emote, g2.bwY());
            }
        }
    }

    public static Executor jU() {
        return oL;
    }

    static {
        oN = -1L;
    }
}

