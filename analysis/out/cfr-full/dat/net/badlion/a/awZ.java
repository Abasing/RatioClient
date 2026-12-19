/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.Wp;
import net.badlion.a.YO;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zs;
import net.badlion.a.aCN;
import net.badlion.a.auh;
import net.badlion.a.awy;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.l;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

class awz {
    private final awy ckQ;
    private final auh aUF;
    private final MutableInt renderStringId;

    awz(awy awy2) {
        this.ckQ = awy2;
        this.aUF = new auh(awy2);
        this.renderStringId = new MutableInt(-1);
        awy2.h(new b(l.BOTTOM_CENTER, 0.204f, 0.5f, 161.0f, 22.0f, 1920, 1080));
        awy2.getGraphicModeSettings().jg().setEnabled(false);
    }

    void b(YO yO2) {
        yO2.fg(LC.b("Options", new Object[0])).a(new Ze<a>(LC.b("Display", new Object[0]), this.ckQ.displayMode, a.values(), a2 -> {
            if (a2 != this.ckQ.displayMode) {
                double d2 = this.ckQ.getScaleX();
                double d3 = this.ckQ.getScaleY();
                this.ckQ.displayMode = a2;
                this.ckQ.h(d2, d3);
            }
        }), new Zh(LC.b("Rounded Corners", new Object[0]), this.ckQ.getGraphicModeSettings().jo()), new Zs(LC.b("Background", new Object[0]), this.ckQ.getGraphicModeSettings().jg()).aoL(), new Zs(LC.b("Background Border", new Object[0]), this.ckQ.getGraphicModeSettings().jh()).aoL());
    }

    void init() {
        this.ckQ.textColor.init();
    }

    void reset() {
        this.ckQ.displayMode = a.ICON;
        this.ckQ.textColor.setColor(-1);
        this.ckQ.textColor.d(aCN.a.STATIC);
        this.ckQ.getGraphicModeSettings().jg().bBf();
        this.ckQ.getGraphicModeSettings().jg().setEnabled(false);
        this.ckQ.getGraphicModeSettings().iG().setValue(false);
    }

    void render() {
        this.ckQ.getGraphicModeSettings().jg().awq();
        this.ckQ.textColor.awq();
        this.ckQ.fd(true);
        int n2 = db.getInstance().fD().isOpen() ? 20 : (int)db.minecraft.UP().YY();
        if (this.ckQ.displayMode == a.ICON) {
            if (n2 > 1) {
                int n3 = n2 / 2;
                int n4 = 8 * n3 + 2;
                if (this.ckQ.getGraphicModeSettings().jg().isEnabled()) {
                    float f2 = 0.0f;
                    switch (this.ckQ.mz().getQuadrant()) {
                        case TOP_CENTER: 
                        case MIDDLE_CENTER: 
                        case BOTTOM_CENTER: {
                            f2 = -((float)this.ckQ.ayg() / 2.0f - (float)n4 / 2.0f);
                            break;
                        }
                        case TOP_RIGHT: 
                        case MIDDLE_RIGHT: 
                        case BOTTOM_RIGHT: {
                            f2 = -(this.ckQ.ayg() - n4);
                        }
                    }
                    this.aUF.c(f2, 0.0f, n4, this.ckQ.ayf(), this.ckQ.getGraphicModeSettings().jg());
                }
                db.iW.aem();
                db.iW.adZ();
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                if (db.getInstance().fr().is1_20_2AndUp()) {
                    Wp wp2 = db.iY.afr();
                    Wp wp3 = db.iY.afq();
                    for (int i2 = 0; i2 < n3; ++i2) {
                        db.minecraft.UM().q(wp2.afC());
                        db.iY.a((double)(8 * i2), 1.0, wp2.x(), wp2.y(), wp2.afD(), wp2.afE(), wp2.afF(), wp2.afG());
                        db.minecraft.UM().q(wp3.afC());
                        db.iY.a((double)(8 * i2), 1.0, wp3.x(), wp3.y(), wp3.afD(), wp3.afE(), wp3.afF(), wp3.afG());
                    }
                } else {
                    db.minecraft.UM().q(db.iY.afp());
                    for (int i3 = 0; i3 < n3; ++i3) {
                        db.iY.c(8 * i3, 1, 16.0f, 27.0f, 9, 9, 256.0f, 256.0f);
                        db.iY.c(8 * i3, 1, 52.0f, 27.0f, 9, 9, 256.0f, 256.0f);
                    }
                }
            }
        } else {
            float f3 = 2.0f * (float)this.ckQ.getScaleY();
            int n5 = !this.ckQ.getGraphicModeSettings().iG().booleanValue() ? (int)((float)db.minecraft.UO().cq(String.valueOf(n2)) * f3) : (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0f * f3, String.valueOf(n2));
            if (n5 > this.ckQ.ayg()) {
                n5 = this.ckQ.ayg();
            }
            this.aUF.c(0.0f, 0.0f, n5, this.ckQ.ayf(), this.ckQ.getGraphicModeSettings().jg());
            this.ckQ.a((int)((double)n5 * this.ckQ.getScaleX()), this.ckQ.getHeight(), new cq(this.renderStringId, String.valueOf(n2), 0.4f, this.ckQ.textColor));
        }
        this.ckQ.fe(true);
    }

    static enum a {
        ICON(82, 11),
        NUMBER(14, 10);

        final f defaultBox;

        private a(int n3, int n4) {
            this.defaultBox = new b(l.MIDDLE_CENTER, 0.5f, 0.5f, n3, n4, 1920, 1080);
        }
    }
}

