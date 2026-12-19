/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Calendar;
import java.util.TimeZone;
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
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class m
extends ait {
    private static final WJ bGB = db.jd.n("skyblockaddons", "icons/sirius.png");
    private final transient MutableInt stringRenderId = new MutableInt(-1);

    public m() {
        super("DarkAuctionTimer", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_RIGHT, 0.6813f, 0.4694f, 146.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        ais ais2;
        if (event instanceof fC && (ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled() && ais2.showDarkAuctionTimer.isTrue() && (asw.isOnSkyblock() || ais2.showDarkAuctionTimerInOtherGames.isTrue())) {
            this.aDY();
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("EST"));
            if (calendar.get(12) >= 55) {
                calendar.add(11, 1);
            }
            calendar.set(12, 55);
            calendar.set(13, 0);
            int n2 = (int)Math.round((double)(calendar.getTimeInMillis() - System.currentTimeMillis()) / 1000.0);
            int n3 = n2 / 3600;
            int n4 = n2 / 60 % 60;
            int n5 = n2 % 60;
            StringBuilder stringBuilder = new StringBuilder();
            if (n3 > 0) {
                stringBuilder.append(n3).append(":");
            }
            if (n4 < 10) {
                stringBuilder.append("0");
            }
            stringBuilder.append(n4).append(":");
            if (n5 < 10) {
                stringBuilder.append("0");
            }
            stringBuilder.append(n5);
            String string = stringBuilder.toString();
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.adZ();
            db.jl.a(bGB);
            db.iY.b(0, 0, 16.0f, 0.0f, 16, 16, 16.0f, 16.0f);
            aF.glPopMatrix();
            this.b(18, 0, ais2.fancyFont.isTrue(), new cq(this.stringRenderId, string, 1.0f, ais2.darkAuctionTimerColor));
            this.aDZ();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showDarkAuctionTimer.isTrue() && (asw.isOnSkyblock() || ais2.showDarkAuctionTimerInOtherGames.isTrue());
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!asw.isOnSkyblock()) {
            ais2.showDarkAuctionTimerInOtherGames.setValue(false);
        } else {
            ais2.showDarkAuctionTimer.setValue(false);
        }
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.cW("Dark Auction Timer");
    }
}

