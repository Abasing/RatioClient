/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class m
extends ait {
    private static final WJ bRF = db.jd.n("skyblockaddons", "icons/fallenstar.png");
    private static final int[] bRG = new int[]{7, 14, 21, 28};
    private static final int bRH = 0;
    private static final int bRI = 6;
    private final transient MutableInt stringRenderId = new MutableInt(-1);
    private transient String text = "";

    public m() {
        super("FallenStarTimer", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.MIDDLE_CENTER, 0.9f, 0.2f, 130.0f, 30.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fT) {
            int n2 = (int)(this.aYc() / 60000L);
            this.text = n2 == 0 ? LC.b("Now", new Object[0]) : (n2 == 1 ? LC.b("1 min", new Object[0]) : LC.b("{0} mins", n2));
        }
        if (!(event instanceof fC)) {
            return;
        }
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        this.aDY();
        this.a(bRF, 0, 0, 28, 28, 1.0);
        this.b(20, 0, ais2.fancyFont.isTrue(), new cq(this.stringRenderId, this.text, 1.0f, ais2.showFallenStarTimerColor));
        this.aDZ();
        super.onEvent(event);
    }

    private long aYc() {
        long l2 = asA.baT();
        int n2 = asA.baU() - asA.baW();
        long l3 = Long.MAX_VALUE;
        long l4 = System.currentTimeMillis();
        for (int i2 = 0; i2 <= 1; ++i2) {
            for (int i3 = 0; i3 <= 1; ++i3) {
                for (int n3 : bRG) {
                    long l5;
                    long l6 = asA.a(l2 + (long)i2, n2 + i3 * 31 + n3, 0L, 0L);
                    if (l6 >= l3 || l4 >= (l5 = asA.a(l2 + (long)i2, n2 + n3, 6L, 0L))) continue;
                    if (l4 >= l6) {
                        return 0L;
                    }
                    l3 = l6;
                }
            }
        }
        return l3 - l4;
    }

    @Override
    public String aDP() {
        return LC.b("Fallen Star Cult Meeting Timer", new Object[0]);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showFallenStarTimer.isTrue() && (asw.isOnSkyblock() || ais2.showFallenStarTimerInOtherGames.isTrue());
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!asw.isOnSkyblock()) {
            ais2.showFallenStarTimerInOtherGames.setValue(false);
        } else {
            ais2.showFallenStarTimer.setValue(false);
        }
        super.setDisabled();
    }
}

