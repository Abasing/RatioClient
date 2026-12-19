/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Locale;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fI;
import net.badlion.a.fJ;
import net.badlion.a.fL;
import net.badlion.a.fM;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render._do;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.dn;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class dm
extends bF {
    @aBP
    private a formatType = a.TEXT;
    @aBP
    private MutableBoolean showPrefix = new MutableBoolean(true);
    @aBP
    private MutableBoolean dynamicSizing = new MutableBoolean(false);
    private transient auh aUF;
    private transient gp bYX = new gp("Uptime");
    private transient MutableInt renderStringId = new MutableInt(-1);
    private transient long cfl = -1L;
    @aBP
    private boolean useNewSize = false;

    public dm() {
        super(LC.cW("Uptime"), LC.cW("Display the time you have been connected to a server/world"), false, new Yv[0]);
        this.iconDimension = new aU(100, 100);
        this.h(new b(l.BOTTOM_RIGHT, 0.5f, 0.8888889f, 130.0f, 30.0f, 1920, 1080));
        this.a(gb.GRAPHICS, gb.TEXT);
        this.bC(150, 1);
        this.ccW = false;
        this.ccY = true;
        this.ccZ = true;
        this.aUF = new auh(this);
    }

    @Override
    public void init() {
        boolean bl2;
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_JOIN);
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
        this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_JOIN);
        this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_DISCONNECT);
        this.customModText.b(this);
        auf.registerCallback(this, auf.UPTIME, new dn(this));
        if (this.customModText.bic() != null) {
            this.customModText.bic().clear();
        }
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
        this.customModText.bhM().d(LC.b("Uptime:", new Object[0]) + " ", this.graphicModeSettings.ji().bBe()).a(auf.UPTIME, this.graphicModeSettings.ji().bBe());
    }

    @Override
    public void reset() {
        this.bYX = new gp("Uptime");
        this.customModText.bhU();
        this.formatType = a.TEXT;
        this.showPrefix.setValue(true);
        this.dynamicSizing.setValue(false);
        this.useNewSize = true;
        this.defaultBox.setSize(130.0f, this.defaultBox.getHeight());
        super.reset();
        this.refreshSettingsPage();
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && event instanceof fC) {
            this.customModText.bhQ();
        }
        if (event instanceof fJ || event instanceof fM) {
            this.cfl = System.currentTimeMillis();
        } else if (event instanceof fI || event instanceof fL) {
            this.cfl = -1L;
        }
        if (this.isEnabled()) {
            super.onEvent(event);
        }
    }

    public String bfX() {
        String string;
        if (this.cfl == -1L) {
            return "";
        }
        long l2 = System.currentTimeMillis() - this.cfl;
        long l3 = l2 / 1000L % 60L;
        long l4 = l2 / 60000L % 60L;
        long l5 = l2 / 3600000L % 24L;
        if (this.formatType == a.DIGITAL) {
            string = String.format(Locale.ROOT, "%02d:%02d:%02d", l5, l4, l3);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            if (l5 > 0L) {
                stringBuilder.append(l5).append("h");
            }
            if (l4 > 0L) {
                if (l5 > 0L) {
                    stringBuilder.append(" ");
                }
                stringBuilder.append(l4).append("m");
            }
            if (l3 > 0L) {
                if (l4 > 0L) {
                    stringBuilder.append(" ");
                }
                stringBuilder.append(l3).append("s");
            }
            string = stringBuilder.toString();
        }
        return string;
    }

    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        if (db.minecraft.kA() != null && this.cfl == -1L) {
            this.cfl = System.currentTimeMillis();
        }
        switch (this.ccT) {
            case TEXT: {
                String string = this.bfX();
                this.bYX.setValue(string);
                this.a(this.ccN, this.bYX);
                break;
            }
            case GRAPHICS: {
                boolean bl3;
                boolean bl4 = db.getInstance().fD().isOpen();
                boolean bl5 = bl3 = !this.graphicModeSettings.iG().isFalse() || !db.jn.Mm() || bl2;
                if (this.customModText.bia()) {
                    this.customModText.bhR();
                    this.c(this.customModText.bhT(), this.customModText.bhS(), bl3);
                    this.customModText.a(this.aUF, bl2);
                } else {
                    int n2;
                    String string = LC.b("Uptime", new Object[0]) + (this.graphicModeSettings.jk().isTrue() ? ":" : "");
                    String string2 = bl4 ? LC.b("Uptime", new Object[0]) : (this.showPrefix.isTrue() ? string + " " + this.bfX() : this.bfX());
                    int n3 = this.dynamicSizing.isFalse() ? (this.formatType == a.TEXT ? 210 : 170) : (n2 = db.minecraft.UO().cq(string2) * 2 + 15);
                    if (bl4) {
                        n2 = this.ayg();
                    } else if (this.bfE()) {
                        n2 += 10;
                    }
                    this.c((int)((double)n2 * (this.getScaleY() / this.getScaleX())), this.ayf(), bl3);
                    this.aUF.c(0.0f, 0.0f, n2, this.ayf(), this.graphicModeSettings.jg());
                    this.a(this.graphicModeSettings.iG().isTrue() ? -1 : 0, 0, (int)((double)n2 * this.getScaleX()), this.getHeight(), new cq(this.renderStringId, string2));
                }
                this.fe(bl3);
                break;
            }
        }
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        this.a(yO2);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        yQ2.a(new YN[]{new Ze<a>(LC.b("Format", new Object[0]), this.formatType, a.values(), new _do(this))});
        if (this.selectedRenderMode == null || this.selectedRenderMode == gb.GRAPHICS) {
            yQ2.a(new YN[]{new Zh(LC.b("Prefix", new Object[0]), this.showPrefix)});
        }
        super.a(yO2, f2, true);
        if (this.selectedRenderMode == null || this.selectedRenderMode == gb.GRAPHICS) {
            yO2.a(YJ.ADVANCED).a(new YN[]{new Zh(LC.b("Dynamic Sizing", new Object[0]), LC.b("Changes the width of the rendered box based on the text length, to leave no extra gaps.", new Object[0]), this.dynamicSizing)});
        }
        return yO2.r(this);
    }

    static /* synthetic */ a a(dm dm2, a a2) {
        dm2.formatType = a2;
        return dm2.formatType;
    }

    public static enum a {
        DIGITAL,
        TEXT;

    }
}

