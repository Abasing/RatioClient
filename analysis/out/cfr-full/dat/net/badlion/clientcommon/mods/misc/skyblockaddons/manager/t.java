/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import net.badlion.a.aBu;
import net.badlion.a.aiB;
import net.badlion.a.aiC;
import net.badlion.a.ais;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class t {
    private static final Logger LOGGER = LogManager.getLogger(t.class);
    private static final ExecutorService blS = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("SkyblockAPIThread").build());

    public void gR(String string) {
        if (string != null) {
            blS.submit(() -> {
                UUID uUID = db.minecraft.UP().WI();
                this.b(string, uUID);
            });
        }
    }

    public void b(String string, UUID uUID) {
        try {
            aiC.b b2;
            String string2 = db.iR.toJson((Object)new aiB(uUID));
            LOGGER.info("Sending skyblock api request: " + string2);
            String string3 = db.getInstance().getWrapper().getLevelHeadBulk(string2);
            LOGGER.info("Got skyblock api response: " + string3);
            aiC aiC2 = (aiC)db.iR.fromJson(string3, aiC.class);
            if (aiC2.success && (b2 = aiC2.data.get(string)) != null) {
                aiC.a a2;
                if (b2.petMilestoneOresMined != 0.0) {
                    ais.bhq.aFe().oresMined = (int)b2.petMilestoneOresMined;
                }
                if (b2.petMilestoneSeaCreaturesKilled != 0.0) {
                    ais.bhq.aFe().seaCreaturesKilled = (int)b2.petMilestoneSeaCreaturesKilled;
                }
                if ((a2 = b2.skillProgress) != null) {
                    ais.bhf.a(a2);
                }
                ais.bhq.save();
            }
        }
        catch (Throwable throwable) {
            LOGGER.error("An error occurred during a skyblock api request", throwable);
        }
    }
}

