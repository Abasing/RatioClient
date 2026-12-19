/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.render;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.Ah;
import net.badlion.a.FF;
import net.badlion.a.FH;
import net.badlion.a.Fs;
import net.badlion.a.JC;
import net.badlion.a.Ky;
import net.badlion.a.LC;
import net.badlion.a.MO;
import net.badlion.a.MT;
import net.badlion.a.Vg;
import net.badlion.a.WJ;
import net.badlion.a.Xl;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yl;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aiJ;
import net.badlion.a.aue;
import net.badlion.a.b;
import net.badlion.a.d;
import net.badlion.a.dO;
import net.badlion.a.db;
import net.badlion.a.eh;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.gD;
import net.badlion.a.gE;
import net.badlion.a.gb;
import net.badlion.a.gc;
import net.badlion.a.gp;
import net.badlion.a.gr;
import net.badlion.a.gy;
import net.badlion.a.h;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.a.nd;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.aY;
import net.badlion.clientcommon.mods.render.bG;
import net.badlion.clientcommon.mods.render.bH;
import net.badlion.clientcommon.mods.render.bI;
import net.badlion.clientcommon.mods.render.bJ;
import net.badlion.clientcommon.mods.render.bK;
import net.badlion.clientcommon.mods.render.bL;
import net.badlion.clientcommon.mods.render.bN;
import net.badlion.clientcommon.mods.render.bO;
import net.badlion.clientcommon.mods.render.bP;
import net.badlion.clientcommon.mods.render.bQ;
import net.badlion.clientcommon.mods.render.bR;
import net.badlion.clientcommon.mods.render.bS;
import net.badlion.clientcommon.mods.render.bT;
import net.badlion.clientcommon.mods.render.bU;
import net.badlion.clientcommon.mods.render.bV;
import net.badlion.clientcommon.mods.render.dq;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.aj;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.cb;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public abstract class bF
extends Ys
implements aiJ {
    private static final Logger LOGGER = LogManager.getLogger(bF.class);
    private static final List<gb> ccJ = Collections.singletonList(gb.GRAPHICS);
    private static final Xl ccK = ab.mp("[");
    private static final Xl ccL = ab.mp("]");
    @aBP
    @Deprecated
    protected gr centerBox = null;
    @aBP
    @Deprecated
    protected gr topLeftBox = null;
    @aBP
    @Deprecated
    protected gr bottomRightBox = null;
    @aBP
    @Deprecated
    private gD snapping = new gD();
    protected transient boolean ccM = true;
    protected transient boolean ccN = false;
    protected transient int ccO = -1;
    protected transient int ccP = -1;
    protected transient float ccQ = -1.0f;
    protected transient float ccR = -1.0f;
    protected transient float ccS = -1.0f;
    protected transient gb ccT = null;
    private transient List<gb> ccU = ccJ;
    @aBP
    protected gb selectedRenderMode = null;
    @aBP
    protected dO graphicModeSettings = new dO();
    @aBP
    protected aue customModText = new aue();
    @aBP
    protected eh textModeSettings = new eh();
    @aBP
    protected aY horizontalAlignment = null;
    @aBP
    protected dq verticalAlignment = null;
    protected transient f ccV = new b(l.MIDDLE_CENTER, 0.5f, 0.5f, 0.0f, 0.0f, 1920, 1080);
    protected transient boolean ccW = false;
    protected transient boolean ccX = false;
    protected transient boolean ccY = false;
    protected transient boolean ccZ = false;
    protected transient boolean cda = true;
    protected transient boolean cdb = false;
    protected transient Map<MutableInt, Pair<MutableInt, MutableInt>> cdc = new HashMap<MutableInt, Pair<MutableInt, MutableInt>>();
    protected transient f defaultBox;
    protected transient f box;
    private transient String boxId;

    public bF(String string, String string2, boolean bl2, Yv ... yvArray) {
        this(string, string2, null, bl2, yvArray);
    }

    public bF(String string, String string2, String string3, boolean bl2, Yv ... yvArray) {
        super(string, string2, bl2, yvArray);
        this.boxId = string3;
    }

    public void h(f f2) {
        this.defaultBox = f2;
    }

    protected void bC(int n2, int n3) {
        int n4 = 2;
        int n5 = 5;
        int n6 = 9 * n4 * n3 + n5 * n3;
        this.ccV = new b(l.MIDDLE_CENTER, 0.5f, 0.5f, n2, n6, 1920, 1080);
    }

    @Override
    public f aDS() {
        if (this.ccT == gb.TEXT) {
            return this.ccV;
        }
        return this.defaultBox;
    }

    public boolean apH() {
        return this.ccM;
    }

    public void bfr() {
        this.ccM = false;
        if (this.box != null) {
            db.getInstance().getActiveModProfile().unregisterBox(this.box);
        }
    }

    @Override
    public void init() {
        Yl yl2 = db.getInstance().getActiveModProfile();
        f f2 = yl2.getBoxForName(this.getBoxId());
        if (f2 != null) {
            this.box = f2;
        } else if (this.isEnabled() && this.defaultBox != null) {
            this.bdq();
        }
        this.registerEvent(a.MOTION_UPDATE);
        this.registerEvent(a.RENDER_GAME);
        super.init();
        eh eh2 = yl2.getTextModeSettings();
        dO dO2 = yl2.getGraphicModeSettings();
        this.textModeSettings.jl().ao(eh2.jl());
        this.textModeSettings.jm().ao(eh2.jm());
        this.textModeSettings.jn().ao(eh2.jn());
        this.textModeSettings.jJ().P(eh2.jJ());
        this.textModeSettings.jj().P(eh2.jj());
        this.textModeSettings.jK().P(eh2.jK());
        this.textModeSettings.jL().P(eh2.jL());
        this.textModeSettings.jM().P(eh2.jM());
        this.textModeSettings.jN().P(eh2.jN());
        this.textModeSettings.jO().a(eh2.jO());
        this.textModeSettings.jQ().P(eh2.jQ());
        this.graphicModeSettings.jg().P(dO2.jg());
        this.graphicModeSettings.jh().P(dO2.jh());
        this.graphicModeSettings.ji().P(dO2.ji());
        this.graphicModeSettings.jj().P(dO2.jj());
        this.graphicModeSettings.jk().ao(dO2.jk());
        this.graphicModeSettings.jl().ao(dO2.jl());
        this.graphicModeSettings.jm().ao(dO2.jm());
        this.graphicModeSettings.jn().ao(dO2.jn());
        this.graphicModeSettings.jr().ao(dO2.jr());
        this.graphicModeSettings.jo().ao(dO2.jo());
        this.aSw();
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        if (this.box == null) {
            this.bdq();
        }
        if (this.box != null) {
            if (!this.isCurrentlyEnabled()) {
                if (this.box instanceof i) {
                    gy.a((i)this.box);
                }
                db.getInstance().getActiveModProfile().unregisterBox(this.box);
            } else if (this.apH() && !(this.box instanceof i)) {
                db.getInstance().getActiveModProfile().registerBox(this.box);
            }
        }
    }

    public int getX() {
        if (this.box != null) {
            return (int)this.box.getX();
        }
        return 0;
    }

    public int getY() {
        if (this.box != null) {
            return (int)this.box.getY();
        }
        return 0;
    }

    public float du(float f2) {
        return bV.a(f2, (aiJ)this);
    }

    public float dv(float f2) {
        return bV.b(f2, this);
    }

    public void a(aY aY2) {
        this.horizontalAlignment = aY2;
    }

    public void a(dq dq2) {
        this.verticalAlignment = dq2;
    }

    public aY bfs() {
        return this.horizontalAlignment;
    }

    public dq bft() {
        return this.verticalAlignment;
    }

    public int getWidth() {
        if (this.box != null) {
            return (int)this.box.getWidth();
        }
        return 1;
    }

    public int getHeight() {
        if (this.box != null) {
            return (int)this.box.getHeight();
        }
        return 1;
    }

    public double getScaleX() {
        return bV.a(this);
    }

    public double getScaleY() {
        return bV.b(this);
    }

    @Deprecated
    public double gW(int n2) {
        return this.topLeftBox.e((double)n2 / 32.0);
    }

    @Deprecated
    public double gX(int n2) {
        return this.topLeftBox.f((double)n2 / 32.0);
    }

    @Deprecated
    public double gY(int n2) {
        return this.bottomRightBox.e((double)n2 / 32.0) - this.topLeftBox.e((double)n2 / 32.0);
    }

    @Deprecated
    public double gZ(int n2) {
        return this.bottomRightBox.f((double)n2 / 32.0) - this.topLeftBox.f((double)n2 / 32.0);
    }

    @Deprecated
    public gr bfu() {
        return this.topLeftBox;
    }

    @Deprecated
    public gr bfv() {
        return this.bottomRightBox;
    }

    @Deprecated
    public gD bfw() {
        return this.snapping;
    }

    @Override
    public void reset() {
        Yl yl2 = db.getInstance().getActiveModProfile();
        this.textModeSettings = yl2.getTextModeSettings().jR();
        this.graphicModeSettings = yl2.getGraphicModeSettings().ju();
        this.horizontalAlignment = null;
        this.verticalAlignment = null;
        this.selectedRenderMode = null;
        this.aSw();
        if (this.box != null && this.apH()) {
            if (this.box instanceof i && ((i)this.box).getParent().isEditable()) {
                gy.a((i)this.box);
            }
            yl2.unregisterBox(this.box);
            yl2.removeBox(this.box);
            this.box = null;
        }
        if (this.defaultBox != null) {
            this.bdq();
            if (this.isEnabled() && this.apH()) {
                yl2.registerBox(this.box);
            }
        }
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.textModeSettings.jJ().awq();
            this.textModeSettings.jj().awq();
            this.textModeSettings.jQ().awq();
            this.textModeSettings.jK().awq();
            this.textModeSettings.jN().awq();
            this.textModeSettings.jM().awq();
            this.textModeSettings.jL().awq();
            this.graphicModeSettings.jg().awq();
            this.graphicModeSettings.jh().awq();
            this.graphicModeSettings.ji().awq();
            this.graphicModeSettings.jj().awq();
            if (!this.ccU.isEmpty()) {
                this.aSw();
                this.eF(((fC)event).lw());
            }
        }
        super.onEvent(event);
    }

    public void aDY() {
        this.fd(true);
    }

    public void fd(boolean bl2) {
        if (this.mz() instanceof d) {
            throw new IllegalStateException("ComputedBox must be given a width and height when rendered!");
        }
        this.c(this.ayg(), this.ayf(), bl2);
    }

    public void bn(int n2, int n3) {
        this.c(n2, n3, true);
    }

    public void c(float f2, float f3, boolean bl2) {
        bV.a(f2, f3, bl2, this);
    }

    private void h(int n2, int n3, boolean bl2) {
        aF.glPushMatrix(bl2);
        if (this.ccN) {
            aF.glTranslatef(this.ccO, this.ccP, 0.0f, bl2);
            aF.glScaled(2.0, 2.0, 1.0, bl2);
        } else {
            float f2 = cb.bCT();
            aF.glScaled(1.0 / (double)f2, 1.0 / (double)f2, 1.0, bl2);
            double d2 = this.getScaleY();
            aF.glTranslatef(this.du((int)Math.round((double)n2 * d2)), this.dv((int)Math.round((double)n3 * d2)), 0.0f, bl2);
            aF.glScaled(d2, d2, 1.0, bl2);
        }
    }

    public void aDZ() {
        this.fe(true);
    }

    public void fe(boolean bl2) {
        aF.glPopMatrix(bl2);
    }

    @Override
    public f mz() {
        if (this.box == null) {
            this.bdq();
        }
        return this.box;
    }

    @Override
    public void g(f f2) {
        this.box = f2;
    }

    public int ayg() {
        f f2 = this.aDS();
        if (f2 != null) {
            return (int)f2.getWidth();
        }
        return 0;
    }

    public float bfx() {
        f f2 = this.aDS();
        if (f2 != null) {
            return f2.getWidth();
        }
        return 0.0f;
    }

    public int ayf() {
        f f2 = this.aDS();
        if (f2 != null) {
            return (int)f2.getHeight();
        }
        return 0;
    }

    public float bfy() {
        f f2 = this.aDS();
        if (f2 != null) {
            return f2.getHeight();
        }
        return 0.0f;
    }

    protected void a(gb ... gbArray) {
        this.ccU = Arrays.asList(gbArray);
    }

    protected void eF(boolean bl2) {
    }

    protected void a(boolean bl2, gp ... gpArray) {
        this.a(bl2, true, gpArray);
    }

    protected void a(boolean bl2, boolean bl3, gp ... gpArray) {
        boolean bl4;
        boolean bl5 = this.textModeSettings.jp().isTrue();
        boolean bl6 = this.textModeSettings.iG().isTrue();
        boolean bl7 = bl4 = bl6 || bl2 || !db.jn.Mm();
        if (bl4) {
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        int n2 = 2;
        int n3 = 5;
        int n4 = 0;
        int n5 = 0;
        for (gp gp2 : gpArray) {
            float f2 = 2.0f * (float)this.getScaleY();
            int n6 = bl6 ? 11 : db.minecraft.UO().abU();
            int n7 = this.textModeSettings.jO().getValue().render(gp2.getPrefix(), gp2.getValue(), this.textModeSettings, new bG(this, bl6, n6, f2));
            n4 = bl3 ? Math.max(n4, n7 * n2) : n4 + n7 * n2;
            n5 = (bl3 ? n5 + n6 * n2 : n6 * n2) + n3;
        }
        this.h(n4, n5, bl4);
        aF.glScaled(n2, n2, 1.0, bl4);
        int n8 = 1 - this.mz().getQuadrant().getXMultiplier();
        int n9 = this.textModeSettings.jj().isEnabled() ? 1 : 0;
        if (n9 == 0) {
            aF.glTranslatef(bl6 ? -3.0f : -1.5f, 0.0f, 0.0f, bl4);
        }
        if (this.bfE()) {
            float f3;
            float f4 = f3 = bl6 ? 2.5f : 5.0f;
            if (!bl6 && n9 == 0) {
                f3 /= 2.0f;
            }
            if (this.mz().getQuadrant().isLeftSide()) {
                aF.glTranslatef(f3, 0.0f, 0.0f, bl4);
            } else if (this.mz().getQuadrant().isRightSide()) {
                aF.glTranslatef(-f3, 0.0f, 0.0f, bl4);
            }
        }
        aj aj2 = this.ccT == gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();
        boolean bl8 = false;
        for (gp gp3 : gpArray) {
            MutableInt[] mutableIntArray = gp3.my();
            int[] nArray = new int[]{0};
            int n10 = this.textModeSettings.jO().getValue().render(gp3.getPrefix(), gp3.getValue(), this.textModeSettings, new bN(this, bl6, n8, bl5, bl4, mutableIntArray, nArray));
            if (this.bfE()) {
                float f5;
                float f6 = f5 = n9 == 0 && bl6 ? -1.0f : 0.0f;
                if (bl6) {
                    float f7 = 2.0f * (float)this.getScaleY();
                    aF.glPushMatrix();
                    aF.glScalef(1.0f / f7, 1.0f / f7, 1.0f);
                    db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, ((float)(n8 - 3) + f5) * f7, 0.0f, 11.0f * f7, ccK, (aCN)aj2, bl5);
                    db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)(n8 + n10 + 1) * f7, 0.0f, 11.0f * f7, ccL, (aCN)aj2, bl5);
                    aF.glPopMatrix();
                } else if (!bl4) {
                    Pair<MutableInt, MutableInt> pair = this.b(mutableIntArray[0]);
                    db.jn.a(pair.getA(), ccK, (int)((float)(n8 - 4) + f5), 2, (aCN)aj2, bl5);
                    db.jn.a(pair.getB(), ccL, n8 + n10, 2, (aCN)aj2, bl5);
                } else {
                    db.minecraft.UO().a("[", (int)((float)(n8 - 4) + f5), 2, (aCN)aj2, bl5, false);
                    db.minecraft.UO().a("]", n8 + n10, 2, (aCN)aj2, bl5, false);
                }
            }
            aF.glTranslatef(bl3 ? 0.0f : (float)(10 + n10), bl3 ? 12.0f : 0.0f, 0.0f, bl4);
        }
        this.fe(bl4);
        if (bl4) {
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }

    protected void a(MutableInt mutableInt, int n2, int n3, Xl xl2, aCN aCN2) {
        this.a(n2, n3, this.getWidth(), this.getHeight(), new cq(mutableInt, xl2, aCN2));
    }

    protected void a(MutableInt mutableInt, int n2, int n3, Xl xl2) {
        this.a(n2, n3, this.getWidth(), this.getHeight(), new cq(mutableInt, xl2));
    }

    protected void a(MutableInt mutableInt, Xl xl2) {
        this.a(new cq(mutableInt, xl2));
    }

    protected void a(MutableInt mutableInt, Xl xl2, aCN aCN2) {
        this.a(new cq(mutableInt, xl2, 1.0f, aCN2));
    }

    protected void l(Object ... objectArray) {
        int n2 = 0;
        for (Object object : objectArray) {
            if (object instanceof cq) {
                ++n2;
                continue;
            }
            if (object instanceof Collection) {
                n2 += ((Collection)object).size();
                continue;
            }
            if (!(object instanceof cq[])) continue;
            n2 += ((cq[])object).length;
        }
        Object[] objectArray2 = new cq[n2];
        int n3 = 0;
        for (Object object : objectArray) {
            cq[] cqArray;
            if (object instanceof cq) {
                objectArray2[n3++] = (cq)object;
                continue;
            }
            if (object instanceof Collection) {
                cqArray = (cq[])object;
                for (cq cq2 : cqArray) {
                    objectArray2[n3++] = cq2;
                }
                continue;
            }
            if (!(object instanceof cq[])) continue;
            for (cq cq3 : cqArray = (cq[])object) {
                objectArray2[n3++] = cq3;
            }
        }
        this.a((cq[])objectArray2);
    }

    protected void a(cq ... cqArray) {
        this.a(0, cqArray);
    }

    protected void a(int n2, cq ... cqArray) {
        this.a(0, n2, cqArray);
    }

    protected void a(int n2, int n3, cq ... cqArray) {
        this.a(n2, n3, this.getGraphicModeSettings().iG().booleanValue(), cqArray);
    }

    protected void a(int n2, int n3, boolean bl2, cq ... cqArray) {
        this.a(n2, n3, this.getWidth(), this.getHeight(), bl2, this.getGraphicModeSettings().jp().booleanValue(), cqArray);
    }

    protected void a(int n2, int n3, boolean bl2, boolean bl3, cq ... cqArray) {
        this.a(n2, n3, this.getWidth(), this.getHeight(), bl2, bl3, cqArray);
    }

    protected void a(int n2, int n3, int n4, int n5, cq ... cqArray) {
        dO dO2 = this.getGraphicModeSettings();
        this.a(n2, n3, n4, n5, dO2.iG().booleanValue(), dO2.jp().booleanValue(), cqArray);
    }

    protected void a(int n2, int n3, int n4, int n5, boolean bl2, boolean bl3, cq ... cqArray) {
        boolean bl4 = bl2 || !db.jn.Mm();
        this.gq(bl4);
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (cq cq2 : cqArray) {
            float f4 = this.getGraphicModeSettings().js().getValue().floatValue() * 2.0f * (float)this.getScaleY() * cq2.getSize();
            float f5 = !bl2 ? (float)db.minecraft.UO().abU() : f4 * 11.0f;
            f3 += f5;
        }
        f3 = !bl2 ? (f3 += (float)(cqArray.length - 1)) : (float)((double)f3 + (double)(cqArray.length - 1) * this.getScaleY());
        float f6 = f3 / 2.0f;
        aj aj2 = this.ccT == gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();
        for (cq cq3 : cqArray) {
            float f7;
            float f8;
            float f9;
            Xl xl2 = cq3.bDj();
            aCN aCN2 = cq3.getColor();
            if (aCN2 == null) {
                aCN2 = this.getGraphicModeSettings().ji();
            }
            if (!aCN2.isEnabled()) continue;
            aF.glPushMatrix(bl4);
            double d2 = this.getScaleY();
            float f10 = this.getGraphicModeSettings().js().getValue().floatValue() * 2.0f * (float)d2 * cq3.getSize();
            if (!bl2) {
                f9 = db.minecraft.UO().abU();
                f8 = db.minecraft.UO().g(xl2);
            } else {
                f9 = f10 * 11.0f;
                f8 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f9, xl2);
            }
            float f11 = (float)n4 / 2.0f;
            float f12 = (float)n5 / 2.0f;
            float f13 = f8 / 2.0f;
            int n6 = n2;
            if (!(this.ccT != gb.TEXT && (this.graphicModeSettings.jg().isEnabled() || this.graphicModeSettings.jh().isEnabled()) || this.cdb)) {
                aF.glTranslatef(0.0f, f12, 0.0f, bl4);
                float f14 = bl2 ? 1.0f / f10 : 1.0f;
                f7 = bl2 ? 4.0f : 0.0f;
                f f15 = this.mz();
                l l2 = f15 == null ? l.TOP_LEFT : f15.getQuadrant();
                if (l2.isCenter()) {
                    aF.glTranslatef(f11, 0.0f, 0.0f, bl4);
                } else if (l2.isLeftSide()) {
                    n6 = (int)((float)n6 + ((f13 + 5.0f) * f14 + f7));
                } else if (l2.isRightSide()) {
                    n6 = (int)((float)n6 + (((float)n4 / (bl2 ? 1.0f : f10) - f8 / 2.0f - (float)(bl2 ? 0 : 5)) * f14 - f7));
                }
                if (l2.isBottomSide()) {
                    n3 = (int)((float)n3 + (bl2 ? 1.5f : 3.0f));
                } else if (l2.isTopSide()) {
                    n3 = (int)((float)n3 - (bl2 ? 1.5f : 3.0f));
                }
            } else {
                aF.glTranslatef(f11, f12, 0.0f, bl4);
            }
            if (!bl2) {
                aF.glTranslatef(f10 / 2.0f, f10 / 2.0f, 0.0f, bl4);
                aF.glScaled(f10, f10, 1.0, bl4);
                aF.glTranslatef((int)(-f13), f2 - (float)((int)f6), 0.0f, bl4);
                if (db.jn.Mm()) {
                    MutableInt mutableInt = cq3.bDi();
                    if (this.bfE() && mutableInt.getValue() != -1 && ((aCN)aj2).isEnabled()) {
                        Pair<MutableInt, MutableInt> pair = this.b(mutableInt);
                        db.jn.a(pair.getA(), ccK, n6 - 4, n3, (aCN)aj2, bl3);
                        db.jn.a(pair.getB(), ccL, (int)((float)n6 + f8), n3, (aCN)aj2, bl3);
                    }
                    db.jn.a(mutableInt, xl2, n6, n3, aCN2, bl3);
                } else {
                    if (this.bfE() && ((aCN)aj2).isEnabled()) {
                        db.minecraft.UO().a("[", n6 - 4, n3, (aCN)aj2, bl3, false);
                        db.minecraft.UO().a("]", (int)((float)n6 + f8), n3, (aCN)aj2, bl3, false);
                    }
                    db.minecraft.UO().a(xl2, n6, n3, aCN2, bl3);
                }
            } else {
                aF.glTranslatef(-f13, f2 - f6, 0.0f);
                boolean bl5 = this.bfF();
                f7 = f9;
                if (bl5) {
                    f9 = 240.0f;
                    f8 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f9, xl2);
                    float f16 = f10 * 11.0f / f9;
                    f10 = f10 / f7 * f9;
                    aF.glPushMatrix();
                    aF.glScalef(f16, f16, 1.0f);
                }
                if (this.bfE()) {
                    db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)(n6 - 4) * f10, (float)n3 * f10 - f10, f9, "[", (aCN)aj2, bl3);
                    db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)n6 * f10 + f8, (float)n3 * f10 - f10, f9, "]", (aCN)aj2, bl3);
                }
                db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)n6 * f10, (float)n3 * f10 - f10, f9, xl2, aCN2, bl3);
                if (bl5) {
                    aF.glPopMatrix();
                }
                f9 = f7;
            }
            aF.glPopMatrix(bl4);
            f2 += f9 * cq3.getSize();
            if (!bl2) {
                f2 += 1.0f;
                continue;
            }
            f2 = (float)((double)f2 + 1.0 * this.getScaleY());
        }
        this.gr(bl4);
    }

    protected void b(int n2, int n3, boolean bl2, cq ... cqArray) {
        this.a(n2, n3, this.getHeight(), bl2, cqArray);
    }

    protected void a(int n2, int n3, int n4, boolean bl2, cq ... cqArray) {
        boolean bl3 = bl2 || !db.jn.Mm();
        this.gq(bl3);
        boolean bl4 = this.getGraphicModeSettings().jp().getValue();
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (cq cq2 : cqArray) {
            float f4 = this.getGraphicModeSettings().js().getValue().floatValue() * 2.0f * (float)this.getScaleY() * cq2.getSize();
            float f5 = !bl2 ? (float)db.minecraft.UO().abU() : f4 * 11.0f;
            f3 += f5;
        }
        f3 = !bl2 ? (f3 += (float)(cqArray.length - 1)) : (float)((double)f3 + (double)(cqArray.length - 1) * this.getScaleY());
        float f6 = f3 / 2.0f;
        aj aj2 = this.ccT == gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();
        for (cq cq3 : cqArray) {
            float f7;
            float f8;
            Xl xl2 = cq3.bDj();
            aCN aCN2 = cq3.getColor();
            if (aCN2 == null) {
                aCN2 = this.getGraphicModeSettings().ji();
            }
            aF.glPushMatrix(bl3);
            float f9 = this.getGraphicModeSettings().js().getValue().floatValue() * 2.0f * (float)this.getScaleY() * cq3.getSize();
            if (!bl2) {
                f8 = db.minecraft.UO().abU();
                f7 = db.minecraft.UO().g(xl2);
            } else {
                f8 = f9 * 11.0f;
                f7 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f8, xl2);
            }
            float f10 = (float)n4 / 2.0f;
            aF.glTranslatef(0.0f, f10, 0.0f, bl3);
            if (!bl2) {
                aF.glTranslatef(0.0f, f9 / 2.0f, 0.0f, bl3);
                aF.glScaled(f9, f9, 1.0, bl3);
                aF.glTranslatef(0.0f, f2 - (float)((int)f6), 0.0f, bl3);
                if (db.jn.Mm()) {
                    MutableInt mutableInt = cq3.bDi();
                    if (this.bfE() && mutableInt.getValue() != -1) {
                        Pair<MutableInt, MutableInt> pair = this.b(mutableInt);
                        db.jn.a(pair.getA(), "[", n2 - 4, n3, (aCN)aj2, bl4);
                        db.jn.a(pair.getB(), "]", (int)((float)n2 + f7), n3, (aCN)aj2, bl4);
                    }
                    db.jn.a(cq3.bDi(), xl2, n2, n3, aCN2, bl4);
                } else {
                    db.minecraft.UO().a(xl2, n2, n3, aCN2, bl4);
                }
            } else {
                aF.glTranslatef(0.0f, f2 - f6, 0.0f);
                boolean bl5 = this.bfF();
                if (bl5) {
                    float f11 = f8;
                    f8 = 240.0f;
                    f7 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f8, xl2);
                    float f12 = f9 * 11.0f / f8;
                    f9 = f9 / f11 * f8;
                    aF.glPushMatrix();
                    aF.glScalef(f12, f12, 1.0f);
                }
                if (this.bfE()) {
                    db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)(n2 - 4) * f9, (float)n3 * f9 - f9, f8, "[", (aCN)aj2, bl4);
                    db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)n2 * f9 + f7, (float)n3 * f9 - f9, f8, "]", (aCN)aj2, bl4);
                }
                db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)n2 * f9, (float)n3 * f9 - f9, f8, xl2, aCN2, bl4);
                if (bl5) {
                    aF.glPopMatrix();
                }
            }
            aF.glPopMatrix(bl3);
            f2 += f8 * cq3.getSize();
            if (!bl2) {
                f2 += 1.0f;
                continue;
            }
            f2 = (float)((double)f2 + 1.0 * this.getScaleY());
        }
        this.gr(bl3);
    }

    protected float a(MutableInt mutableInt, String string, aCN aCN2) {
        return this.a(mutableInt, 0.0f, 0.0f, string, aCN2);
    }

    protected float a(MutableInt mutableInt, float f2, float f3, String string, aCN aCN2) {
        return this.a(mutableInt, f2, f3, string, this.getGraphicModeSettings().iG().booleanValue(), aCN2);
    }

    protected float a(MutableInt mutableInt, float f2, float f3, String string, boolean bl2, aCN aCN2) {
        return this.a(mutableInt, f2, f3, string, bl2, this.getGraphicModeSettings().jp().isTrue(), aCN2);
    }

    protected float a(bk.b b2, MutableInt mutableInt, float f2, float f3, String string, boolean bl2, aCN aCN2) {
        return this.a(b2, mutableInt, f2, f3, string, bl2, this.getGraphicModeSettings().jp().isTrue(), aCN2);
    }

    protected float a(MutableInt mutableInt, float f2, float f3, String string, boolean bl2, boolean bl3, aCN aCN2) {
        return this.a(bk.b.GUI_INGAME, mutableInt, f2, f3, ab.mr(string), bl2, bl3, aCN2);
    }

    protected float a(bk.b b2, MutableInt mutableInt, float f2, float f3, String string, boolean bl2, boolean bl3, aCN aCN2) {
        return this.a(b2, mutableInt, f2, f3, ab.mr(string), bl2, bl3, aCN2);
    }

    protected float b(MutableInt mutableInt, Xl xl2, aCN aCN2) {
        return this.a(mutableInt, 0.0f, 0.0f, xl2, aCN2);
    }

    protected float a(MutableInt mutableInt, float f2, float f3, Xl xl2, aCN aCN2) {
        return this.a(mutableInt, f2, f3, xl2, this.getGraphicModeSettings().iG().booleanValue(), aCN2);
    }

    protected float a(MutableInt mutableInt, float f2, float f3, Xl xl2, boolean bl2, aCN aCN2) {
        return this.a(bk.b.GUI_INGAME, mutableInt, f2, f3, xl2, bl2, this.getGraphicModeSettings().jp().isTrue(), aCN2);
    }

    protected float a(MutableInt mutableInt, float f2, float f3, Xl xl2, boolean bl2, boolean bl3, aCN aCN2) {
        return this.a(bk.b.GUI_INGAME, mutableInt, f2, f3, xl2, bl2, bl3, aCN2);
    }

    protected float a(bk.b b2, MutableInt mutableInt, float f2, float f3, Xl xl2, boolean bl2, boolean bl3, aCN aCN2) {
        float f4;
        aj aj2;
        boolean bl4 = bl2 || !db.jn.Mm();
        this.gq(bl4);
        float f5 = this.getGraphicModeSettings().js().getValue().floatValue() * 2.0f * (float)this.getScaleY();
        aj aj3 = aj2 = this.ccT == gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();
        if (!bl2) {
            aF.glTranslatef(f5 / 2.0f, f5 / 2.0f, 0.0f, bl4);
            f4 = db.minecraft.UO().g(xl2);
            aF.glScaled(f5, f5, 1.0, bl4);
            if (db.jn.Mm()) {
                if (this.bfE() && mutableInt.getValue() != -1) {
                    Pair<MutableInt, MutableInt> pair = this.b(mutableInt);
                    db.jn.a(b2, pair.getA(), "[", (int)f2 - 4, (int)f3, (aCN)aj2, bl3);
                    db.jn.a(b2, pair.getB(), "]", (int)(f2 + f4), (int)f3, (aCN)aj2, bl3);
                }
                db.jn.a(b2, mutableInt, xl2, (int)f2, (int)f3, aCN2, bl3);
            } else {
                if (this.bfE()) {
                    db.minecraft.UO().a("[", (int)f2 - 4, (int)f3, (aCN)aj2, bl3, false);
                    db.minecraft.UO().a("]", (int)(f2 + f4), (int)f3, (aCN)aj2, bl3, false);
                }
                db.minecraft.UO().a(xl2, (int)f2, (int)f3, aCN2, bl3);
            }
        } else {
            float f6 = f5 * 11.0f;
            boolean bl5 = this.bfF();
            if (bl5) {
                float f7 = f6;
                f6 = 240.0f;
                float f8 = f5 * 11.0f / f6;
                f5 = f5 / f7 * f6;
                aF.glPushMatrix();
                aF.glScalef(f8, f8, 1.0f);
            }
            if (f6 == Float.POSITIVE_INFINITY || f6 == Float.NEGATIVE_INFINITY) {
                LOGGER.info("Font height is {} scale multiplier {} Scale Y {} textSize {}", (Object)Float.valueOf(f6), (Object)Float.valueOf(f5), (Object)Float.valueOf((float)this.getScaleY()), (Object)this.getGraphicModeSettings().js().getValue());
                f6 = 18.0f;
            }
            f4 = db.customFontManager.a(null, MT.OPEN_SANS_SEMIBOLD, f2 * f5, f3 * f5 - f5, f6, xl2, MO.ASCENT, MO.ASCENT, bl3, aCN2) / f5;
            if (this.bfE()) {
                db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (f2 - 4.0f) * f5, f3 * f5 - f5, f6, "[", (aCN)aj2, bl3);
                db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f2 * f5 + f4, f3 * f5 - f5, f6, "]", (aCN)aj2, bl3);
            }
            if (bl5) {
                aF.glPopMatrix();
            }
            f4 -= f2;
        }
        this.gr(bl4);
        return f4;
    }

    private Pair<MutableInt, MutableInt> b(MutableInt mutableInt) {
        Pair<MutableInt, MutableInt> pair = this.cdc.get(mutableInt);
        if (pair == null) {
            pair = Pair.of(new MutableInt(-1), new MutableInt(-1));
            this.cdc.put(mutableInt, pair);
        }
        return pair;
    }

    private void gq(boolean bl2) {
        aF.glPushMatrix(bl2);
        if (bl2) {
            db.iW.aeq();
            db.iW.aem();
            db.iW.adX();
            db.iW.adZ();
        }
        aF.glScaled(1.0 / this.getScaleX(), 1.0 / this.getScaleY(), 1.0, bl2);
    }

    private void gr(boolean bl2) {
        aF.glPopMatrix(bl2);
    }

    protected void a(@NotNull Vg vg2, int n2, int n3) {
        db.minecraft.UV().a(vg2, n2, n3, false, true);
    }

    protected void e(@NotNull Vg vg2, int n2, int n3) {
        db.minecraft.UV().a(vg2, n2, n3, true, true);
    }

    protected void a(YO yO2, float f2, bF ... bFArray) {
        if (this.ccU.size() > 1) {
            StringBuilder stringBuilder = new StringBuilder(LC.b("Render Mode", new Object[0]));
            for (gb gb2 : this.aSu()) {
                stringBuilder.append(zV.Xn);
                stringBuilder.append(gb2.getNiceName());
            }
            bO bO2 = new bO(this, bFArray);
            if (db.eX()) {
                yO2.a(YJ.ADVANCED).a((YN<?, ?>)new Ze<gb>(LC.b("Render Mode", new Object[0]), this.ccT, gb.values(), bO2)).aox();
            } else {
                yO2.a(YJ.NONE).b(stringBuilder.toString(), new FF(f2, this.aSu(), this.ccT, bO2));
            }
        }
    }

    protected void a(YO yO2) {
        if (!db.eX()) {
            yO2.a(YJ.NONE).b(LC.b("Customize Text", new Object[0]), new Fs(this));
        }
    }

    public void a(YO yO2, float f2) {
        this.a(yO2, f2, true);
    }

    public void a(YO yO2, float f2, boolean bl2) {
        YQ yQ2 = yO2.a(YJ.GENERAL);
        YQ yQ3 = yO2.a(YJ.COLOR);
        YQ yQ4 = yO2.a(YJ.ADVANCED);
        switch (this.ccT) {
            case TEXT: {
                yQ2.a((YN<?, ?>)new Ze<gc>(LC.b("Formatting", new Object[0]), this.textModeSettings.jO().getValue(), gc.values(), new bP(this), new bQ(this)));
                yQ2.a((YN<?, ?>)new Zh(LC.b("Prefix", new Object[0]), this.textModeSettings.jP(), new bR(this)));
                if (this.ccY) {
                    yQ3.a((YN<?, ?>)new Zj(LC.b("Brackets", new Object[0]), this.textModeSettings.jQ()).eA(true));
                }
                if (!db.eX()) {
                    yQ2.a((YN<?, ?>)new Zh(LC.b("Text Shadow", new Object[0]), this.textModeSettings.jp(), new bS(this)));
                    if (!this.ccX) {
                        yQ2.a((YN<?, ?>)new Zh(LC.b("Badlion Font", new Object[0]), this.textModeSettings.iG(), new bT(this)));
                        yQ2.a((YN<?, ?>)new Zh(LC.b("Vanilla Font", new Object[0]), this.textModeSettings.jq(), new bU(this)));
                    }
                }
                yQ3.a((YN<?, ?>)new Zj(LC.b("Prefix", new Object[0]), this.textModeSettings.jJ()));
                yQ3.a((YN<?, ?>)new Zj(LC.b("Prefix Brackets", new Object[0]), this.textModeSettings.jj()));
                yQ3.a((YN<?, ?>)new Zj(LC.b("Value", new Object[0]), this.textModeSettings.jK()));
                break;
            }
            case GRAPHICS: {
                if (this.bcl()) break;
                yQ3.a((YN<?, ?>)new Zj(LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).eA(true).aoL());
                yQ3.a((YN<?, ?>)new Zj(LC.b("Background Border", new Object[0]), this.graphicModeSettings.jh()).eA(true).aoL());
                yQ2.a((YN<?, ?>)new Zh(LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo()));
                if (this.ccY) {
                    yQ3.a((YN<?, ?>)new Zj(LC.b("Brackets", new Object[0]), this.graphicModeSettings.jj()).eA(true));
                }
                if (this.cda) {
                    yQ3.a((YN<?, ?>)new Zj(LC.b("Text", new Object[0]), this.graphicModeSettings.ji()));
                }
                if (this.ccZ) {
                    yQ2.a((YN<?, ?>)new Zh(LC.b("Colon", new Object[0]), this.graphicModeSettings.jk()));
                }
                if (!db.eX()) {
                    yQ2.a((YN<?, ?>)new Zh(LC.b("Text Shadow", new Object[0]), this.graphicModeSettings.jp(), new bH(this)));
                    if (!this.ccX) {
                        yQ4.a((YN<?, ?>)new Zh(LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG(), new bI(this)));
                        yQ4.a((YN<?, ?>)new Zh(LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jq(), new bJ(this)));
                    }
                }
                yQ4.a((YN<?, ?>)new Zl(LC.b("Border Width", new Object[0]), new bK(this), this.graphicModeSettings.jt(), 1.0f, 10.0f, 1.0f));
                if (!this.ccW) break;
                yQ4.a((YN<?, ?>)new Zl(LC.b("Text Size", new Object[0]), new bL(this), this.graphicModeSettings.js().getValue().floatValue(), 0.2f, 1.5f, 0.1f));
            }
        }
    }

    private zu<?> a(zu<?> zu2, float f2, String string, boolean bl2) {
        return this.a(null, zu2, f2, string, bl2);
    }

    private zu<?> a(MutableBoolean mutableBoolean, zu<?> zu2, float f2, String string, boolean bl2) {
        if (bl2) {
            return new FH(f2, string, mutableBoolean, zu2).ck(true);
        }
        JC.b(zu2, f2);
        String string2 = "smm";
        if (db.getInstance().fu().hl() == nd.CENTER) {
            string2 = "cmm";
        }
        return ((zt)new zt().c("mod-option-parent", string2 + "-mod-option-parent")).d(new zu[]{new Ah(string).c("mod-option-text", string2 + "-mod-option-text", db.eX() ? "lite-mod-option-text" : ""), zu2});
    }

    protected boolean bcl() {
        return false;
    }

    public void aSx() {
    }

    public void aSw() {
        gb gb2 = this.ccT;
        if (this.selectedRenderMode == null) {
            gb gb3 = db.getInstance().getActiveModProfile().getDefaultModMode();
            this.ccT = this.ccU.contains((Object)gb3) ? gb3 : this.ccU.get(0);
            if (gb2 != null && gb2 != this.ccT) {
                this.bfz();
            }
        } else if (this.ccT != this.selectedRenderMode) {
            this.ccT = this.selectedRenderMode;
            if (gb2 != null) {
                this.h(this.getScaleX(), this.getScaleY());
            }
        }
        if (this.ccT == null || !this.ccU.contains((Object)this.ccT)) {
            this.selectedRenderMode = this.ccT = this.ccU.get(0);
        }
    }

    public void bfz() {
        this.h(1.0, 1.0);
    }

    public void h(double d2, double d3) {
        if (this.aDS() != null && this.box != null) {
            if (this.box instanceof i) {
                gy.a((i)this.box);
            }
            if (this.box instanceof i) {
                h h2 = ((i)this.box).getParent();
                db.jZ = db.jZ + String.format("Reset Box %s was still SubBox after unlocking %s %s\n", this.box.getIdentifier(), this.getName(), h2 == null ? "null parent" : h2.getIdentifier());
            }
            this.box.setSize((int)Math.round((double)this.aDS().getWidth() * d2), (int)Math.round((double)this.aDS().getHeight() * d3));
        }
    }

    public void H(int n2, int n3, int n4, int n5) {
        double d2 = (double)this.mz().getWidth() / (double)this.ayg();
        double d3 = (double)this.mz().getHeight() / (double)this.ayf();
        this.bC(n2, n3);
        this.defaultBox.setSize(n4, n5);
        this.h(d2, d3);
    }

    public dO getGraphicModeSettings() {
        return this.graphicModeSettings;
    }

    public aCN Ic() {
        return this.graphicModeSettings.jg();
    }

    public aCN bfA() {
        return this.graphicModeSettings.jh();
    }

    public int jt() {
        return this.graphicModeSettings.jt();
    }

    public gb aSv() {
        return this.ccT;
    }

    public gb bfB() {
        return this.selectedRenderMode;
    }

    public void b(gb gb2) {
        this.selectedRenderMode = gb2;
    }

    public List<gb> aSu() {
        return this.ccU;
    }

    public eh getTextModeSettings() {
        return this.textModeSettings;
    }

    public aue rT() {
        return this.customModText;
    }

    public void a(gr gr2) {
        this.topLeftBox = gr2;
    }

    public void b(gr gr2) {
        this.centerBox = gr2;
    }

    public void c(gr gr2) {
        this.bottomRightBox = gr2;
    }

    public void a(WJ wJ2, int n2, int n3, int n4, int n5, double d2) {
        db.jl.a(wJ2);
        db.iW.adZ();
        db.iW.aW(770, 771);
        int n6 = (int)((double)n4 * d2);
        int n7 = (int)((double)n5 * d2);
        db.iY.b(n2, n3, n6, n7, n6, n7, n6, n7);
    }

    public void updateBox() {
        f f2 = db.getInstance().getActiveModProfile().getBoxForMod(this);
        if (f2 != null) {
            this.box = f2;
        }
    }

    public void bfC() {
        if (this.box == null) {
            this.updateBox();
        }
        if (this.box == null) {
            this.bdq();
        }
        Yl yl2 = db.getInstance().getActiveModProfile();
        if (this.isEnabled() && this.apH() && !yl2.isBoxRegistered(this.box)) {
            yl2.registerBox(this.box);
        }
    }

    public void bdq() {
        if (this.defaultBox != null) {
            this.box = this.defaultBox.clone();
            if (this.ccT != null && this.ccT == gb.TEXT) {
                this.box.setSize(this.ccV.getWidth(), this.ccV.getHeight());
            }
            this.box.setIdentifier(this.getBoxId());
        }
    }

    @Override
    public String getBoxId() {
        return this.boxId == null ? this.getName() : this.boxId;
    }

    public void bfD() {
        if (this.box != null) {
            this.box.setIdentifier(this.getBoxId());
        }
    }

    public void aqW() {
    }

    public boolean apI() {
        if (this.box == null) {
            return true;
        }
        return !(this.box instanceof d);
    }

    protected boolean bfE() {
        if (!this.ccY) {
            return false;
        }
        return (this.ccT == gb.GRAPHICS || this.ccT == null) && this.graphicModeSettings.jj().isEnabled() || this.ccT == gb.TEXT && this.textModeSettings.jQ().isEnabled();
    }

    protected boolean bfF() {
        boolean bl2 = db.getInstance().fD().isOpen();
        if (bl2) {
            for (gE gE2 : db.getInstance().fD().mV().sn) {
                if (!gE2.mz().equals(this.mz()) && (!(this.mz() instanceof i) || !gE2.mz().equals(((i)this.mz()).getParent()))) continue;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean Lk() {
        return db.getInstance().getActiveModProfile().getBetterframesConfig().getLiteFancyFont().isTrue();
    }

    public void e(Ky ky2) {
        this.a(ky2, false);
    }

    public void a(Ky ky2, boolean bl2) {
        bV.a(ky2, bl2, (aiJ)this);
    }
}

