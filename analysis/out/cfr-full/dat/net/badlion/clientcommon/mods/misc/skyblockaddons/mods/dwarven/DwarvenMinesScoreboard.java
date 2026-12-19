/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import com.google.common.base.Predicate;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UP;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Vg;
import net.badlion.a.Vi;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.Xl;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aIV;
import net.badlion.a.ais;
import net.badlion.a.aoE;
import net.badlion.a.apx;
import net.badlion.a.asf;
import net.badlion.a.asw;
import net.badlion.a.auh;
import net.badlion.a.d;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.h;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.O;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.i;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.j;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.bU;
import net.badlion.clientcommon.util.bv;
import net.badlion.clientcommon.util.t;
import net.badlion.clientcommon.util.x;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBX(bpW="3.5")
public class DwarvenMinesScoreboard
extends bF {
    private static final Logger LOGGER = LogManager.getLogger(DwarvenMinesScoreboard.class);
    private static final aCN bIq = new aCN(-1);
    private static final String bRl = "https://assets.badlion.net/mods/mining_commissions.json";
    private static final String bRm = "blc/skyblock/mining_commissions.json";
    private static boolean bRn = false;
    private final transient bU bRo = new bU(50);
    private final transient auh bFM = new auh(this);
    private transient Map<String, Map<String, Integer>> bRp = new HashMap<String, Map<String, Integer>>();
    private transient int bGG;
    private transient int bGH;
    private transient double bRq = 0.0;
    private transient double bRr = 0.0;
    private transient double bRs = 0.0;
    private transient List<String> bRt = new ArrayList<String>();
    private transient List<String> bRu = new ArrayList<String>();
    private transient String bNd;
    private transient String bRv;
    private transient String bRw;
    private transient long bRx = -1L;
    private transient List<Pair<String, String>> dH = new ArrayList<Pair<String, String>>();
    @aBP
    @aBX(bpW="3.5")
    private final MutableBoolean showDwarvenMinesScoreboard = new MutableBoolean(false);
    @aBP
    private DrillDisplayMode drillDisplayMode = DrillDisplayMode.PROGRESS_BAR;
    @aBP
    private ProgressDisplayType progressDisplayType = ProgressDisplayType.PROGRESS_AND_TOTAL;
    @aBP
    public final MutableBoolean showCommissions = new MutableBoolean(true);
    @aBP
    public final MutableBoolean showDrill = new MutableBoolean(true);
    @aBP
    public final MutableBoolean showEvent = new MutableBoolean(true);
    @aBP
    public final MutableBoolean showForges = new MutableBoolean(true);
    @aBP
    public final MutableBoolean showPowders = new MutableBoolean(true);
    private transient double bRy = 0.0;
    private transient double bRz = 0.0;
    private transient double bRA = 0.0;

    public DwarvenMinesScoreboard() {
        super("Dwarven Mines Scoreboard", LC.cW("Mining Islands Scoreboard"), true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new d(l.TOP_RIGHT, 0.1f, 0.1f, 0.75f));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.aXT();
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
    }

    @Override
    public boolean isEnabled() {
        asw.b b2 = asw.getCurrentIsland();
        return this.getActiveModProfile().getSkyblockAddons().isEnabled() && this.showDwarvenMinesScoreboard.isTrue() && (b2 == asw.b.DWARVEN_MINES || b2 == asw.b.GLACIAL_MINESHAFT || b2 == asw.b.CRYSTAL_HOLLOWS);
    }

    @Override
    public void setDisabled() {
        this.showDwarvenMinesScoreboard.setValue(false);
        super.setDisabled();
    }

    @Override
    public Ys getParentMod() {
        return db.getInstance().getActiveModProfile().getSkyblockAddons();
    }

    @Override
    public void reset() {
        super.reset();
        this.showDwarvenMinesScoreboard.setValue(false);
        this.drillDisplayMode = DrillDisplayMode.PROGRESS_BAR;
        this.progressDisplayType = ProgressDisplayType.PROGRESS_AND_TOTAL;
        this.showCommissions.setValue(true);
        this.showDrill.setValue(true);
        this.showForges.setValue(true);
        this.showEvent.setValue(true);
        this.showPowders.setValue(true);
    }

    public void hB(String string) {
        if (this.bNd != null && (string = WY.getTextWithoutFormattingCodes(string).trim().toLowerCase(Locale.ROOT)).startsWith(WY.getTextWithoutFormattingCodes(this.bNd.toLowerCase(Locale.ROOT)) + " ended")) {
            this.aXY();
        }
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fT) {
            if (!this.isEnabled()) {
                return;
            }
            this.aTj();
            if (!bRn) {
                bRn = true;
                db.jp.l(() -> {
                    aIV aIV2 = O.i(db.minecraft.UP().WI(), db.minecraft.UP().getName());
                    if (!aIV2.success) {
                        return;
                    }
                    aoE.aRT().aRR().fE(aIV2.data.currentLevel == 0);
                });
            }
        } else if (event instanceof fC) {
            if (!this.isEnabled()) {
                return;
            }
            List<Pair<String, String>> list = this.dH;
            this.bn(this.bGG, this.bGH);
            int n2 = 3;
            int n3 = 3;
            double d2 = 0.0;
            double d3 = 0.0;
            int n4 = 0;
            ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            boolean bl2 = this.graphicModeSettings.jp().booleanValue();
            boolean bl3 = ais2.fancyFont.isTrue();
            int n5 = 0;
            for (Pair<String, String> pair : list) {
                int n6 = 0;
                String string = pair.getA();
                String string2 = pair.getB();
                double d4 = 0.0;
                if (!string.isEmpty()) {
                    this.a(this.bRo.iC(n5++), (float)n3, (float)n2, string, bl3, bl2, bIq);
                    n6 = (int)((double)n6 + (d4 += this.iJ(string)));
                    if (!string2.isEmpty() && d4 > d2) {
                        d2 = d4;
                    }
                }
                if (!string2.isEmpty()) {
                    float f2 = (float)((double)n3 + d2 + 5.0);
                    n6 = (int)((float)n6 + (f2 - (float)n6));
                    this.a(this.bRo.iC(n5++), f2, (float)n2, string2, bl3, bl2, bIq);
                    n6 = (int)((double)n6 + this.iJ(string2));
                    double d5 = n6;
                    if (d5 > d3) {
                        d3 = d5;
                    }
                }
                if (n6 > n4) {
                    n4 = n6;
                }
                n2 += 10;
            }
            this.bFM.c(0.0f, 0.0f, this.bGG, this.bGH, this.graphicModeSettings.jg());
            this.aDZ();
        }
    }

    public void aQk() {
        ais.bhA.iA("Powders").ifPresent(apl2 -> {
            apl2.iF("Mithril").ifPresent(string -> {
                try {
                    double d2;
                    this.bRq = d2 = Double.parseDouble(string.replace(",", ""));
                    if (d2 == this.bRy) {
                        return;
                    }
                    if (d2 > this.bRy) {
                        double d3 = d2 - this.bRy;
                        if (d3 < 0.0) {
                            return;
                        }
                        DwarvenMinesData dwarvenMinesData = asf.aRT().aRR();
                        dwarvenMinesData.fR((int)((double)dwarvenMinesData.aOT() + d3));
                        if (asf.bas()) {
                            DwarvenMinesData dwarvenMinesData2 = asf.aRT().fM(true);
                            dwarvenMinesData2.fR((int)((double)dwarvenMinesData2.aOT() + d3));
                        }
                    }
                    this.bRy = d2;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            });
            apl2.iF("Gemstone").ifPresent(string -> {
                try {
                    double d2;
                    this.bRr = d2 = Double.parseDouble(string.replace(",", ""));
                    if (d2 == this.bRz) {
                        return;
                    }
                    if (d2 > this.bRz) {
                        double d3 = d2 - this.bRz;
                        if (d3 < 0.0) {
                            return;
                        }
                        DwarvenMinesData dwarvenMinesData = asf.aRT().aRR();
                        dwarvenMinesData.fQ((int)((double)dwarvenMinesData.aOS() + d3));
                        if (asf.bas()) {
                            DwarvenMinesData dwarvenMinesData2 = asf.aRT().fM(true);
                            dwarvenMinesData2.fQ((int)((double)dwarvenMinesData2.aOS() + d3));
                        }
                    }
                    this.bRz = d2;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            });
            apl2.iF("Glacite").ifPresent(string -> {
                try {
                    double d2;
                    this.bRs = d2 = Double.parseDouble(string.replace(",", ""));
                    if (d2 == this.bRA) {
                        return;
                    }
                    if (d2 > this.bRA) {
                        double d3 = d2 - this.bRA;
                        if (d3 < 0.0) {
                            return;
                        }
                        DwarvenMinesData dwarvenMinesData = asf.aRT().aRR();
                        dwarvenMinesData.fP((int)((double)dwarvenMinesData.aOR() + d3));
                        if (asf.bas()) {
                            DwarvenMinesData dwarvenMinesData2 = asf.aRT().fM(true);
                            dwarvenMinesData2.fP((int)((double)dwarvenMinesData2.aOR() + d3));
                        }
                    }
                    this.bRA = d2;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            });
        });
        ais.bhA.iA("Commissions").ifPresent(apl2 -> {
            this.bRt = new ArrayList<String>(apl2.aSL());
        });
        ais.bhA.iA("Forges").ifPresent(apl2 -> {
            ArrayList<String> arrayList = new ArrayList<String>();
            for (String string : apl2.aSL()) {
                String[] stringArray = string.split("\\) ");
                if (stringArray.length < 2) continue;
                arrayList.add(stringArray[1]);
            }
            this.bRu = arrayList;
        });
    }

    private void aTj() {
        boolean bl2 = db.getInstance().fD().isOpen();
        List<Pair<String, String>> list = this.gc(bl2);
        int n2 = 3;
        int n3 = 3;
        double d2 = 0.0;
        double d3 = 0.0;
        int n4 = 0;
        for (Pair<String, String> pair : list) {
            int n5 = 0;
            String string = pair.getA();
            String string2 = pair.getB();
            double d4 = 0.0;
            if (!string.isEmpty()) {
                n5 = (int)((double)n5 + (d4 += this.iJ(string)));
                if (!string2.isEmpty() && d4 > d2) {
                    d2 = d4;
                }
            }
            if (!string2.isEmpty()) {
                float f2 = (float)((double)n3 + d2 + 5.0);
                n5 = (int)((float)n5 + (f2 - (float)n5));
                double d5 = n5 = (int)((double)n5 + this.iJ(string2));
                if (d5 > d3) {
                    d3 = d5;
                }
            }
            if (n5 > n4) {
                n4 = n5;
            }
            n2 += 10;
        }
        this.bGG = n4 * 2 + 6;
        this.bGH = n2 * 2 + 10;
        this.dH = list;
    }

    public double iJ(String string) {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (ais2.fancyFont.isTrue()) {
            float f2 = this.getGraphicModeSettings().js().getValue().floatValue() * 11.0f;
            return (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f2, string);
        }
        return db.minecraft.UO().cq(string);
    }

    public List<Pair<String, String>> gc(boolean bl2) {
        if (this.bNd != null && !db.minecraft.UT().afw() && this.bRx + 5000L <= System.currentTimeMillis()) {
            this.aXY();
        }
        ArrayList<Pair<String, String>> arrayList = new ArrayList<Pair<String, String>>();
        List<a> list = this.gd(bl2);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            a a2 = list.get(i2);
            this.a(arrayList, a2, bl2);
            if (i2 >= list.size() - 1) continue;
            this.ax(arrayList);
        }
        return arrayList;
    }

    private List<a> gd(boolean bl2) {
        ArrayList<a> arrayList = new ArrayList<a>();
        for (a a2 : a.values()) {
            if (a2 == a.DRILL) {
                if (!a2.canDisplay(this) || !bl2 && this.aXS() == null) continue;
                arrayList.add(a2);
                continue;
            }
            if (!a2.canDisplay(this)) continue;
            arrayList.add(a2);
        }
        return arrayList;
    }

    private void a(List<Pair<String, String>> list, a a2, boolean bl2) {
        switch (a2) {
            case COMMISSIONS: {
                this.d(list, bl2);
                break;
            }
            case DRILL: {
                this.e(list, bl2);
                break;
            }
            case POWDERS: {
                this.f(list, bl2);
                break;
            }
            case FORGES: {
                this.g(list, bl2);
                break;
            }
            case EVENT: {
                this.h(list, bl2);
            }
        }
    }

    private void d(List<Pair<String, String>> list, boolean bl2) {
        this.a(list, (Object)((Object)WY.LIGHT_PURPLE) + WY.BOLD.toString() + "Commissions", "");
        if (bl2) {
            this.b(list, "Example Commission", (Object)((Object)WY.RED) + "0/99");
            this.b(list, "Example Commission", (Object)((Object)WY.RED) + "0/99");
            this.b(list, "Example Commission", (Object)((Object)WY.RED) + "0/99");
            return;
        }
        for (String string : this.bRt) {
            String string2;
            String[] stringArray = string.trim().split(": ");
            String string3 = stringArray[1];
            if (string3.contains("DONE")) {
                string3 = (Object)((Object)WY.GREEN) + WY.BOLD.toString() + LC.b("Done!", new Object[0]);
            }
            if ((string2 = stringArray[0].trim().replaceAll("\u00a7r", "")).startsWith(" ")) {
                string2 = string2.substring(1);
            }
            this.b(list, string2, string3);
        }
    }

    private void e(List<Pair<String, String>> list, boolean bl2) {
        Object object;
        if (bl2) {
            this.a(list, (Object)((Object)WY.BLUE) + WY.BOLD.toString() + "Example Drill", "");
            this.a(list, (Object)((Object)WY.GRAY) + "- " + (Object)((Object)WY.GREEN) + LC.b("Fuel Remaining", new Object[0]) + ":", this.ak(1500, 1500, 15));
            this.a(list, (Object)((Object)WY.GRAY) + "- " + (Object)((Object)WY.GOLD) + LC.b("Compact {0}", 1) + ": ", (Object)((Object)WY.GOLD) + "" + bv.aJ(9999L) + "/" + bv.aJ(9999L));
            return;
        }
        Pair<String, Vg> pair = this.aXS();
        if (pair == null) {
            return;
        }
        String string = pair.getA();
        Vg vg2 = pair.getB();
        String string2 = string.split(": ")[1];
        if (!string2.contains("/")) {
            return;
        }
        String[] stringArray = string2.split("/");
        if (stringArray.length != 2) {
            return;
        }
        String string3 = stringArray[1];
        int n2 = Integer.parseInt(stringArray[0].replace(",", ""));
        String string4 = string3.replaceAll(",", "");
        String string5 = string4.substring(string4.length() - 1).toLowerCase(Locale.ROOT);
        boolean bl3 = false;
        if (string4.contains(".")) {
            bl3 = true;
            string4 = string4.replace(".", "");
        }
        switch (string5) {
            case "k": {
                string4 = string4.replace(string5, "00" + (bl3 ? "" : "0"));
                break;
            }
            case "m": {
                string4 = string4.replace(string5, "00000" + (bl3 ? "" : "0"));
            }
        }
        int n3 = Integer.parseInt(string4);
        String string6 = null;
        if (this.drillDisplayMode == DrillDisplayMode.PROGRESS_BAR) {
            string6 = this.ak(n2, n3, 20);
        } else if (this.drillDisplayMode == DrillDisplayMode.NUMBERS) {
            string6 = string.split(": ")[1];
        } else {
            object = this.getActiveModProfile().getSkyblockAddons().aDc();
            ((apx)object).gx(n2);
            ((apx)object).gy(n3);
        }
        if (string6 != null && vg2.getDisplayName().contains("Drill ")) {
            int n4;
            Integer n5;
            VN vN2;
            object = vg2.getDisplayName().replaceAll("\u00a7r", "");
            object = new StringBuffer((String)object).insert(2, "\u00a7l").toString();
            object = WY.getLastColors((String)object) + ((String)object).split("Drill ")[1];
            this.a(list, (String)object, "");
            this.a(list, (Object)((Object)WY.GRAY) + "- " + (Object)((Object)WY.GREEN) + LC.b("Fuel Remaining", new Object[0]) + ":", string6);
            Optional<VN> optional = vg2.aaO();
            if (optional.isPresent() && (vN2 = optional.get()).m("compact_blocks", 3) && (n5 = h.bAc.higher(n4 = vN2.ek("compact_blocks"))) != null) {
                String string7 = n5 == 0 ? "1" : (n5 == 100 ? "2" : (n5 == 500 ? "3" : (n5 == 1500 ? "4" : (n5 == 5000 ? "5" : (n5 == 15000 ? "6" : (n5 == 50000 ? "7" : (n5 == 150000 ? "8" : (n5 == 500000 ? "9" : (n5 == 1000000 ? "10" : "0")))))))));
                this.a(list, (Object)((Object)WY.GRAY) + "- " + (Object)((Object)WY.GOLD) + LC.b("Compact {0}", string7) + ": ", (Object)((Object)WY.GOLD) + "" + bv.aJ(n4) + "/" + bv.aJ(n5.intValue()));
            }
        }
    }

    private String ak(int n2, int n3, int n4) {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        boolean bl2 = ais2.fancyFont.isTrue();
        StringBuilder stringBuilder = new StringBuilder();
        if (n2 <= 0) {
            stringBuilder.append((Object)WY.RED).append((Object)WY.BOLD).append(LC.b("EMPTY!", new Object[0]));
        } else {
            stringBuilder.append((Object)WY.DARK_GRAY).append("[");
            double d2 = (double)n2 / (double)n3;
            int n5 = (int)(d2 * (double)n4);
            boolean bl3 = false;
            char c2 = bl2 ? (char)'l' : '|';
            for (int i2 = 0; i2 < n4; ++i2) {
                if (i2 == n5 || bl3) {
                    bl3 = true;
                    stringBuilder.append("\u00a7c");
                } else {
                    stringBuilder.append("\u00a7a");
                }
                stringBuilder.append(c2);
            }
            stringBuilder.append("\u00a78]");
        }
        return stringBuilder.toString();
    }

    private void f(List<Pair<String, String>> list, boolean bl2) {
        this.a(list, (Object)((Object)WY.WHITE) + "\u2756" + (Object)((Object)WY.BOLD) + " Powders", "");
        this.a(list, "\u00a77- " + (Object)((Object)WY.DARK_GREEN) + LC.b("Mithril", new Object[0]) + ":", (Object)((Object)WY.DARK_GREEN) + (bl2 ? "99999999" : String.valueOf((int)this.bRq)));
        this.a(list, "\u00a77- " + (Object)((Object)WY.LIGHT_PURPLE) + LC.b("Gemstone", new Object[0]) + ":", (Object)((Object)WY.LIGHT_PURPLE) + (bl2 ? "99999999" : String.valueOf((int)this.bRr)));
        this.a(list, "\u00a77- " + (Object)((Object)WY.AQUA) + LC.b("Glacite", new Object[0]) + ":", (Object)((Object)WY.AQUA) + (bl2 ? "99999999" : String.valueOf((int)this.bRs)));
    }

    private void g(List<Pair<String, String>> list, boolean bl2) {
        this.a(list, (Object)((Object)WY.RED) + WY.BOLD.toString() + "Forges", "");
        if (bl2) {
            this.a(list, "\u00a77- \u00a7dExample Forge:", (Object)((Object)WY.GREEN) + WY.BOLD.toString() + LC.b("Ready!", new Object[0]));
            this.a(list, "\u00a77- \u00a7dExample Forge:", (Object)((Object)WY.GREEN) + WY.BOLD.toString() + LC.b("Ready!", new Object[0]));
            this.a(list, "\u00a77- Usable Forges:", (Object)((Object)WY.GREEN) + "2");
            return;
        }
        int n2 = 0;
        for (String string : this.bRu) {
            if (string.contains("EMPTY")) {
                ++n2;
                continue;
            }
            if (!string.contains(": ")) continue;
            String[] stringArray = string.split(": ");
            String string2 = stringArray[1];
            string2 = string2.contains("Ready") ? (Object)((Object)WY.GREEN) + WY.BOLD.toString() + LC.b("Ready!", new Object[0]) : string2.replace(" ", "");
            this.a(list, "\u00a77- " + stringArray[0] + ":", string2);
        }
        this.a(list, (Object)((Object)WY.GRAY) + "- " + LC.b("Usable Forges", new Object[0]) + ":", n2 == 0 ? (Object)((Object)WY.RED) + LC.b("None", new Object[0]) : (Object)((Object)WY.GREEN) + String.valueOf(n2));
    }

    private void h(List<Pair<String, String>> list, boolean bl2) {
        this.a(list, (Object)((Object)WY.GOLD) + LC.b("Active Event", new Object[0]) + ":", bl2 ? "Example" : this.bNd);
        StringBuilder stringBuilder = new StringBuilder();
        if (bl2 || this.bRv != null) {
            stringBuilder.append(bl2 ? "Example Location" : WY.getTextWithoutFormattingCodes(this.bRv));
        }
        if (bl2 || this.bRw != null) {
            String string;
            if (bl2 || this.bRv != null) {
                stringBuilder.append(", ");
            }
            String string2 = string = bl2 ? "04:59" : WY.getTextWithoutFormattingCodes(this.bRw);
            if (string.startsWith("00:") && (string = (Object)((Object)WY.RED) + string).equals("00:00")) {
                this.aXY();
            }
            stringBuilder.append(string);
        }
        this.a(list, (Object)((Object)WY.YELLOW) + stringBuilder.toString(), "");
    }

    private void a(List<Pair<String, String>> list, String string, String string2) {
        list.add(Pair.of(string, string2));
    }

    private void ax(List<Pair<String, String>> list) {
        list.add(Pair.of("", ""));
    }

    private void b(List<Pair<String, String>> list, String string, String string2) {
        Object object;
        if (string2.contains(LC.b("Done!", new Object[0]))) {
            this.a(list, "\u00a77- \u00a7r" + string + ":", string2);
            return;
        }
        if (this.progressDisplayType == ProgressDisplayType.PERCENTAGE || this.bRp == null || this.bRp.isEmpty()) {
            this.a(list, "\u00a77- \u00a7r" + string + ":", string2);
            return;
        }
        String string3 = null;
        asw asw2 = asw.getCurrentLocation();
        if (asw2 == null) {
            return;
        }
        if (aoE.aRT().aRR().aOX()) {
            string3 = "TUTORIAL";
        } else if (asw2.isCrystalHollows()) {
            string3 = "CRYSTAL_HOLLOWS";
        } else if (asw2.isGlaciteMineshaftsArea()) {
            string3 = "GLACITE";
        } else if (asw2.isDwarvenMines()) {
            string3 = "DWARVEN_MINES";
        }
        if (string3 == null || !this.bRp.containsKey(string3)) {
            this.a(list, "\u00a77- \u00a7r" + string + ":", string2);
            return;
        }
        string = WY.getTextWithoutFormattingCodes(string.trim());
        Map.Entry<String, Integer> entry = null;
        int n2 = 0;
        for (Map.Entry<String, Integer> entry2 : this.bRp.get(string3).entrySet()) {
            object = entry2.getKey();
            if (n2 == 1 && object.startsWith("Tutorial 1 Mithril") && string.endsWith("Mithril Miner")) {
                entry = entry2;
                break;
            }
            if (n2 == 2 && object.startsWith("Tutorial Titanium") && string.endsWith("Titanium Miner")) {
                entry = entry2;
                break;
            }
            if (n2 == 4 && object.startsWith("Tutorial 2 Mithril") && string.endsWith("Mithril Miner")) {
                entry = entry2;
                break;
            }
            if (object.startsWith("{area}") && h.hT(string) && (object.endsWith("Mithril") && string.endsWith("Mithril") || object.endsWith("Titanium") && string.endsWith("Titanium"))) {
                entry = entry2;
                break;
            }
            if (object.startsWith("{type}") && h.hU(string) && (object.endsWith("Gemstone Collector") && string.endsWith("Gemstone Collector") || object.endsWith("Crystal Hunter") && string.endsWith("Crystal Hunter") || object.endsWith("Collector") && string.endsWith("Collector"))) {
                entry = entry2;
                break;
            }
            if (!object.equalsIgnoreCase(string)) continue;
            entry = entry2;
            break;
        }
        if (entry == null) {
            this.a(list, "\u00a77- \u00a7r" + string + ":", string2);
            return;
        }
        double d2 = Double.parseDouble(WY.getTextWithoutFormattingCodes(string2).replace("%", "")) / 100.0;
        object = (d2 = XG.E(d2, 0.0, 1.0)) >= 0.9 ? WY.DARK_GREEN : (d2 >= 0.75 ? WY.GREEN : (d2 >= 0.5 ? WY.GOLD : (d2 > 0.0 ? WY.YELLOW : WY.RED)));
        this.a(list, "\u00a77- \u00a7r" + string + ":", object + "" + Math.round(d2 * (double)entry.getValue().intValue()) + "/" + entry.getValue());
    }

    private Pair<String, Vg> aXS() {
        if (this.showDrill.isFalse()) {
            return null;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return null;
        }
        Vi vi2 = uP2.YF();
        Vg vg2 = vi2.abm();
        if (!vg2.isEmpty()) {
            VN vN2 = vg2.aaN();
            if (vN2 == null) {
                return null;
            }
            VN vN3 = vN2.en("display");
            if (vN3 == null) {
                return null;
            }
            VO vO2 = vN3.n("Lore", 8);
            if (vO2 == null) {
                return null;
            }
            for (int i2 = 0; i2 < vO2.adA(); ++i2) {
                String string;
                if (db.getInstance().fr().is1_14AndUp()) {
                    Xl xl2 = db.jd.dW(vO2.cZ(i2));
                    if (xl2 == null) continue;
                    string = WY.getTextWithoutFormattingCodes(xl2.ajq());
                } else {
                    string = WY.getTextWithoutFormattingCodes(vO2.cZ(i2));
                }
                if (!string.contains("Fuel: ")) continue;
                return Pair.of(string, vg2);
            }
        }
        return null;
    }

    public void jI(String string) {
        Matcher matcher = h.bAa.matcher(string);
        Matcher matcher2 = h.bAb.matcher(string);
        if (matcher.matches()) {
            String string2 = matcher.group("name").toLowerCase(Locale.ROOT);
            this.bNd = string2 = WY.getLastColors(string2) + DwarvenMinesScoreboard.jJ(WY.getTextWithoutFormattingCodes(string2));
            this.bRw = WY.getTextWithoutFormattingCodes(matcher.group("time"));
            this.bRx = System.currentTimeMillis();
        } else if (matcher2.matches()) {
            String string3 = matcher2.group("name").toLowerCase(Locale.ROOT);
            this.bNd = string3 = WY.getLastColors(string3) + DwarvenMinesScoreboard.jJ(WY.getTextWithoutFormattingCodes(string3));
            String string4 = matcher2.group("location").toLowerCase(Locale.ROOT);
            this.bRv = string4 = WY.getLastColors(string4) + DwarvenMinesScoreboard.jJ(WY.getTextWithoutFormattingCodes(string4));
            this.bRw = WY.getTextWithoutFormattingCodes(matcher2.group("time"));
            this.bRx = System.currentTimeMillis();
        } else if (this.bRx + 5000L <= System.currentTimeMillis()) {
            this.aXY();
        }
    }

    public void aXT() {
        t.c(bRl, a2 -> {
            if (!a2.isSuccess()) {
                this.aXU();
                return;
            }
            this.bRp = (Map)db.iQ.fromJson(a2.getContent(), new i(this).getType());
        });
    }

    private void aXU() {
        InputStream inputStream = x.getResourceAsStream(bRm);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = x.j(inputStream);){
                this.bRp = (Map)db.iQ.fromJson((Reader)bufferedReader, new j(this).getType());
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the mining commissions data file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the mining commissions data file!");
        }
    }

    public MutableBoolean aXV() {
        return this.showDwarvenMinesScoreboard;
    }

    public DrillDisplayMode aXW() {
        return this.drillDisplayMode;
    }

    public void b(DrillDisplayMode drillDisplayMode) {
        this.drillDisplayMode = drillDisplayMode;
    }

    public ProgressDisplayType aXX() {
        return this.progressDisplayType;
    }

    public void b(ProgressDisplayType progressDisplayType) {
        this.progressDisplayType = progressDisplayType;
    }

    public void ay(List<String> list) {
        this.bRt = list;
    }

    public void aXY() {
        this.bNd = null;
        this.bRv = null;
        this.bRw = null;
    }

    public static String jJ(String string) {
        char[] cArray = new char[string.length()];
        char c2 = ' ';
        boolean bl2 = false;
        int n2 = 0;
        for (char c3 : string.toCharArray()) {
            if (c3 == ' ' || c3 == '_' || c3 == '-') {
                bl2 = c3 == '-';
                c3 = ' ';
            } else if (Character.isLetter(c3)) {
                if (c2 == ' ') {
                    c3 = Character.toUpperCase(c3);
                } else if (!bl2) {
                    c3 = Character.toLowerCase(c3);
                }
            }
            c2 = c3;
            cArray[n2] = c3;
            ++n2;
        }
        return new String(cArray);
    }

    public static enum a {
        COMMISSIONS(LC.cW("Commissions"), (Predicate<DwarvenMinesScoreboard>)((Predicate)dwarvenMinesScoreboard -> dwarvenMinesScoreboard.showCommissions.isTrue() && !((DwarvenMinesScoreboard)dwarvenMinesScoreboard).bRt.isEmpty())),
        DRILL(LC.cW("Drill"), (Predicate<DwarvenMinesScoreboard>)((Predicate)dwarvenMinesScoreboard -> dwarvenMinesScoreboard.showDrill.isTrue() && ((DwarvenMinesScoreboard)dwarvenMinesScoreboard).drillDisplayMode != DrillDisplayMode.MOVEABLE_BAR)),
        POWDERS(LC.cW("Powders"), (Predicate<DwarvenMinesScoreboard>)((Predicate)dwarvenMinesScoreboard -> dwarvenMinesScoreboard.showPowders.isTrue())),
        FORGES(LC.cW("Forges"), (Predicate<DwarvenMinesScoreboard>)((Predicate)dwarvenMinesScoreboard -> dwarvenMinesScoreboard.showForges.isTrue())),
        EVENT(LC.cW("Active Event"), (Predicate<DwarvenMinesScoreboard>)((Predicate)dwarvenMinesScoreboard -> dwarvenMinesScoreboard.showEvent.isTrue() && (((DwarvenMinesScoreboard)dwarvenMinesScoreboard).bNd != null || db.getInstance().fD().isOpen())));

        private final String name;
        private final Predicate<DwarvenMinesScoreboard> displayPredicate;

        private a(String string2, Predicate<DwarvenMinesScoreboard> predicate) {
            this.name = string2;
            this.displayPredicate = predicate;
        }

        public String getName() {
            return LC.translate(this.name, new Object[0]);
        }

        public boolean canDisplay(DwarvenMinesScoreboard dwarvenMinesScoreboard) {
            return this.displayPredicate.apply((Object)dwarvenMinesScoreboard);
        }
    }

    @aBP
    public static enum ProgressDisplayType {
        PROGRESS_AND_TOTAL(LC.cW("Number")),
        PERCENTAGE(LC.cW("Percentage"));

        private final String name;

        private ProgressDisplayType(String string2) {
            this.name = string2;
        }

        public String getName() {
            return LC.translate(this.name, new Object[0]);
        }
    }

    @aBP
    public static enum DrillDisplayMode {
        PROGRESS_BAR(LC.cW("Progress Bar")),
        NUMBERS(LC.cW("Numbers")),
        MOVEABLE_BAR(LC.cW("Moveable Bar"));

        private final String name;

        private DrillDisplayMode(String string2) {
            this.name = string2;
        }

        public String getName() {
            return LC.translate(this.name, new Object[0]);
        }
    }
}

