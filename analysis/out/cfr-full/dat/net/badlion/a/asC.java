/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class asc
extends ait {
    private static final long bVO = 1000000L;
    private static final long bVP = 3850000L;
    private static final long bVQ = 15400000L;
    private static final long bVR = 1668571356000L;
    private final transient MutableInt bVS = new MutableInt(-1);
    private final transient MutableInt bVT = new MutableInt(-1);
    private final transient auh aUF;
    private transient a bVU = this.baf();
    private transient int adj = 0;

    public asc() {
        super("DenRainTimer", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_CENTER, 0.05f, 0.07f, 202.0f, 44.0f, 1920, 1080));
        this.aUF = new auh(this);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fT) {
            ++this.adj;
            if (this.adj > 20) {
                this.adj = 0;
                this.bVU = this.baf();
                if (!XG.F(this.mz().getWidth() / this.mz().getHeight(), 4.590909004211426, 0.1)) {
                    this.box.setSize(this.box.getWidth(), this.box.getWidth() * 44.0f / 202.0f);
                }
            }
        }
        if (event instanceof fC) {
            int n2;
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (!ais2.showDenRainTimer.isTrue() && !ais2.showDenThunderTimer.isTrue()) {
                return;
            }
            boolean bl2 = db.getInstance().fD().isOpen();
            String string = (Object)((Object)WY.GOLD) + "Den thunder" + (Object)((Object)WY.GRAY) + ": " + this.bVU.bah();
            String string2 = (Object)((Object)WY.GOLD) + "Den rain" + (Object)((Object)WY.GRAY) + ": " + this.bVU.bag();
            if (bl2) {
                string = (Object)((Object)WY.GOLD) + "Den thunder" + (Object)((Object)WY.GRAY) + ": 4h 32m";
                string2 = (Object)((Object)WY.GOLD) + "Den rain" + (Object)((Object)WY.GRAY) + ": 29m 51s";
            }
            if (!(!ais2.showDenRainTimerOnlyInDen.isTrue() || asw.getCurrentLocation() != null && asw.getCurrentLocation().isInSpidersDen() || bl2)) {
                return;
            }
            int n3 = 22;
            if (ais2.showDenRainTimer.isTrue() && ais2.showDenThunderTimer.isTrue() || bl2) {
                n2 = Math.max(db.minecraft.UO().cq(string), db.minecraft.UO().cq(string2)) + 2;
                n3 = 44;
            } else if (ais2.showDenRainTimer.isTrue()) {
                n2 = db.minecraft.UO().cq(string2) + 2;
            } else if (ais2.showDenThunderTimer.isTrue()) {
                n2 = db.minecraft.UO().cq(string) + 2;
            } else {
                return;
            }
            n2 = (int)((double)n2 * (2.0 * this.getScaleY() / this.getScaleX()));
            this.bn(n2, n3);
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            if (ais2.showDenRainTimerBackground.isTrue()) {
                this.aUF.c(0.0f, 0.0f, n2, n3, this.graphicModeSettings.jg());
            }
            int n4 = -5;
            if (ais2.showDenThunderTimer.isTrue() || bl2) {
                this.b(1, n4, ais2.fancyFont.isTrue(), new cq(this.bVT, string, 1.0f));
                n4 += 10;
            }
            if (ais2.showDenRainTimer.isTrue() || bl2) {
                this.b(1, n4, ais2.fancyFont.isTrue(), new cq(this.bVS, string2, 1.0f));
            }
            this.aDZ();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && (ais2.showDenRainTimer.isTrue() || ais2.showDenThunderTimer.isTrue()) && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showDenRainTimer.setValue(false);
        ais2.showDenThunderTimer.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Spiders Den", new Object[0]);
    }

    public a baf() {
        a a2 = new a();
        long l2 = (System.currentTimeMillis() - 1668571356000L) % 15400000L;
        long l3 = 15400000L - l2;
        long l4 = l3 % 3850000L;
        a2.bVV = l4 < 1000000L;
        a2.bVW = l3 < 1000000L;
        a2.bVX = a2.bVV ? l4 : l4 - 1000000L;
        a2.bVY = a2.bVW ? l3 : l3 - 1000000L;
        return a2;
    }

    private static String al(long l2) {
        if (l2 < 60000L) {
            return WY.WHITE.toString() + l2 / 1000L + "s";
        }
        if (l2 < 3600000L) {
            return WY.WHITE.toString() + l2 / 1000L / 60L + "m " + l2 / 1000L % 60L + "s";
        }
        return WY.WHITE.toString() + l2 / 1000L / 60L / 60L + "h " + l2 / 1000L / 60L % 60L + "m";
    }

    public static class a {
        public boolean bVV;
        public boolean bVW;
        public long bVX;
        public long bVY;

        public String bag() {
            if (this.bVV) {
                return (Object)((Object)WY.GREEN) + "NOW! " + (Object)((Object)WY.WHITE) + "(Ends in: " + asc.al(this.bVX) + ")";
            }
            return (Object)((Object)WY.WHITE) + asc.al(this.bVX);
        }

        public String bah() {
            if (this.bVW) {
                return (Object)((Object)WY.GREEN) + "NOW! " + (Object)((Object)WY.WHITE) + "(Ends in: " + asc.al(this.bVY) + ")";
            }
            return (Object)((Object)WY.WHITE) + asc.al(this.bVY);
        }
    }
}

