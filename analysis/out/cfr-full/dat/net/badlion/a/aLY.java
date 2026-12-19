/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.util.Optional;
import net.badlion.a.aCE;
import net.badlion.a.aCF;
import net.badlion.a.alB;
import net.badlion.a.alE;
import net.badlion.a.alG;
import net.badlion.a.alH;
import net.badlion.a.alK;
import net.badlion.a.alL;
import net.badlion.a.alU;
import net.badlion.a.alV;
import net.badlion.a.alW;
import net.badlion.a.alX;
import net.badlion.a.alY;
import net.badlion.a.alZ;
import net.badlion.a.alw;
import net.badlion.a.ama;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.h;

public class aly {
    private final alw btG;

    public aly(alw alw2) {
        this.btG = alw2;
    }

    public void a(aCE aCE2) {
        if (aCE2.aQL().equals(db.minecraft.UP().WI())) {
            return;
        }
        db.jp.m(() -> {
            if (!this.btG.B(aCE2.aQL()).isPresent()) {
                return;
            }
            switch (aCE2.getType()) {
                case "PLAYER_LOCATION": {
                    alX alX2 = (alX)db.iR.fromJson((JsonElement)aCE2.bqI(), alX.class);
                    Optional<alB> optional = this.btG.B(alX2.getUuid());
                    if (!optional.isPresent()) {
                        return;
                    }
                    alB alB2 = optional.get();
                    if (alB2.aLy().isPresent()) {
                        return;
                    }
                    alB2.h(alX2.getX(), alX2.getY(), alX2.lg(), alX2.aLX());
                    break;
                }
                case "ROOM_SECRETS": {
                    alZ alZ2 = (alZ)db.iR.fromJson((JsonElement)aCE2.bqI(), alZ.class);
                    alH alH2 = this.btG.br(alZ2.getX(), alZ2.getY());
                    if (alH2 == null) {
                        return;
                    }
                    alH2.fz(alZ2.aLZ());
                    alH2.fA(alZ2.getMax());
                    break;
                }
                case "ROOMID_ROT": {
                    alY alY2 = (alY)db.iR.fromJson((JsonElement)aCE2.bqI(), alY.class);
                    alH alH3 = this.btG.br(alY2.getX(), alY2.getY());
                    if (alH3 == null || alH3.aLS()) {
                        return;
                    }
                    alH3.hF(alY2.getId());
                    alH3.a(alH3.aLP());
                    if (this.btG.bvi != null) break;
                    alH3.a(alY2.aLA());
                    if (alH3.aLH() != alK.ONE_BY_ONE || alH3.aLE().isEmpty()) break;
                    alH3.aLE().get(0).a(alY2.aLA());
                    break;
                }
                case "EARLYIN_ROOM": {
                    if (this.btG.bvi != null) {
                        return;
                    }
                    alV alV2 = (alV)db.iR.fromJson((JsonElement)aCE2.bqI(), alV.class);
                    alH alH4 = new alH(this.btG, alV2.aLA());
                    for (int[] nArray : alV2.getComponents()) {
                        alH alH5 = this.btG.br(nArray[0], nArray[1]);
                        if (alH5 == null) continue;
                        alH4 = alH5;
                        alH4.aLN();
                        alH4.a(alV2.aLA());
                        break;
                    }
                    alH4.b(alE.ADJACENT);
                    for (int[] nArray : alV2.getComponents()) {
                        alH4.c(ama.a(nArray[0], nArray[1], this.btG));
                    }
                    break;
                }
                case "EARLYIN_UNKNOWN": {
                    if (this.btG.bvi != null) {
                        return;
                    }
                    alW alW2 = (alW)db.iR.fromJson((JsonElement)aCE2.bqI(), alW.class);
                    alH alH6 = this.btG.br(alW2.getX(), alW2.getY());
                    if (alH6 != null) {
                        return;
                    }
                    alH alH7 = new alH(this.btG, alL.UNKNOWN);
                    alH7.b(alE.ADJACENT);
                    alH7.c(ama.a(alW2.getX(), alW2.getY(), this.btG));
                    break;
                }
                case "EARLYIN_DOOR": {
                    if (this.btG.bvi != null) {
                        return;
                    }
                    alU alU2 = (alU)db.iR.fromJson((JsonElement)aCE2.bqI(), alU.class);
                    this.btG.c(new alG(this.btG, alL.NORMAL, ama.a(alU2.aLT(), alU2.aLU(), this.btG), ama.a(alU2.aLV(), alU2.aLW(), this.btG)));
                    break;
                }
            }
        });
    }

    public void i(String string, Object object) {
        aCF aCF2 = new aCF(string, db.iR.toJsonTree(object).getAsJsonObject());
        h.g("BETTERMAP_BROADCAST_DATA_SERVERBOUND", aCF2);
    }
}

