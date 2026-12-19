/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.FC;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yl;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zk;
import net.badlion.a.Zl;
import net.badlion.a.Zo;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aHf;
import net.badlion.a.aKC;
import net.badlion.a.abA;
import net.badlion.a.abB;
import net.badlion.a.abr;
import net.badlion.a.abs;
import net.badlion.a.abt;
import net.badlion.a.abu;
import net.badlion.a.abv;
import net.badlion.a.abw;
import net.badlion.a.abx;
import net.badlion.a.aby;
import net.badlion.a.abz;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.tN;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.az;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.jetbrains.annotations.NotNull;

public class abq
extends Ys {
    public static final String aUQ = "pt_barrier_outline";
    public static final int aUR = 64;
    public static Object aUS = null;
    @aBP
    private final MutableBoolean customFire = new MutableBoolean(false);
    @aBP
    private final MutableDouble customFireHeight = new MutableDouble(10.0);
    @aBP
    private final MutableDouble customFireOpacity = new MutableDouble(0.9);
    @aBP
    private final MutableBoolean transparentUI = new MutableBoolean(false);
    @aBP
    private final MutableDouble transparentUIOpacity = new MutableDouble(1.0);
    @aBP
    private final MutableBoolean lowerShield = new MutableBoolean(false);
    @aBP
    private final MutableDouble shieldHeight = new MutableDouble(5.0);
    @aBP
    private final MutableBoolean hideTotemOffhand = new MutableBoolean(false);
    @aBP
    private final MutableBoolean noPumpkin = new MutableBoolean(false);
    @aBP
    private final MutableBoolean visibleString = new MutableBoolean(false);
    @aBP
    private final MutableBoolean biggerUhcItems = new MutableBoolean(false);
    @aBP
    private final aCN fishingRodColor = new aCN(-16777216);
    @aBP
    private final MutableDouble fishingRodLineWidth = new MutableDouble(1.0);
    @aBP
    private final aCN tripWireColor = new aCN(-65536);
    @aBP
    private final MutableBoolean removeFrost = new MutableBoolean(false);
    @aBP
    private final List<a> itemEntries = new ArrayList<a>();
    @aBP
    private final MutableDouble waterOpacity = new MutableDouble(1.0);
    @aBP
    private final transient aCN blackColor = new aCN(-16777216);
    @aBP
    private final az customSky = new az(true);
    @aBP
    @aBX(bpW="3.8")
    private final aCN xpOrbColor = new aCN(-65536, false);
    @aBP
    @aBX(bpW="3.8")
    private final MutableBoolean biomeBlending = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.9")
    private final az enableOreOverlays = new az(false);
    @aBP
    @aBX(bpW="3.16")
    private final MutableBoolean removeMobFireOverlay = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    private final MutableBoolean hideMobDeathAnimation = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    private final MutableBoolean hideDamageOverlay = new MutableBoolean(false);
    @aBP
    @aBX(bpW="4.3.1")
    private final MutableBoolean barrierOutlines = new MutableBoolean(false);
    @aBP
    @aBX(bpW="4.3.1")
    private final MutableDouble barrierOutlineThickness = new MutableDouble(4.0);
    @aBP
    @aBX(bpW="4.3.1")
    private final aCN barrierOutlineColor = new aCN(-1073807360).e(aCN.a.STATIC);

    public abq() {
        super(LC.cW("Pack Tweaks"), LC.cW("Useful Resource Pack Tweaks"), false, Yv.VISUAL);
        this.iconDimension = new aU(86, 73);
        this.names.addAll(Arrays.asList("Resource pack tweaks", "Texture pack tweaks"));
        this.forceAddMod = true;
        this.setSection(ayT.cot);
    }

    @Override
    public void init() {
        super.init();
        if (!db.iW.aeC()) {
            this.customSky.a(false, "OpenGL 3.2 needs to be supported!");
        } else if (db.getInstance().ft()) {
            this.customSky.a(false, "Optifine overrides this setting!");
        }
        if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getEnableOreOverlays().isTrue()) {
            this.enableOreOverlays.setValue(true);
            db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getEnableOreOverlays().setValue(false);
        }
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.barrierOutlineColor.e(aCN.a.STATIC);
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        if (this.visibleString.booleanValue() || this.enableOreOverlays.booleanValue() || bl2 && this.barrierOutlines.isTrue()) {
            this.reloadTextures();
        }
        if (this.customSky.booleanValue()) {
            db.jz.SC();
        }
        aUS = null;
        db.minecraft.Vg();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        YQ yQ2 = yO2.fg(LC.b("Miscellaneous", new Object[0]));
        yQ2.a(new YN[]{new Zh(LC.b("Hide Pumpkin Overlay", new Object[0]), this.noPumpkin).aov(), new Zh(LC.b("Visible Tripwires", new Object[0]), this.visibleString, new abr(this)).aov(), new Zh(LC.b("Custom Skies", new Object[0]), LC.b("Loads in custom skies from texture packs.", new Object[0]), this.customSky, new abu(this)).aov(), new Zh(LC.b("Ore Overlays", new Object[0]), this.enableOreOverlays, new abv(this))});
        if (db.getInstance().fr().is1_8AndUp()) {
            yQ2.a((YN<?, ?>)new Zh(LC.b("Biome Blending", new Object[0]), this.biomeBlending, new abw(this)));
        }
        yQ2.a(new Zh(LC.b("Hide Mob Death Animation", new Object[0]), this.hideMobDeathAnimation), new Zh(LC.b("Remove Mob Damage Overlay", new Object[0]), LC.b("This feature only works in Singeplayer.", new Object[0]), this.hideDamageOverlay), new Zh(LC.b("Remove Fire Overlay From Mobs", new Object[0]), this.removeMobFireOverlay));
        YQ yQ3 = yO2.fg(LC.b("Barriers", new Object[0]));
        Runnable runnable = () -> {
            aUS = null;
            db.minecraft.Vh();
            db.minecraft.Vg();
        };
        yQ3.a(new Zh(LC.b("Barrier Outlines", new Object[0]), this.barrierOutlines, mutableBoolean -> runnable.run()), new Zj(LC.b("Barrier Outline Color", new Object[0]), this.barrierOutlineColor), new Zl(LC.b("Barrier Outline Thickness", new Object[0]), this.barrierOutlineThickness, 1.0f, 10.0f, 1.0f));
        yQ3.a(LC.b("Apply & Reload Barriers", new Object[0]), runnable::run);
        if (db.getInstance().fr().is1_17AndUp()) {
            yQ2.a(new YN[]{new Zh(LC.b("Remove Frost Effect Overlay", new Object[0]), this.removeFrost)});
        }
        if (db.getInstance().fr().is1_12AndUp()) {
            yQ2.a(new YN[]{new Zh(LC.b("Hide Totem in Off Hand", new Object[0]), this.hideTotemOffhand)});
            yQ2.a(new YN[]{new Zh(LC.b("Lower Shields", new Object[0]), this.lowerShield, this.refreshSettingsPageCallback())});
            if (this.lowerShield.isTrue()) {
                yQ2.a(new YN[]{new Zl(LC.b("Shield Height", new Object[0]), this.shieldHeight, 0.0f, 10.0f, 0.1f)});
            }
        }
        yQ2.a(new YN[]{((Zj)new Zj(LC.b("Trip Wire Color", new Object[0]), LC.b("Close the GUI for this setting to take effect.", new Object[0]), this.tripWireColor).aov()).aoK(), ((Zj)new Zj(LC.b("XP Orb Color", new Object[0]), this.xpOrbColor).aov()).aoK(), new Zk(LC.b("Fishing Line", new Object[0]), LC.b("Use slider for line width", new Object[0]), this.fishingRodLineWidth, 1.0f, 5.0f, 0.01f).C(this.fishingRodColor).aov(), new Zl(LC.b("Water Opacity", new Object[0]), new abx(this), this.waterOpacity.floatValue(), 0.2f, 1.0f, 0.01f)});
        yO2.a(YJ.ADVANCED).a(new YN[]{new Zh(LC.b("Custom Fire", new Object[0]), this.customFire, new aby(this))});
        if (this.customFire.booleanValue() || db.getInstance().fI().q(tN.class)) {
            yO2.a(YJ.ADVANCED).a(new Zl(LC.b("Fire Height", new Object[0]), this.customFireHeight, 0.0f, 10.0f, 0.1f), new Zl(LC.b("Fire Opacity", new Object[0]), this.customFireOpacity, 0.1f, 1.0f, 0.1f));
        }
        yO2.a(YJ.ADVANCED).a(new YN[]{new Zo(LC.b("UI Opacity", new Object[0]), this.transparentUIOpacity, 0.0f, 1.0f, 0.1f).P(this.transparentUI).aov()});
        net.badlion.clientcommon.mods.render.a a2 = db.getInstance().getWrapper().getActiveModProfile().getClearWater();
        yO2.a(YJ.ADVANCED).a(new YN[]{new Zo(LC.b("Water Fog", new Object[0]), a2.getOpacity(), 0.0f, 100.0f, 10.0f).P(a2.getEnabled())});
        yO2.fg(LC.b("Bigger Items", new Object[0])).a(new YN[]{new Zh(LC.b("Bigger Items", new Object[0]), this.biggerUhcItems, new abz(this)).aov()});
        if (this.biggerUhcItems.isTrue()) {
            YQ yQ4 = yO2.fg(LC.b("Bigger Items", new Object[0]));
            yQ4.K(new FC(this, f2, this.itemEntries, new abA(this), new abB(this)));
            yQ4.a(LC.b("Add Item Scale", new Object[0]), new abs(this));
        }
        return yO2.r(this);
    }

    @Override
    public void reset() {
        this.customFire.setValue(false);
        this.customFireHeight.setValue(10.0);
        this.customFireOpacity.setValue(0.9);
        this.transparentUI.setValue(false);
        this.transparentUIOpacity.setValue(1.0);
        this.lowerShield.setValue(false);
        this.shieldHeight.setValue(5.0);
        this.hideTotemOffhand.setValue(false);
        this.noPumpkin.setValue(false);
        boolean bl2 = this.visibleString.booleanValue();
        this.visibleString.setValue(false);
        this.biggerUhcItems.setValue(false);
        this.fishingRodColor.setColor(-16777216);
        this.tripWireColor.setColor(-65536);
        this.xpOrbColor.setColor(-65536);
        this.xpOrbColor.d(aCN.a.STATIC);
        this.xpOrbColor.setEnabled(false);
        this.biomeBlending.setValue(false);
        this.fishingRodLineWidth.setValue(1.0);
        this.removeFrost.setValue(false);
        this.waterOpacity.setValue(1.0);
        this.itemEntries.clear();
        this.enableOreOverlays.setValue(false);
        this.removeMobFireOverlay.setValue(false);
        this.hideMobDeathAnimation.setValue(false);
        this.hideDamageOverlay.setValue(false);
        this.barrierOutlines.setValue(false);
        this.barrierOutlineThickness.setValue(4.0);
        this.barrierOutlineColor.setColor(-1073807360);
        this.barrierOutlineColor.e(aCN.a.STATIC);
        db.getInstance().getWrapper().getActiveModProfile().getClearWater().reset();
        super.reset();
        if (bl2) {
            this.reloadTextures();
            db.minecraft.Vg();
        }
    }

    @Override
    public void onEvent(Event event) {
        this.tripWireColor.awq();
        this.xpOrbColor.awq();
    }

    public boolean aqY() {
        return this.isEnabled() && this.transparentUI.booleanValue();
    }

    public boolean t(Vg vg2) {
        Vg vg3 = db.minecraft.UW().b(Vl.SHIELD);
        return this.isEnabled() && this.lowerShield.booleanValue() && vg2.aaF().equals(vg3.aaF());
    }

    public float aqZ() {
        return 0.6f - (this.lowerShield.booleanValue() ? 0.060000002f * this.shieldHeight.floatValue() : 0.0f);
    }

    public boolean ara() {
        return this.isEnabled() && this.hideTotemOffhand.booleanValue();
    }

    public boolean arb() {
        return this.isEnabled() && this.noPumpkin.booleanValue();
    }

    public boolean arc() {
        return this.isEnabled() && this.biggerUhcItems.booleanValue();
    }

    public boolean ard() {
        return this.isEnabled() && this.visibleString.booleanValue();
    }

    public float are() {
        return -0.6f - (this.arl() ? -0.030000001f * this.customFireHeight.floatValue() : -0.3f);
    }

    public float arf() {
        return this.arl() ? this.customFireOpacity.floatValue() : 0.9f;
    }

    public float arg() {
        return this.aqY() ? this.transparentUIOpacity.floatValue() : 1.0f;
    }

    public boolean arh() {
        return this.isEnabled() && this.removeFrost.isTrue();
    }

    public boolean ari() {
        return this.isEnabled() && this.enableOreOverlays.isTrue();
    }

    public void arj() {
        if (this.aqY()) {
            db.iW.adZ();
        }
        db.iW.color(1.0f, 1.0f, 1.0f, this.arg());
    }

    public void ark() {
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.aqY()) {
            db.iW.aea();
        }
    }

    public float u(@NotNull Vg vg2) {
        if (!this.arc() || vg2.isEmpty()) {
            return 0.5f;
        }
        a a2 = this.fq(this.p(vg2));
        return a2 == null || !a2.isEnabled() ? 0.5f : a2.getScale() * (db.getInstance().fr().is1_12AndUp() ? 2.0f : 1.0f);
    }

    public float v(@NotNull Vg vg2) {
        if (!this.arc() || vg2.isEmpty()) {
            return db.getInstance().fr() == aBS.v1_7 ? 0.5f : 1.0f;
        }
        a a2 = this.fq(this.p(vg2));
        return a2 == null || !a2.isEnabled() ? (db.getInstance().fr() == aBS.v1_7 ? 0.5f : 1.0f) : a2.getScale() * (db.getInstance().fr().is1_8AndUp() ? 2.0f : 1.0f);
    }

    private a fq(String string) {
        for (a a2 : this.itemEntries) {
            if (!a2.aqL().equals(string)) continue;
            return a2;
        }
        return null;
    }

    private String p(Vg vg2) {
        String string = vg2.aaF().replace("minecraft:", "").toLowerCase(Locale.ROOT);
        return this.fo(string);
    }

    private String fo(String string) {
        aBS aBS2 = db.getInstance().fr();
        if (aBS2.is1_14AndUp()) {
            switch (string) {
                case "enchanted_golden_apple": {
                    string = "golden_apple";
                    break;
                }
                case "oak_planks": 
                case "spruce_planks": 
                case "birch_planks": 
                case "jungle_planks": 
                case "acacia_planks": 
                case "dark_oak_planks": {
                    string = "planks";
                    break;
                }
                case "oak_log": 
                case "spruce_log": 
                case "birch_log": 
                case "jungle_log": 
                case "acacia_log": 
                case "dark_oak_log": {
                    string = "log";
                    break;
                }
                case "splash_potion": {
                    string = "potion";
                }
            }
        } else {
            switch (string) {
                case "splash_potion": {
                    string = "potion";
                    break;
                }
                case "oak_wood": 
                case "spruce_wood": 
                case "birch_wood": 
                case "jungle_wood": 
                case "acacia_wood": 
                case "dark_oak_wood": {
                    string = "log";
                    break;
                }
                case "oak_wood_planks": 
                case "spruce_wood_planks": 
                case "birch_wood_planks": 
                case "jungle_wood_planks": 
                case "acacia_wood_planks": 
                case "dark_oak_wood_planks": {
                    string = "planks";
                    break;
                }
            }
        }
        return string;
    }

    private boolean arl() {
        return this.isEnabled() && this.customFire.booleanValue();
    }

    public aCN arm() {
        return this.isEnabled() ? this.fishingRodColor : this.blackColor;
    }

    public float arn() {
        return this.isEnabled() ? this.fishingRodLineWidth.floatValue() : 1.0f;
    }

    public MutableDouble aro() {
        return this.fishingRodLineWidth;
    }

    public aCN arp() {
        return this.tripWireColor;
    }

    public float arq() {
        return this.waterOpacity.floatValue();
    }

    public boolean arr() {
        return aKC.bEy() && db.getInstance().fK().q("ofCustomSky", true) != false || this.isEnabled() && this.customSky.getValue() != false;
    }

    public az ars() {
        return this.customSky;
    }

    public boolean art() {
        return this.isEnabled() && this.biomeBlending.isTrue();
    }

    public boolean aru() {
        return this.isEnabled() && this.removeMobFireOverlay.isTrue();
    }

    public boolean arv() {
        return this.isEnabled() && this.hideMobDeathAnimation.isTrue();
    }

    public boolean arw() {
        return db.minecraft.Vt() && this.isEnabled() && this.hideDamageOverlay.isTrue();
    }

    public Runnable arx() {
        return new abt(this);
    }

    public int eh(int n2) {
        if (!this.isEnabled()) {
            return n2;
        }
        aCN aCN2 = this.xpOrbColor;
        return aCN2.isEnabled() ? W.c(aCN2.Ay()) : n2;
    }

    public int j(int n2, float f2) {
        Object object;
        if (this.isEnabled() && ((aCN)(object = this.xpOrbColor)).isEnabled()) {
            return W.c(((aCN)object).Ay());
        }
        if (db.jU.isActive() && (object = db.jU.eh(f2)) != null && (Integer)object != -1) {
            int n3 = (Integer)object >> 16 & 0xFF;
            int n4 = (Integer)object >> 8 & 0xFF;
            int n5 = (Integer)object & 0xFF;
            return 0xFF000000 | n3 << 16 | n4 << 8 | n5;
        }
        return n2;
    }

    public boolean ary() {
        return this.isEnabled() && this.barrierOutlines.isTrue();
    }

    public BufferedImage arz() {
        int n2 = 64;
        int n3 = this.barrierOutlineThickness.intValue();
        aCN aCN2 = this.barrierOutlineColor;
        BufferedImage bufferedImage = new BufferedImage(64, 64, 2);
        Graphics graphics = bufferedImage.getGraphics();
        graphics.setColor(new Color(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()));
        graphics.fillRect(0, 0, n3, 64);
        graphics.fillRect(n3, 0, 64 - n3, n3);
        graphics.fillRect(64 - n3, n3, n3, 64 - n3);
        graphics.fillRect(n3, 64 - n3, 64 - n3 * 2, n3);
        graphics.dispose();
        return bufferedImage;
    }

    public static abq arA() {
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        if (yl2 == null) {
            return null;
        }
        return yl2.getPackTweaks();
    }

    static /* synthetic */ az a(abq abq2) {
        return abq2.customSky;
    }

    static /* synthetic */ MutableDouble b(abq abq2) {
        return abq2.waterOpacity;
    }

    static /* synthetic */ MutableBoolean c(abq abq2) {
        return abq2.biggerUhcItems;
    }

    static /* synthetic */ List d(abq abq2) {
        return abq2.itemEntries;
    }

    static /* synthetic */ String a(abq abq2, String string) {
        return abq2.fo(string);
    }

    static /* synthetic */ String a(abq abq2, Vg vg2) {
        return abq2.p(vg2);
    }

    static /* synthetic */ MutableDouble e(abq abq2) {
        return abq2.fishingRodLineWidth;
    }

    private static class a
    implements aHf {
        @aBP
        private float scale = 2.0f;
        @aBP
        private String itemKey = "golden_apple";
        @aBP
        private boolean enabled;
        private transient boolean subMenuOpen = false;
        private transient boolean confirmingDeletion = false;

        private a() {
        }

        @Override
        public boolean isEnabled() {
            return this.enabled;
        }

        @Override
        public void setEnabled(boolean bl2) {
            this.enabled = bl2;
        }

        @Override
        public String apv() {
            StringBuilder stringBuilder = new StringBuilder();
            for (String string : this.itemKey.split("_")) {
                stringBuilder.append(StringUtils.capitalize((String)string)).append(" ");
            }
            return stringBuilder.toString().trim();
        }

        @Override
        public String aqI() {
            return this.apv();
        }

        @Override
        public String getName() {
            return "PackTweaks-Item-" + this.itemKey;
        }

        @Override
        public void setName(String string) {
        }

        @Override
        public boolean aqJ() {
            return this.subMenuOpen;
        }

        @Override
        public void eH(boolean bl2) {
            this.subMenuOpen = bl2;
        }

        @Override
        public boolean aqK() {
            return this.confirmingDeletion;
        }

        @Override
        public void eI(boolean bl2) {
            this.confirmingDeletion = bl2;
        }

        public float getScale() {
            return this.scale / 2.0f;
        }

        public void setScale(float f2) {
            this.scale = f2;
        }

        public String aqL() {
            return this.itemKey;
        }

        public void fp(String string) {
            this.itemKey = string;
        }

        /* synthetic */ a(abr abr2) {
            this();
        }
    }
}

