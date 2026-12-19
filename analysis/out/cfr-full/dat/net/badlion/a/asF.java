/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.Vi;
import net.badlion.a.WY;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.akB;
import net.badlion.a.akG;
import net.badlion.a.anm;
import net.badlion.a.aoE;
import net.badlion.a.aoz;
import net.badlion.a.asd;
import net.badlion.a.asg;
import net.badlion.a.ast;
import net.badlion.a.asw;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fa;
import net.badlion.a.fn;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.FishingData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.bU;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class asf
extends ait {
    private static final aCN bIq = new aCN(-1);
    private final transient bU bRo = new bU(50);
    private final transient auh bFM = new auh(this);
    private transient int bGI = 0;
    private transient int bGG;
    private transient int bGH;
    private transient boolean bWb = false;
    private transient double bWc = 0.0;
    private final transient cx bLI = new asg(this);
    @aBP
    private final MutableBoolean showStatsDisplay = new MutableBoolean(false);
    @aBP
    private final MutableBoolean autoDetectArea = new MutableBoolean(true);
    @aBP
    private a currentDisplayOption = a.FLOOR_I;
    @aBP
    private final MutableBoolean currentSessionOnly = new MutableBoolean(false);
    @aBP
    private final MutableBoolean splitDisplay = new MutableBoolean(true);

    public asf() {
        super("Skyblock Stats Display", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.5f, 0.5f, 640.0f, 360.0f, 1920, 1080));
    }

    @Override
    public boolean isEnabled() {
        return this.getActiveModProfile().getSkyblockAddons().isEnabled() && this.showStatsDisplay.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        this.showStatsDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Enable Stats Showcase", new Object[0]);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLICK_MOUSE);
        this.registerEvent(net.badlion.clientcommon.event.a.ITEM_TOOLTIP_RENDER);
    }

    private void bak() {
        this.defaultBox.setSize(this.bGG, this.bGH);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fa || event instanceof fn && asw.isInDungeon()) {
            if (db.minecraft.UP() == null) {
                return;
            }
            Va va2 = db.minecraft.UP().Zb();
            if (!(va2 instanceof UZ) || ((UZ)va2).ZR() < 31) {
                if (this.bWb) {
                    this.bWb = false;
                    this.bWc = 0.0;
                }
                return;
            }
            if (event instanceof fn) {
                fn fn2 = (fn)event;
                Vg vg2 = va2.cJ(fn2.kX());
                if (!vg2.isEmpty() && vg2.aaM() && vg2.aaN().ej("display") && vg2.getDisplayName().equals("\u00a7aOpen Reward Chest")) {
                    VN vN2 = vg2.aaN().en("display");
                    if (vN2.ej("Lore")) {
                        VO vO2 = vN2.n("Lore", 8);
                        for (int i2 = 0; i2 < vO2.adA(); ++i2) {
                            String string = vO2.cZ(i2);
                            if (string.contains("FREE")) {
                                this.bWb = false;
                                this.bWc = 0.0;
                                return;
                            }
                            if (!string.contains(" Coins")) continue;
                            double d2 = Double.parseDouble(WY.getTextWithoutFormattingCodes(string.substring(0, string.indexOf(" ")).replace(",", "")));
                            this.bWb = true;
                            this.bWc = d2;
                            break;
                        }
                    }
                } else {
                    this.bWb = false;
                    this.bWc = 0.0;
                }
            } else if (this.bWb && this.bWc > 0.0) {
                ais.bhD.I(this.bWc);
                akG.a a2 = asf.aRT().aRO().a(ais.bhD.aJe());
                a2.I(a2.aJr() + this.bWc);
                ais.bhq.save();
                if (asf.bas()) {
                    akG.a a3 = asf.aRT().fJ(true).a(ais.bhD.aJe());
                    a3.I(a3.aJr() + this.bWc);
                }
            }
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl2) {
        a a2;
        if (ais.bhA.getProfileName() == null) {
            return;
        }
        if (this.graphicModeSettings.jp().isFalse()) {
            this.graphicModeSettings.jp().setValue(true);
        }
        boolean bl3 = (a2 = this.bal()) != null && a2.name().startsWith("FLOOR");
        boolean bl4 = false;
        List<Pair<String, String>> list = this.QG();
        if (list == null) {
            return;
        }
        int n2 = 0;
        if (bl3) {
            bl4 = true;
        }
        if (!bl3 && list.size() >= 15) {
            n2 = list.size() / 2;
            bl4 = true;
        }
        int n3 = 3;
        int n4 = 3;
        int n5 = 0;
        int n6 = 0;
        this.bn(this.bGG, this.bGH);
        boolean bl5 = false;
        double d2 = 0.0;
        double d3 = 0.0;
        double d4 = 0.0;
        double d5 = 0.0;
        for (Pair<String, String> pair : list) {
            String string = pair.getA();
            String string2 = pair.getB();
            boolean bl6 = false;
            if (this.getActiveModProfile().getSkyblockAddons().aDa().bai().isTrue()) {
                boolean bl7 = bl6 = string.contains(LC.b("Dungeon Stats", new Object[0])) || string.contains(LC.b("Your Dungeon Stats", new Object[0]));
            }
            if (this.splitDisplay.isTrue() && bl4 && (!bl3 && n6 == n2 || bl3 && bl6)) {
                n4 = (int)((double)n4 + (d2 + d4 + 5.0));
                n3 = 3;
                bl5 = true;
            }
            double d6 = this.a(this.bRo.iC(this.bGI++), (float)n4, (float)n3, string, bIq);
            if (!bl5) {
                if (d6 > d2) {
                    d2 = d6;
                }
            } else if (d6 > d3) {
                d3 = d6;
            }
            if (!string2.isEmpty()) {
                double d7 = bl5 ? d3 : d2;
                double d8 = this.a(this.bRo.iC(this.bGI++), (float)((double)n4 + d7), (float)n3, string2, bIq);
                if (!bl5) {
                    if (d8 > d4) {
                        d4 = d8;
                    }
                } else if (d8 > d5) {
                    d5 = d8;
                }
            }
            if ((n3 += 10) > n5) {
                n5 = n3;
            }
            ++n6;
        }
        double d9 = d2 + d3 + d4 + d5 + 15.0;
        int n7 = n5 * 2 + 10;
        int n8 = (int)(d9 * 2.0);
        if (this.graphicModeSettings.jg().isEnabled()) {
            this.bFM.c(0.0f, 0.0f, n8, n7, this.graphicModeSettings.jg());
        }
        this.aDZ();
        if (this.bGG == 0 && this.bGH == 0) {
            this.bGG = n8;
            this.bGH = n7;
            this.bLI.update("init");
        } else if (n8 != this.bGG || n7 != this.bGH) {
            this.bGG = n8;
            this.bGH = n7;
            this.bLI.update(null);
        }
        this.bGI = 0;
    }

    public a bal() {
        a a2 = this.autoDetectArea.isTrue() ? this.bam() : this.bap();
        return a2;
    }

    private List<Pair<String, String>> QG() {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<Pair<String, String>>();
        a a2 = this.bal();
        if (a2 == null) {
            return null;
        }
        boolean bl2 = this.currentSessionOnly.booleanValue();
        if (a2.name().startsWith("FLOOR")) {
            akB akB2;
            akG akG2 = asf.aRT().fJ(bl2);
            boolean bl3 = false;
            if (ais.bhD.aJe() != null) {
                bl3 = true;
                akB2 = this.autoDetectArea.isTrue() ? ais.bhD.aJe() : this.a(a2);
            } else {
                akB2 = this.a(a2);
            }
            if (akB2 == null) {
                return null;
            }
            akG.a a3 = akG2.a(akB2);
            String string = LC.b("Session", new Object[0]);
            this.a(arrayList, "\u00a7c\u00a7l" + LC.b("{0} Stats", akB2.getNameTranslated()) + (bl2 ? " " + string : ""), "");
            for (ast ast2 : akB2.getDrops()) {
                this.a(arrayList, (Object)((Object)ast2.getRarity().getColorCode()) + ast2.getDisplayName() + ": ", (Object)((Object)ast2.getRarity().getColorCode()) + String.valueOf(a3.a(ast2)));
            }
            long l2 = bl3 ? a3.aJM() + ais.bhD.aJl() : a3.aJM();
            this.a(arrayList, (Object)((Object)WY.AQUA) + LC.b("Time Spent", new Object[0]) + ": ", "\u00a7b" + asf.formatTime(l2));
            this.a(arrayList, (Object)((Object)WY.AQUA) + LC.b("Coins Spent", new Object[0]) + ": ", "\u00a7b" + C.format(a3.aJr()));
            asd asd2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDa();
            if (asd2.baj().isFalse() && asd2.bai().isTrue()) {
                arrayList.addAll(db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDa().gc(db.getInstance().fD().isOpen()));
            }
        } else if (a2 == a.MYTHOLOGICAL) {
            anm anm2 = asf.aRT().fL(bl2);
            this.a(arrayList, (Object)((Object)WY.RED) + "\u00a7l" + LC.b("Mythological Stats", new Object[0]) + (bl2 ? " " + LC.b("Session", new Object[0]) : ""), "");
            this.a(arrayList, (Object)((Object)WY.GOLD) + LC.b("Coins Obtained", new Object[0]) + ": ", "\u00a76" + C.format(anm2.aPA()));
            this.a(arrayList, (Object)((Object)WY.GOLD) + "Crown of Greeds: ", "\u00a76" + anm2.aPC());
            this.a(arrayList, (Object)((Object)WY.AQUA) + "Washed Up Souvenirs: ", "\u00a7b" + anm2.aPE());
            this.a(arrayList, "Griffin Feathers: ", "\u00a7f" + anm2.aPB());
            this.a(arrayList, (Object)((Object)WY.RED) + "Minotaurs: ", "\u00a7c" + anm2.aPH());
            this.a(arrayList, (Object)((Object)WY.RED) + "Minos Hunters: ", "\u00a7c" + anm2.aPF());
            this.a(arrayList, (Object)((Object)WY.RED) + "Minos Champions: ", "\u00a7c" + anm2.aPI());
            this.a(arrayList, (Object)((Object)WY.GOLD) + "Minos Inquisitors: ", "\u00a76" + anm2.aPJ());
            this.a(arrayList, (Object)((Object)WY.GRAY) + "Siamese Lynxes: ", "\u00a77" + anm2.aPG());
            this.a(arrayList, (Object)((Object)WY.DARK_GREEN) + "Gaia Constructs: ", "\u00a72" + anm2.aPD());
        } else if (a2.name().startsWith("FISHING")) {
            FishingData.Event event;
            FishingData fishingData = asf.aRT().fK(bl2);
            if (this.autoDetectArea.isTrue()) {
                event = a2 == a.FISHING_CRIMSON_ISLE ? FishingData.Event.CRIMSON_ISLE : ais.bhK.aOg();
                if (!ais.bhK.aOe()) {
                    return null;
                }
            } else {
                FishingData.Event event2 = this.currentDisplayOption == a.FISHING_WINTER ? FishingData.Event.WINTER : (this.currentDisplayOption == a.FISHING_FESTIVAL ? FishingData.Event.FESTIVAL : (this.currentDisplayOption == a.FISHING_SPOOKY ? FishingData.Event.SPOOKY : (this.currentDisplayOption == a.FISHING_CRIMSON_ISLE ? FishingData.Event.CRIMSON_ISLE : (this.currentDisplayOption == a.CRYSTAL_HOLLOWS ? FishingData.Event.CRYSTAL_HOLLOWS : (event = this.currentDisplayOption == a.FISHING_OASIS ? FishingData.Event.OASIS : FishingData.Event.NORMAL)))));
            }
            if (event == null) {
                return null;
            }
            FishingData.a a4 = fishingData.a(event);
            this.a(arrayList, (Object)((Object)event.getColor()) + "\u00a7l" + LC.b("{0} Fishing", event.getName()) + (bl2 ? " " + LC.b("Session", new Object[0]) : ""), "");
            this.a(arrayList, (Object)((Object)WY.GREEN) + LC.b("Creatures Caught", new Object[0]) + ": ", "\u00a7a" + a4.aNW());
            this.a(arrayList, (Object)((Object)WY.GOLD) + LC.b("Good Catches", new Object[0]) + ": ", "\u00a76" + a4.aNY());
            this.a(arrayList, (Object)((Object)WY.DARK_PURPLE) + LC.b("Great Catches", new Object[0]) + ": ", "\u00a75" + a4.aNZ());
            Object object = event.getSeaCreatures().iterator();
            while (object.hasNext()) {
                aoz aoz2 = object.next();
                this.a(arrayList, (Object)((Object)aoz2.getRarity().getColorCode()) + aoz2.getName() + ": ", (Object)((Object)aoz2.getRarity().getColorCode()) + String.valueOf(a4.a(aoz2)));
            }
            Object object2 = event == FishingData.Event.WINTER ? "Yeti" : (event == FishingData.Event.NORMAL ? "Emperor" : (object = event == FishingData.Event.CRIMSON_ISLE ? "Jawbus" : null));
            if (object != null) {
                this.a(arrayList, (Object)((Object)WY.GRAY) + "Last " + (String)object + ": ", (Object)((Object)WY.GRAY) + (a4.aOa() <= 0L ? "None" : asf.formatTime(System.currentTimeMillis() - a4.aOa()) + " ago"));
                this.a(arrayList, (Object)((Object)WY.GRAY) + "Sea Cr. Since " + (String)object + ": ", (Object)((Object)WY.GRAY) + String.valueOf(a4.aOb()));
            }
        } else if (a2 == a.THE_MIST) {
            DwarvenMinesData dwarvenMinesData = asf.aRT().fM(bl2);
            this.a(arrayList, (Object)((Object)WY.GRAY) + "\u00a7l" + LC.b("The Mist", new Object[0]) + (bl2 ? " " + LC.b("Session", new Object[0]) : ""), "");
            this.a(arrayList, (Object)((Object)WY.GOLD) + "Bags of Coins: ", (Object)((Object)WY.GOLD) + String.valueOf(dwarvenMinesData.aOO()));
            this.a(arrayList, (Object)((Object)WY.BLUE) + "Voltas: ", (Object)((Object)WY.BLUE) + String.valueOf(dwarvenMinesData.aOK()));
            this.a(arrayList, (Object)((Object)WY.BLUE) + "Sorrows: ", (Object)((Object)WY.BLUE) + String.valueOf(dwarvenMinesData.aOL()));
            this.a(arrayList, (Object)((Object)WY.GOLD) + "Plasmas: ", (Object)((Object)WY.GOLD) + String.valueOf(dwarvenMinesData.aOM()));
            this.a(arrayList, (Object)((Object)WY.LIGHT_PURPLE) + "Ghostly Boots: ", (Object)((Object)WY.LIGHT_PURPLE) + String.valueOf(dwarvenMinesData.aON()));
        } else if (a2 == a.CRYSTAL_HOLLOWS) {
            DwarvenMinesData dwarvenMinesData = asf.aRT().fM(bl2);
            this.a(arrayList, (Object)((Object)WY.GOLD) + "\u00a7l" + LC.b("Crystal Hollows", new Object[0]) + (bl2 ? " " + LC.b("Session", new Object[0]) : ""), "");
            int n2 = 0;
            for (ast ast3 : DwarvenMinesData.CRYSTAL_HOLLOW_GEMSTONES) {
                n2 += dwarvenMinesData.a(ast3);
            }
            this.a(arrayList, (Object)((Object)WY.DARK_GREEN) + "Rough Gemstones: ", (Object)((Object)WY.DARK_GREEN) + String.valueOf(n2));
            this.a(arrayList, (Object)((Object)WY.GREEN) + "Gemstone Powder: ", (Object)((Object)WY.GREEN) + String.valueOf(dwarvenMinesData.aOS()));
            this.a(arrayList, (Object)((Object)WY.YELLOW) + "Mithril Powder: ", (Object)((Object)WY.YELLOW) + String.valueOf(dwarvenMinesData.aOT()));
        }
        return arrayList;
    }

    private void a(List<Pair<String, String>> list, String string, String string2) {
        list.add(Pair.of(string, string2));
    }

    @Override
    public void reset() {
        this.showStatsDisplay.setValue(false);
        this.autoDetectArea.setValue(true);
        this.currentDisplayOption = a.FLOOR_I;
        this.currentSessionOnly.setValue(false);
        this.splitDisplay.setValue(true);
        super.reset();
        this.graphicModeSettings.jh().setEnabled(false);
        this.graphicModeSettings.jg().setEnabled(false);
    }

    public a bam() {
        if (!asw.isOnSkyblock()) {
            return null;
        }
        if (asw.isInDungeon()) {
            return this.c(ais.bhD.aJe());
        }
        asw asw2 = asw.getCurrentLocation();
        FishingData.Event event = ais.bhK.aOg();
        if (event != null && ais.bhK.aOe()) {
            return event == FishingData.Event.WINTER ? a.FISHING_WINTER : (event == FishingData.Event.CRIMSON_ISLE ? a.FISHING_CRIMSON_ISLE : (event == FishingData.Event.CRYSTAL_HOLLOWS ? a.FISHING_CRYSTAL_HOLLOWS : (event == FishingData.Event.OASIS ? a.FISHING_OASIS : (event == FishingData.Event.FESTIVAL ? a.FISHING_FESTIVAL : (event == FishingData.Event.SPOOKY ? a.FISHING_SPOOKY : (event == FishingData.Event.NORMAL ? a.FISHING : null))))));
        }
        if (asw2 == asw.THE_MIST) {
            return a.THE_MIST;
        }
        if (asw2 != null && asw2.isCrystalHollows()) {
            return a.CRYSTAL_HOLLOWS;
        }
        if (asw2 != null && asw2.isInNether()) {
            return a.FISHING_CRIMSON_ISLE;
        }
        Vi vi2 = db.minecraft.UP().YF();
        for (int i2 = 0; i2 < 8; ++i2) {
            String string;
            Vg vg2 = vi2.getContents().get(i2);
            if (vg2.isEmpty() || !(string = WY.getTextWithoutFormattingCodes(vg2.getDisplayName())).equalsIgnoreCase("Ancestral Spade")) continue;
            return a.MYTHOLOGICAL;
        }
        return null;
    }

    public a c(akB akB2) {
        return akB2 == akB.FLOOR_0 ? a.FLOOR_0 : (akB2 == akB.FLOOR_I ? a.FLOOR_I : (akB2 == akB.FLOOR_II ? a.FLOOR_II : (akB2 == akB.FLOOR_III ? a.FLOOR_III : (akB2 == akB.FLOOR_IV ? a.FLOOR_IV : (akB2 == akB.FLOOR_V ? a.FLOOR_V : (akB2 == akB.FLOOR_VI ? a.FLOOR_VI : (akB2 == akB.FLOOR_VII ? a.FLOOR_VII : null)))))));
    }

    public akB a(a a2) {
        return a2 == a.FLOOR_0 ? akB.FLOOR_0 : (a2 == a.FLOOR_I ? akB.FLOOR_I : (a2 == a.FLOOR_II ? akB.FLOOR_II : (a2 == a.FLOOR_III ? akB.FLOOR_III : (a2 == a.FLOOR_IV ? akB.FLOOR_IV : (a2 == a.FLOOR_V ? akB.FLOOR_V : (a2 == a.FLOOR_VI ? akB.FLOOR_VI : (a2 == a.FLOOR_VII ? akB.FLOOR_VII : null)))))));
    }

    public static String formatTime(long l2) {
        String string;
        if (l2 <= 0L) {
            return LC.b("None", new Object[0]);
        }
        long l3 = l2 / 1000L % 60L;
        long l4 = l2 / 60000L % 60L;
        long l5 = l2 / 3600000L % 24L;
        long l6 = l2 / 86400000L;
        StringBuilder stringBuilder = new StringBuilder();
        if (l6 > 0L) {
            stringBuilder.append(l6).append("d");
        }
        if (l5 > 0L) {
            stringBuilder.append(l5).append("h");
        }
        if (l6 == 0L && l4 > 0L) {
            stringBuilder.append(l4).append("m");
        }
        if (l6 == 0L && l3 > 0L) {
            stringBuilder.append(l3).append("s");
        }
        if ((string = stringBuilder.toString()).isEmpty()) {
            return LC.b("Now", new Object[0]);
        }
        return string;
    }

    public MutableBoolean ban() {
        return this.showStatsDisplay;
    }

    public MutableBoolean bao() {
        return this.autoDetectArea;
    }

    public a bap() {
        return this.currentDisplayOption;
    }

    public void b(a a2) {
        this.currentDisplayOption = a2;
    }

    public MutableBoolean baq() {
        return this.currentSessionOnly;
    }

    public MutableBoolean bar() {
        return this.splitDisplay;
    }

    public static aoE aRT() {
        return ais.bhq.aFe().aFf().ir(ais.bhA.getProfileName());
    }

    public static boolean bas() {
        return db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCY().baq().isTrue();
    }

    static /* synthetic */ void a(asf asf2) {
        asf2.bak();
    }

    public static enum a {
        FISHING("Fishing"),
        FISHING_WINTER("Fishing (Winter)"),
        FISHING_FESTIVAL("Fishing (Festival)"),
        FISHING_SPOOKY("Fishing (Spooky)"),
        FISHING_CRIMSON_ISLE("Fishing (Crimson Isle)"),
        FISHING_CRYSTAL_HOLLOWS("Fishing (Crystal Hollows)"),
        FISHING_OASIS("Fishing (Oasis)"),
        MYTHOLOGICAL("Mythological"),
        FLOOR_0("Dungeon Floor Entrance"),
        FLOOR_I("Dungeon Floor I"),
        FLOOR_II("Dungeon Floor II"),
        FLOOR_III("Dungeon Floor III"),
        FLOOR_IV("Dungeon Floor IV"),
        FLOOR_V("Dungeon Floor V"),
        FLOOR_VI("Dungeon Floor VI"),
        FLOOR_VII("Dungeon Floor VII"),
        THE_MIST("The Mist"),
        CRYSTAL_HOLLOWS("Crystal Hollows");

        private final String niceName;

        private a(String string2) {
            this.niceName = string2;
        }

        public String getNiceName() {
            return this.niceName;
        }
    }
}

