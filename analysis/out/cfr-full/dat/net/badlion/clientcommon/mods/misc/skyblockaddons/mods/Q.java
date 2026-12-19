/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.EnumMap;
import java.util.Map;
import net.badlion.a.LC;
import net.badlion.a.Us;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asl;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fN;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aP;
import org.apache.commons.lang3.mutable.MutableInt;

public class q
extends ait {
    private final transient MutableInt[] bFY = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
    private final transient Map<asl, Integer> bGJ = new EnumMap<asl, Integer>(asl.class);

    public q() {
        super("DungeonCollectedEssencesDisplay", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.MIDDLE_LEFT, 0.68f, 0.5f, 145.0f, 135.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(a.SKYBLOCK_ESSENCE_UPDATE);
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            if (this.isEnabled()) {
                boolean bl2 = db.getInstance().fD().isOpen();
                if (!bl2 && !asw.isInDungeon()) {
                    return;
                }
                this.aDY();
                this.a(0, 0, bl2, !bl2);
                this.aDZ();
            }
        } else if (event instanceof fN) {
            fN fN2 = (fN)event;
            this.bGJ.compute(fN2.lE(), (asl2, n2) -> n2 == null ? fN2.lG() : n2 + fN2.lG());
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showDungeonCollectedEssencesDisplay.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showDungeonCollectedEssencesDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Collected Essences Display", new Object[0]);
    }

    public void a(int n2, int n3, boolean bl2, boolean bl3) {
        if (!this.isEnabled()) {
            return;
        }
        Us us2 = db.minecraft;
        int n4 = n2;
        int n5 = us2.UO().cq("99");
        int n6 = 0;
        for (asl asl2 : asl.values()) {
            int n7 = this.bGJ.getOrDefault((Object)asl2, 0);
            if (bl2) {
                n7 = 99;
            } else if (n7 <= 0 && bl3) continue;
            int n8 = n6 % 2;
            int n9 = n6 / 2;
            if (n8 == 0) {
                n4 = n2;
            } else if (n8 == 1) {
                n4 = n2 + 18 + 2 + n5 + 5;
            }
            int n10 = n3 + n9 * 18;
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.adZ();
            us2.UM().q(asl2.getResourceLocation());
            aP.a((double)n4, (double)n10, 0.0f, 0.0f, 16.0, 16.0, 16.0f, 16.0f);
            aF.glPopMatrix();
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            this.a(this.bFY[n6], (float)(n4 + 18 + 2), (float)(n10 + 2), String.valueOf(n7), ais2.fancyFont.isTrue(), true, ais2.collectedEssencesDisplayColor);
            ++n6;
        }
    }

    public void aTk() {
        this.bGJ.clear();
    }
}

