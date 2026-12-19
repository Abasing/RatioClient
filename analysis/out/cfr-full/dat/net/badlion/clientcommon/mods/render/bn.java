/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Arrays;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Zl;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.bo;
import net.badlion.clientcommon.mods.render.bp;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.ce;
import org.apache.commons.lang3.mutable.MutableInt;

public class bn
extends bF {
    private final transient auh aUF;
    private final transient gp bYX = new gp("Online players");
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private final transient int ccc = 10;
    private transient int ccd;
    private transient ce cce;
    private transient int ccf = 0;

    public bn() {
        super(LC.cW("Player Counter"), LC.cW("Shows the amount of online players on the current server."), false, new Yv[0]);
        this.iconDimension = new aU(98, 46);
        this.names.addAll(Arrays.asList("Population", "Online"));
        this.a(gb.GRAPHICS, gb.TEXT);
        this.h(new b(l.BOTTOM_LEFT, 0.390625f, 0.96666664f, 320.0f, 30.0f, 1920, 1080));
        this.bC(260, 1);
        this.aUF = new auh(this);
        this.ccW = false;
        this.ccY = true;
        this.ccZ = true;
    }

    @Override
    public void init() {
        this.customModText.b(this);
        auf.registerCallback(this, auf.PLAYER_COUNTER, new bo(this));
        super.init();
        this.customModText.bhM().d("Player Counter: ", this.graphicModeSettings.ji().bBe()).a(auf.PLAYER_COUNTER, this.graphicModeSettings.ji().bBe());
        if (this.graphicModeSettings.js().getValue().floatValue() > 1.3f) {
            this.graphicModeSettings.js().setValue(Float.valueOf(1.3f));
        }
        this.registerEvent(a.TICK_EVENT);
    }

    @Override
    public void reset() {
        this.customModText.bhU();
        this.defaultBox.setSize(320.0f, 30.0f);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        this.a(yO2);
        super.a(yO2, f2);
        yO2.a(YJ.ADVANCED).a((YN<?, ?>)new Zl(LC.b("Text Size", new Object[0]), new bp(this), this.graphicModeSettings.js().getValue().floatValue(), 0.2f, 1.3f, 0.1f));
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (this.cce == null) {
            this.cce = new ce();
        }
        if (event instanceof fT) {
            ++this.ccf;
            if (++this.ccf > this.ccc * 20) {
                this.ccf = 0;
                if (this.bfb()) {
                    db.jp.l(this.cce);
                } else {
                    this.cce.ccd = this.bfc() ? db.minecraft.UY().acT().size() : 1;
                }
            }
        }
        if (event instanceof fC) {
            this.customModText.bhQ();
        }
        if (event instanceof fq && this.bfb()) {
            this.ccd = this.cce.ccd;
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        switch (this.ccT) {
            case TEXT: {
                String string = this.bfa() ? LC.b("loading..", new Object[0]) : this.beZ();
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
                    String string = LC.b("Online Players{0} {1}", this.graphicModeSettings.jk().isTrue() ? ":" : "", this.bfa() ? LC.b("loading..", new Object[0]) : this.beZ());
                    this.aUF.c(0.0f, 0.0f, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                    this.a(this.renderStringId, ab.mp(string));
                }
                this.fe(bl3);
                break;
            }
        }
    }

    public String beZ() {
        if (db.getInstance().fD().isOpen()) {
            return "100,000";
        }
        int n2 = this.cce.ccd;
        String string = this.cce.ccd + "";
        if (n2 > 100 && n2 < 10000) {
            string = string.charAt(0) + "," + string.substring(1);
        } else if (n2 >= 10000 && n2 < 100000) {
            string = string.substring(0, 2) + "," + string.substring(2);
        } else if (n2 >= 100000 && n2 < 1000000) {
            string = string.substring(0, 3) + "," + string.substring(3);
        } else if (n2 >= 1000000 && n2 < 10000000) {
            string = string.charAt(0) + "," + string.substring(1, 4) + "," + string.substring(4);
        }
        return string;
    }

    private boolean bfa() {
        return this.cce.ccd == 0 && this.bfb();
    }

    private boolean bfb() {
        String string = db.minecraft.Vy();
        return !string.equals("Not Connected") && !string.equals("Realms") && !string.equals("Singleplayer") && !string.equals("LAN");
    }

    private boolean bfc() {
        String string = db.minecraft.Vy();
        return string.equals("LAN");
    }
}

