/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.badlion.a.FC;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.Vj;
import net.badlion.a.Vu;
import net.badlion.a.WJ;
import net.badlion.a.Wm;
import net.badlion.a.XR;
import net.badlion.a.Xy;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.auh;
import net.badlion.a.awx;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.gI;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bA;
import net.badlion.clientcommon.mods.render.bB;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.br;
import net.badlion.clientcommon.mods.render.bt;
import net.badlion.clientcommon.mods.render.bu;
import net.badlion.clientcommon.mods.render.bv;
import net.badlion.clientcommon.mods.render.bw;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ap;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class bs
extends bF {
    protected static final WJ cco = db.jd.dY("textures/gui/container/inventory.png");
    protected static final WJ ccp = db.jd.dY("textures/atlas/mob_effects.png");
    protected static final WJ ccq = db.jd.dY("textures/atlas/gui.png");
    public static final Map<String, WJ> ccr = new HashMap<String, WJ>();
    private static final int ccs = 999;
    @aBP
    private a potionStatusType = a.VANILLA;
    @aBP
    private final aCN timeTextColor = new aCN(-5592321);
    @aBP
    private final aCN potionTextColor = new aCN(-1);
    @aBP
    private final MutableBoolean vanillaPotions = new MutableBoolean(true);
    @aBP
    private final MutableBoolean reversedText = new MutableBoolean(false);
    @aBP
    private final MutableBoolean reversedOrder = new MutableBoolean(false);
    @aBP
    private final MutableBoolean blinkingEnabled = new MutableBoolean(false);
    @aBP
    private final MutableDouble startBlinkingAt = new MutableDouble(0.0);
    @aBP
    private final MutableBoolean showIcon = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showTimer = new MutableBoolean(true);
    @aBP
    private final MutableBoolean upperCaseFormatting = new MutableBoolean(false);
    @aBP
    private final MutableBoolean formattedDuration = new MutableBoolean(false);
    @aBP
    private final MutableBoolean renderMinimalCircles = new MutableBoolean(true);
    @aBP
    private final aCN circleRemainingOutline = new aCN(3949666).dL(1.0f);
    @aBP
    private final aCN circleBackgroundColor = new aCN(0x70000000);
    @aBP
    private final MutableDouble circleOutlineSize = new MutableDouble(4.0);
    @aBP
    private List<awx> potionEffectSettingsList;
    private final transient auh aUF = new auh(this);
    private final transient Map<Integer, MutableInt[]> cct = new HashMap<Integer, MutableInt[]>();
    private final transient List<br> ccu = new ArrayList<br>();
    private final transient Map<awx, gp> ccv = new HashMap<awx, gp>();
    private final transient List<Xy> ccw = new ArrayList<Xy>();
    private final transient List<br> ccx = new ArrayList<br>();
    private final transient Set<br> ccy = new HashSet<br>();

    public bs() {
        super(LC.cW("Potion Status"), LC.cW("Display potion effects on your GUI"), false, Yv.POPULAR, Yv.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991059-Potion-Status-Mod");
        this.iconDimension = new aU(58, 84);
        this.names.addAll(Arrays.asList("Buff", "Timer"));
        this.h(new b(l.TOP_LEFT, 0.0046875f, 0.5388889f, a.VANILLA.x, a.VANILLA.y, 1920, 1080));
        this.a(gb.GRAPHICS, gb.TEXT);
        ccr.put("saturation", db.jd.dY("blc/potionstatus/saturation.png"));
        ccr.put("heal", db.jd.dY("blc/potionstatus/instant_health.png"));
        ccr.put("harm", db.jd.dY("blc/potionstatus/instant_damage.png"));
        this.forceAddMod = true;
    }

    @Override
    public void reset() {
        this.timeTextColor.setColor(-5592321);
        this.potionTextColor.setColor(-1);
        this.vanillaPotions.setValue(true);
        this.reversedText.setValue(false);
        this.getGraphicModeSettings().jp().setValue(true);
        this.getGraphicModeSettings().iG().setValue(false);
        this.blinkingEnabled.setValue(false);
        this.startBlinkingAt.setValue(0.0);
        this.showIcon.setValue(true);
        this.showTimer.setValue(true);
        this.upperCaseFormatting.setValue(false);
        this.formattedDuration.setValue(false);
        this.circleRemainingOutline.setColor(3949666);
        this.circleRemainingOutline.dL(1.0f);
        this.circleRemainingOutline.d(aCN.a.STATIC);
        this.renderMinimalCircles.setValue(true);
        this.circleOutlineSize.setValue(4.0);
        this.circleBackgroundColor.setColor(0x70000000);
        if (this.potionEffectSettingsList != null) {
            for (awx awx2 : this.potionEffectSettingsList) {
                awx2.reset();
            }
        } else {
            this.bfh();
        }
        super.reset();
        this.potionStatusType = a.VANILLA;
        this.selectedRenderMode = gb.GRAPHICS;
        double d2 = this.getScaleX();
        double d3 = this.getScaleY();
        this.h(d2, d3);
        this.refreshSettingsPage();
    }

    @Override
    public void h(double d2, double d3) {
        if (this.ccT == gb.GRAPHICS) {
            int n2 = this.potionStatusType == a.CIRCLE ? 3 : 2;
            super.h(n2, n2);
            return;
        }
        super.h(d2, d3);
    }

    @Override
    protected boolean bcl() {
        return true;
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        if (this.ccT == gb.GRAPHICS) {
            yO2.a(YJ.GENERAL).a(new Ze<a>(LC.b("Mode", new Object[0]), this.potionStatusType, a.values(), new bt(this)), db.eX() ? null : new Zh(LC.b("Text Shadow", new Object[0]), this.textModeSettings.jp(), new bu(this)));
        }
        yO2.a(YJ.COLOR).a(new YN[]{new Zj(LC.b("Time Text", new Object[0]), this.timeTextColor)});
        if (this.potionStatusType == a.VANILLA) {
            yO2.a(YJ.COLOR).a(new Zj(LC.b("Potion Name", new Object[0]), this.potionTextColor), new Zj(LC.b("Background Color", new Object[0]), this.graphicModeSettings.jg()).eA(true));
        }
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Formatted Duration", new Object[0]), this.formattedDuration), new Zh(LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo()));
        if (this.potionStatusType == a.CIRCLE) {
            yO2.a(YJ.GENERAL).a(new YN[]{new Zh(LC.b("Render Minimal Circles", new Object[0]), this.renderMinimalCircles, new bv(this))});
            if (this.renderMinimalCircles.isTrue()) {
                yO2.a(YJ.COLOR).a(new Zj(LC.b("Circle Remaining Outline", new Object[0]), this.circleRemainingOutline).aoK(), new Zs(LC.b("Circle Background", new Object[0]), this.circleBackgroundColor).aoK(), new Zl(LC.b("Circle Outline Size", new Object[0]), this.circleOutlineSize, 1.0f, 7.0f, 1.0f));
            }
        } else {
            yO2.a(YJ.GENERAL).a(new YN[]{new Zh(LC.b("Upper-Case Potion Names", new Object[0]), this.upperCaseFormatting)});
        }
        if (this.ccT == gb.TEXT) {
            super.a(yO2, f2);
        }
        if (this.potionEffectSettingsList != null && !this.potionEffectSettingsList.isEmpty()) {
            yO2.fg(LC.b("Potions", new Object[0])).b("", new FC(this, f2, this.potionEffectSettingsList, null, new bw(this)));
        }
        this.ccX = true;
        yO2.a(YJ.ADVANCED).a(new Zl(LC.b("Start Blinking At", new Object[0]), this.startBlinkingAt, 0.0f, 60.0f, 1.0f), new Zh(LC.b("Do Blinking", new Object[0]), this.blinkingEnabled), new Zh(LC.b("Timers in Inventory", new Object[0]), this.vanillaPotions));
        if (this.ccT == gb.GRAPHICS && this.potionStatusType == a.VANILLA) {
            yO2.a(YJ.ADVANCED).a(new YN[]{new Zh(LC.b("Reversed Text", new Object[0]), this.reversedText)});
        }
        yO2.a(YJ.ADVANCED).a(new Zh(LC.b("Show Icon", new Object[0]), this.showIcon), new Zh(LC.b("Show Timer", new Object[0]), this.showTimer));
        if (!db.eX()) {
            yO2.a(YJ.ADVANCED).a(new YN[]{new Zh(LC.b("Badlion Font", new Object[0]), this.ccT == gb.TEXT ? this.textModeSettings.iG() : this.graphicModeSettings.iG(), new bA(this))});
            yO2.a(YJ.ADVANCED).a(new YN[]{new Zh(LC.b("Vanilla Font", new Object[0]), this.ccT == gb.TEXT ? this.textModeSettings.jq() : this.graphicModeSettings.jq(), new bB(this))});
        }
        return yO2.r(this);
    }

    @Override
    public void init() {
        this.timeTextColor.init();
        this.potionTextColor.init();
        this.circleRemainingOutline.init();
        this.circleBackgroundColor.init();
        this.bC(400, this.ccv.size());
        this.ccW = false;
        this.ccY = true;
        this.ccZ = true;
        this.ccw.add(db.jd.K(1, 20, 1));
        this.ccw.add(db.jd.K(2, 40, 1));
        this.ccw.add(db.jd.K(3, 60, 1));
        this.ccw.add(db.jd.K(4, 80, 1));
        this.ccw.add(db.jd.K(5, 100, 1));
        this.ccw.add(db.jd.K(db.minecraft.Ve().aci().getID(), 120, 1));
        this.ccx.addAll(Arrays.asList(new br(db.jd.K(1, 200, 1), 200), new br(db.jd.K(2, 400, 1), 400), new br(db.jd.K(3, 600, 1), 600), new br(db.jd.K(4, 800, 1), 800), new br(db.jd.K(5, 1000, 1), 1000), new br(db.jd.K(db.minecraft.Ve().aci().getID(), 120, 1), 120)));
        super.init();
    }

    @Override
    public void bdq() {
        super.bdq();
        this.box.setSize(184.0f, 255.0f);
    }

    @Override
    public f aDS() {
        return this.potionStatusType.defaultBox;
    }

    private int u(Collection<Xy> collection) {
        int n2 = 25;
        if (collection.size() > 5) {
            n2 = 132 / (collection.size() - 1);
        }
        return Math.max(20, n2);
    }

    private void a(Wm wm2, Collection<Xy> collection, boolean bl2) {
        if (!collection.isEmpty()) {
            int n2 = this.u(collection);
            int n3 = 0;
            int n4 = 0;
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.adT();
            for (Xy xy2 : this.v(collection)) {
                int n5 = 3;
                if (!this.blinkingEnabled.booleanValue() || (double)xy2.ke() / 20.0 > this.startBlinkingAt.doubleValue() || (double)xy2.ke() / 20.0 <= this.startBlinkingAt.doubleValue() && System.currentTimeMillis() % 2000L > 1000L) {
                    Object object;
                    Vj vj2 = db.minecraft.Ve().cV(xy2.ajY());
                    db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    awx awx2 = this.gV(vj2.getID());
                    if (awx2 == null) {
                        awx2 = new awx(vj2);
                        this.potionEffectSettingsList.add(awx2);
                    }
                    if (!awx2.isEnabled()) continue;
                    MutableInt[] mutableIntArray = this.cct.get(xy2.ajY());
                    if (mutableIntArray == null) {
                        mutableIntArray = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
                        this.cct.put(xy2.ajY(), mutableIntArray);
                    }
                    if (db.getInstance().fr().ordinal() < aBS.v1_14.ordinal()) {
                        boolean bl3 = false;
                        if (!vj2.abp()) {
                            bl3 = true;
                            object = ccr.get(vj2.getName().split("\\.")[1]);
                            if (object == null) {
                                object = cco;
                            }
                        } else {
                            object = cco;
                        }
                        db.minecraft.UM().q((WJ)object);
                        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                        if (this.showIcon.booleanValue()) {
                            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                            if (!bl3) {
                                int n6 = vj2.abq();
                                if (this.reversedText.isFalse()) {
                                    wm2.k(n3 + 6, n4 + 7, n6 % 8 * 18, 198 + n6 / 8 * 18, 18, 18);
                                } else {
                                    wm2.k(this.ayg() - 18 - (n3 + 6), n4 + 7, n6 % 8 * 18, 198 + n6 / 8 * 18, 18, 18);
                                }
                            } else if (this.reversedText.isFalse()) {
                                gI.b((float)n3, (float)n4, 0.0f, 0.0f, 30.0f, 30.0f);
                            } else {
                                gI.b((float)(this.ayg() - 18 - (n3 + 10)), (float)n4, 0.0f, 0.0f, 30.0f, 30.0f);
                            }
                            n5 += 25;
                        }
                    } else {
                        if (db.getInstance().fr().is1_21_6AndUp()) {
                            db.minecraft.UM().q(ccq);
                        } else {
                            db.minecraft.UM().q(ccp);
                        }
                        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                        if (vj2.abp() && this.showIcon.booleanValue()) {
                            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                            object = vj2.abr();
                            if (this.reversedText.isFalse()) {
                                wm2.a(n3 + 6, n3 + 24, n4 + 7, n4 + 25, 0, (float)object[0], (float)object[1], (float)object[2], (float)object[3]);
                            } else {
                                int n7 = this.ayg() - (n3 + 6);
                                wm2.a(n7 - 18, n7, n4 + 7, n4 + 25, 0, (float)object[0], (float)object[1], (float)object[2], (float)object[3]);
                            }
                            n5 += 25;
                        } else if (!vj2.abp() && this.showIcon.booleanValue()) {
                            n5 += 25;
                        }
                    }
                    object = this.a(xy2, vj2, awx2);
                    if (this.upperCaseFormatting.isTrue()) {
                        object = ((String)object).toUpperCase(Locale.ROOT);
                    }
                    String string = this.b(xy2);
                    aF.glPushMatrix();
                    aF.glScalef(0.5f, 0.5f, 1.0f);
                    if (this.reversedText.isFalse()) {
                        this.a(mutableIntArray[1], (float)(n3 + n5), (float)(n4 + 6), (String)object, awx2.bkF().isEnabled() ? awx2.bkF() : this.potionTextColor);
                        if (this.showTimer.isTrue()) {
                            this.a(mutableIntArray[2], (float)(n3 + n5), (float)(n4 + 6 + 10), string, awx2.bkH().isEnabled() ? awx2.bkH() : this.timeTextColor);
                        }
                    } else {
                        float f2 = this.getGraphicModeSettings().iG().getValue() != false ? db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 44.0f, (String)object) / 4.0f - 2.0f : (float)db.minecraft.UO().cq((String)object);
                        this.a(mutableIntArray[1], this.defaultBox.getWidth() - f2 - (float)(n3 + 10 + 18), (float)(n4 + 6), (String)object, awx2.bkF().isEnabled() ? awx2.bkF() : this.potionTextColor);
                        if (this.showTimer.booleanValue()) {
                            f2 = db.minecraft.UO().cq(string);
                            this.a(mutableIntArray[2], this.defaultBox.getWidth() - f2 - (float)(n3 + 10 + 18), (float)(n4 + 6 + 10), string, awx2.bkH().isEnabled() ? awx2.bkH() : this.timeTextColor);
                        }
                    }
                    aF.glPopMatrix();
                }
                n4 += n2;
            }
        }
    }

    private awx gV(int n2) {
        for (awx awx2 : this.potionEffectSettingsList) {
            if (awx2.ZX() != n2) continue;
            return awx2;
        }
        return null;
    }

    private void bfh() {
        if (this.potionEffectSettingsList == null) {
            this.potionEffectSettingsList = new ArrayList<awx>();
        }
        Vu vu2 = db.minecraft.Ve();
        int n2 = vu2.acg();
        for (int i2 = 1; i2 <= n2; ++i2) {
            if (this.gV(i2) != null) continue;
            Vj vj2 = vu2.cV(i2);
            if (vj2.abo() == null) break;
            awx awx2 = new awx(vj2);
            this.potionEffectSettingsList.add(awx2);
            this.ccv.put(awx2, new gp(vj2.getName()));
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && this.isEnabled()) {
            if (this.potionEffectSettingsList == null) {
                this.bfh();
            }
            fC fC2 = (fC)event;
            this.timeTextColor.awq();
            this.potionTextColor.awq();
            if (this.ccT == gb.GRAPHICS) {
                List<br> list;
                if (this.potionStatusType == a.VANILLA) {
                    boolean bl2 = db.getInstance().fD().isOpen() || fC2.lw();
                    Collection<Xy> collection = bl2 ? this.ccw : db.minecraft.UP().YJ();
                    int n2 = this.u(collection);
                    int n3 = collection.size() * n2;
                    if (!collection.isEmpty()) {
                        this.aUF.c(0.0f, 0.0f, this.ayg(), n3 + (30 - n2), this.graphicModeSettings.jg());
                    }
                    db.iW.q(1.0f, 1.0f, 1.0f);
                    this.bn(this.ayg(), n3 + (30 - n2));
                    if (bl2) {
                        this.a(db.minecraft.UT(), this.ccw, fC2.lw());
                    } else if (!collection.isEmpty()) {
                        this.a(db.minecraft.UT(), collection, fC2.lw());
                    }
                    this.aDZ();
                    super.onEvent(event);
                    return;
                }
                this.circleRemainingOutline.awq();
                if (this.circleBackgroundColor.isEnabled()) {
                    this.circleBackgroundColor.awq();
                }
                int n4 = 0;
                int n5 = 0;
                int n6 = 0;
                boolean bl3 = false;
                this.aDY();
                if (db.getInstance().fD().isOpen() || fC2.lw()) {
                    list = this.ccx;
                } else {
                    boolean bl2;
                    Collection<Xy> collection = this.gameInstance.UP().YJ();
                    if (collection.isEmpty() && !this.ccu.isEmpty()) {
                        this.ccu.clear();
                    }
                    for (br br2 : this.ccy) {
                        this.ccu.remove(br2);
                    }
                    this.ccy.clear();
                    for (Xy xy2 : collection) {
                        bl2 = false;
                        for (br br3 : this.ccu) {
                            if (br3.bfg().ajY() != xy2.ajY()) continue;
                            bl2 = true;
                            br3.gU(xy2.ke());
                            if (br3.bff() <= br3.bfe()) continue;
                            br3.gT(xy2.ke());
                        }
                        if (bl2) continue;
                        this.ccu.add(new br(xy2, xy2.ke()));
                    }
                    Iterator<br> iterator = this.ccu.iterator();
                    while (iterator.hasNext()) {
                        br br4 = iterator.next();
                        bl2 = false;
                        for (Xy xy3 : collection) {
                            if (br4.bfg().ajY() != xy3.ajY()) continue;
                            bl2 = true;
                            break;
                        }
                        if (bl2) continue;
                        iterator.remove();
                    }
                    list = this.ccu;
                }
                if (n6 - 13 > ap.bBl()) {
                    n4 = 26;
                }
                for (br br5 : this.aB(list)) {
                    void var10_35;
                    awx awx2 = this.gV(br5.bfg().ajY());
                    if (awx2 == null) {
                        awx awx3 = new awx(db.minecraft.Ve().cV(br5.bfg().ajY()));
                        this.potionEffectSettingsList.add(awx3);
                    }
                    if (!var10_35.isEnabled()) continue;
                    if (!this.blinkingEnabled.booleanValue() || (double)br5.bff() / 20.0 > this.startBlinkingAt.doubleValue() || (double)br5.bff() / 20.0 <= this.startBlinkingAt.doubleValue() && System.currentTimeMillis() % 2000L > 1000L) {
                        br5.go(this.showTimer.booleanValue());
                        br5.gp(this.showIcon.booleanValue());
                        br5.a(db.minecraft.UT(), (int)((double)n6 / this.getScaleX() + (double)n4), (int)((double)bl3 / this.getScaleY() + (double)n5), var10_35.bkH(), this.getGraphicModeSettings().iG().isTrue());
                    }
                    if ((n5 += 26) <= 95) continue;
                    n5 = 0;
                    if (n6 - 13 > ap.bBl()) {
                        n4 -= 26;
                        continue;
                    }
                    n4 += 26;
                }
                this.aDZ();
            } else {
                List<Xy> list;
                Collection<Xy> collection = list = db.getInstance().fD().isOpen() ? this.ccw : this.gameInstance.UP().YJ();
                if (list.isEmpty()) {
                    return;
                }
                LinkedList<void> linkedList = new LinkedList<void>();
                for (Xy xy2 : this.v(list)) {
                    void var9_24;
                    void var10_36;
                    awx awx2 = this.gV(xy2.ajY());
                    Vj vj2 = this.gameInstance.Ve().cV(xy2.ajY());
                    String string = this.a(xy2, vj2, awx2);
                    if (this.upperCaseFormatting.isTrue()) {
                        String string2 = string.toUpperCase(Locale.ROOT);
                    }
                    if (awx2 == null) {
                        return;
                    }
                    gp gp2 = this.ccv.get(awx2);
                    if (gp2 == null) {
                        gp gp3 = new gp(vj2.getName());
                        this.ccv.put(awx2, gp3);
                    }
                    if (!var10_36.getPrefix().equals(var9_24)) {
                        var10_36.setPrefix((String)var9_24);
                    }
                    String string3 = this.b(xy2);
                    var10_36.setValue(string3);
                    linkedList.add(var10_36);
                }
                this.a(this.ccN, true, linkedList.toArray(new gp[0]));
            }
        }
        super.onEvent(event);
    }

    public String b(Xy xy2) {
        String string;
        if (this.formattedDuration.isTrue()) {
            int n2 = xy2.ke() / 20 / 60;
            int n3 = xy2.ke() / 20 % 60;
            if (xy2.akb() || n2 > 999) {
                return "****";
            }
            StringBuilder stringBuilder = new StringBuilder();
            if (n2 > 0) {
                stringBuilder.append(n2).append("m");
            }
            if (n3 > 0) {
                if (n2 > 0) {
                    stringBuilder.append(" ");
                }
                stringBuilder.append(n3).append("s");
            }
            string = stringBuilder.toString();
        } else {
            string = xy2.aka();
        }
        return XR.t(string, xy2.ke());
    }

    public List<Xy> v(Collection<Xy> collection) {
        if (collection.size() == 1) {
            return Collections.singletonList(collection.iterator().next());
        }
        List<Xy> list = Arrays.asList(collection.toArray(new Xy[0]));
        list.sort((xy2, xy3) -> this.a(this.gV(xy2.ajY()), this.gV(xy3.ajY())));
        return list;
    }

    public List<br> aB(List<br> list) {
        list.sort((br2, br3) -> this.a(this.gV(br2.bfg().ajY()), this.gV(br3.bfg().ajY())));
        return list;
    }

    private int a(awx awx2, awx awx3) {
        if (awx2 == null || awx3 == null || !awx2.isEnabled() || !awx3.isEnabled()) {
            return 0;
        }
        return Integer.compare(awx2.getOrder(), awx3.getOrder());
    }

    public boolean bfi() {
        return !this.isEnabled() || this.vanillaPotions.getValue() != false;
    }

    public String a(Xy xy2, Vj vj2, awx awx2) {
        String string;
        String string2 = string = awx2 == null || awx2.bkE().isEmpty() ? db.minecraft.d(vj2.getName(), new Object[0]) : awx2.bkE();
        if (xy2.ajZ() == 1) {
            string = string + " " + db.minecraft.d("enchantment.level.2", new Object[0]);
        } else if (xy2.ajZ() == 2) {
            string = string + " " + db.minecraft.d("enchantment.level.3", new Object[0]);
        } else if (xy2.ajZ() == 3) {
            string = string + " " + db.minecraft.d("enchantment.level.4", new Object[0]);
        } else if (xy2.ajZ() == 4) {
            string = string + " " + db.minecraft.d("enchantment.level.5", new Object[0]);
        } else if (xy2.ajZ() == 5) {
            string = string + " " + db.minecraft.d("enchantment.level.6", new Object[0]);
        } else if (xy2.ajZ() == 6) {
            string = string + " " + db.minecraft.d("enchantment.level.7", new Object[0]);
        }
        return string;
    }

    public aCN bfj() {
        return this.circleRemainingOutline;
    }

    public aCN bfk() {
        return this.circleBackgroundColor;
    }

    public MutableDouble bfl() {
        return this.circleOutlineSize;
    }

    public aCN bfm() {
        return this.timeTextColor;
    }

    public aCN bfn() {
        return this.potionTextColor;
    }

    public MutableBoolean bfo() {
        return this.formattedDuration;
    }

    public Set<br> bfp() {
        return this.ccy;
    }

    public MutableBoolean bfq() {
        return this.renderMinimalCircles;
    }

    static /* synthetic */ a a(bs bs2) {
        return bs2.potionStatusType;
    }

    static /* synthetic */ a a(bs bs2, a a2) {
        bs2.potionStatusType = a2;
        return bs2.potionStatusType;
    }

    private static enum a {
        VANILLA(115, 160, LC.cW("Vanilla")),
        CIRCLE(50, 105, LC.cW("Minimal"));

        private final int x;
        private final int y;
        private final String niceName;
        private final f defaultBox;

        private a(int n3, int n4, String string2) {
            this.defaultBox = new b(l.MIDDLE_LEFT, 0.0f, 0.5f, n3, n4, 1920, 1080);
            this.x = n3;
            this.y = n4;
            this.niceName = string2;
        }

        public String toString() {
            return LC.translate(this.niceName, new Object[0]);
        }
    }
}

