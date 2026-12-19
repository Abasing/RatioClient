/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.WD;
import net.badlion.a.WJ;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yr;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.Zr;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.atA;
import net.badlion.a.atB;
import net.badlion.a.atC;
import net.badlion.a.atD;
import net.badlion.a.atm;
import net.badlion.a.ato;
import net.badlion.a.atp;
import net.badlion.a.atq;
import net.badlion.a.atr;
import net.badlion.a.ats;
import net.badlion.a.att;
import net.badlion.a.atu;
import net.badlion.a.atw;
import net.badlion.a.atx;
import net.badlion.a.aty;
import net.badlion.a.atz;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.fp;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.gp;
import net.badlion.a.gy;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.aj;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.cq;
import net.badlion.clientcommon.util.cx;
import net.badlion.clientcommon.util.h;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class atn
extends bF {
    @aBP
    private final transient az flySpeed = new az(true);
    @aBP
    private boolean sprintingToggle;
    private transient int bYY = 0;
    private transient boolean bYZ;
    private final transient WJ bZa = db.jd.dY("blc/textures/gui/sprinting.png");
    private final transient WJ bZb = db.jd.dY("blc/textures/gui/sneaking.png");
    @aBP
    private final MutableBoolean useSeparateToggleButtons = new MutableBoolean(false);
    @aBP
    private final MutableBoolean useSeparateFlySpeedButton = new MutableBoolean(false);
    @aBP
    private final Xv.a toggleSprintKey = Xv.a.KEY_UNKNOWN;
    @aBP
    private boolean migratedKeys = false;
    @aBP
    private final gm toggleKeybind = new gm();
    @aBP
    @aBX(bpW="3.15")
    private final gm boostKeybind = new gm();
    @aBP
    private a toggleSneakRenderMode = a.CLASSIC;
    @aBP
    private String sprintingText = "Sprinting";
    @aBP
    private String flyingText = "Flying";
    @aBP
    private boolean warned;
    @aBP
    private final MutableBoolean indicator = new MutableBoolean(true);
    @aBP
    private MutableDouble flyModifier = new MutableDouble(4.0);
    @aBP
    private final MutableBoolean flyIndicator = new MutableBoolean(true);
    private final transient auh aUF = new auh(this);
    private transient boolean bZc;
    private transient boolean bZd = true;
    private final transient MutableInt stringRenderId = new MutableInt(-1);
    private final transient gp bYX = new gp("ToggleSprint");
    private final transient cx<Boolean> bZe = bl2 -> {
        boolean bl3;
        boolean bl4 = bl3 = this.indicator.isFalse() && this.flyIndicator.isFalse() && this.getToggleSneak().bcv().isFalse();
        if (bl2.booleanValue() && !bl3) {
            if (this.box == null) {
                this.box = this.defaultBox.clone();
                this.box.setIdentifier(this.getBoxId());
            }
            this.getActiveModProfile().registerBox(this.box);
        } else if (bl3) {
            if (this.box instanceof i) {
                gy.a((i)this.box);
            }
            this.getActiveModProfile().unregisterBox(this.box);
        }
    };

    public atn() {
        super(LC.cW("ToggleSprint"), LC.cW("Toggle your sprint and sneak keys"), false, Yv.POPULAR, Yv.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991219-ToggleSprint-Mod");
        this.iconDimension = new aU(128, 128);
        this.h(new b(l.BOTTOM_CENTER, 0.6640625f, 0.76666665f, 220.0f, 17.0f, 1920, 1080));
        this.bC(360, 1);
        this.a(gb.GRAPHICS, gb.TEXT);
        this.forceAddMod = true;
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.toggleKeybind.b(this.toggleSprintKey);
            this.migratedKeys = true;
        }
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("ToggleSprint", new Object[0]), LC.b("Toggle Sprint Key", new Object[0]), this.toggleKeybind, null));
        yr2.a(new gn(LC.b("ToggleSprint", new Object[0]), LC.b("Fly Boost Key", new Object[0]), this.boostKeybind, null));
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.KEY_PRESS);
        this.bcE();
        super.init();
    }

    @Override
    public void setEnabled(boolean bl2) {
        this.bcE();
        super.setEnabled(bl2);
    }

    @Override
    protected boolean bcl() {
        return true;
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, this.getToggleSneak());
        YQ yQ2 = yO2.a(YJ.GENERAL);
        YQ yQ3 = yO2.a(YJ.COLOR);
        YQ yQ4 = yO2.fg(LC.b("Keybinds", new Object[0]));
        if (this.ccT == gb.GRAPHICS) {
            yQ3.a(new Zj(LC.b("Background Color", new Object[0]), this.graphicModeSettings.jg()).eA(true), new Zj(LC.b("Sprinting Text", new Object[0]), (aCN)this.graphicModeSettings.ji(), new ato(this)), !this.getToggleSneak().isEnabled() ? null : new Zj(LC.b("Sneaking Text", new Object[0]), (aCN)this.getToggleSneak().getGraphicModeSettings().ji(), new atw(this)));
        }
        yQ2.a(new Zh(LC.b("Enable ToggleSneak", new Object[0]), new MutableBoolean(this.getToggleSneak().isEnabled()), new atx(this)), new Ze<a>(LC.b("Render Mode", new Object[0]), this.toggleSneakRenderMode, a.values(), new atD(this)), db.eX() ? null : new Zh(LC.b("Text Shadow", new Object[0]), this.graphicModeSettings.jp(), new atp(this)), db.eX() ? null : new Zh(LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG(), new atq(this)), db.eX() ? null : new Zh(LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jq(), new atr(this)), new Zr(LC.b("Sprinting Text", new Object[0]), this.sprintingText, new atz(this)).R(this.indicator).O(new aty(this)), new Zr(LC.b("Flying Text", new Object[0]), this.flyingText, new atB(this)).R(this.flyIndicator).O(new atA(this)), !this.getToggleSneak().isEnabled() ? null : new Zr(LC.b("Sneaking Text", new Object[0]), this.getToggleSneak().bcs(), new att(this)).R(this.getToggleSneak().bcv()).O(new ats(this)), !this.getToggleSneak().isEnabled() ? null : new Zh(LC.b("Inventory Sneak", new Object[0]), LC.b("Inventory sneaking may be considered an unfair advantage on some servers!", new Object[0]), this.getToggleSneak().bct(), new atu(this)), new Zl(LC.b("Fly Speed", new Object[0]), LC.b("This speed is not applied while in spectator, use the vanilla mouse scroll feature to adjust speed while spectator", new Object[0]), new atC(this), this.flyModifier.floatValue(), 1.0f, 10.0f, 1.0f), new Zh(LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo()));
        yQ4.a(new Zp(LC.b("Toggle Sprint Keybind", new Object[0]), LC.b("Uses the keybinds below for toggling sprint", new Object[0]), this.toggleKeybind).Q(this.useSeparateToggleButtons), new Zp(LC.b("Fly Boost Keybind", new Object[0]), LC.b("Fly faster depending on the Fly Boost setting while holding down this key", new Object[0]), this.boostKeybind).Q(this.useSeparateFlySpeedButton), !this.getToggleSneak().isEnabled() ? null : new Zp(LC.b("Toggle Sneak Keybind", new Object[0]), LC.b("Uses the keybinds below for toggling sneak", new Object[0]), this.getToggleSneak().getToggleKeybind()).Q(this.useSeparateToggleButtons));
        super.a(yO2, f2);
        return yO2.r(this);
    }

    @Override
    public void reset() {
        for (a a2 : a.values()) {
            a2.reset();
        }
        this.toggleSneakRenderMode = a.CLASSIC;
        this.toggleKeybind.reset();
        this.boostKeybind.reset();
        this.sprintingText = LC.cW("Sprinting");
        this.flyingText = LC.cW("Flying");
        this.warned = false;
        this.indicator.setValue(true);
        this.flyIndicator.setValue(true);
        this.useSeparateToggleButtons.setValue(false);
        this.useSeparateFlySpeedButton.setValue(false);
        this.flyModifier = new MutableDouble(4.0);
        this.getToggleSneak().reset();
        super.reset();
        this.bfz();
    }

    @Override
    public f aDS() {
        if (this.ccT == gb.TEXT) {
            return super.aDS();
        }
        return this.toggleSneakRenderMode.defaultBox;
    }

    private boolean bcw() {
        return this.bYZ;
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        if (event instanceof fq && this.flySpeed.isTrue()) {
            object = db.minecraft.UP();
            if (this.isEnabled()) {
                if (this.flyModifier.doubleValue() > 1.9 && this.bcx()) {
                    this.bZc = true;
                    if (object.YN()) {
                        if ((double)object.YX() != (double)0.05f * this.flyModifier.doubleValue()) {
                            object.ce((float)((double)0.05f * this.flyModifier.doubleValue()));
                        }
                    } else if (object.YX() != 0.05f) {
                        object.ce(0.05f);
                    }
                } else if (this.bZc) {
                    this.bZc = false;
                    object.ce(0.05f);
                }
            } else if (this.bZc) {
                this.bZc = false;
                object.ce(0.05f);
            }
        }
        if (!this.isEnabled()) {
            super.onEvent(event);
            return;
        }
        if (event instanceof fp) {
            object = (fp)event;
            WD wD2 = db.minecraft.getGameSettings().agM();
            if (db.minecraft.US() == null && !db.minecraft.UP().XM()) {
                if (((fp)object).isPressed()) {
                    if (((fp)object).kO() == wD2.getKeyCode()) {
                        if (!this.useSeparateToggleButtons.booleanValue()) {
                            this.sprintingToggle = !this.sprintingToggle;
                        } else if (!this.sprintingToggle) {
                            this.bYZ = true;
                            this.bYY = 0;
                        }
                    } else if (this.useSeparateToggleButtons.booleanValue() && this.toggleKeybind.aa(((fp)object).kO())) {
                        boolean bl2 = this.sprintingToggle = !this.sprintingToggle;
                        if (!this.sprintingToggle) {
                            wD2.setPressed(false);
                        }
                    }
                } else if (((fp)object).kO() == wD2.getKeyCode()) {
                    this.bYZ = false;
                    if (this.bcA()) {
                        ((fp)object).setPressed(true);
                        ((Event)object).setCancelled(true);
                    }
                }
            }
        }
        if (event instanceof fq) {
            object = db.minecraft.getGameSettings().agM();
            if (this.bcw() && db.minecraft.US() == null) {
                this.bYY = Math.min(20, ++this.bYY);
            } else if (!this.bcB()) {
                this.bYY = 0;
            }
            if (this.bcB()) {
                if (this.bcw()) {
                    this.sprintingToggle = false;
                }
                if (!db.minecraft.UP().YK() && !this.bcw()) {
                    this.bYY = 0;
                }
            }
            if (this.bcA()) {
                object.setPressed(true);
            }
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        if (this.flySpeed.isFalse() && db.minecraft.UP() != null) {
            db.minecraft.UP().ce(0.05f);
        }
        if (this.getToggleSneak().bcv().isFalse() && this.indicator.isFalse() && this.flyIndicator.isFalse()) {
            return;
        }
        switch (this.ccT) {
            case TEXT: {
                String string;
                if (this.bcp()) {
                    string = this.bZd ? this.bcm() : this.getToggleSneak().bcm();
                } else {
                    string = this.getToggleSneak().bcm();
                    if (string == null) {
                        string = this.bcm();
                    }
                }
                if (string == null) break;
                this.bYX.setValue(string);
                this.a(bl2, this.bYX);
                break;
            }
            case GRAPHICS: {
                this.aDY();
                if (this.bcm() != null) {
                    this.aUF.c(0.0f, 0.0f, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                }
                if (this.toggleSneakRenderMode.equals((Object)a.CLASSIC)) {
                    this.bcy();
                } else if (this.toggleSneakRenderMode.equals((Object)a.ICONS)) {
                    this.bcz();
                }
                this.aDZ();
            }
        }
    }

    @Override
    public boolean apH() {
        return this.indicator.isTrue() || this.flyIndicator.isTrue();
    }

    private String bcm() {
        return this.X(this.bcC(), this.bcD());
    }

    private String X(String string, String string2) {
        if ("Sprinting".equals(string)) {
            string = LC.translate(string, new Object[0]);
        }
        if ("Flying".equals(string2)) {
            string2 = LC.translate(string2, new Object[0]);
        }
        if (this.bcp()) {
            return LC.b("[{0} (Toggled)]", string);
        }
        if (db.minecraft.UP().YL() && this.flyIndicator.isTrue()) {
            double d2 = this.bcx() && this.flyModifier.doubleValue() > 1.9 ? this.flyModifier.doubleValue() : 1.0;
            return LC.b("[{0} ({1}x Boost)]", string2, String.valueOf(d2));
        }
        if (this.indicator.isFalse()) {
            return null;
        }
        if (this.bcA()) {
            return LC.b("[{0} (Toggled)]", string);
        }
        if (this.bcB()) {
            if (db.minecraft.UP().YK()) {
                if (this.bcw()) {
                    return LC.b("[{0} (Key Held)]", string);
                }
                if (db.minecraft.US() == null) {
                    return LC.b("[{0} (Vanilla)]", string);
                }
            }
        } else if (db.minecraft.UP().YK()) {
            return LC.b("[{0} (Vanilla)]", string);
        }
        return null;
    }

    private boolean bcx() {
        Xv.a a2 = this.useSeparateFlySpeedButton.isTrue() ? this.boostKeybind.mh() : (this.useSeparateToggleButtons.isTrue() ? this.toggleKeybind.mh() : db.jG.dL(db.minecraft.getGameSettings().agM().getKeyCode()));
        return db.jG.k(a2);
    }

    private void bcy() {
        String string;
        boolean bl2 = true;
        if (this.bcp()) {
            string = this.bZd ? this.bcm() : this.getToggleSneak().bcm();
            bl2 = !this.bZd;
        } else {
            string = this.getToggleSneak().bcm();
            if (string == null) {
                string = this.bcm();
                bl2 = false;
            }
        }
        if (string != null) {
            this.a(this.stringRenderId, ab.mp(string), (aCN)(bl2 ? this.getToggleSneak().getGraphicModeSettings().ji() : this.graphicModeSettings.ji()));
        }
    }

    private void bcz() {
        WJ wJ2 = null;
        atm atm2 = this.getToggleSneak();
        aj aj2 = atm2.getGraphicModeSettings().ji();
        aj aj3 = this.graphicModeSettings.ji();
        if (this.bcp()) {
            wJ2 = this.bZd ? this.bZa : this.bZb;
            this.a(15, new cq(this.stringRenderId, ab.mp(LC.b("[Toggled]", new Object[0])), 0.8f, (aCN)(this.bZd ? aj3 : aj2)));
        } else {
            if (atm2.bco()) {
                this.a(15, new cq(this.stringRenderId, ab.mp(LC.b("[Toggled]", new Object[0])), 0.8f, (aCN)aj2));
                wJ2 = this.bZb;
            } else if (atm2.bcr() && db.minecraft.UP().lL()) {
                this.a(15, new cq(this.stringRenderId, ab.mp(LC.b("[Held]", new Object[0])), 0.8f, (aCN)aj2));
                wJ2 = this.bZb;
            }
            if (wJ2 == null) {
                if (this.bcA()) {
                    wJ2 = this.bZa;
                    this.a(15, new cq(this.stringRenderId, ab.mp(LC.b("[Toggled]", new Object[0])), 0.8f, (aCN)aj3));
                } else if (this.bcB()) {
                    if (db.minecraft.UP().YK()) {
                        if (this.bcw()) {
                            this.a(15, new cq(this.stringRenderId, ab.mp(LC.b("[Held]", new Object[0])), 0.8f, (aCN)aj3));
                        } else if (db.minecraft.US() == null) {
                            this.a(15, new cq(this.stringRenderId, ab.mp(LC.b("[Vanilla]", new Object[0])), 0.8f, (aCN)aj3));
                        }
                        wJ2 = this.bZa;
                    }
                } else if (db.minecraft.UP().YK()) {
                    this.a(15, new cq(this.stringRenderId, ab.mp(LC.b("[Vanilla]", new Object[0])), 0.8f, (aCN)aj3));
                    wJ2 = this.bZa;
                }
            }
        }
        if (wJ2 != null) {
            db.iW.adT();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.a(wJ2, 24, 2, 48, 48, 1.0);
        }
    }

    private boolean bcA() {
        return this.sprintingToggle;
    }

    private boolean bcp() {
        return db.getInstance().fD().isOpen() || this.ccN;
    }

    public boolean bcB() {
        return this.bYY >= 10;
    }

    public String bcC() {
        return this.sprintingText;
    }

    public String bcD() {
        return this.flyingText;
    }

    public void ks(String string) {
        float f2;
        float f3;
        if (this.sprintingText.equals(string)) {
            return;
        }
        this.ccN = true;
        String string2 = this.bYX.getPrefix();
        String string3 = this.textModeSettings.jO().getValue().formatString(string2, this.bcm());
        String string4 = this.textModeSettings.jO().getValue().formatString(string2, this.X(string, this.bcD()));
        if (this.graphicModeSettings.iG().isTrue()) {
            f3 = db.badlionFontRenderer.a(string3, 10.0f, h.a.TITLE);
            f2 = db.badlionFontRenderer.a(string4, 10.0f, h.a.TITLE);
        } else {
            f3 = db.minecraft.UO().cq(string3);
            f2 = db.minecraft.UO().cq(string4);
        }
        this.ccN = false;
        double d2 = f2 - f3;
        d2 *= 2.0;
        if (this.box instanceof i) {
            gy.a((i)this.box);
        } else if (this.box == null) {
            this.box = this.aDS().clone();
        }
        this.box.setSize((int)Math.round((double)this.box.getWidth() + d2), this.box.getHeight());
        this.toggleSneakRenderMode.defaultBox.setSize(Math.round(f2 * 2.0f), this.toggleSneakRenderMode.defaultBox.getHeight());
        this.sprintingText = string;
    }

    private void bcE() {
        this.bZc = false;
        UP uP2 = db.minecraft.UP();
        if (uP2 != null) {
            uP2.ce(0.05f);
        }
    }

    private atm getToggleSneak() {
        return db.getInstance().getActiveModProfile().getToggleSneak();
    }

    static /* synthetic */ boolean a(atn atn2, boolean bl2) {
        atn2.bZd = bl2;
        return atn2.bZd;
    }

    static /* synthetic */ atm a(atn atn2) {
        return atn2.getToggleSneak();
    }

    static /* synthetic */ a a(atn atn2, a a2) {
        atn2.toggleSneakRenderMode = a2;
        return atn2.toggleSneakRenderMode;
    }

    static /* synthetic */ MutableBoolean b(atn atn2) {
        return atn2.indicator;
    }

    static /* synthetic */ cx c(atn atn2) {
        return atn2.bZe;
    }

    static /* synthetic */ String a(atn atn2, String string) {
        atn2.sprintingText = string;
        return atn2.sprintingText;
    }

    static /* synthetic */ MutableBoolean d(atn atn2) {
        return atn2.flyIndicator;
    }

    static /* synthetic */ String b(atn atn2, String string) {
        atn2.flyingText = string;
        return atn2.flyingText;
    }

    static /* synthetic */ boolean e(atn atn2) {
        return atn2.warned;
    }

    static /* synthetic */ boolean b(atn atn2, boolean bl2) {
        atn2.warned = bl2;
        return atn2.warned;
    }

    static /* synthetic */ MutableDouble f(atn atn2) {
        return atn2.flyModifier;
    }

    private static enum a {
        CLASSIC(220, 24),
        ICONS(92, 74);

        private final int width;
        private final int height;
        public final f defaultBox;

        private a(int n3, int n4) {
            this.width = n3;
            this.height = n4;
            this.defaultBox = new b(l.TOP_CENTER, 0.5f, 0.0f, n3, n4, 1920, 1080);
        }

        public void reset() {
            this.defaultBox.setSize(this.width, this.height);
        }
    }
}

