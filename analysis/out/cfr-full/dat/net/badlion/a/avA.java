/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.AO;
import net.badlion.a.FC;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WD;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.alo;
import net.badlion.a.avI;
import net.badlion.a.avb;
import net.badlion.a.avc;
import net.badlion.a.avd;
import net.badlion.a.avh;
import net.badlion.a.avi;
import net.badlion.a.avj;
import net.badlion.a.avk;
import net.badlion.a.avl;
import net.badlion.a.avm;
import net.badlion.a.avn;
import net.badlion.a.avo;
import net.badlion.a.dO;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.fa;
import net.badlion.a.fc;
import net.badlion.a.fq;
import net.badlion.a.h;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.a.yQ;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.aO;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.keystrokes.animations.KeystrokesAnimationConfig;
import net.badlion.clientcommon.mods.render.keystrokes.animations.c;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class ava
extends aO<avo> {
    @aBP
    public int childCounter;
    @aBP
    private aCN keystrokeBackgroundColor = new aCN(Integer.MIN_VALUE);
    @aBP
    private aCN keystrokeColorClicked = new aCN(0x66FFFFFF);
    @aBP
    private aCN fontColor = new aCN(-1);
    @aBP
    private aCN fontColorClicked = new aCN(-12084809);
    @aBP
    private final aCN outlineColor = new aCN(-14737633, false);
    @aBP
    private final MutableDouble fadeTime = new MutableDouble(100.0);
    @aBP
    private final MutableDouble spacebarThickness = new MutableDouble(2.0);
    @aBP
    private b selectedDirectionIndicator = b.WASD;
    @aBP
    private a selectedCPSMode = a.SMALL;
    @aBP
    private boolean convertedKeycodes = false;
    @aBP
    protected dO graphicModeSettings = new dO();
    @aBP
    private KeystrokesAnimationConfig animationConfig = new KeystrokesAnimationConfig();
    private static final int cir = 20;
    private transient boolean firstLoaded = false;
    private transient boolean cis = false;
    private transient boolean cit = false;
    private final transient Map<String, MutableInt> cae;
    private transient AO<?> ciu;

    public ava() {
        super(LC.cW("Keystrokes"), LC.cW("Display your key presses on screen"), false, Yv.POPULAR, Yv.PVP);
        this.iconDimension = new aU(114, 61);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931200-KeyStrokes-Mod");
        this.names.addAll(Arrays.asList("WASD", "Keyboard"));
        this.cae = new HashMap<String, MutableInt>();
        int n2 = this.outlineColor.brc();
        int n3 = this.graphicModeSettings.jh().brc();
        if (n2 != -14737633 && n3 == -1) {
            this.graphicModeSettings.jh().setColor(n2);
        }
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_KEY_PRESS);
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLICK_MOUSE);
        if (this.childMods == null || this.childMods.size() == 0) {
            this.biQ();
        }
        if (this.graphicModeSettings.js().getValue().floatValue() > 1.3f) {
            this.graphicModeSettings.js().setValue(Float.valueOf(1.3f));
        }
        for (avo avo2 : this.childMods) {
            if (!(avo2.getGraphicModeSettings().js().getValue().floatValue() > 1.3f)) continue;
            avo2.getGraphicModeSettings().js().setValue(Float.valueOf(1.3f));
        }
        if (!this.convertedKeycodes) {
            this.bjd();
        }
        super.init();
        this.convertedKeycodes = true;
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled()) {
            if (event instanceof fC) {
                this.keystrokeBackgroundColor.awq();
                this.keystrokeColorClicked.awq();
                this.fontColor.awq();
                this.fontColorClicked.awq();
                this.animationConfig.color.awq();
                this.animationConfig.startColor.awq();
                this.animationConfig.centerColor.awq();
                this.animationConfig.endColor.awq();
            }
            if (event instanceof fq && this.firstLoaded) {
                this.lock();
                db.getInstance().fJ().a(new aHI().lM(LC.b("Keystrokes Update!", new Object[0])).lN(LC.b("We have upgraded Keystrokes Mod and had to reset some of your settings for new awesome features.", new Object[0])).a(aHH.a.WARNING).aC(10000L).byS());
                this.firstLoaded = false;
            }
            if (event instanceof fc) {
                if (!this.cis) {
                    return;
                }
                this.hn(((fc)event).kO());
                this.gH(false);
            }
            if (event instanceof fa) {
                if (!this.cis) {
                    return;
                }
                this.hn(((fa)event).kM() - 100);
                this.gH(false);
            }
        }
        if (event instanceof fC) {
            if (this.childMods.size() >= 20) {
                if (this.ciu != null) {
                    this.ciu.setLabel(LC.b("Can't add more keystrokes!", new Object[0]));
                }
            } else if (this.ciu != null) {
                this.ciu.setLabel(this.cis ? LC.b("Listening...", new Object[0]) : LC.b("Add new key", new Object[0]));
            }
        }
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        YQ yQ3 = yO2.a(YJ.COLOR);
        YQ yQ4 = yO2.fg(LC.b("Edit Keystrokes", new Object[0]));
        yQ4.K(new FC(this, f2, this.childMods, new avb(this), new avd(this)));
        if (this.isEnabled()) {
            String string = LC.b("Add new key", new Object[0]);
            this.ciu = (AO)((AO)new AO(string).bT("mod-option-button")).f(new avh(this));
            yQ4.b(string, this.ciu);
        }
        yQ2.a(db.eX() ? null : new Zh(LC.b("Text Shadow", new Object[0]), this.graphicModeSettings.jp(), new avk(this)), new Ze<a>(LC.b("Global CPS Mode", new Object[0]), this.selectedCPSMode, a.values(), new avl(this)), new Zh(LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo()), new Zl(LC.b("Space Thickness", new Object[0]), this.spacebarThickness, 1.0f, 20.0f, 1.0f), new Zl(LC.b("Fade Delay", new Object[0]), this.fadeTime, 0.0f, 1000.0f, 1.0f), new Zl(LC.b("Border Width", new Object[0]), new avi(this), this.graphicModeSettings.jt(), 1.0f, 10.0f, 1.0f), new Zl(LC.b("Text Size", new Object[0]), new avj(this), this.graphicModeSettings.js().getValue().floatValue(), 0.2f, 1.5f, 0.1f));
        yQ3.a(new Zs(LC.b("Background", new Object[0]), this.keystrokeBackgroundColor).aoL(), new Zs(LC.b("Brackets Mode", new Object[0]), this.graphicModeSettings.jj()), new Zs(LC.b("Background Clicked", new Object[0]), this.keystrokeColorClicked).aoL(), new Zs(LC.b("Font", new Object[0]), this.fontColor), new Zs(LC.b("Font Clicked", new Object[0]), this.fontColorClicked), new Zs(LC.b("Border", new Object[0]), this.graphicModeSettings.jh()).aoL());
        yO2.a(YJ.ADVANCED).a(db.eX() ? null : new Zh(LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG()), db.eX() ? null : new Zh(LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jq(), new avn(this)), new Zh(LC.b("Lock Keys", new Object[0]), this.locked, new avm(this)), new Ze<b>(LC.b("Direction", new Object[0]), this.selectedDirectionIndicator, b.values(), new avc(this)));
        yO2.fg(LC.b("Animations", new Object[0])).a(new Zh(LC.b("Animate", new Object[0]), this.animationConfig.animate), new Ze<net.badlion.clientcommon.mods.render.keystrokes.animations.b>(LC.b("Animation Type", new Object[0]), this.animationConfig.animationType, net.badlion.clientcommon.mods.render.keystrokes.animations.b.values(), b2 -> {
            this.animationConfig.animationType = b2;
        }, net.badlion.clientcommon.mods.render.keystrokes.animations.b::getName), new Ze<avI>(LC.b("Timer Type", new Object[0]), this.animationConfig.timerType, avI.values(), avI2 -> {
            this.animationConfig.timerType = avI2;
        }, avI::getName), new Ze<c>(LC.b("Animation", new Object[0]), this.animationConfig.animation, c.values(), c2 -> {
            this.animationConfig.animation = c2;
        }, c::getName), new Zj(LC.b("Color", new Object[0]), this.animationConfig.color), new alo((YN)new Zh(LC.b("Animate color", new Object[0]), this.animationConfig.animateColor, this.refreshSettingsPageCallback()), this.animationConfig.animateColor, this::refreshSettingsPage).b(new Zj(LC.b("Animation Start Color", new Object[0]), LC.b("Color when animation is starting.", new Object[0]), this.animationConfig.startColor), new Zj(LC.b("Animation Center Color", new Object[0]), LC.b("Mid point color.", new Object[0]), this.animationConfig.centerColor), new Zj(LC.b("Animation End Color", new Object[0]), LC.b("Color when the animation is ending.", new Object[0]), this.animationConfig.endColor)), new Zl(LC.b("Animation Duration", new Object[0]), this.animationConfig.duration, 0.1f, 1.0f, 0.01f), new Ze<net.badlion.clientcommon.mods.render.keystrokes.animations.a>(LC.b("Timing Function", new Object[0]), this.animationConfig.timingFunction, net.badlion.clientcommon.mods.render.keystrokes.animations.a.values(), a2 -> {
            this.animationConfig.timingFunction = a2;
        }, net.badlion.clientcommon.mods.render.keystrokes.animations.a::getName));
        return yO2.r(this);
    }

    private void hn(int n2) {
        Object object2;
        if (this.childMods.size() == 20) {
            return;
        }
        for (Object object2 : this.childMods) {
            if (object2.bjq() != n2) continue;
            return;
        }
        boolean bl2 = this.isLocked();
        if (bl2) {
            this.unlock();
        }
        object2 = ava.ho(n2);
        avo avo2 = new avo(n2, (avo.a)((Object)object2));
        net.badlion.a.b b2 = new net.badlion.a.b(l.TOP_RIGHT, 1.0f, 0.5f, ((avo.a)((Object)object2)).sizeX, ((avo.a)((Object)object2)).sizeY, db.minecraft.UH(), db.minecraft.UI());
        avo2.g(b2);
        b2.setIdentifier(avo2.getBoxId());
        this.addChild(avo2);
        avo2.setEnabled(this.isEnabled());
        this.refreshSettingsPage();
    }

    @Override
    public void reset() {
        this.keystrokeBackgroundColor = new aCN(Integer.MIN_VALUE);
        this.keystrokeColorClicked = new aCN(0x66FFFFFF);
        this.fontColor = new aCN(-1);
        this.fontColorClicked = new aCN(-12084809);
        this.spacebarThickness.setValue(2.0);
        this.graphicModeSettings.iG().setValue(false);
        this.fadeTime.setValue(100.0);
        this.selectedCPSMode = a.SMALL;
        this.selectedDirectionIndicator = b.WASD;
        this.animationConfig = new KeystrokesAnimationConfig();
        this.graphicModeSettings = db.getInstance().getWrapper().getActiveModProfile().getGraphicModeSettings().ju();
        this.clearChildren();
        this.biQ();
        super.reset();
        this.registerChildren();
        this.refreshSettingsPage();
    }

    @Override
    public h createDefaultBox() {
        bF bF2;
        f f2;
        ArrayList<i> arrayList = new ArrayList<i>();
        if (!this.childMods.isEmpty()) {
            f2 = new i(0.34375f, 0.0f, 0.3125f, 0.2469f);
            bF2 = (bF)this.childMods.get(0);
            ((i)f2).setIdentifier(bF2.getBoxId());
            bF2.g(f2);
            arrayList.add((i)f2);
        }
        if (this.childMods.size() > 1) {
            f2 = new i(0.0f, 0.2716f, 0.3125f, 0.2469f);
            bF2 = (bF)this.childMods.get(1);
            ((i)f2).setIdentifier(bF2.getBoxId());
            bF2.g(f2);
            arrayList.add((i)f2);
        }
        if (this.childMods.size() > 2) {
            f2 = new i(0.34375f, 0.2716f, 0.3125f, 0.2469f);
            bF2 = (bF)this.childMods.get(2);
            ((i)f2).setIdentifier(bF2.getBoxId());
            bF2.g(f2);
            arrayList.add((i)f2);
        }
        if (this.childMods.size() > 3) {
            f2 = new i(0.6875f, 0.2716f, 0.3125f, 0.2469f);
            bF2 = (bF)this.childMods.get(3);
            ((i)f2).setIdentifier(bF2.getBoxId());
            bF2.g(f2);
            arrayList.add((i)f2);
        }
        if (this.childMods.size() > 4) {
            f2 = new i(0.0f, 0.5432f, 0.484375f, 0.2469f);
            bF2 = (bF)this.childMods.get(4);
            ((i)f2).setIdentifier(bF2.getBoxId());
            bF2.g(f2);
            arrayList.add((i)f2);
        }
        if (this.childMods.size() > 5) {
            f2 = new i(0.515625f, 0.5432f, 0.484375f, 0.2469f);
            bF2 = (bF)this.childMods.get(5);
            ((i)f2).setIdentifier(bF2.getBoxId());
            bF2.g(f2);
            arrayList.add((i)f2);
        }
        if (this.childMods.size() > 6) {
            f2 = new i(0.0f, 0.8148f, 1.0f, 0.18518518f);
            bF2 = (bF)this.childMods.get(6);
            ((i)f2).setIdentifier(bF2.getBoxId());
            bF2.g(f2);
            arrayList.add((i)f2);
        }
        f2 = new h(arrayList, l.TOP_RIGHT, 0.9953125f, 0.0055555557f, 130.0f, 162.0f, 1920, 1080);
        ((net.badlion.a.b)f2).setIdentifier(this.getBoxId());
        ((h)f2).setEditable(false);
        return f2;
    }

    public void gH(boolean bl2) {
        this.cis = bl2;
        yQ.bc(bl2);
    }

    private void biQ() {
        WD wD2 = db.minecraft.getGameSettings().agG();
        WD wD3 = db.minecraft.getGameSettings().agH();
        WD wD4 = db.minecraft.getGameSettings().agI();
        WD wD5 = db.minecraft.getGameSettings().agJ();
        WD wD6 = db.minecraft.getGameSettings().agR();
        WD wD7 = db.minecraft.getGameSettings().agP();
        WD wD8 = db.minecraft.getGameSettings().agK();
        avo avo2 = new avo(wD2.getKeyCode(), avo.a.REGULAR);
        avo avo3 = new avo(wD3.getKeyCode(), avo.a.REGULAR);
        avo avo4 = new avo(wD4.getKeyCode(), avo.a.REGULAR);
        avo avo5 = new avo(wD5.getKeyCode(), avo.a.REGULAR);
        avo avo6 = new avo(wD6.getKeyCode(), avo.a.MOUSE);
        avo avo7 = new avo(wD7.getKeyCode(), avo.a.MOUSE);
        avo avo8 = new avo(wD8.getKeyCode(), avo.a.SPACEBAR);
        this.childMods.add(avo2);
        this.childMods.add(avo3);
        this.childMods.add(avo4);
        this.childMods.add(avo5);
        this.childMods.add(avo6);
        this.childMods.add(avo7);
        this.childMods.add(avo8);
        for (avo avo9 : this.childMods) {
            avo9.init();
            avo9.setEnabled(true);
        }
    }

    public void biR() {
        for (avo avo2 : this.childMods) {
            if (!avo2.getDisplayName().equals("SNEAK") && avo2.bjq() != db.minecraft.getGameSettings().agL().getKeyCode()) continue;
            avo2.setName(avo.getKeyName(avo2.bjq()));
            double d2 = avo2.getScaleX();
            double d3 = avo2.getScaleY();
            avo.a a2 = ava.ho(avo2.bjq());
            avo2.a(a2);
            avo2.h(a2.defaultBox);
            avo2.h(d2, d3);
        }
    }

    public static avo.a ho(int n2) {
        int n3 = avo.getKeyName(n2).length();
        if (n2 < 0) {
            return avo.a.MOUSE;
        }
        if (n2 < 2 && db.getInstance().fr().is1_14()) {
            return avo.a.MOUSE;
        }
        if (avo.getKeyName(n2).equalsIgnoreCase("space")) {
            return avo.a.SPACEBAR;
        }
        if (n2 == db.jG.j(Xv.a.KEY_LSHIFT) || n2 == db.jG.j(Xv.a.KEY_RSHIFT) || n2 == db.minecraft.getGameSettings().agL().getKeyCode()) {
            return avo.a.SHIFT;
        }
        if (n2 == db.jG.j(Xv.a.KEY_LCONTROL) || n2 == db.jG.j(Xv.a.KEY_RCONTROL)) {
            return avo.a.CTRL;
        }
        if (n3 > 2) {
            switch (n3) {
                case 3: {
                    return avo.a.THREE;
                }
                case 4: {
                    return avo.a.FOUR;
                }
                case 5: {
                    return avo.a.FIVE;
                }
                case 6: {
                    return avo.a.SIX;
                }
            }
            return avo.a.SPECIAL;
        }
        return avo.a.REGULAR;
    }

    public MutableDouble biS() {
        return this.fadeTime;
    }

    public aCN biT() {
        return this.keystrokeBackgroundColor;
    }

    public aCN biU() {
        return this.keystrokeColorClicked;
    }

    public aCN biV() {
        return this.fontColor;
    }

    public aCN biW() {
        return this.fontColorClicked;
    }

    public aCN Jd() {
        return this.graphicModeSettings.jh();
    }

    public b biX() {
        return this.selectedDirectionIndicator;
    }

    public a biY() {
        return this.selectedCPSMode;
    }

    public MutableDouble biZ() {
        return this.spacebarThickness;
    }

    public Map<String, MutableInt> bja() {
        return this.cae;
    }

    public boolean bjb() {
        return !this.convertedKeycodes && this.cit;
    }

    public KeystrokesAnimationConfig bjc() {
        return this.animationConfig;
    }

    public void bjd() {
        if (this.childMods.size() >= 4) {
            avo avo2 = (avo)this.childMods.get(1);
            avo avo3 = (avo)this.childMods.get(3);
            if (avo2.bjl() == 30 || avo3.bjl() == 32) {
                this.cit = true;
            }
        }
    }

    static /* synthetic */ LinkedList a(ava ava2) {
        return ava2.childMods;
    }

    static /* synthetic */ boolean b(ava ava2) {
        return ava2.cis;
    }

    static /* synthetic */ LinkedList c(ava ava2) {
        return ava2.childMods;
    }

    static /* synthetic */ a a(ava ava2, a a2) {
        ava2.selectedCPSMode = a2;
        return ava2.selectedCPSMode;
    }

    static /* synthetic */ LinkedList d(ava ava2) {
        return ava2.childMods;
    }

    static /* synthetic */ b a(ava ava2, b b2) {
        ava2.selectedDirectionIndicator = b2;
        return ava2.selectedDirectionIndicator;
    }

    public static enum b {
        WASD(LC.cW("WASD")),
        ARROW_KEYS(LC.cW("Arrow Keys"));

        private final String niceName;

        private b(String string2) {
            this.niceName = string2;
        }

        public String toString() {
            return LC.translate(this.niceName, new Object[0]);
        }
    }

    public static enum a {
        LARGE,
        SMALL,
        NONE;


        public String toString() {
            String string = this.name().toLowerCase(Locale.ROOT);
            return string.substring(0, 1).toUpperCase(Locale.ROOT) + string.substring(1);
        }
    }
}

