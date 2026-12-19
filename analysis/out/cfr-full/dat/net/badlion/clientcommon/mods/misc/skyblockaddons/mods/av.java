/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aF;

public class av
extends ait {
    private static final WJ ICONS = db.jd.n("skyblockaddons", "ticker.png");

    public av() {
        super("TickerChargesDisplay", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.BOTTOM_RIGHT, 0.9f, 0.3f, 84.0f, 18.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && this.isEnabled()) {
            int n2;
            boolean bl2 = db.getInstance().fD().isOpen();
            int n3 = ais.bhe.aEC();
            int n4 = n2 = bl2 ? 3 : n3;
            if (n3 == -1 && !bl2) {
                return;
            }
            this.aDY();
            aF.glScaled(2.0, 2.0, 1.0);
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.adZ();
            db.minecraft.UM().q(ICONS);
            int n5 = bl2 ? 4 : ais.bhe.aED();
            for (int i2 = 0; i2 < n5; ++i2) {
                if (i2 < n2) {
                    db.iY.b(i2 * 11, 0, 0.0f, 0.0f, 9, 9, 18.0f, 9.0f);
                    continue;
                }
                db.iY.b(i2 * 11, 0, 9.0f, 0.0f, 9, 9, 18.0f, 9.0f);
            }
            this.aDZ();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showTickerChargesDisplay.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showTickerChargesDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Show Ticker Charges", new Object[0]);
    }
}

