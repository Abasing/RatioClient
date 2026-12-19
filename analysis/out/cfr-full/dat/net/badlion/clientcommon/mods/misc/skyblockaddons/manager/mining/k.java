/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;

import net.badlion.a.UI;
import net.badlion.a.WY;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.ake;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u;

public class k
extends aiP {
    private long bAo = 0L;
    @aiG
    private ajZ.a bAp = new ajZ.a().a(ake.EQUALS, "You hear the sound of something approaching...").a((aka2, matcher) -> this.aPl());

    private void aPl() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        this.bAo = System.currentTimeMillis();
        if (ais2.wormSpawnWarning.isTrue() && db.minecraft.UP() != null) {
            ais.bha.a(u.a.WORM_SPAWNING, this.bAo);
            db.minecraft.UP().b("note.pling", 1.0f, 0.5f);
        }
        ais2.aCP().aUF();
    }

    @aiK(aDT=5)
    private void NL() {
        if (!asw.isOnSkyblock() || asw.getCurrentLocation() == null || !asw.getCurrentLocation().isCrystalHollows() || this.bAo == 0L || System.currentTimeMillis() - this.bAo > 10000L) {
            this.bAo = 0L;
            return;
        }
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        boolean bl2 = ais2.wormSpawnWarning.isTrue() && db.minecraft.UP() != null;
        for (UI uI2 : db.minecraft.kA().getEntities()) {
            if (uI2.getName() == null) continue;
            String string = WY.getTextWithoutFormattingCodes(uI2.getName());
            if (string.startsWith("[Lv5] Worm")) {
                if (bl2) {
                    ais.bha.a(u.a.WORM_SPAWNED, System.currentTimeMillis());
                }
                ais2.aCP().fQ(false);
                this.bAo = 0L;
                break;
            }
            if (!string.startsWith("[Lv10] Scatha")) continue;
            if (bl2) {
                ais.bha.a(u.a.SCATHA_SPAWNED, System.currentTimeMillis());
            }
            ais2.aCP().fQ(true);
            this.bAo = 0L;
            break;
        }
    }
}

