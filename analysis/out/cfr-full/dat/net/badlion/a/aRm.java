/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fY;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import org.apache.commons.lang3.mutable.MutableInt;

public class arm
extends ait {
    private final transient MutableInt bSz = new MutableInt(-1);
    private final transient MutableInt bSA = new MutableInt(-1);
    private final transient auh aUF;

    public arm() {
        super("FishingRodCastTimer", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.MIDDLE_LEFT, 0.0234f, 0.5f, 270.0f, 26.0f, 1920, 1080));
        this.aUF = new auh(this);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(a.WORLD_RENDER);
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
        if (!asw.isOnSkyblock()) {
            return;
        }
        net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.a a2 = db.getInstance().getActiveModProfile().getSkyblockAddons().biz;
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (this.isEnabled() && event instanceof fY && ais2.showFishBobTimerOnBob.isTrue()) {
            a2.da(db.minecraft.UR().ake());
        }
        if (this.isEnabled() && ais2.showFishBobTimerHUD.isTrue() && event instanceof fC) {
            boolean bl2 = db.getInstance().fD().isOpen();
            String string = a2.aNU();
            if (string == null) {
                if (bl2) {
                    string = "12.30";
                } else {
                    return;
                }
            }
            boolean bl3 = ais2.fancyFont.isTrue();
            boolean bl4 = this.graphicModeSettings.jp().booleanValue();
            boolean bl5 = ais2.showFishBobTimerHudPrefix.isTrue();
            int n2 = bl5 ? this.ayg() : 60;
            int n3 = this.ayf();
            this.bn(n2, n3);
            int n4 = bl3 ? 1 : 2;
            this.aUF.c(0.0f, 0.0f, n2, n3, this.graphicModeSettings.jg());
            if (bl3) {
                db.iW.aes();
                db.iW.r(0.8f, 0.8f, 0.0f);
            }
            if (ais2.showFishBobTimerHudPrefix.isTrue()) {
                float f2 = this.a(this.bSz, (float)n4, (float)n4, LC.b("Time Since Rod Cast:{0}", " "), bl3, bl4, ais2.fishBobPrefixColor);
                f2 += bl3 ? 24.0f : 0.0f;
                this.a(this.bSA, (float)n4 + (f2 += (float)(6 * (5 - string.length()))), (float)n4, string, bl3, bl4, ais2.fishBobTimerTextColor);
            } else {
                this.a(this.bSA, (float)n4, (float)n4, string, ais2.fishBobTimerTextColor);
            }
            if (bl3) {
                db.iW.aet();
            }
            this.aDZ();
        }
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.enableFishBobTimer.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.enableFishBobTimer.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Rod Cast Timer", new Object[0]);
    }
}

