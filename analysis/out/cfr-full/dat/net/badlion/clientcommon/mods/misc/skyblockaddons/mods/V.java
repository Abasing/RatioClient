/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fb;
import net.badlion.a.fd;
import net.badlion.a.fe;
import net.badlion.a.gI;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.h;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class v
extends ait {
    private static final Logger LOGGER = LogManager.getLogger(v.class);
    private static final Set<String> bGL = new HashSet<String>();
    private static final Pattern bGM = Pattern.compile("^(?<item>.+?)(?: x(?<count>\\d+))?(?: \\((?<enchant>[\\w ]+)\\))?$");
    private static final Pattern bGN = Pattern.compile("^(?<coins>[\\d,]+) Coins");
    private static final List<String> bGO = new ArrayList<String>();
    private static boolean bGP;
    private static String bGQ;
    private final transient List<MutableInt> XI = new ArrayList<MutableInt>();
    private final transient List<String> bGR = new ArrayList<String>();
    private transient UZ bGS;
    private transient boolean bmz = false;
    private transient boolean bGT = false;
    private transient int axv = 0;
    private transient boolean bGU = false;
    private transient boolean bGV = false;

    public v() {
        super("Dungeon Profit Calculator", "", false, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.5f, 0.5f, 164.0f, 66.0f, 1920, 1080));
        for (int i2 = 0; i2 < 3; ++i2) {
            this.XI.add(new MutableInt(-1));
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_OPEN_CONTAINER);
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLOSE_CONTAINER);
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_CONTAINER_POST_RENDER);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return asw.isOnSkyblock() && ais2.isEnabled() && ais2.enableDungeonProfitCalculator.isTrue();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.enableDungeonProfitCalculator.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Enable Dungeon Profit Calculator", new Object[0]);
    }

    private void aTm() {
        Object object;
        Object object2;
        if (!ais.bhx.aGi()) {
            return;
        }
        double d2 = 0.0;
        double d3 = 0.0;
        double d4 = 0.0;
        if (this.bGS.ZR() > 31 && !(object2 = this.bGS.cJ(31)).isEmpty() && object2.aaG() && WY.getTextWithoutFormattingCodes(object2.getDisplayName()).equals("Open Reward Chest")) {
            Object object3;
            object = object2.dB(false);
            Iterator iterator = object.iterator();
            while (iterator.hasNext()) {
                object3 = (String)iterator.next();
                if (((String)object3).contains("FREE")) {
                    d4 = 0.0;
                    break;
                }
                if (!((String)object3).contains(" Coins")) continue;
                try {
                    d4 = Double.parseDouble(WY.getTextWithoutFormattingCodes(((String)object3).split(" Coins")[0].trim()).replace(",", ""));
                }
                catch (NumberFormatException numberFormatException) {
                    LOGGER.warn("Failed to parse dungeon profit calculator price for line '" + (String)object3 + "': " + numberFormatException.getMessage(), (Throwable)numberFormatException);
                }
                break;
            }
            for (int i2 = 10; i2 <= 16; ++i2) {
                object3 = this.bGS.cJ(i2);
                if (!object3.isEmpty()) {
                    Object object4;
                    this.bmz = true;
                    String string = ais.bhx.K((Vg)object3);
                    Optional<VN> optional = object3.aaO();
                    ArrayList<String> arrayList = new ArrayList<String>();
                    if (optional.isPresent()) {
                        int n2;
                        object4 = optional.get();
                        if (object4.ej("dungeon_item_level") && (n2 = object4.ek("dungeon_item_level")) > 0) {
                            string = string + ":" + n2;
                        }
                        if (object4.ej("attributes")) {
                            VN vN2 = object4.en("attributes");
                            for (String string2 : vN2.ady()) {
                                int n3 = vN2.ek(string2);
                                arrayList.add(string2.toUpperCase() + "_" + n3);
                            }
                        }
                    }
                    object4 = ais.bhx.aGk().get(string);
                    if (!arrayList.isEmpty()) {
                        Collections.sort(arrayList);
                        C.a a2 = ais.bhx.aGk().get(string + "_" + String.join((CharSequence)"_", arrayList));
                        if (a2 != null) {
                            object4 = a2;
                        }
                    }
                    if (object4 == null) continue;
                    d3 += ((C.a)object4).lowestBinAverage > 0.0 && !((C.a)object4).bazaar ? ((C.a)object4).lowestBinAverage : ((C.a)object4).lowestBin;
                    d2 += ((C.a)object4).average;
                    continue;
                }
                this.bmz = false;
            }
            this.bGT = true;
        }
        if (this.bGT && this.bGS != null) {
            object2 = "Chest Cost: ";
            object = "Chest Value: ";
            String string = "Chest Value: ";
            switch (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().dungeonProfitCalculatorType) {
                case LOWEST_BIN: {
                    string = C.format(d3 - d4);
                    object = (String)object + C.format(d3);
                    break;
                }
                case AVERAGE: {
                    string = C.format(d2 - d4);
                    object = (String)object + C.format(d2);
                }
            }
            string = d3 - d4 < 0.0 ? "Loss: " + (Object)((Object)WY.RED) + string : "Profit: " + (Object)((Object)WY.GREEN) + string;
            object2 = (String)object2 + C.format(d4);
            this.bGR.clear();
            this.bGR.add((String)object2);
            this.bGR.add((String)object);
            this.bGR.add(string);
        }
    }

    @Override
    public void reset() {
        this.bGS = null;
        this.bmz = false;
        this.bGT = false;
        bGQ = null;
        this.bGR.clear();
    }

    @Override
    public void onEvent(Event event) {
        String string;
        if (event instanceof fT) {
            bGP = false;
            if (db.minecraft.US() != null && db.minecraft.US().afN()) {
                this.bGS = (UZ)db.minecraft.UP().Zb();
                if (this.bGS.ZQ() != null) {
                    string = WY.getTextWithoutFormattingCodes(this.bGS.ZQ());
                    bGP = string.equals("Croesus");
                }
                if (++this.axv % 20 == 0 || this.bGU) {
                    if (this.bGV) {
                        this.bGV = false;
                        if (this.bGS.ZQ() != null && ((string = WY.getTextWithoutFormattingCodes(this.bGS.ZQ())).startsWith("The Catacombs -") || string.startsWith("Master Mode The Catacombs - ")) && this.bGS.ZR() == 36) {
                            this.bGV = true;
                        }
                    }
                    if (this.bGV && !this.bmz) {
                        this.aTn();
                    } else if (this.bGS != null && !this.bmz && !this.bGT) {
                        this.aTm();
                    } else {
                        this.bGU = false;
                    }
                }
            } else {
                this.bGR.clear();
                this.bGU = false;
                this.bGV = false;
            }
        }
        if (event instanceof fb) {
            this.reset();
            this.bGV = false;
        }
        if (event instanceof fd && ais.bhx.aGi()) {
            if (ais.bhx.aFK() == null || ais.bhx.aFK().isEmpty()) {
                return;
            }
            if (db.minecraft.US() != null && db.minecraft.US().afN()) {
                this.bGS = (UZ)db.minecraft.UP().Zb();
                if (this.bGS.ZQ() != null) {
                    string = WY.getTextWithoutFormattingCodes(this.bGS.ZQ());
                    if (bGL.contains(string)) {
                        this.bGU = true;
                    }
                    if (string.startsWith("The Catacombs") || string.startsWith("Master Mode The Catacombs")) {
                        this.bGV = true;
                        this.bGU = true;
                    }
                    return;
                }
            }
        }
        if (event instanceof fC || event instanceof fe && !db.jn.Mm()) {
            boolean bl2 = db.getInstance().fD().isOpen();
            bk.b b2 = bl2 ? bk.b.GUI_INGAME : bk.b.CONTAINER;
            List<String> list = this.bGR;
            if (bl2) {
                list = bGO;
            }
            this.aDY();
            if (bl2 || list.size() > 0) {
                aF.glScaled(2.0, 2.0, 1.0);
                for (int i2 = 0; i2 < list.size(); ++i2) {
                    int n2 = i2 * 12;
                    String string2 = list.get(i2);
                    MutableInt mutableInt = this.XI.get(i2);
                    if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue()) {
                        db.badlionFontRenderer.a(0.0f, n2, string2, 12.0f, h.a.TEXT);
                        continue;
                    }
                    if (db.jn.Mm()) {
                        db.jn.a(b2, mutableInt, string2, 0, n2, -1, false);
                        continue;
                    }
                    db.minecraft.UO().c(string2, 0.0f, n2, -1, false);
                }
            }
            this.aDZ();
        }
    }

    private void aTn() {
        Object object;
        if (!ais.bhx.aGi()) {
            return;
        }
        this.bGU = false;
        String string = "";
        double d2 = 0.0;
        double d3 = 0.0;
        for (int i2 = 9; i2 <= 18; ++i2) {
            object = this.bGS.cJ(i2);
            if (object.isEmpty()) {
                this.bGU = true;
            }
            if (object.isEmpty() || WY.getTextWithoutFormattingCodes(object.getDisplayName()).trim().equals("")) continue;
            String string2 = object.getDisplayName();
            List<String> list = object.dB(false);
            boolean bl2 = false;
            double d4 = 0.0;
            double d5 = 0.0;
            for (String string3 : list) {
                Matcher matcher;
                String string4 = WY.getTextWithoutFormattingCodes(string3);
                if (bl2) {
                    if (string4.equals("")) {
                        bl2 = false;
                    } else {
                        double d6 = this.iK(string4);
                        d4 += d6;
                        d5 += d6;
                    }
                }
                if (string4.trim().equals("Contents")) {
                    bl2 = true;
                }
                if (!string4.trim().endsWith("Coins") || !(matcher = bGN.matcher(string4)).matches()) continue;
                String string5 = matcher.group("coins").replace(",", "");
                try {
                    int n2 = Integer.parseInt(string5);
                    d4 -= (double)n2;
                }
                catch (NumberFormatException numberFormatException) {
                    d4 = 0.0;
                }
            }
            if (!(d4 >= d2)) continue;
            string = string2;
            d2 = d4;
            d3 = d5;
        }
        bGQ = string;
        String string6 = C.format(d3);
        object = C.format(d2);
        this.bGR.clear();
        this.bGR.add(string);
        this.bGR.add("Chest Value: " + string6);
        this.bGR.add((Object)((Object)WY.GREEN) + "Profit: " + (String)object);
    }

    public static void a(float f2, float f3, Vg vg2) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!(ais2.isEnabled() && asw.isOnSkyblock() && vg2 != null && vg2.aaG())) {
            return;
        }
        String string = vg2.getDisplayName();
        if (bGQ != null && bGQ.equals(string)) {
            gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, WY.RED.getModColor());
        }
        String string2 = WY.getTextWithoutFormattingCodes(string);
        if (ais2.highlightUnopenedCroesusChests.isTrue() && bGP && (string2.startsWith("The Catacombs") || string2.startsWith("Master Mode The Catacombs"))) {
            int n2 = 0;
            List<String> list = vg2.dB(false);
            for (String string3 : list) {
                if (WY.getTextWithoutFormattingCodes(string3).trim().equals("No Chests Opened")) {
                    n2 = 0;
                }
                if (WY.getTextWithoutFormattingCodes(string3).trim().startsWith("Opened Chest: ")) {
                    n2 = 1;
                }
                if (!WY.getTextWithoutFormattingCodes(string3).trim().equals("No more Chests to open!")) continue;
                n2 = 2;
            }
            if (n2 != 0) {
                Object object = WY.RED.getModColor();
                if (n2 == 1) {
                    object = WY.YELLOW.getModColor();
                }
                gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, (aCN)object);
            }
        }
    }

    private double iK(String string) {
        String string2;
        Matcher matcher = bGM.matcher(string);
        if (!matcher.matches()) {
            return 0.0;
        }
        String string3 = matcher.group("item");
        String string4 = matcher.group("count");
        String string5 = matcher.group("enchant");
        int n2 = 1;
        if (string4 != null) {
            try {
                n2 = Integer.parseInt(string4);
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        String string6 = string3;
        if (string3.equals("Enchanted Book")) {
            string6 = string6 + ";" + string5;
        }
        if ((string2 = ais.bhx.hb(string6)) == null || string2.startsWith("ESSENCE_")) {
            return 0.0;
        }
        double d2 = 0.0;
        C.a a2 = ais.bhx.aGk().get(string2);
        if (a2 != null) {
            switch (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().dungeonProfitCalculatorType) {
                case LOWEST_BIN: {
                    d2 += a2.lowestBinAverage > 0.0 && !a2.bazaar ? a2.lowestBinAverage : a2.lowestBin;
                    break;
                }
                case AVERAGE: {
                    d2 += a2.average;
                }
            }
        }
        return d2 * (double)n2;
    }

    static {
        bGO.add("Chest Cost: 10k");
        bGO.add("Chest Value: 10k");
        bGO.add((Object)((Object)WY.GREEN) + "Profit/Loss: 10k");
        bGL.add("Wood Chest");
        bGL.add("Gold Chest");
        bGL.add("Diamond Chest");
        bGL.add("Emerald Chest");
        bGL.add("Obsidian Chest");
        bGL.add("Bedrock Chest");
        bGP = false;
        bGQ = null;
    }

    public static enum a {
        LOWEST_BIN(LC.cW("Lowest")),
        AVERAGE(LC.cW("Average"));

        private final String name;

        private a(String string2) {
            this.name = string2;
        }

        public String getName() {
            return LC.b(this.name, new Object[0]);
        }
    }
}

