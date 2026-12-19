/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import net.badlion.a.LC;
import net.badlion.a.Wf;
import net.badlion.a.Wj;
import net.badlion.a.XC;
import net.badlion.a.XG;
import net.badlion.a.Xv;
import net.badlion.a.Yl;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aHf;
import net.badlion.a.aKm;
import net.badlion.a.auh;
import net.badlion.a.avL;
import net.badlion.a.ava;
import net.badlion.a.b;
import net.badlion.a.dO;
import net.badlion.a.db;
import net.badlion.a.eN;
import net.badlion.a.eS;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.fp;
import net.badlion.a.fq;
import net.badlion.a.gI;
import net.badlion.a.gb;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.keystrokes.animations.KeystrokesAnimationConfig;
import net.badlion.clientcommon.mods.render.keystrokes.animations.d;
import net.badlion.clientcommon.mods.render.keystrokes.animations.e;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.aj;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.cq;
import net.badlion.clientcommon.util.h;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class avo
extends bF
implements aHf {
    private static final Wj ciA = new Wj().c(false, false, false, false);
    private static final Wj ciB = new Wj().dQ(true).dl(519);
    @aBP
    private int keyBindCode;
    @aBP
    private int id;
    @aBP
    private a keyType;
    @aBP
    private ava.a cpsMode;
    @aBP
    private az showDecimal = new az(false);
    @aBP
    private String keyName;
    @aBP
    protected dO localKeyGraphicModeSettings = new dO();
    @aBP
    private MutableBoolean overrideTextScale = new MutableBoolean(false);
    @aBP
    private MutableBoolean ignoreCancelledClicks = new MutableBoolean(true);
    private transient long ciC = -1L;
    private transient List<Long> cgI = new ArrayList<Long>();
    private transient double cgJ = 0.0;
    private transient Queue<Double> cgK = new LinkedList<Double>();
    private transient double cgL = 0.0;
    private transient auh aUF;
    private transient boolean subMenuOpen = false;
    private transient boolean confirmingDeletion = false;
    private transient int ciD;
    private transient MutableInt renderStringId = new MutableInt(-1);
    private transient MutableInt ciE = new MutableInt(-1);
    private transient MutableInt ciF = new MutableInt(-1);
    private transient MutableInt ciG = new MutableInt(-1);
    private final transient List<d> Wh = new LinkedList<d>();
    private transient e ciH;
    private transient avL ciI;
    private final transient aKm ciJ = new aKm();

    public avo() {
        this(-10000, a.REGULAR);
    }

    public avo(int n2, a a2) {
        super(LC.cW("KeystrokeKey"), LC.cW("Display your key presses on screen"), false, new Yv[0]);
        this.setShowInModslist(false);
        this.aUF = new auh(this);
        if (n2 != -10000) {
            this.keyBindCode = this.hr(n2);
            this.ciD = n2;
            this.keyName = avo.getKeyName(n2);
            this.keyType = a2;
            this.cpsMode = this.bjj().biY();
            this.id = db.getInstance().getWrapper().getActiveModProfile().getKeyStroke().childCounter++;
        }
    }

    @Override
    public void init() {
        this.name = "KeystrokeKey-" + this.keyName + "-" + this.id;
        if (this.bjj().bjb()) {
            this.keyBindCode = XC.dR(this.keyBindCode);
        }
        this.ciD = this.hq(this.keyBindCode);
        this.registerEvent(net.badlion.clientcommon.event.a.CLICK_MOUSE);
        this.registerEvent(net.badlion.clientcommon.event.a.CANCELLED_CLICK_MOUSE);
        this.registerEvent(net.badlion.clientcommon.event.a.KEY_PRESS);
        super.init();
        this.graphicModeSettings = this.bjj().graphicModeSettings;
        this.ccY = this.keyType != a.SPACEBAR;
    }

    @Override
    public String getName() {
        return "KeystrokeKey-" + this.keyName + "-" + this.id;
    }

    @Override
    public void reset() {
        super.reset();
        this.graphicModeSettings = this.bjj().graphicModeSettings;
        this.localKeyGraphicModeSettings = new dO();
        this.overrideTextScale.setValue(false);
        this.ignoreCancelledClicks.setValue(true);
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled()) {
            eS eS2;
            int n2;
            Object object;
            if (event instanceof fC) {
                this.render();
            }
            if (event instanceof fq) {
                long l2 = System.currentTimeMillis();
                object = this.cgI.listIterator();
                while (object.hasNext()) {
                    long l3 = object.next();
                    if (l2 - l3 <= 1000L) continue;
                    object.remove();
                }
                if (this.showDecimal.booleanValue() && this.cgI.isEmpty() && this.cgJ > 0.0) {
                    this.bhF();
                    double d2 = this.cgL - this.cgJ;
                    this.cgJ = Math.max(0.0, this.cgJ - d2 / 4.0 - 0.1);
                }
            }
            if (event instanceof fp) {
                fp fp2 = (fp)event;
                n2 = fp2.kO();
                object = this.bjj().bjc();
                if (((KeystrokesAnimationConfig)object).animate.getValue().booleanValue() && n2 == this.hq(this.keyBindCode)) {
                    if (((KeystrokesAnimationConfig)object).animationType == net.badlion.clientcommon.mods.render.keystrokes.animations.b.SYNCED) {
                        if (this.ciI == null || this.ciI.isDone()) {
                            this.ciI = new avL(((KeystrokesAnimationConfig)object).duration.getValue());
                            this.ciH = ((KeystrokesAnimationConfig)object).animation.create();
                        }
                        if (fp2.isPressed()) {
                            this.ciI.bju();
                        } else {
                            this.ciI.bjv();
                        }
                    } else if (fp2.isPressed()) {
                        net.badlion.clientcommon.mods.render.keystrokes.animations.f f2 = ((KeystrokesAnimationConfig)object).timerType.create(((KeystrokesAnimationConfig)object).duration.getValue());
                        this.Wh.add(new d(f2, ((KeystrokesAnimationConfig)object).animation.create(), ((KeystrokesAnimationConfig)object).timingFunction));
                    }
                }
            }
            if (event instanceof eS && this.keyType == a.MOUSE && (this.ignoreCancelledClicks.isFalse() || !(event instanceof eN)) && (eS2 = (eS)event).kI() == this.keyBindCode + 100) {
                this.cgI.add(System.currentTimeMillis());
                if (this.showDecimal.booleanValue()) {
                    n2 = this.cgI.size();
                    if (n2 > 1) {
                        long l4 = this.cgI.get(n2 - 1) - this.cgI.get(0);
                        if (l4 < 1L) {
                            l4 = 1L;
                        }
                        double d3 = 1000.0 / (double)l4 * (double)n2 - 1.0;
                        this.cgK.add(d3);
                    } else if (n2 == 1) {
                        this.cgJ = 1.0;
                    }
                    if (this.cgK.size() > 3) {
                        this.cgK.poll();
                    }
                    double d4 = 0.0;
                    Iterator iterator = this.cgK.iterator();
                    while (iterator.hasNext()) {
                        double d5 = (Double)iterator.next();
                        d4 += d5;
                    }
                    this.cgJ += ((d4 /= (double)this.cgK.size()) - this.cgJ) * 0.25;
                    if (Double.isNaN(this.cgJ) || Double.isInfinite(this.cgJ)) {
                        this.cgJ = 0.0;
                    }
                    this.cgL = this.cgJ;
                }
            }
        }
        super.onEvent(event);
    }

    @Override
    public boolean apH() {
        return !(this.box instanceof i);
    }

    private void bhF() {
        this.cgK.clear();
        for (int i2 = 0; i2 < 3; ++i2) {
            this.cgK.add(1.0);
        }
    }

    public double bhG() {
        if (db.getInstance().fD().isOpen()) {
            return 99.0;
        }
        if (this.showDecimal.booleanValue()) {
            return Math.floor(this.cgJ * 10.0) / 10.0;
        }
        return this.cgI.size();
    }

    public String bje() {
        double d2 = this.bhG();
        return this.showDecimal.booleanValue() ? String.valueOf(d2) : String.valueOf((int)d2);
    }

    public void render() {
        aCN aCN2;
        if (this.mz() == null) {
            return;
        }
        if (db.getInstance().fD().isOpen() && this.ciI != null) {
            this.ciI.bjv();
        }
        KeystrokesAnimationConfig keystrokesAnimationConfig = this.bjj().bjc();
        this.bjf();
        long l2 = System.currentTimeMillis();
        if (db.minecraft.isKeyDown(this.ciD) && db.minecraft.US() == null) {
            this.ciC = l2;
        }
        aCN aCN3 = null;
        double d2 = this.bjj().biS().doubleValue();
        aCN aCN4 = this.bjj().biT();
        aCN aCN5 = this.bjj().biU();
        if (this.ciC != -1L && (double)(l2 - this.ciC) <= d2 && !keystrokesAnimationConfig.animate.getValue().booleanValue()) {
            if (d2 != 0.0) {
                double d3 = (double)(l2 - this.ciC) / d2;
                aCN2 = this.bjj().biW().bqU() == aCN.a.STATIC ? new aCN(W.a(this.bjj().biV().Ay(), this.bjj().biW().Ay(), d3)) : this.bjj().biW();
                if (aCN5.isEnabled() && (aCN3 = new aCN(W.c(W.a(aCN4.Ay(), aCN5.Ay(), d3)))).brc() - aCN4.brc() != 0) {
                    aCN3.d(aCN5.bqU());
                }
            } else {
                aCN2 = this.bjj().biW();
                aCN3 = aCN5.isEnabled() ? aCN5 : null;
            }
        } else {
            aCN2 = this.bjj().biV();
            aCN3 = aCN4.isEnabled() ? aCN4 : null;
        }
        boolean bl2 = !db.jn.Mm() || this.bjj().graphicModeSettings.iG().getValue() != false || this.bjk() && this.bjj().biX() == ava.b.ARROW_KEYS || this.keyType == a.SPACEBAR;
        this.fd(bl2);
        int n2 = 0;
        int n3 = this.ayg();
        int n4 = 0;
        int n5 = this.ayf();
        int n6 = n2 + n3 / 2;
        int n7 = n4 + n5 / 2;
        if (aCN3 != null && !this.bjj().graphicModeSettings.jj().isEnabled()) {
            this.aUF.c(n2, n4, n3, n5, aCN3);
        }
        aj aj2 = this.ccT == gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();
        String string = this.keyName;
        float f2 = this.overrideTextScale.isTrue() ? this.localKeyGraphicModeSettings.js().getValue().floatValue() : this.graphicModeSettings.js().getValue().floatValue();
        float f3 = this.graphicModeSettings.js().getValue().floatValue();
        this.graphicModeSettings.js().setValue(Float.valueOf(f2));
        if (this.keyType == a.SPACEBAR) {
            int n8 = 42;
            int n9 = this.bjj().biZ().intValue();
            if (this.bjj().graphicModeSettings.jj().isEnabled()) {
                aF.glPushMatrix();
                aF.glTranslatef(0.0f, -3.0f, 0.0f);
                aF.glPushMatrix();
                aF.glScalef(1.0f / f2, 1.0f / f2, 1.0f);
                this.a(this.ciF, (float)(n8 += 10) / 2.0f - 10.0f, 1.0f, "[", (aCN)aj2);
                this.a(this.ciG, (float)(n8 - 7), 1.0f, "]", (aCN)aj2);
                aF.glPopMatrix();
                if (this.graphicModeSettings.jp().isTrue()) {
                    aF.glTranslatef(1.0f, 0.0f, 0.0f);
                }
            }
            if (this.graphicModeSettings.jp().isTrue()) {
                db.iY.a(n6 - n8 / 2 + n9, n7 - n9 / 2 + n9, n6 + n8 / 2 + n9, n7 - n9 / 2 + n9 * 2, aCN2);
                db.iY.a(n6 - n8 / 2 + n9, n7 - n9 / 2 + n9, n6 + n8 / 2 + n9, n7 - n9 / 2 + n9 * 2, new aCN(-1157627904));
            }
            db.iY.a(n6 - n8 / 2, n7 - n9 / 2, n6 + n8 / 2, n7 - n9 / 2 + n9, aCN2);
            if (this.bjj().graphicModeSettings.jj().isEnabled()) {
                aF.glPopMatrix();
            }
        } else if (this.keyType == a.REGULAR) {
            if (this.graphicModeSettings.jj().isEnabled()) {
                int n10 = db.minecraft.getGameSettings().agG().getKeyCode();
                aF.glPushMatrix();
                aF.glScaled(1.5, 1.5, 1.0);
                aF.glTranslatef(-7.0f, -5.0f, 0.0f);
                if (this.ciD == n10) {
                    aF.glTranslatef(0.0f, 5.0f, 0.0f);
                }
            }
            if (this.bjk() && this.bjj().biX() == ava.b.ARROW_KEYS) {
                this.a(aCN2, n2, n4, f2);
            } else {
                this.a(this.renderStringId, ab.mp(string), aCN2);
            }
            if (this.graphicModeSettings.jj().isEnabled()) {
                aF.glPopMatrix();
            }
        } else if (this.keyType == a.MOUSE) {
            if (this.bjj().graphicModeSettings.jj().isEnabled()) {
                aF.glPushMatrix();
                aF.glScaled(1.2, 1.2, 1.0);
                aF.glTranslatef(-5.0f, 0.0f, 0.0f);
            }
            this.b(this.ccN, aCN2);
            if (this.bjj().graphicModeSettings.jj().isEnabled()) {
                aF.glPopMatrix();
            }
        } else {
            this.a(this.renderStringId, ab.mp(string), aCN2);
        }
        this.graphicModeSettings.js().setValue(Float.valueOf(f3));
        this.fe(bl2);
    }

    private void bjf() {
        float f2;
        KeystrokesAnimationConfig keystrokesAnimationConfig = this.bjj().bjc();
        Wj.aLJ.setup();
        aF.glPushMatrix();
        this.fd(true);
        aF.glScalef((float)(1.0 / this.getScaleX()), (float)(1.0 / this.getScaleY()), 1.0f);
        if (this.graphicModeSettings.jo().getValue().booleanValue()) {
            ciA.setup();
            aF.glPushMatrix();
            aF.glTranslatef(0.0f, 0.0f, 1.0f);
            gI.a(0.0f, 0.0f, this.box.getWidth(), this.box.getHeight(), aCN.afV);
            aF.glPopMatrix();
            ciB.setup();
            float f3 = Math.min(8.0f, Math.min(this.box.getWidth(), this.box.getHeight()) * 0.4f);
            if (db.getInstance().fr().is1_17AndUp()) {
                f3 *= 1.4f;
            }
            gI.b(0.0f, 0.0f, this.box.getWidth(), this.box.getHeight(), f3, aCN.afV);
            ciB.clear();
            ciA.clear();
        }
        Iterator<d> iterator = this.Wh.iterator();
        while (iterator.hasNext()) {
            d d2 = iterator.next();
            if (d2.bjr().isDone()) {
                iterator.remove();
                continue;
            }
            d2.a(this, this.dy(d2.bjr().bjt()));
        }
        if (keystrokesAnimationConfig.animationType == net.badlion.clientcommon.mods.render.keystrokes.animations.b.SYNCED && this.ciI != null && this.ciH != null && (f2 = XG.v(this.ciI.bjs(), 0.0f, 1.0f)) != 0.0f) {
            this.ciH.a(this, f2, this.dy(this.ciI.bjt()));
        }
        this.fe(true);
        aF.glPopMatrix();
        Wj.aLJ.clear();
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void a(String string, int n2, int n3, aCN aCN2, double d2, int n4) {
        double d3 = this.ayf();
        double d4 = this.ayg();
        double d5 = 0.8;
        n2 = (int)((double)n2 / d2);
        n3 = (int)((double)n3 / d2);
        if (this.bjj().graphicModeSettings.iG().getValue().booleanValue()) {
            double d6 = db.badlionFontRenderer.a(string, 12.0f, h.a.TITLE, true);
            double d7 = Math.min(1.0, 1.0 * d4 * d5 / d6);
            float f2 = (float)(d3 / d2 - 12.0 * d7) / 2.0f;
            float f3 = (float)(d4 / d2 - d6 * d7) / 2.0f;
            db.iW.aes();
            db.iW.y(d2, d2, d2);
            db.iW.s(f3, f2, 0.0f);
            db.iW.y(d7, d7, 1.0);
            db.badlionFontRenderer.a((float)((int)((double)n2 / d7)), (float)((int)((double)n3 / d7)), string, 12.0f, h.a.TITLE, aCN2);
            db.iW.aet();
        } else {
            boolean bl2 = this.bjj().graphicModeSettings.jp().getValue();
            double d8 = db.minecraft.UO().cq(string);
            d8 -= d8 / (double)string.length() * 0.23;
            float f4 = (float)Math.min(1.0, 1.0 * d4 * d5 / d8);
            float f5 = (float)(d3 / d2 - d3 / 2.0 * (double)f4) / 2.0f;
            float f6 = (float)(d4 / d2 - d8 * (double)f4) / 2.0f;
            boolean bl3 = db.jn.Mm();
            aF.glPushMatrix(!bl3);
            aF.glScaled(d2, d2, d2, !bl3);
            aF.glTranslatef(f6, f5, 0.0f, !bl3);
            aF.glScaled(f4, f4, 1.0, !bl3);
            if (bl3) {
                String string2 = this.keyName + "_" + n4;
                MutableInt mutableInt = this.bjj().bja().get(string2);
                if (mutableInt == null) {
                    mutableInt = new MutableInt(-1);
                    this.bjj().bja().put(string2, mutableInt);
                }
                db.jn.a(mutableInt, string, (int)((float)n2 / f4), (int)((float)n3 / f4), aCN2, bl2);
            } else {
                db.minecraft.UO().a(string, (int)((float)n2 / f4), (int)((float)n3 / f4), aCN2, bl2, false);
            }
            aF.glPopMatrix(!bl3);
        }
    }

    private void b(boolean bl2, aCN aCN2) {
        String string = this.keyName;
        String string2 = this.bje() + " CPS";
        if (this.cpsMode == ava.a.SMALL) {
            this.a(2, new cq(this.renderStringId, ab.mp(string), 1.0f, aCN2), new cq(this.ciE, ab.mp(string2), 0.625f, aCN2));
        } else {
            string = this.cpsMode == ava.a.LARGE && this.bjh() ? string2 : string;
            this.a(this.renderStringId, ab.mp(string), aCN2);
        }
    }

    private void a(aCN aCN2, int n2, int n3, float f2) {
        int n4 = db.minecraft.getGameSettings().agG().getKeyCode();
        int n5 = db.minecraft.getGameSettings().agH().getKeyCode();
        int n6 = db.minecraft.getGameSettings().agI().getKeyCode();
        int n7 = db.minecraft.getGameSettings().agJ().getKeyCode();
        int n8 = aCN2.brc();
        int n9 = (int)(8.0f * f2);
        int n10 = (int)((float)(this.ayg() - n9) / 2.0f);
        db.iW.color((float)W.getRed(n8) / 255.0f, (float)W.getGreen(n8) / 255.0f, (float)W.getBlue(n8) / 255.0f, (float)W.getAlpha(n8) / 255.0f);
        db.iW.aen();
        db.ja.a(4, Wf.a.POSITION);
        if (this.ciD == n4) {
            db.ja.A(n2 + n10, n3 + n10 + n9, 0.0).endVertex();
            db.ja.A(n2 + n10 + n9, n3 + n10 + n9, 0.0).endVertex();
            db.ja.A(n2 + (int)((float)this.ayg() / 2.0f), n3 + n10, 0.0).endVertex();
        } else if (this.ciD == n5) {
            db.ja.A(n2 + n10, n3 + (int)((float)this.ayg() / 2.0f), 0.0).endVertex();
            db.ja.A(n2 + n10 + n9, n3 + n10 + n9, 0.0).endVertex();
            db.ja.A(n2 + n10 + n9, n3 + n10, 0.0).endVertex();
        } else if (this.ciD == n6) {
            db.ja.A(n2 + n10, n3 + n10, 0.0).endVertex();
            db.ja.A(n2 + (int)((float)this.ayg() / 2.0f), n3 + n10 + n9, 0.0).endVertex();
            db.ja.A(n2 + n10 + n9, n3 + n10, 0.0).endVertex();
        } else if (this.ciD == n7) {
            db.ja.A(n2 + n10, n3 + n10, 0.0).endVertex();
            db.ja.A(n2 + n10, n3 + n10 + n9, 0.0).endVertex();
            db.ja.A(n2 + n10 + n9, n3 + (int)((float)this.ayg() / 2.0f), 0.0).endVertex();
        }
        db.ja.RH();
        db.iW.aem();
    }

    public void bjg() {
        Yl yl2 = this.getActiveModProfile();
        yl2.forceRemove(this);
        yl2.unregisterBox(this.box);
        yl2.removeBox(this.box);
    }

    private boolean bjh() {
        return this.showDecimal.booleanValue() ? this.cgJ > 0.0 : this.cgI.size() > 0;
    }

    private double bji() {
        if (this.keyType == a.MOUSE) {
            return this.cpsMode == ava.a.SMALL ? 0.85 : (this.cpsMode == ava.a.LARGE && this.bjh() ? 0.65 : 1.0);
        }
        return 1.0;
    }

    public static String getKeyName(int n2) {
        String string;
        int n3 = 70;
        if (db.getInstance().fr().is1_14AndUp()) {
            n3 = XC.dR(n3);
        }
        if (n2 == db.minecraft.getGameSettings().agL().getKeyCode()) {
            string = "SNEAK";
        } else if (n2 == 283) {
            string = "PRT SC";
        } else if (n2 == n3) {
            string = "SCR LK";
        } else if (n2 < 0) {
            switch (n2) {
                case -100: {
                    string = "LMB";
                    break;
                }
                case -99: {
                    string = "RMB";
                    break;
                }
                case -98: {
                    string = "MMB";
                    break;
                }
                default: {
                    string = "MB" + (n2 - -101);
                    break;
                }
            }
        } else {
            string = db.minecraft.getKeyName(n2).toUpperCase(Locale.ROOT);
        }
        return string;
    }

    private ava bjj() {
        return db.getInstance().getWrapper().getActiveModProfile().getKeyStroke();
    }

    @Override
    public String getDisplayName() {
        return this.keyName;
    }

    @Override
    public void setName(String string) {
        this.keyName = string;
        this.bfD();
    }

    @Override
    public boolean aqJ() {
        return this.subMenuOpen;
    }

    @Override
    public void eH(boolean bl2) {
        this.subMenuOpen = bl2;
    }

    @Override
    public boolean aqK() {
        return this.confirmingDeletion;
    }

    @Override
    public void eI(boolean bl2) {
        this.confirmingDeletion = bl2;
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && db.getInstance().getWrapper().getActiveModProfile().getKeyStroke().isEnabled();
    }

    @Override
    public String apv() {
        return this.keyName;
    }

    @Override
    public String aqI() {
        return this.keyName;
    }

    private boolean bjk() {
        int n2 = db.minecraft.getGameSettings().agG().getKeyCode();
        int n3 = db.minecraft.getGameSettings().agH().getKeyCode();
        int n4 = db.minecraft.getGameSettings().agI().getKeyCode();
        int n5 = db.minecraft.getGameSettings().agJ().getKeyCode();
        return (this.hp(this.ciD) || this.ciD == n2 || this.ciD == n3 || this.ciD == n4 || this.ciD == n5) && this.keyType == a.REGULAR;
    }

    private boolean hp(int n2) {
        return n2 == db.jG.j(Xv.a.KEY_UP) || n2 == db.jG.j(Xv.a.KEY_LEFT) || n2 == db.jG.j(Xv.a.KEY_DOWN) || n2 == db.jG.j(Xv.a.KEY_RIGHT);
    }

    public int bjl() {
        return this.keyBindCode;
    }

    public a bjm() {
        return this.keyType;
    }

    public void a(a a2) {
        this.keyType = a2;
    }

    public ava.a bjn() {
        return this.cpsMode;
    }

    public void b(ava.a a2) {
        this.cpsMode = a2;
    }

    public az bgb() {
        return this.showDecimal;
    }

    public MutableBoolean bjo() {
        return this.overrideTextScale;
    }

    public MutableBoolean bjp() {
        return this.ignoreCancelledClicks;
    }

    @Override
    public f aDS() {
        if (this.keyType == null) {
            this.keyType = ava.ho(this.bjl());
        }
        return this.keyType.defaultBox;
    }

    public int bjq() {
        return this.ciD;
    }

    public int hq(int n2) {
        if (db.getInstance().fr().is1_14AndUp()) {
            return n2;
        }
        return XC.dS(n2);
    }

    public int hr(int n2) {
        if (db.getInstance().fr().is1_14AndUp()) {
            return n2;
        }
        return XC.dR(n2);
    }

    @Override
    public Ys getParentMod() {
        return db.getInstance().getWrapper().getActiveModProfile().getKeyStroke();
    }

    private aCN dy(float f2) {
        KeystrokesAnimationConfig keystrokesAnimationConfig = this.bjj().bjc();
        if (keystrokesAnimationConfig.animateColor.getValue().booleanValue()) {
            if (f2 < 1.0f) {
                return this.ciJ.a(keystrokesAnimationConfig.startColor, keystrokesAnimationConfig.centerColor, XG.v(f2, 0.0f, 1.0f));
            }
            return this.ciJ.a(keystrokesAnimationConfig.centerColor, keystrokesAnimationConfig.endColor, XG.v(f2 - 1.0f, 0.0f, 1.0f));
        }
        return keystrokesAnimationConfig.color;
    }

    public static enum a {
        REGULAR(40, 40),
        MOUSE(62, 40),
        SPACEBAR(130, 30),
        SHIFT(130, 30),
        CTRL(130, 30),
        THREE(60, 40),
        FOUR(70, 40),
        FIVE(80, 40),
        SIX(90, 40),
        SPECIAL(130, 30);

        public f defaultBox;
        public int sizeX;
        public int sizeY;

        private a(int n3, int n4) {
            this.defaultBox = new b(l.MIDDLE_CENTER, 0.5f, 0.5f, n3, n4, 1920, 1080);
            this.sizeX = n3;
            this.sizeY = n4;
        }
    }
}

