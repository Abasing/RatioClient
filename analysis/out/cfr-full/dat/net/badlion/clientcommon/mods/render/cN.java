/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.VJ;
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
import net.badlion.a.fJ;
import net.badlion.a.fM;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.co;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class cn
extends bF {
    @aBP
    private az showIcon = new az(true);
    private transient auh aUF;
    private transient gp bYX = new gp("IP");
    private transient MutableInt bIW = new MutableInt(-1);
    private transient boolean cdF;
    private transient String cdG;
    private transient VJ cdH;
    private transient long cdI = -1L;
    private transient int cdJ = 0;
    @aBP
    private boolean useNewSize = false;

    public cn() {
        super(LC.cW("Server Address"), LC.cW("Shows the current server address"), false, new Yv[0]);
        this.iconDimension = new aU(98, 46);
        this.names.addAll(Arrays.asList("IP Address", "IP Display"));
        this.a(gb.GRAPHICS, gb.TEXT);
        this.h(new b(l.BOTTOM_LEFT, 0.0f, 0.96666664f, 200.0f, 30.0f, 1920, 1080));
        this.bC(170, 1);
        this.aUF = new auh(this);
        this.ccW = true;
        this.ccY = true;
    }

    @Override
    public void setEnabled(boolean bl2) {
        boolean bl3 = this.isEnabled();
        super.setEnabled(bl2);
        if (bl2 && !bl3) {
            this.cdF = true;
            this.cdI = System.currentTimeMillis();
        } else if (!bl2 && bl3) {
            this.bfY();
            this.cdI = -1L;
        }
        this.cdJ = 0;
    }

    @Override
    public void init() {
        boolean bl2;
        this.registerEvent(a.SERVER_JOIN);
        this.registerEvent(a.SINGLEPLAYER_JOIN);
        this.customModText.b(this);
        auf.registerCallback(this, auf.SERVER_IP, new co(this));
        boolean bl3 = bl2 = db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        if (bl2) {
            this.useNewSize = true;
        }
        if (this.useNewSize) {
            this.defaultBox.setSize(this.defaultBox.getWidth(), 30.0f);
        } else {
            this.defaultBox.setSize(this.defaultBox.getWidth(), 37.0f);
        }
        super.init();
        this.customModText.bhM().a(auf.SERVER_IP, this.graphicModeSettings.ji().bBe());
    }

    @Override
    public void reset() {
        this.showIcon.setValue(true);
        this.customModText.bhU();
        this.useNewSize = true;
        this.defaultBox.setSize(200.0f, 30.0f);
        super.reset();
    }

    public String bfW() {
        return db.minecraft.Vy();
    }

    public String bfX() {
        return this.bfW();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        this.a(yO2);
        if (this.ccT == gb.GRAPHICS) {
            yO2.a(YJ.GENERAL).a(new YN[]{new Zh(LC.b("Icon", new Object[0]), this.showIcon)});
        }
        super.a(yO2, f2);
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.customModText.bhQ();
        } else if (event instanceof fJ) {
            this.cdF = true;
        } else if (event instanceof fM) {
            this.cdI = -1L;
            this.cdJ = 0;
            this.bfY();
        } else if (event instanceof fq) {
            if (this.cdF) {
                if (!"Not Connected".equals(this.bfW()) && !"Singleplayer".equals(this.bfW())) {
                    this.cdF = false;
                    this.bfY();
                    this.cdI = System.currentTimeMillis();
                    this.cdJ = 0;
                    BufferedImage bufferedImage = db.jf.ei(this.bfW());
                    if (bufferedImage != null) {
                        this.cdG = db.jl.bAb();
                        db.jl.e(this.cdG, bufferedImage);
                    } else {
                        VJ vJ2 = null;
                        for (VJ vJ3 : db.jf.adq()) {
                            if (!vJ3.Vy().equals(this.bfW())) continue;
                            vJ2 = vJ3;
                            break;
                        }
                        if (vJ2 == null) {
                            vJ2 = db.jf.o("Server", this.bfW());
                        }
                        this.cdH = vJ2;
                        db.jf.c(vJ2);
                    }
                }
            } else if (this.cdG == null && this.cdH != null) {
                BufferedImage bufferedImage = this.cdH.adf();
                if (bufferedImage == null) {
                    bufferedImage = db.jf.ei(this.bfW());
                }
                if (bufferedImage != null) {
                    this.cdG = db.jl.bAb();
                    db.jl.e(this.cdG, bufferedImage);
                } else if (this.cdJ != 3) {
                    long l2 = System.currentTimeMillis();
                    if (this.cdI != -1L && l2 - this.cdI >= 1500L) {
                        db.jf.c(this.cdH);
                        this.cdI = l2;
                        ++this.cdJ;
                    }
                }
            }
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        boolean bl3 = db.getInstance().fD().isOpen();
        switch (this.ccT) {
            case TEXT: {
                if (bl3) {
                    this.bYX.setValue("Server IP");
                } else {
                    this.bYX.setValue(this.bfX());
                }
                this.a(bl2, this.bYX);
                break;
            }
            case GRAPHICS: {
                int n2;
                boolean bl4 = this.showIcon.isTrue() && this.cdG != null;
                boolean bl5 = this.graphicModeSettings.iG().getValue();
                String string = this.bfX();
                if (bl3) {
                    bl4 = false;
                    n2 = this.ayg();
                    string = "Server IP";
                } else {
                    if (!bl5) {
                        n2 = db.minecraft.UO().cq(string);
                    } else {
                        float f2 = 2.0f * (float)this.getScaleY();
                        n2 = (int)(db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0f * f2, string) / f2);
                    }
                    n2 = n2 * 2 + 13;
                    n2 += bl4 ? this.ayf() : 0;
                    if (this.bfE()) {
                        n2 += 9;
                    }
                }
                boolean bl6 = !this.graphicModeSettings.iG().isFalse() || !db.jn.Mm() || bl2 || bl4;
                this.c((int)((double)n2 * (this.getScaleY() / this.getScaleX())), this.ayf(), bl6);
                if (this.customModText.bia()) {
                    this.customModText.hg(bl4 ? 14 : 0);
                    this.customModText.bhR();
                    this.customModText.hf(bl4 ? 5 : 0);
                    this.customModText.a(this.aUF, bl2, bl4 ? 13 : 0, bl4 ? -3 : 0);
                } else {
                    this.aUF.c(0.0f, 0.0f, n2, this.ayf(), this.graphicModeSettings.jg());
                    int n3 = bl4 ? 7 : 0;
                    this.a(n3, 0, (int)((double)n2 * this.getScaleX()), this.getHeight(), new cq(this.bIW, string));
                }
                if (bl4 && db.jl.lZ(this.cdG)) {
                    double d2 = this.graphicModeSettings.jh().isEnabled() ? (double)this.graphicModeSettings.jt() / ((this.getScaleX() + this.getScaleY()) / 2.0) : 0.0;
                    double d3 = d2 - 0.5;
                    double d4 = (double)(this.customModText.bia() ? this.customModText.bhS() : this.ayf()) / 2.0 - (double)this.ayf() / 2.0 + d2;
                    double d5 = (double)this.ayf() - d2 * 2.0;
                    db.iW.adZ();
                    db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    db.iY.a(d3, d4, 0.0, 0.0, d5, d5, d5, d5);
                    db.iW.aea();
                }
                this.fe(bl6);
            }
        }
    }

    private void bfY() {
        this.cdH = null;
        if (this.cdG != null) {
            db.jl.mg(this.cdG);
            this.cdG = null;
        }
    }
}

