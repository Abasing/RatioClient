/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.google.gson.JsonElement;
import net.badlion.a.aCE;
import net.badlion.a.aJa;
import net.badlion.a.aJb;
import net.badlion.a.aJd;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.f;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class h {
    private static final Logger LOGGER = LogManager.getLogger(f.class);

    public static void b(aJa aJa2) {
        aJd aJd2 = (aJd)db.iR.fromJson((JsonElement)aJa2.bqI(), aJd.class);
        String string = aJd2.getType();
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        switch (string) {
            case "CH_SET_WAYPOINT": 
            case "CH_SET_WAYPOINTS": {
                ais2.aDg().c(string, aJd2.bqI());
                break;
            }
            case "BETTERMAP_BROADCAST_DATA_CLIENTBOUND": {
                aCE aCE2 = (aCE)db.iR.fromJson((JsonElement)aJd2.bqI(), aCE.class);
                ais.bhD.aJA().ifPresent(alw2 -> alw2.aLe().a(aCE2));
            }
        }
    }

    public static void g(String string, Object object) {
        db.jp.l(() -> {
            try {
                aJd aJd2 = new aJd(string, db.iR.toJsonTree(object).getAsJsonObject());
                aJb aJb2 = new aJb(db.minecraft.lT().getPlayerUUID(), "client-sync-service", db.iR.toJsonTree((Object)aJd2).getAsJsonObject());
                String string2 = db.iR.toJson((Object)aJb2);
                LOGGER.debug("Sending request to client sync service: {}", (Object)string2);
                db.getInstance().getWrapper().sendStreamsMessage(string2);
            }
            catch (Exception exception) {
                LOGGER.catching((Throwable)exception);
            }
        });
    }
}

