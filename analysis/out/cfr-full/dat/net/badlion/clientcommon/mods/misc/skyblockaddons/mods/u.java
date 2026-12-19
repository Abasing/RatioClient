/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.text.DecimalFormat;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.akA;
import net.badlion.a.akD;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class u
extends ait {
    private final transient MutableInt[] bFY = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};

    public u() {
        super("DungeonMilestone", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.0f, 0.0f, 193.0f, 41.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && this.isEnabled()) {
            boolean bl2 = db.getInstance().fD().isOpen();
            if (!bl2 && !asw.isInDungeon()) {
                return;
            }
            akD akD2 = ais.bhD.aIX();
            if (akD2 == null) {
                if (bl2) {
                    akD2 = new akD(akA.HEALER);
                } else {
                    return;
                }
            }
            this.aDY();
            String string = "Milestone " + akD2.getLevel();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            this.a(akD2.aJD().getItem(), 0, -1);
            aF.glPopMatrix();
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            aCN aCN2 = ais2.dungeonMilestoneColor;
            aCN aCN3 = ais2.dungeonMilestoneValueColor;
            double d2 = Double.parseDouble(akD2.getValue());
            DecimalFormat decimalFormat = new DecimalFormat("#,###");
            float f2 = 2.0f * (float)this.getScaleY();
            float f3 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0f * f2, string) / f2;
            this.a((int)(f3 / 2.0f + 18.0f), 0, 0, this.getHeight(), ais2.fancyFont.isTrue(), true, new cq(this.bFY[0], string, 1.0f, aCN2), new cq(this.bFY[1], decimalFormat.format(d2), 1.0f, aCN3));
            this.aDZ();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showDungeonMilestoneDisplay.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showDungeonMilestoneDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Milestone Display", new Object[0]);
    }
}

