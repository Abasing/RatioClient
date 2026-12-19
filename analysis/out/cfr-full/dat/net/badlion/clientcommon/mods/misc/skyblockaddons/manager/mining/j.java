/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Yc;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.cq;
import net.badlion.clientcommon.util.ct;
import org.apache.commons.lang3.mutable.MutableInt;

public class j
extends ait {
    private static final Pattern bAi = Pattern.compile("    Gemstone Powder x(?<count>[\\d,]+)");
    private final transient MutableInt[] bzG = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
    private final transient Pair<String, String>[] bAj = new Pair[]{Pair.of("", ""), Pair.of("", ""), Pair.of("", ""), Pair.of("", ""), Pair.of("", "")};
    private transient long bAk = -1L;
    private transient long bAl = -1L;
    private transient int bAm = 0;
    private transient int gemstonePowder = 0;
    private transient long bAn = 0L;
    private transient int adj = 0;

    public j() {
        super("PowderMiningTracker", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_RIGHT, 0.05f, 0.07f, 220.0f, 140.0f, 1920, 1080));
        this.Cd();
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(a.CHAT_RECEIVED);
        this.registerEvent(a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fC) {
            boolean bl2 = db.getInstance().fD().isOpen();
            if (!bl2 && !this.aPk()) {
                return;
            }
            this.aDY();
            int n2 = 0;
            for (Pair<String, String> pair : this.bAj) {
                this.b(0, (-this.bAj.length / 2 + n2) * 10, false, new cq(this.bzG[n2 * 2], pair.getA(), 1.0f));
                int n3 = db.minecraft.UO().cq(pair.getB());
                this.b(110 - n3, (-this.bAj.length / 2 + n2) * 10, false, new cq(this.bzG[n2 * 2 + 1], pair.getB(), 1.0f));
                ++n2;
            }
            this.aDZ();
        } else if (event instanceof fT) {
            ++this.adj;
            if (this.adj > 20) {
                this.aPh();
                this.adj = 0;
            }
            if (System.currentTimeMillis() - this.bAl > 300000L) {
                this.aPi();
            }
            this.Cd();
        } else if (event instanceof eO) {
            Matcher matcher;
            eO eO2 = (eO)event;
            String string = WY.getTextWithoutFormattingCodes(eO2.kE().ajo());
            if (string.equals("You uncovered a treasure chest!")) {
                ++this.bAm;
                this.aPj();
            }
            if ((matcher = bAi.matcher(string)).matches()) {
                try {
                    int n4 = Integer.parseInt(matcher.group("count").replace(",", ""));
                    this.gemstonePowder += n4;
                    if (System.currentTimeMillis() < this.bAn) {
                        this.gemstonePowder += n4;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
    }

    private void aPh() {
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null) {
            return;
        }
        List<Pair<Xl, Float>> list = db.getInstance().fF().dr();
        for (Pair<Xl, Float> pair : list) {
            Xl xl2 = pair.getA();
            String string = xl2.ajp();
            if (!string.startsWith("PASSIVE EVENT 2X POWDER RUNNING FOR ")) continue;
            this.bAn = System.currentTimeMillis();
            try {
                String[] stringArray = string.split("RUNNING FOR ")[1].split(":");
                this.bAn += 1000L * (long)Integer.parseInt(stringArray[1]);
                this.bAn += 60000L * (long)Integer.parseInt(stringArray[0]);
            }
            catch (Exception exception) {
                // empty catch block
            }
            return;
        }
        this.bAn = -1L;
    }

    private void aPi() {
        this.bAl = -1L;
        this.bAk = -1L;
        this.bAm = 0;
        this.gemstonePowder = 0;
    }

    private void aPj() {
        this.bAl = System.currentTimeMillis();
        if (this.bAk == -1L) {
            this.bAk = this.bAl;
        }
    }

    private void Cd() {
        long l2 = System.currentTimeMillis();
        double d2 = 1.0;
        if (this.bAk > 0L && (d2 = (double)(l2 - this.bAk) / 3600000.0) < 0.016666666666666666) {
            d2 = 0.016666666666666666;
        }
        this.bAj[0].setA((Object)((Object)WY.AQUA) + "2x Powder:");
        if (l2 > this.bAn) {
            this.bAj[0].setB((Object)((Object)WY.RED) + "INACTIVE");
        } else {
            this.bAj[0].setB((Object)((Object)WY.GREEN) + ct.formatTime(this.bAn - l2));
        }
        this.bAj[1].setA((Object)((Object)WY.GREEN) + "Chests:");
        this.bAj[1].setB((Object)((Object)WY.AQUA) + String.format("%,d", this.bAm));
        this.bAj[2].setA((Object)((Object)WY.GREEN) + "Chests/h:");
        this.bAj[2].setB((Object)((Object)WY.AQUA) + String.format("%,.0f", (double)this.bAm / d2));
        this.bAj[3].setA((Object)((Object)WY.AQUA) + "Gems:");
        this.bAj[3].setB((Object)((Object)WY.LIGHT_PURPLE) + String.format("%,d", this.gemstonePowder));
        this.bAj[4].setA((Object)((Object)WY.AQUA) + "Gems/h:");
        this.bAj[4].setB((Object)((Object)WY.LIGHT_PURPLE) + String.format("%,.0f", (double)this.gemstonePowder / d2));
    }

    private boolean aPk() {
        if (System.currentTimeMillis() - this.bAl > 300000L) {
            return false;
        }
        return asw.getCurrentLocation() != null && asw.getCurrentLocation().isInCrystalHollows();
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showPowderMiningTracker.isTrue() && asw.getCurrentLocation() != null && asw.getCurrentLocation().isInCrystalHollows();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showPowderMiningTracker.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Show Powder Mining Tracker", new Object[0]);
    }
}

