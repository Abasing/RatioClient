/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import net.badlion.a.FC;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yl;
import net.badlion.a.Yq;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.atF;
import net.badlion.a.atG;
import net.badlion.a.atH;
import net.badlion.a.atI;
import net.badlion.a.atJ;
import net.badlion.a.atK;
import net.badlion.a.atL;
import net.badlion.a.atM;
import net.badlion.a.atN;
import net.badlion.a.atO;
import net.badlion.a.aui;
import net.badlion.a.auj;
import net.badlion.a.dO;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.gy;
import net.badlion.a.h;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.aO;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.az;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class atE
extends aO<atO> {
    @aBP
    private a armorMode = a.BOTH;
    @aBP
    private aui armorOrientation = aui.VERTICAL;
    @aBP
    private auj durabilityTextPosition = auj.RIGHT;
    @aBP
    private aCN colorItemName = new aCN(-1);
    @aBP
    private aCN colorSixtyPercent = new aCN(-1);
    @aBP
    private aCN colorFortyPercent = new aCN(-256);
    @aBP
    private aCN colorTenPercent = new aCN(-52480);
    @aBP
    private aCN colorZeroPercent = new aCN(-65536);
    @aBP
    @aBX(bpW="3.8")
    private aCN vanillaBgColor = new aCN(-16777216);
    @aBP
    private final az fancyFont = new az(false);
    @aBP
    private final az hideDurabilityForUnbreakables = new az(false);
    @aBP
    private final az showMaxDurability = new az(false);
    @aBP
    private final az showPercentage = new az(false);
    @aBP
    private final az handPiece = new az(false);
    @aBP
    private final az bootPiece = new az(false);
    @aBP
    private final az leggingPiece = new az(false);
    @aBP
    private final az chestPiece = new az(false);
    @aBP
    private final az helmetPiece = new az(false);
    @aBP
    private final az offHandPiece = new az(false);
    @aBX(bpW="3.6")
    @aBP
    private final az vanillaBackground = new az(false);
    @aBP
    private final MutableBoolean showItemName = new MutableBoolean(false);
    @aBP
    private final MutableBoolean showTotalInInv = new MutableBoolean(false);
    @aBP
    private dO graphicModeSettings = new dO().B(false);
    private final transient aO.a<atO> cfn = new atF(this);

    public atE() {
        super(LC.cW("Armor Status"), LC.cW("Display your armor durability"), false, Yv.POPULAR, Yv.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991339-Armor-Status-Mod");
        this.iconDimension = new aU(104, 88);
        this.names.addAll(Arrays.asList("Armour Status", "Equipment"));
        this.forceAddMod = true;
    }

    @Override
    public LinkedList<atO> getDefaultChildren() {
        LinkedList<atO> linkedList = new LinkedList<atO>();
        linkedList.add(new atO(b.HAND));
        linkedList.add(new atO(b.FEET));
        linkedList.add(new atO(b.LEGGINGS));
        linkedList.add(new atO(b.CHEST));
        linkedList.add(new atO(b.HELMET));
        linkedList.add(new atO(b.OFFHAND));
        return linkedList;
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        if (this.childMods.size() != 6) {
            Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
            List<Yq> list = yl2.getAllMods();
            if (this.locked.booleanValue()) {
                yl2.unregisterBox(this.box);
            }
            for (bF bF2 : this.childMods) {
                yl2.unregisterBox(bF2.mz());
                list.remove(bF2);
            }
            this.registeredChildren = false;
            this.childMods = null;
            this.registerChildren();
            db.jZ = db.jZ + "AM: C<6, C=" + this.childMods.size();
        }
        if (this.handPiece == null) {
            db.jZ = db.jZ + "AM: HP = NULL";
        }
        if (this.bootPiece == null) {
            db.jZ = db.jZ + "AM: BP = NULL";
        }
        if (this.leggingPiece == null) {
            db.jZ = db.jZ + "AM: LP = NULL";
        }
        if (this.chestPiece == null) {
            db.jZ = db.jZ + "AM: CP = NULL";
        }
        if (this.helmetPiece == null) {
            db.jZ = db.jZ + "AM: HLP = NULL";
        }
        if (this.offHandPiece == null) {
            db.jZ = db.jZ + "AM: OFH = NULL";
        }
        if (!db.getInstance().fr().is1_12AndUp()) {
            ((atO)this.childMods.get(5)).gu(false);
            this.offHandPiece.Z(false);
        } else {
            ((atO)this.childMods.get(5)).gu(true);
        }
        ((atO)this.childMods.get(0)).a(this.handPiece);
        ((atO)this.childMods.get(1)).a(this.bootPiece);
        ((atO)this.childMods.get(2)).a(this.leggingPiece);
        ((atO)this.childMods.get(3)).a(this.chestPiece);
        ((atO)this.childMods.get(4)).a(this.helmetPiece);
        ((atO)this.childMods.get(5)).a(this.offHandPiece);
        ((atO)this.childMods.get(0)).a(b.HAND);
        ((atO)this.childMods.get(1)).a(b.FEET);
        ((atO)this.childMods.get(2)).a(b.LEGGINGS);
        ((atO)this.childMods.get(3)).a(b.CHEST);
        ((atO)this.childMods.get(4)).a(b.HELMET);
        ((atO)this.childMods.get(5)).a(b.OFFHAND);
        super.init();
        if (this.firstLoaded) {
            this.firstLoaded = false;
            this.reset();
        }
    }

    @Override
    public void reset() {
        this.graphicModeSettings = db.getInstance().getWrapper().getActiveModProfile().getGraphicModeSettings().ju();
        this.graphicModeSettings.jg().setEnabled(false);
        this.vanillaBackground.setValue(false);
        this.armorMode = a.BOTH;
        this.armorOrientation = aui.VERTICAL;
        this.durabilityTextPosition = auj.RIGHT;
        this.fancyFont.setValue(false);
        this.hideDurabilityForUnbreakables.setValue(false);
        this.showMaxDurability.setValue(false);
        this.showPercentage.setValue(false);
        this.handPiece.setFalse();
        this.bootPiece.setFalse();
        this.leggingPiece.setFalse();
        this.chestPiece.setFalse();
        this.helmetPiece.setFalse();
        this.offHandPiece.setFalse();
        if (this.isEnabled()) {
            for (atO atO2 : this.childMods) {
                atO2.setEnabled(true);
            }
        }
        this.colorItemName = new aCN(-1);
        this.colorSixtyPercent = new aCN(-1);
        this.colorFortyPercent = new aCN(-256);
        this.colorTenPercent = new aCN(-52480);
        this.colorZeroPercent = new aCN(-65536);
        this.vanillaBgColor = new aCN(-16777216);
        this.showItemName.setFalse();
        this.showTotalInInv.setFalse();
        super.reset();
        if (!db.getInstance().fr().is1_12AndUp()) {
            ((atO)this.childMods.get(5)).setEnabled(false);
            this.offHandPiece.Z(false);
        } else {
            ((atO)this.childMods.get(5)).gu(true);
        }
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        atG atG2 = new atG(this);
        yO2.a(YJ.GENERAL).a(new Ze<a>(LC.b("Display Mode", new Object[0]), this.armorMode, a.values(), new atK(this)), new Ze<aui>(LC.b("Display Orientation", new Object[0]), this.armorOrientation, aui.values(), new atL(this)), new Ze<auj>(LC.b("Durability Position", new Object[0]), this.durabilityTextPosition, auj.values(), new atM(this)), new Zh(LC.b("Locked Mode", new Object[0]), this.locked, new atH(this)), new Zh(LC.b("Max Durability", new Object[0]), this.showMaxDurability, atG2), new Zh(LC.b("Percentage", new Object[0]), this.showPercentage, new atI(this)), new Zh(LC.b("Item Names", new Object[0]), this.showItemName, new atJ(this)), new Zh(LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo(), mutableBoolean -> {
            for (atO atO2 : this.childMods) {
                atO2.getGraphicModeSettings().jo().setValue(mutableBoolean.booleanValue());
            }
        }));
        yO2.a(YJ.COLOR).a(new Zj(LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).eA(true).aoL(), new Zj(LC.b("Item Name", new Object[0]), this.colorItemName).eA(true), new Zj(LC.b("Durability", new Object[0]), this.colorSixtyPercent).eA(true), new Zj(LC.b("40% Damage", new Object[0]), this.colorFortyPercent).eA(true), new Zj(LC.b("10% Damage", new Object[0]), this.colorTenPercent).eA(true), new Zj(LC.b("0% Damage", new Object[0]), this.colorZeroPercent).eA(true), new Zj(LC.b("Vanilla Background Color", new Object[0]), this.vanillaBgColor).eA(true).aoL());
        FC fC2 = new FC(this, f2, this.childMods, null, null);
        fC2.E(new atN(this));
        yO2.fg(LC.b("Items", new Object[0])).b(LC.b("Customization Options", new Object[0]), fC2);
        yO2.a(YJ.ADVANCED).a(new Zh(LC.b("Show Total Inventory Item Count", new Object[0]), this.showTotalInInv), new Zh(LC.b("Hide durability for unbreakable item", new Object[0]), this.hideDurabilityForUnbreakables, atG2), new Zh(LC.b("Vanilla Background", new Object[0]), this.vanillaBackground), db.eX() ? null : new Zh(LC.b("Badlion Font", new Object[0]), this.getGraphicModeSettings().iG()));
        return yO2.r(this);
    }

    public void bgA() {
        boolean bl2 = this.isLocked() && this.box != null && this.box instanceof h;
        float f2 = 0.0f;
        float f3 = 0.0f;
        if (bl2) {
            f2 = this.box.getX();
            f3 = this.box.getY();
            this.unlock();
        }
        for (atO atO2 : this.childMods) {
            if (!atO2.isEnabled()) continue;
            f f4 = atO2.aDS();
            f f5 = atO2.mz();
            if (f4 == null || f5 == null) continue;
            double d2 = (double)f5.getWidth() / (double)f4.getWidth();
            double d3 = (double)f5.getHeight() / (double)f4.getHeight();
            atO2.bak();
            if (f5 instanceof i) {
                gy.a((i)f5);
                f5 = atO2.mz();
            }
            f5.setSize((int)Math.round((double)f4.getWidth() * d2), (int)Math.round((double)f4.getHeight() * d3));
        }
        if (bl2) {
            this.locked.setValue(true);
            this.bgB();
            this.lock(this.cfn);
            if (this.box != null) {
                db.getInstance().fD().mV().a(this.box, f2, f3);
            }
        }
    }

    public void bgB() {
        if (this.locked.booleanValue()) {
            Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
            if (this.box != null) {
                yl2.unregisterBox(this.box);
                yl2.removeBox(this.box);
            } else {
                for (bF bF2 : this.childMods) {
                    if (!bF2.isEnabled()) continue;
                    if (bF2.mz() instanceof i) {
                        gy.a((i)bF2.mz());
                    }
                    yl2.unregisterBox(bF2.mz());
                    yl2.removeBox(bF2.mz());
                    bF2.g(null);
                }
            }
            h h2 = this.createDefaultBox();
            if (h2 != null) {
                this.box = h2;
                yl2.registerBox(this.box);
            }
        } else if (this.box != null) {
            Yl yl3 = db.getInstance().getWrapper().getActiveModProfile();
            yl3.unregisterBox(this.box);
            yl3.removeBox(this.box);
            for (bF bF3 : this.childMods) {
                f f2 = bF3.mz();
                l l2 = l.fromDisplay(f2.getX(), f2.getY());
                net.badlion.a.b b2 = new net.badlion.a.b(l2, l2.getRelativeX(f2.getX(), f2.getWidth()), l2.getRelativeY(f2.getY(), f2.getHeight()), f2.getWidth(), f2.getHeight(), db.minecraft.UH(), db.minecraft.UI());
                b2.setIdentifier(bF3.getBoxId());
                bF3.g(b2);
                yl3.registerBox(b2);
            }
            this.box = null;
        }
    }

    @Override
    public h createDefaultBox() {
        if (this.isEnabled()) {
            Object object;
            float f2 = 0.0f;
            float f3 = 0.0f;
            ArrayList<bF> arrayList = new ArrayList<bF>();
            for (bF bF2 : this.childMods) {
                if (!bF2.isEnabled()) continue;
                arrayList.add(bF2);
                f2 = bF2.aDS().getWidth() * 3.0f;
                f3 = bF2.aDS().getHeight() * 3.0f;
            }
            ArrayList arrayList2 = new ArrayList();
            float f4 = 1.0f / (float)arrayList.size();
            float f5 = 0.0f;
            boolean bl2 = this.armorOrientation == aui.VERTICAL;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (listIterator.hasPrevious()) {
                object = (bF)listIterator.previous();
                i i2 = new i(bl2 ? 0.0f : f5, bl2 ? f5 : 0.0f, bl2 ? 1.0f : f4, bl2 ? f4 : 1.0f);
                i2.setIdentifier(((bF)object).getBoxId());
                arrayList2.add(i2);
                ((bF)object).g(i2);
                f5 += f4;
            }
            object = new h(arrayList2, l.MIDDLE_LEFT, 0.0f, 0.6333333f, bl2 ? f2 : f2 * (float)arrayList.size(), bl2 ? f3 * (float)arrayList.size() : f3, 1920, 1080);
            ((net.badlion.a.b)object).setIdentifier(this.getBoxId());
            ((h)object).setEditable(false);
            return object;
        }
        return null;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.colorItemName.awq();
            this.graphicModeSettings.jg().awq();
            this.colorSixtyPercent.awq();
            this.colorFortyPercent.awq();
            this.colorTenPercent.awq();
            this.colorZeroPercent.awq();
            if (this.showItemName.isTrue() && this.graphicModeSettings.jg().isEnabled()) {
                this.graphicModeSettings.jg().setEnabled(false);
            }
        }
        super.onEvent(event);
    }

    public aCN Ic() {
        return this.graphicModeSettings.jg();
    }

    public az bgC() {
        return this.hideDurabilityForUnbreakables;
    }

    public MutableBoolean bgD() {
        return this.showItemName;
    }

    public MutableBoolean bgE() {
        return this.showTotalInInv;
    }

    public a bgF() {
        return this.armorMode;
    }

    public aui bgG() {
        return this.armorOrientation;
    }

    public auj bgH() {
        return this.durabilityTextPosition;
    }

    public MutableBoolean bgI() {
        return this.showMaxDurability;
    }

    public MutableBoolean bgJ() {
        return this.showPercentage;
    }

    public aCN bgK() {
        return this.colorZeroPercent;
    }

    public aCN bgL() {
        return this.colorTenPercent;
    }

    public aCN bgM() {
        return this.colorFortyPercent;
    }

    public aCN bgN() {
        return this.colorSixtyPercent;
    }

    public aCN bgO() {
        return this.colorItemName;
    }

    public dO getGraphicModeSettings() {
        return this.graphicModeSettings;
    }

    public az bgP() {
        return this.vanillaBackground;
    }

    public aCN bgQ() {
        return this.vanillaBgColor;
    }

    public boolean bgR() {
        return (this.durabilityTextPosition == auj.LEFT || this.durabilityTextPosition == auj.RIGHT) && this.armorMode != a.BAR;
    }

    static /* synthetic */ LinkedList a(atE atE2) {
        return atE2.childMods;
    }

    static /* synthetic */ a a(atE atE2, a a2) {
        atE2.armorMode = a2;
        return atE2.armorMode;
    }

    static /* synthetic */ aui a(atE atE2, aui aui2) {
        atE2.armorOrientation = aui2;
        return atE2.armorOrientation;
    }

    static /* synthetic */ auj a(atE atE2, auj auj2) {
        atE2.durabilityTextPosition = auj2;
        return atE2.durabilityTextPosition;
    }

    static /* synthetic */ dO b(atE atE2) {
        return atE2.graphicModeSettings;
    }

    public static enum b {
        HAND("Main Hand"),
        FEET("Boots"),
        LEGGINGS("Leggings"),
        CHEST("Chestplate"),
        HELMET("Helmet"),
        OFFHAND("Offhand");

        private final String fancyName;

        private b(String string2) {
            this.fancyName = string2;
        }

        public String getFancyName() {
            return this.fancyName;
        }
    }

    public static enum a {
        DURABILITY(LC.cW("Durability")),
        BAR(LC.cW("Bar")),
        BOTH(LC.cW("Both"));

        private final String niceName;

        private a(String string2) {
            this.niceName = string2;
        }

        public String toString() {
            return LC.translate(this.niceName, new Object[0]);
        }
    }
}

