/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.commons.lang3.time.FastDateFormat
 */
package net.badlion.clientcommon.mods.render;

import java.util.Date;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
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
import net.badlion.clientcommon.mods.render.N;
import net.badlion.clientcommon.mods.render.O;
import net.badlion.clientcommon.mods.render.P;
import net.badlion.clientcommon.mods.render.Q;
import net.badlion.clientcommon.mods.render.R;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.commons.lang3.time.FastDateFormat;

public class M
extends bF {
    private static final FastDateFormat caG = FastDateFormat.getInstance((String)"hh");
    private static final FastDateFormat caH = FastDateFormat.getInstance((String)"HH");
    private static final FastDateFormat caI = FastDateFormat.getInstance((String)"mm");
    private static final FastDateFormat caJ = FastDateFormat.getInstance((String)"a");
    @aBP
    private final MutableBoolean format24Hour = new MutableBoolean(false);
    private final transient auh aUF;
    private final transient gp bYX = new gp("Clock");
    private transient FastDateFormat caK;
    private final transient MutableInt renderStringId = new MutableInt(-1);
    @aBP
    private boolean useNewSize = false;

    public M() {
        super(LC.cW("Clock"), LC.cW("Display the time"), false, new Yv[0]);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931620-Clock-Mod");
        this.iconDimension = new aU(81, 79);
        this.names.add("Time");
        this.h(new b(l.TOP_RIGHT, 0.9953125f, 0.66944444f, 130.0f, 30.0f, 1920, 1080));
        this.bC(170, 1);
        this.a(gb.GRAPHICS, gb.TEXT);
        this.q(this.format24Hour.booleanValue(), false);
        this.aUF = new auh(this);
        this.ccW = true;
        this.ccY = true;
    }

    @Override
    public void reset() {
        this.format24Hour.setValue(false);
        this.customModText.bhU();
        this.defaultBox.setSize(130.0f, 30.0f);
        this.useNewSize = true;
        super.reset();
    }

    @Override
    public void init() {
        boolean bl2;
        this.customModText.b(this);
        auf.registerCallback(this, auf.HOUR12, new N(this));
        auf.registerCallback(this, auf.HOUR24, new O(this));
        auf.registerCallback(this, auf.MINUTE, new P(this));
        auf.registerCallback(this, auf.AM_PM, new Q(this));
        boolean bl3 = bl2 = db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        if (bl2) {
            this.useNewSize = true;
        }
        if (this.useNewSize) {
            this.defaultBox.setSize(130.0f, this.defaultBox.getHeight());
        } else {
            this.defaultBox.setSize(150.0f, this.defaultBox.getHeight());
        }
        super.init();
        this.q(this.format24Hour.booleanValue(), false);
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        this.a(yO2);
        super.a(yO2, f2);
        yO2.a(YJ.GENERAL).a(new YN[]{new Zh(LC.b("24 Hour", new Object[0]), this.format24Hour, new R(this))});
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.customModText.bhQ();
        }
        super.onEvent(event);
    }

    private void q(boolean bl2, boolean bl3) {
        if (bl2) {
            if (this.customModText.bic() != null) {
                this.customModText.bic().clear();
            }
            this.customModText.bhM().a(auf.HOUR24, this.graphicModeSettings.ji().bBe()).d(":", this.graphicModeSettings.ji().bBe()).a(auf.MINUTE, this.graphicModeSettings.ji().bBe());
            this.caK = FastDateFormat.getInstance((String)"HH:mm");
        } else {
            if (this.customModText.bic() != null) {
                this.customModText.bic().clear();
            }
            this.customModText.bhM().a(auf.HOUR12, this.graphicModeSettings.ji().bBe()).d(":", this.graphicModeSettings.ji().bBe()).a(auf.MINUTE, this.graphicModeSettings.ji().bBe()).d(" ", this.graphicModeSettings.ji().bBe()).a(auf.AM_PM, this.graphicModeSettings.ji().bBe());
            this.caK = FastDateFormat.getInstance((String)"hh:mm a");
        }
        if (bl3) {
            this.customModText.aE(null);
        }
    }

    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        String string = this.caK.format(new Date()).toUpperCase(Locale.ROOT);
        switch (this.ccT) {
            case TEXT: {
                this.bYX.setValue(string);
                this.a(bl2, this.bYX);
                break;
            }
            case GRAPHICS: {
                boolean bl3;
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

    static /* synthetic */ FastDateFormat bdM() {
        return caG;
    }

    static /* synthetic */ FastDateFormat bdN() {
        return caH;
    }

    static /* synthetic */ FastDateFormat bdO() {
        return caI;
    }

    static /* synthetic */ FastDateFormat bdP() {
        return caJ;
    }

    static /* synthetic */ void a(M m2, boolean bl2, boolean bl3) {
        m2.q(bl2, bl3);
    }
}

