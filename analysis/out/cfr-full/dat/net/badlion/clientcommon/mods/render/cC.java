/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zr;
import net.badlion.a.aBP;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.cD;
import net.badlion.clientcommon.mods.render.cE;
import net.badlion.clientcommon.mods.render.cF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.az;
import org.apache.commons.lang3.mutable.MutableInt;

public class cC
extends bF {
    @aBP
    private final az reversed = new az(true);
    @aBP
    private String textModPrefix = "FPS";
    private final transient auh aUF;
    private transient gp bYX = new gp("FPS");
    private final transient MutableInt renderStringId = new MutableInt(-1);

    public cC() {
        super(LC.cW("FPS"), LC.cW("Display your FPS"), false, Yv.POPULAR, Yv.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931760-FPS-Mod");
        this.iconDimension = new aU(114, 70);
        this.names.add("Frames");
        this.a(gb.GRAPHICS, gb.TEXT);
        this.h(new b(l.TOP_RIGHT, 0.9953125f, 0.46944445f, 130.0f, 30.0f, 1920, 1080));
        this.bC(150, 1);
        this.aUF = new auh(this);
        this.ccW = true;
        this.ccY = true;
        this.forceAddMod = true;
    }

    @Override
    public void reset() {
        this.gs(true);
        this.textModPrefix = "FPS";
        this.bYX = new gp(this.textModPrefix);
        this.customModText.bhU();
        this.defaultBox.setSize(130.0f, 30.0f);
        super.reset();
    }

    @Override
    public void init() {
        this.customModText.b(this);
        auf.registerCallback(this, auf.FPS, new cD(this));
        super.init();
        this.gs(this.reversed.booleanValue());
    }

    private void gs(boolean bl2) {
        this.reversed.setValue(bl2);
        if (this.customModText.bic() != null) {
            this.customModText.bic().clear();
        }
        if (bl2) {
            this.customModText.bhM().a(auf.FPS, this.graphicModeSettings.ji().bBe()).d(" " + LC.b("FPS", new Object[0]), this.graphicModeSettings.ji().bBe());
        } else {
            this.customModText.bhM().d(LC.b("FPS", new Object[0]) + " ", this.graphicModeSettings.ji().bBe()).a(auf.FPS, this.graphicModeSettings.ji().bBe());
        }
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        this.a(yO2);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        if (this.ccT == gb.TEXT && this.textModeSettings.jP().isTrue()) {
            yQ2.a(new YN[]{new Zr(LC.cW("Custom Prefix"), this.textModPrefix, new cE(this))});
        }
        super.a(yO2, f2);
        if (this.ccT == gb.GRAPHICS) {
            yQ2.a(new YN[]{new Zh(LC.b("Reversed Order", new Object[0]), this.reversed, new cF(this))});
        }
        return yO2.r(this);
    }

    public int bgf() {
        if (db.getInstance().fD().isOpen()) {
            return 999;
        }
        return db.minecraft.UL();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.customModText.bhQ();
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        int n2 = this.bgf();
        switch (this.ccT) {
            case TEXT: {
                this.bYX.setValue(String.valueOf(n2));
                this.a(this.ccN, this.bYX);
                break;
            }
            case GRAPHICS: {
                boolean bl3;
                String string = this.reversed.isTrue() ? n2 + " FPS" : "FPS: " + n2;
                boolean bl4 = bl3 = this.graphicModeSettings.iG().getValue() != false || !db.jn.Mm() || bl2;
                if (this.customModText.bia()) {
                    this.customModText.bhR();
                    this.c(this.customModText.bhT(), this.customModText.bhS(), bl3);
                    this.customModText.a(this.aUF, bl2);
                } else {
                    this.fd(bl3);
                    this.aUF.c(0.0f, 0.0f, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                    this.a(this.renderStringId, ab.mp(string));
                }
                this.fe(bl3);
                break;
            }
        }
    }

    static /* synthetic */ String a(cC cC2, String string) {
        cC2.textModPrefix = string;
        return cC2.textModPrefix;
    }

    static /* synthetic */ gp a(cC cC2, gp gp2) {
        cC2.bYX = gp2;
        return cC2.bYX;
    }

    static /* synthetic */ void a(cC cC2, boolean bl2) {
        cC2.gs(bl2);
    }
}

