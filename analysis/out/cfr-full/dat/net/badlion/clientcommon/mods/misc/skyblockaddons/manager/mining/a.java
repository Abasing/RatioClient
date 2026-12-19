/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.b;
import net.badlion.clientcommon.util.cq;
import net.badlion.clientcommon.util.ct;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class a
extends ait {
    private static final Logger LOGGER = LogManager.getLogger(a.class);
    private final transient MutableInt[] bzG = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
    private transient String[] bzH = new String[]{"", "", ""};
    private transient double bzI = 0.0;
    private transient long bzJ = 0L;
    private transient long bzK = 0L;
    private transient long bzL = 0L;
    private transient boolean bzM = false;
    private transient HashMap<String, Integer> bzN = new HashMap();
    private transient HashMap<String, Double> bzO = new HashMap();
    private static Pattern bzP = Pattern.compile("^PRISTINE! You found .{0,5} Flawed (?<type>\\w+) Gemstone x(?<count>\\d+).+$");
    private static final String[] bzQ = new String[]{"JADE", "AMBER", "TOPAZ", "SAPPHIRE", "AMETHYST", "JASPER", "RUBY", "OPAL", "ONYX", "CITRINE", "PERIDOT"};
    private static final String[] bzR = new String[]{"ROUGH", "FLAWED", "FINE", "FLAWLESS", "PERFECT"};

    public a() {
        super("GemstoneMiningProfit", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new net.badlion.a.b(l.TOP_RIGHT, 0.05f, 0.07f, 168.0f, 60.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        eO eO2;
        String string;
        Matcher matcher;
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fC) {
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean bl2 = db.getInstance().fD().isOpen();
            String[] stringArray = this.bzH;
            if (bl2) {
                stringArray = new String[]{(Object)((Object)ais2.gemstoneMiningProfitKeyColor) + "$/h: " + (Object)((Object)ais2.gemstoneMiningProfitValueColor) + "$12,345,678", (Object)((Object)ais2.gemstoneMiningProfitKeyColor) + "$ profit: " + (Object)((Object)ais2.gemstoneMiningProfitValueColor) + "$120,345,678", (Object)((Object)ais2.gemstoneMiningProfitKeyColor) + "Time Tracked: " + (Object)((Object)ais2.gemstoneMiningProfitValueColor) + "30m 20s"};
            }
            this.aDY();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.b(0, -10, ais2.fancyFont.isTrue(), new cq(this.bzG[0], stringArray[0], 1.0f));
            this.b(0, 0, ais2.fancyFont.isTrue(), new cq(this.bzG[1], stringArray[1], 1.0f));
            this.b(0, 10, ais2.fancyFont.isTrue(), new cq(this.bzG[2], stringArray[2], 1.0f));
            this.aDZ();
        } else if (event instanceof fT) {
            UP uP2 = db.minecraft.UP();
            if (uP2 != null) {
                this.m(uP2);
            }
            if (System.currentTimeMillis() - this.bzK > 300000L) {
                this.bzK = 0L;
                this.bzJ = 0L;
                this.bzI = 0.0;
                this.bzM = false;
                this.bzH[0] = "";
                this.bzH[1] = "";
                this.bzH[2] = "";
            }
        } else if (event instanceof eO && System.currentTimeMillis() - this.bzL > 5000L && (matcher = bzP.matcher(string = WY.getTextWithoutFormattingCodes((eO2 = (eO)event).kE().ajo()))).matches()) {
            int n2 = Integer.parseInt(matcher.group("count"));
            if (this.aOZ()) {
                this.R(240 * n2);
            } else {
                this.aOY();
                String string2 = matcher.group("type").toUpperCase();
                Double d2 = this.bzO.get(string2);
                if (d2 != null) {
                    double d3 = (double)n2 * d2 / 80.0;
                    this.R(d3);
                }
            }
        }
    }

    private void R(double d2) {
        this.bzK = System.currentTimeMillis();
        if (this.bzI == 0.0) {
            this.bzJ = System.currentTimeMillis();
            this.bzI += d2;
            return;
        }
        this.bzI += d2;
        double d3 = Math.floor(this.bzI / ((double)(System.currentTimeMillis() - this.bzJ) / 3600000.0));
        double d4 = this.bzI;
        String string = ct.formatTime(System.currentTimeMillis() - this.bzJ);
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        this.bzH[0] = String.format((Object)((Object)ais2.gemstoneMiningProfitKeyColor) + "$/h: " + (Object)((Object)ais2.gemstoneMiningProfitValueColor) + "$%,.0f", d3);
        this.bzH[1] = String.format((Object)((Object)ais2.gemstoneMiningProfitKeyColor) + "$ profit: " + (Object)((Object)ais2.gemstoneMiningProfitValueColor) + "$%,.0f", d4);
        this.bzH[2] = (Object)((Object)ais2.gemstoneMiningProfitKeyColor) + "Time Tracked: " + (Object)((Object)ais2.gemstoneMiningProfitValueColor) + string;
    }

    private void m(UP uP2) {
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        for (Vg object : uP2.YF().getContents()) {
            String string = asA.ad(object);
            if (string == null || !string.endsWith("_GEM")) continue;
            for (String string2 : bzQ) {
                int n2 = 1;
                for (String string3 : bzR) {
                    String string4 = string3 + "_" + string2 + "_GEM";
                    if (string.equals(string4)) {
                        Integer n3 = (Integer)hashMap.get(string2);
                        if (n3 == null) {
                            n3 = 0;
                        }
                        hashMap.put(string2, n3 + n2 * object.getStackSize());
                    }
                    n2 *= 80;
                }
            }
        }
        if (db.minecraft.Vi()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                int n4 = 0;
                if (this.bzN.containsKey(entry.getKey())) {
                    n4 = this.bzN.get(entry.getKey());
                }
                if ((Integer)entry.getValue() <= n4) continue;
                this.bzL = System.currentTimeMillis();
                if (this.aOZ()) {
                    this.R(3 * ((Integer)entry.getValue() - n4));
                    continue;
                }
                this.aOY();
                String string = (String)entry.getKey();
                Double d2 = this.bzO.get(string);
                if (d2 == null) continue;
                double d3 = (double)((Integer)entry.getValue() - n4) * d2 / 80.0 / 80.0;
                this.R(d3);
            }
        }
        this.bzN = hashMap;
    }

    private void aOY() {
        if (!this.bzM && !this.aOZ()) {
            this.bzM = true;
            this.aPa();
        }
    }

    private boolean aOZ() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.gemstoneMiningProfitUseNpcPrice.isTrue();
    }

    private void aPa() {
        db.jp.l(new b(this));
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showGemstoneMiningProfit.isTrue() && asw.getCurrentLocation() != null && (asw.getCurrentLocation().isInCrystalHollows() || asw.getCurrentLocation().isInNether() || asw.getCurrentLocation().isGlaciteMineshaftsArea());
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showGemstoneMiningProfit.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Show gemstone mining profit", new Object[0]);
    }

    public void aPb() {
        this.R(0.0);
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }

    static /* synthetic */ String[] aPc() {
        return bzQ;
    }

    static /* synthetic */ HashMap a(a a2) {
        return a2.bzO;
    }
}

