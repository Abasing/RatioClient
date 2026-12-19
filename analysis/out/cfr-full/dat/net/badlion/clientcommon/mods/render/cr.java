/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aub;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.eN;
import net.badlion.a.eS;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.cs;
import net.badlion.clientcommon.mods.render.ct;
import net.badlion.clientcommon.mods.render.cu;
import net.badlion.clientcommon.mods.render.cv;
import net.badlion.clientcommon.mods.render.cw;
import net.badlion.clientcommon.mods.render.cx;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.aj;
import net.badlion.clientcommon.util.az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class cr
extends bF {
    @aBP
    private a button = a.LMB;
    @aBP
    private final az reversed = new az(true);
    @aBP
    private final az showDecimal = new az(false);
    @aBP
    @aBX(bpW="3.5")
    private final az removeCpsText = new az(false);
    @aBP
    private String customPrefix = "CPS";
    @aBP
    private final aj combinedSeparatorColor = new aj(-1);
    @aBP
    private final MutableBoolean ignoreCancelledClicks = new MutableBoolean(true);
    private final transient auh aUF = new auh(this);
    private transient gp bYX = new gp("CPS");
    private final transient MutableInt cdM = new MutableInt(-1);
    private final transient MutableInt cdN = new MutableInt(-1);
    private final transient MutableInt cdO = new MutableInt(-1);
    private final transient MutableInt cdP = new MutableInt(-1);
    private final transient MutableInt cdQ = new MutableInt(-1);
    private transient aub cdR;
    private transient aub cdS;

    public cr() {
        super(LC.cW("CPS"), LC.cW("Display your clicks per second"), false, Yv.POPULAR, Yv.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991659-CPS-Mod");
        this.names.add("Clicks Per Second");
        this.a(gb.GRAPHICS, gb.TEXT);
        this.h(new b(l.TOP_RIGHT, 0.9953125f, 0.56666666f, 130.0f, 30.0f, 1920, 1080));
        this.bC(200, 1);
        this.ccW = true;
        this.ccY = true;
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.CLICK_MOUSE);
        this.registerEvent(net.badlion.clientcommon.event.a.CANCELLED_CLICK_MOUSE);
        this.customModText.b(this);
        auf.registerCallback(this, a.LMB.getTextVariable(), new cs(this));
        auf.registerCallback(this, auf.CPS_SEPARATOR, new ct(this));
        auf.registerCallback(this, a.RMB.getTextVariable(), new cu(this));
        this.cdR = new aub(a.LMB.ordinal(), this.showDecimal);
        this.cdS = new aub(a.RMB.ordinal(), this.showDecimal);
        this.cdR.bhF();
        this.cdS.bhF();
        boolean bl2 = db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        super.init();
        this.customModText.bhM().a(a.LMB.getTextVariable(), this.graphicModeSettings.ji().bBe()).a(auf.CPS_SEPARATOR, this.graphicModeSettings.ji().bBe()).a(a.RMB.getTextVariable(), this.graphicModeSettings.ji().bBe()).d(" CPS", this.graphicModeSettings.ji().bBe());
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        this.a(yO2);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        YQ yQ3 = yO2.a(YJ.COLOR);
        yQ2.a(new YN[]{new Ze<a>(LC.b("CPS Type", new Object[0]), this.button, a.values(), new cv(this))});
        this.ccX = true;
        YQ yQ4 = yO2.a(YJ.ADVANCED);
        yQ4.a(new Zh(LC.b("Show Decimal", new Object[0]), this.showDecimal), new Zh(LC.b("Ignore Cancelled Clicks", new Object[0]), this.ignoreCancelledClicks));
        if (!db.eX()) {
            yQ4.a(new YN[]{new Zh(LC.b("Badlion Font", new Object[0]), this.ccT == gb.TEXT ? this.textModeSettings.iG() : this.graphicModeSettings.iG(), new cw(this))});
            yQ4.a(new YN[]{new Zh(LC.b("Vanilla Font", new Object[0]), this.ccT == gb.TEXT ? this.textModeSettings.jq() : this.graphicModeSettings.jq(), new cx(this))});
        }
        if (this.ccT == gb.GRAPHICS) {
            yQ4.a(new Zh(LC.b("Reverse Text", new Object[0]), this.reversed), new Zh(LC.b("Remove CPS Text", new Object[0]), this.removeCpsText));
        }
        super.a(yO2, f2);
        yQ3.a(new YN[]{new Zj(LC.b("Separator", new Object[0]), this.combinedSeparatorColor)});
        return yO2.r(this);
    }

    @Override
    public void reset() {
        this.bC(140, 1);
        this.button = a.LMB;
        this.reversed.setValue(true);
        this.showDecimal.setValue(false);
        this.customPrefix = "CPS";
        this.combinedSeparatorColor.setColor(-1);
        this.combinedSeparatorColor.d(aCN.a.STATIC);
        this.removeCpsText.setValue(false);
        this.customModText.bhU();
        this.defaultBox.setSize(130.0f, 30.0f);
        this.ignoreCancelledClicks.setValue(true);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fq) {
            this.customModText.bhQ();
            if (this.combinedSeparatorColor != null) {
                this.combinedSeparatorColor.awq();
            }
            if (this.cdR != null) {
                this.cdR.Cz();
            }
            if (this.cdS != null) {
                this.cdS.Cz();
            }
        }
        if (event instanceof eS && (this.ignoreCancelledClicks.isFalse() || !(event instanceof eN))) {
            eS eS2 = (eS)event;
            if (this.cdR != null) {
                this.cdR.a(eS2);
            }
            if (this.cdS != null) {
                this.cdS.a(eS2);
            }
        }
        super.onEvent(event);
    }

    public String a(a a2) {
        if (a2 == a.COMBINED) {
            double d2 = this.cdR.bhG();
            double d3 = this.cdS.bhG();
            return this.showDecimal.booleanValue() ? d2 + " " + '\u2758' + " " + d3 : (int)d2 + " " + '\u2758' + " " + (int)d3;
        }
        double d4 = db.getInstance().fD().isOpen() ? 99.0 : (a2 == a.LMB ? this.cdR.bhG() : this.cdS.bhG());
        return this.showDecimal.booleanValue() ? String.valueOf(d4) : String.valueOf((int)d4);
    }

    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        String string = this.a(this.button);
        switch (this.ccT) {
            case TEXT: {
                this.bYX.setValue(this.getTextModeSettings().iG().getValue() != false ? string.replace('\u2758', 'I') : string);
                this.a(this.ccN, this.bYX);
                break;
            }
            case GRAPHICS: {
                boolean bl3;
                String string2 = this.reversed.booleanValue() ? string + (this.removeCpsText.isFalse() ? " CPS" : "") : (this.removeCpsText.isTrue() ? "" : (this.button == a.COMBINED ? "CPS " : "CPS: ")) + string;
                boolean bl4 = this.graphicModeSettings.iG().getValue();
                boolean bl5 = bl3 = bl4 || !db.jn.Mm() || bl2;
                if (this.customModText.bia()) {
                    this.customModText.bhR();
                    this.c(this.customModText.bhT(), this.customModText.bhS(), bl3);
                    this.customModText.a(this.aUF, bl2);
                } else {
                    this.fd(bl3);
                    this.aUF.c(0.0f, 0.0f, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                    if (this.button == a.COMBINED) {
                        float f2;
                        float f3;
                        boolean bl6 = this.bfE();
                        boolean bl7 = this.ccY;
                        this.ccY = false;
                        float f4 = this.graphicModeSettings.js().getValue().floatValue() * 2.0f * (float)this.getScaleY();
                        if (!bl4) {
                            f3 = (float)db.minecraft.UO().abU() * f4;
                            f2 = (float)db.minecraft.UO().cq(string2) * f4;
                        } else {
                            f3 = f4 * 11.0f;
                            f2 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f3, string2.replace("\u2758", "I"));
                        }
                        double d2 = this.cdR.bhG();
                        double d3 = this.cdS.bhG();
                        String string3 = (this.reversed.booleanValue() ? "" : (this.removeCpsText.isTrue() ? "" : "CPS ")) + (this.showDecimal.booleanValue() ? d2 + "" : (int)d2 + "") + " ";
                        String string4 = !bl4 ? "\u2758" : "I";
                        String string5 = " " + (this.showDecimal.booleanValue() ? d3 + "" : (int)d3 + "") + (this.reversed.booleanValue() ? (this.removeCpsText.isFalse() ? " CPS" : "") : "");
                        float f5 = (float)this.getWidth() / 2.0f;
                        float f6 = (float)this.getHeight() / 2.0f;
                        float f7 = f2 / 2.0f;
                        float f8 = f3 / 2.0f;
                        aF.glPushMatrix();
                        aF.glTranslatef((f5 - f7) / (float)this.getScaleX(), (f6 - f8) / (float)this.getScaleY(), 0.0f, bl3);
                        if (!bl4) {
                            aF.glTranslatef(0.0f, f4 / 2.0f / (float)this.getScaleY(), 0.0f, bl3);
                        }
                        float f9 = 0.0f;
                        if (bl6) {
                            this.a(this.cdP, f9 - 4.0f, 0.0f, "[", (aCN)this.graphicModeSettings.jj());
                        }
                        f9 += this.a(this.cdM, f9, 0.0f, string3, (aCN)this.graphicModeSettings.ji());
                        f9 += this.a(this.cdN, f9, 0.0f, string4, (aCN)this.combinedSeparatorColor);
                        float f10 = this.a(this.cdO, f9, 0.0f, string5, (aCN)this.graphicModeSettings.ji());
                        if (bl6) {
                            this.a(this.cdQ, f9 + f10, 0.0f, "]", (aCN)this.graphicModeSettings.jj());
                        }
                        aF.glPopMatrix();
                        this.ccY = bl7;
                    } else {
                        this.a(this.cdM, ab.mp(string2));
                    }
                }
                this.fe(bl3);
                break;
            }
        }
    }

    public a bfZ() {
        return this.button;
    }

    public az bga() {
        return this.reversed;
    }

    public az bgb() {
        return this.showDecimal;
    }

    public String bgc() {
        return this.customPrefix;
    }

    public void kD(String string) {
        this.customPrefix = string;
    }

    public void a(gp gp2) {
        this.bYX = gp2;
    }

    public aCN bgd() {
        return this.combinedSeparatorColor;
    }

    static /* synthetic */ a a(cr cr2, a a2) {
        cr2.button = a2;
        return cr2.button;
    }

    public static enum a {
        LMB(LC.cW("LMB"), auf.LMB_CPS),
        RMB(LC.cW("RMB"), auf.RMB_CPS),
        COMBINED(LC.cW("LMB/RMB"), auf.COMBINED_CPS);

        private final String display;
        private final auf textVariable;

        private a(String string2, auf auf2) {
            this.display = string2;
            this.textVariable = auf2;
        }

        public String getDisplay() {
            return LC.translate(this.display, new Object[0]);
        }

        public auf getTextVariable() {
            return this.textVariable;
        }

        public String toString() {
            return this.display;
        }
    }
}

