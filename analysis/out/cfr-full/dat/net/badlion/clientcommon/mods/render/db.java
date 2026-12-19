/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.text.DecimalFormat;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yr;
import net.badlion.a.Yv;
import net.badlion.a.Zp;
import net.badlion.a.Zr;
import net.badlion.a.aBP;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.gp;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.dc;
import net.badlion.clientcommon.mods.render.dd;
import net.badlion.clientcommon.mods.render.de;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class db
extends bF {
    private final transient DecimalFormat ccF = new DecimalFormat("0.00");
    @aBP
    private String textModPrefix = "Time";
    @aBP
    private final Xv.a activateKey = Xv.a.KEY_L;
    @aBP
    private boolean migratedKeys = false;
    @aBP
    private final gm activateKeybind = new gm(Xv.a.KEY_L, false, false, false);
    @aBP
    private final MutableBoolean activated = new MutableBoolean(false);
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private final transient auh aUF;
    private transient gp bYX = new gp(LC.cW("Time"), true);
    private transient int cbo;
    private transient boolean ceN;
    @aBP
    private boolean useNewSize = false;

    public db() {
        super(LC.cW("Stopwatch"), LC.cW("Records passed time"), false, new Yv[0]);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013976379-StopWatch-Mod");
        this.iconDimension = new aU(71, 82);
        this.a(gb.GRAPHICS, gb.TEXT);
        this.h(new b(l.TOP_RIGHT, 0.578f, 0.655f, 130.0f, 30.0f, 1920, 1080));
        this.bC(200, 1);
        this.aUF = new auh(this);
        this.ccW = true;
        this.ccY = true;
        this.forceNoLiteIcon = true;
    }

    @Override
    public void reset() {
        this.bC(110, 1);
        this.textModPrefix = "Time";
        this.bYX = new gp(LC.translate(this.textModPrefix, new Object[0]));
        this.customModText.bhU();
        this.defaultBox.setSize(130.0f, 30.0f);
        this.useNewSize = true;
        this.activateKeybind.reset();
        super.reset();
    }

    @Override
    public void init() {
        boolean bl2;
        this.customModText.b(this);
        auf.registerCallback(this, auf.STOPWATCH, new dc(this));
        boolean bl3 = bl2 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        if (bl2) {
            this.useNewSize = true;
        }
        if (this.useNewSize) {
            this.defaultBox.setSize(130.0f, this.defaultBox.getHeight());
        } else {
            this.defaultBox.setSize(150.0f, this.defaultBox.getHeight());
        }
        super.init();
        this.customModText.bhM().a(auf.STOPWATCH, this.graphicModeSettings.ji().bBe()).d("s", this.graphicModeSettings.ji().bBe());
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.activateKeybind.b(this.activateKey);
            this.migratedKeys = true;
        }
        this.activateKeybind.c(Xv.a.KEY_L);
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("Stopwatch", new Object[0]), LC.b("Start / Stop Key", new Object[0]), this.activateKeybind, new dd(this)));
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        this.a(yO2);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        yQ2.a(new YN[]{new Zp(LC.b("Start / Stop", new Object[0]), this.activateKeybind)});
        if (this.ccT == gb.TEXT && this.textModeSettings.jP().getValue().booleanValue()) {
            yQ2.a(new YN[]{new Zr(LC.b("Custom Prefix:", new Object[0]), this.textModPrefix, new de(this))});
        }
        super.a(yO2, f2);
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.customModText.bhQ();
        }
        if (this.isEnabled() && event instanceof fq) {
            if (this.activated.getValue().booleanValue()) {
                ++this.cbo;
            }
            if (!this.ceN && this.activated.getValue().booleanValue()) {
                this.cbo = 0;
            }
            this.ceN = this.activated.getValue();
        }
        super.onEvent(event);
    }

    public String bgs() {
        double d2 = (double)this.cbo / 20.0;
        return this.ccF.format(d2);
    }

    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        switch (this.ccT) {
            case TEXT: {
                String string = this.bgs();
                this.bYX.setValue(string);
                this.a(this.ccN, this.bYX);
                break;
            }
            case GRAPHICS: {
                boolean bl3;
                boolean bl4 = bl3 = this.graphicModeSettings.iG().getValue() != false || !net.badlion.a.db.jn.Mm() || bl2;
                if (this.customModText.bia()) {
                    this.customModText.bhR();
                    this.c(this.customModText.bhT(), this.customModText.bhS(), bl3);
                    this.customModText.a(this.aUF, bl2);
                } else {
                    this.fd(bl3);
                    double d2 = (double)this.cbo / 20.0;
                    String string = LC.b("{0}s", this.ccF.format(d2));
                    this.aUF.c(0.0f, 0.0f, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                    this.a(this.renderStringId, ab.mp(string));
                }
                this.fe(bl3);
            }
        }
    }

    static /* synthetic */ MutableBoolean a(db db2) {
        return db2.activated;
    }

    static /* synthetic */ String a(db db2, String string) {
        db2.textModPrefix = string;
        return db2.textModPrefix;
    }

    static /* synthetic */ gp a(db db2, gp gp2) {
        db2.bYX = gp2;
        return db2.bYX;
    }
}

