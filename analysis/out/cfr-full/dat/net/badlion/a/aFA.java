/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Map;
import java.util.UUID;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zp;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aKv;
import net.badlion.a.afb;
import net.badlion.a.afc;
import net.badlion.a.afd;
import net.badlion.a.afe;
import net.badlion.a.aff;
import net.badlion.a.afg;
import net.badlion.a.afh;
import net.badlion.a.afn;
import net.badlion.a.age;
import net.badlion.a.aio;
import net.badlion.a.asy;
import net.badlion.a.db;
import net.badlion.a.fY;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class afa
extends Ys {
    private static final aCN baT = new aCN(0x40000000);
    @aBP
    private final MutableBoolean showInF5 = new MutableBoolean(false);
    @aBP
    private final MutableBoolean showInF1 = new MutableBoolean(false);
    @aBP
    private final MutableBoolean textShadow = new MutableBoolean(false);
    @aBP
    private final MutableBoolean badlionFont = new MutableBoolean(false);
    @aBP
    private final MutableBoolean badlionUnicode = new MutableBoolean(false);
    @aBP
    private final aCN backgroundColor = new aCN(0x40000000);
    @aBP
    private final aCN personalTextColor = new aCN(-1, false);
    @aBP
    private final gm toggleNameTagsKeybind = new gm();
    @aBP
    @aBX(bpW="3.13")
    private final gm togglePlayerNameTagsKeybind = new gm();
    @aBP
    private final MutableBoolean nameTagIcons = new MutableBoolean(true);
    @aBP
    private final MutableBoolean insiderMessages = new MutableBoolean(true);
    @aBP
    private final MutableBoolean nameTagBorders = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    private final MutableBoolean roundedCorners = new MutableBoolean(false);
    @aBX(bpW="4.5")
    @aBP
    private final az skillTiers = new az(false);
    @aBX(bpW="4.5")
    @aBP
    private final MutableBoolean showOwnSkillTier = new MutableBoolean(false);
    @aBX(bpW="4.5")
    @aBP
    private final aCN skillTierColor = new aCN(-5592406);
    @aBX(bpW="4.5")
    @aBP
    private final MutableBoolean mcTiersDisplay = new MutableBoolean(false);
    @aBX(bpW="4.5")
    @aBP
    private afh skillTierGamemode = afh.DIAPOT;
    @aBX(bpW="4.5")
    @aBP
    private final MutableBoolean autoSkillTierMode = new MutableBoolean(true);
    @aBX(bpW="4.5")
    @aBP
    private final MutableBoolean autoSkillTierModeFallback = new MutableBoolean(true);
    private static final cx<aCN> baU = new afb();
    private transient boolean baV;
    private transient boolean baW;

    public afa() {
        super(LC.cW("Name Tags"), LC.cW("Change how Name Tags are displayed in the world."), true, Yv.POPULAR, Yv.VISUAL);
        this.iconDimension = new aU(94, 122);
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(a.WORLD_RENDER);
        super.init();
        this.skillTiers.a(false, LC.b("Temporarily disabled", new Object[0]));
        if (this.backgroundColor.getAlpha() > 0.25f) {
            this.awC();
            this.backgroundColor.d(aCN.a.STATIC);
        }
    }

    @Override
    public void reset() {
        this.showInF5.setValue(false);
        this.showInF1.setValue(false);
        this.textShadow.setValue(false);
        this.badlionFont.setValue(false);
        this.badlionUnicode.setValue(false);
        this.backgroundColor.setColor(0x40000000);
        this.backgroundColor.d(aCN.a.STATIC);
        this.personalTextColor.setColor(-1);
        this.personalTextColor.setEnabled(false);
        this.personalTextColor.d(aCN.a.STATIC);
        this.toggleNameTagsKeybind.reset();
        this.nameTagIcons.setValue(true);
        this.insiderMessages.setValue(true);
        this.nameTagBorders.setValue(true);
        this.baV = false;
        this.togglePlayerNameTagsKeybind.reset();
        this.baW = false;
        this.roundedCorners.setValue(false);
        this.skillTiers.setFalse();
        this.showOwnSkillTier.setFalse();
        this.skillTierColor.setColor(-5592406);
        this.mcTiersDisplay.setFalse();
        this.skillTierGamemode = afh.DIAPOT;
        this.autoSkillTierMode.setTrue();
        this.autoSkillTierModeFallback.setTrue();
        super.reset();
    }

    @Override
    public void setEnabled(boolean bl2) {
        this.baV = false;
        this.baW = false;
        super.setEnabled(bl2);
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("Name Tags", new Object[0]), LC.b("Toggle Show Name Tags", new Object[0]), this.toggleNameTagsKeybind, new afc(this)));
        yr2.a(new gn(LC.b("Name Tags", new Object[0]), LC.b("Toggle Show Name Tags", new Object[0]), this.togglePlayerNameTagsKeybind, new afd(this)));
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new YN[]{new Zh(LC.b("Show Name Tag in F5", new Object[0]), LC.b("Turn on/off seeing your own name tag while in 2nd or 3rd person perspective.", new Object[0]), this.showInF5), new Zh(LC.b("Show Name Tags in F1", new Object[0]), LC.b("Turn on/off seeing name tags while the HUD is disabled.", new Object[0]), this.showInF1), new Zh(LC.b("Text Shadow", new Object[0]), LC.b("Turn on/off text shadow for name tags. Enabling this setting may decrease FPS if there are a lot of name tags visible.", new Object[0]), this.textShadow, new afe(this)), new Zh(LC.b("Badlion Font", new Object[0]), this.badlionFont, new aff(this)), new Zp(LC.b("Toggle All Name Tags", new Object[0]), LC.b("Set the keybind to turn on/off visibility for all name tags.", new Object[0]), this.toggleNameTagsKeybind), new Zp(LC.b("Toggle Player Name Tags", new Object[0]), LC.b("Set the keybind to turn on/off visibility for player name tags.", new Object[0]), this.togglePlayerNameTagsKeybind).ff("togglePlayerNameTagsKeybind"), new Zh(LC.b("Rounded Corners", new Object[0]), this.roundedCorners)});
        yO2.a(YJ.COLOR).a(new Zs(LC.b("Background Color", new Object[0]), LC.b("Change the background opacity. This can't be greater than the vanilla opacity", new Object[0]), this.backgroundColor, baU).aoK(), new Zs(LC.b("Personal Tag Text Color", new Object[0]), LC.b("Change the text color of your own tag. Note: only you can see this change.", new Object[0]), this.personalTextColor).aoK());
        yO2.a(YJ.COSMETIC).a(new Zh(LC.b("Show Name Tag Icons", new Object[0]), LC.b("Turn on/off insider and B:C user name tag icons.", new Object[0]), this.nameTagIcons), new Zh(LC.b("Show Premium Custom Messages", new Object[0]), LC.b("Turn on/off custom messages that appear above an premium user's name tag.", new Object[0]), this.insiderMessages), new Zh(LC.b("Show Name Tag Borders", new Object[0]), LC.b("Turn on/off insider name tag borders.", new Object[0]), this.nameTagBorders));
        yO2.a(YJ.ADVANCED).a((YN<?, ?>)new Zh(LC.b("Badlion Font Unicode", new Object[0]), LC.b("When using Badlion font with a custom server resource pack, it will replace some characters.", new Object[0]), this.badlionUnicode));
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fY) {
            if (this.backgroundColor.getAlpha() > 0.25f) {
                this.awC();
            }
            this.backgroundColor.awq();
            this.personalTextColor.awq();
        }
    }

    private void awC() {
        int n2 = this.backgroundColor.brc();
        n2 = n2 & 0xFFFFFF | 0x40000000;
        this.backgroundColor.setColor(n2);
    }

    public MutableBoolean awD() {
        return this.showInF5;
    }

    public boolean awE() {
        return this.isEnabled() && this.showInF5.booleanValue();
    }

    public MutableBoolean awF() {
        return this.showInF1;
    }

    public boolean awG() {
        return this.isEnabled() && this.showInF1.booleanValue();
    }

    public MutableBoolean jp() {
        return this.textShadow;
    }

    public boolean awH() {
        return this.isEnabled() && this.textShadow.booleanValue();
    }

    public MutableBoolean awI() {
        return this.badlionFont;
    }

    @aBP
    public boolean isBadlionFont() {
        return this.isEnabled() && this.badlionFont.booleanValue();
    }

    public aCN Ic() {
        return this.isEnabled() ? this.backgroundColor : baT;
    }

    public aCN awJ() {
        return this.personalTextColor;
    }

    public MutableBoolean awK() {
        return this.nameTagIcons;
    }

    public boolean awL() {
        return !this.isEnabled() || this.nameTagIcons.booleanValue();
    }

    public MutableBoolean awM() {
        return this.insiderMessages;
    }

    public boolean awN() {
        return !this.isEnabled() || this.insiderMessages.booleanValue();
    }

    public MutableBoolean awO() {
        return this.nameTagBorders;
    }

    public boolean awP() {
        return !this.isEnabled() || this.nameTagBorders.booleanValue();
    }

    public boolean awQ() {
        return this.isEnabled() && this.roundedCorners.getValue() != false;
    }

    public boolean o(UI uI2) {
        boolean bl2 = db.minecraft.getGameSettings().isHideGUI();
        if (uI2 != null && db.getInstance().getActiveModProfile().getSkyblockAddons().highlightStarredMobs.U(uI2)) {
            return true;
        }
        if (this.isEnabled()) {
            return this.baV || bl2 && !this.showInF1.booleanValue() || uI2 != null && this.baW && asy.aa(uI2);
        }
        return bl2;
    }

    public Pair<String, String> i(UP uP2) {
        afh afh2;
        if (!this.isEnabled() || !this.skillTiers.isTrue()) {
            return null;
        }
        if (uP2.WI().equals(db.minecraft.lT().getPlayerUUID()) && !this.showOwnSkillTier.isTrue()) {
            return null;
        }
        afh afh3 = afh2 = this.autoSkillTierMode.isTrue() ? this.awR() : this.skillTierGamemode;
        if (afh2 == null) {
            return null;
        }
        afg afg2 = db.getInstance().fH().LV().a(uP2.WI(), afh2);
        if (afg2 != null) {
            String string;
            String string2 = string = this.mcTiersDisplay.isTrue() ? afg2.getMcTiersDisplay() : afg2.getSkillTierDisplay();
            if (this.skillTierColor.isEnabled()) {
                return Pair.of(afh2.getDisplayName() + " | ", string);
            }
            return Pair.of("", string);
        }
        return null;
    }

    private afh awR() {
        aKv.b b2 = db.getInstance().getActiveModProfile().getHypixelDetector().bEb();
        if (b2 == null) {
            return this.skillTierGamemode;
        }
        switch (b2.bEk()) {
            case "SKYWARS": {
                return afh.SKYWARS;
            }
            case "BEDWARS": {
                return afh.BEDWARS;
            }
        }
        String string = b2.getMode();
        if (string.startsWith("DUELS_SUMO")) {
            return afh.SUMO;
        }
        if (string.startsWith("DUELS_BRIDGE")) {
            return afh.BRIDGE;
        }
        if (string.startsWith("DUELS_SW")) {
            return afh.SKYWARS;
        }
        if (this.autoSkillTierModeFallback.isTrue()) {
            return this.skillTierGamemode;
        }
        return null;
    }

    public aCN awS() {
        return this.skillTierColor;
    }

    public MutableBoolean awT() {
        return this.badlionUnicode;
    }

    public static String getSelfName() {
        String string = null;
        if (db.getInstance().fC().ayv()) {
            aio aio2;
            age age2 = db.getInstance().fC().ayj();
            if (age2 != null && (aio2 = age2.azi()) != null && aio2.getSelfName() != null) {
                string = aio2.getSelfName();
            }
            if (string == null) {
                string = db.minecraft.lT().getUsername();
            }
        } else {
            string = db.minecraft.UP().getName();
        }
        return WY.stripColorCodesIncludingInvalid(afn.nickManager.apply(string));
    }

    public static UUID awU() {
        if (db.getInstance().fC().ayv()) {
            aio aio2;
            age age2 = db.getInstance().fC().ayj();
            if (age2 != null && (aio2 = age2.azi()) != null && aio2.awU() != null) {
                return aio2.awU();
            }
            return db.minecraft.lT().getPlayerUUID();
        }
        return db.minecraft.UP().WI();
    }

    public static afa awV() {
        return db.getInstance().getActiveModProfile().getNameTags();
    }

    static /* synthetic */ boolean a(afa afa2, boolean bl2) {
        afa2.baV = bl2;
        return afa2.baV;
    }

    static /* synthetic */ boolean a(afa afa2) {
        return afa2.baV;
    }

    static /* synthetic */ boolean b(afa afa2, boolean bl2) {
        afa2.baW = bl2;
        return afa2.baW;
    }

    static /* synthetic */ boolean b(afa afa2) {
        return afa2.baW;
    }
}

