/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.collect.Sets
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.VD;
import net.badlion.a.VZ;
import net.badlion.a.Wf;
import net.badlion.a.XX;
import net.badlion.a.Xe;
import net.badlion.a.Xi;
import net.badlion.a.Xk;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class aah
extends Ys {
    @aBX(bpW="3.12")
    @aBP
    private final MutableBoolean outline = new MutableBoolean(true);
    @aBP
    private final aCN outlineColor = new aCN(-1);
    @aBX(bpW="3.12")
    @aBP
    private final MutableBoolean fill = new MutableBoolean(true);
    @aBP
    private final aCN fillColor = new aCN(619640052);
    @aBP
    private final MutableDouble thickness = new MutableDouble(2.0);
    @aBP
    private final MutableBoolean oneSideOnly = new MutableBoolean(false);
    @aBP
    private final az useBlockModels = new az(true);
    private final transient Cache<Object, List<a>> modelToProcessedLinesCache = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
    private final transient Cache<Object, List<VD>> quadCache = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
    private final transient List<VD> cubeQuads = b.apq();
    private final transient List<a> cubeLines = this.calculateLines(null, new ArrayList<a>(), this.cubeQuads);

    public aah() {
        super(LC.cW("Block Overlay"), LC.cW("Change colors when hovering on a block"), false, Yv.PVP);
        this.iconDimension = new aU(128, 128);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931820-Block-Overlay-Mod");
        this.names.add("Border");
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        if (db.getInstance().fr() == aBS.v1_7) {
            this.useBlockModels.a(false, "Accurate block models are not available on Minecraft 1.7.");
        } else {
            this.useBlockModels.Z(null);
        }
        if (!this.fillColor.isEnabled() || !this.outlineColor.isEnabled()) {
            this.outlineColor.setEnabled(true);
            this.fillColor.setEnabled(true);
        }
        super.init();
    }

    @Override
    public void reset() {
        this.outline.setValue(true);
        this.outlineColor.setColor(-1);
        this.outlineColor.d(aCN.a.STATIC);
        this.fill.setValue(true);
        this.fillColor.setColor(619640052);
        this.fillColor.d(aCN.a.STATIC);
        this.thickness.setValue(2.0);
        this.oneSideOnly.setValue(false);
        this.useBlockModels.setValue(true);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zj(LC.b("Outline", new Object[0]), this.outlineColor).O(this.outline).aoK(), new Zj(LC.b("Fill", new Object[0]), this.fillColor).O(this.fill).aoK(), new Zh(LC.b("Focused Side Only", new Object[0]), this.oneSideOnly), new Zh(LC.b("Accurate Block Model", new Object[0]), this.useBlockModels), new Zl(LC.b("Thickness", new Object[0]), this.thickness, 1.0f, 10.0f, 0.1f));
        this.outlineColor.init();
        this.fillColor.init();
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.fillColor.awq();
            this.outlineColor.awq();
        }
        super.onEvent(event);
    }

    protected void finishRendering(boolean bl2) {
        GL11.glDepthRange((double)0.0, (double)0.9999f);
        GL11.glEnable((int)2848);
        boolean bl3 = db.getInstance().fr().legacyGL();
        if (bl3) {
            db.iW.dg(7425);
        }
        if (bl2) {
            db.jb.RH();
        } else {
            db.ja.RH();
        }
        if (bl3) {
            db.iW.dg(7424);
        }
        GL11.glDisable((int)2848);
        GL11.glDepthRange((double)0.0, (double)1.0);
    }

    private void addEdge(double d2, double d3, double d4, double d5, double d6, double d7, aCN aCN2) {
        U u2 = this.getColorAtPosition(d2, d3, d4, aCN2);
        U u3 = this.getColorAtPosition(d5, d6, d7, aCN2);
        db.ja.A(d2, d3, d4).p(u2.getRed(), u2.getGreen(), u2.getBlue(), u2.getAlpha()).endVertex();
        db.ja.A(d5, d6, d7).p(u3.getRed(), u3.getGreen(), u3.getBlue(), u3.getAlpha()).endVertex();
    }

    private U getColorAtPosition(double d2, double d3, double d4, aCN aCN2) {
        if (aCN2.brj()) {
            int n2 = aCN2 == this.fillColor ? 25 : 100;
            U u2 = new U(W.getChromaColor(aCN2.brd(), d2 * (double)n2, d3 * (double)n2, d4 * (double)n2));
            u2.setAlpha((int)(aCN2.getAlpha() * 255.0f));
            return u2;
        }
        return aCN2.Ay();
    }

    public MutableBoolean getOneSideOnly() {
        return this.oneSideOnly;
    }

    private boolean isCustomModel(XX xX2) {
        return xX2.alW().akR() || xX2.alW().alc() || xX2.alW().aar() || xX2.alW().alf() || xX2.alW().ale() || xX2.alW().ald() || xX2.alW().aku() || xX2.alW().akO() || xX2.alW().alk() || xX2.alW().alQ() || xX2.alW().alR() || xX2.alW().alS() || xX2.alW().alT() || xX2.alW().alg();
    }

    public boolean renderBlockOverlay(XX xX2, Xk xk2, Xi xi2) {
        db.iW.adZ();
        db.iW.adT();
        db.iW.i(516, 0.0f);
        db.iW.n(770, 771, 1, 0);
        db.iW.aen();
        db.iW.aej();
        db.iW.dM(false);
        if (db.iV.isPresent()) {
            db.iV.get().Wb();
        }
        double d2 = db.minecraft.getRenderManager().acs();
        double d3 = db.minecraft.getRenderManager().act();
        double d4 = db.minecraft.getRenderManager().acu();
        if (this.isEnabled()) {
            db.jb.p(this.thickness.floatValue());
            Vector3dc vector3dc = db.minecraft.UU().ajW();
            if (this.fill.booleanValue()) {
                if (this.oneSideOnly.isFalse()) {
                    this.drawBoxFromBlockModel(xX2, xk2, d2, d3, d4, false, xi2);
                } else {
                    this.renderUsingHitVec(vector3dc, xk2, xX2, (float)d2, (float)d3, (float)d4, false, xi2);
                }
            }
            if (this.outline.booleanValue()) {
                if (this.oneSideOnly.isFalse()) {
                    this.drawBoxFromBlockModel(xX2, xk2, d2, d3, d4, true, xi2);
                } else {
                    this.renderUsingHitVec(vector3dc, xk2, xX2, (float)d2, (float)d3, (float)d4, true, xi2);
                }
            }
            db.jb.p(1.0);
        }
        net.badlion.clientcommon.hooks.b.a(xX2, xk2, d2, d3, d4);
        db.iW.aei();
        db.iW.dM(true);
        db.iW.aem();
        db.iW.aea();
        db.iW.i(516, 0.1f);
        if (db.iV.isPresent()) {
            db.iV.get().Wc();
        }
        return this.isEnabled();
    }

    public void drawBoxFromBlockModel(XX xX2, Xk xk2, double d2, double d3, double d4, boolean bl2, Xi xi2) {
        List list;
        List<Object> list2;
        boolean bl3;
        boolean bl4 = this.useBlockModels.isTrue() && this.isCustomModel(xX2);
        boolean bl5 = bl3 = xi2 != null || bl4;
        if (bl4) {
            xi2 = null;
        }
        Xi xi3 = xi2 == null ? db.minecraft.a(xX2, db.minecraft.kA(), xk2).getModel() : xi2;
        boolean bl6 = false;
        if (bl2 && bl3) {
            list2 = new ArrayList<a>();
            list = (List)this.modelToProcessedLinesCache.getIfPresent((Object)xi3);
            if (list != null) {
                bl6 = true;
                list2 = list;
            }
        } else {
            list2 = this.cubeLines;
        }
        if (bl3) {
            list = (List)this.quadCache.getIfPresent((Object)xi3);
            if (list == null) {
                list = this.buildQuadList(xX2, xk2, xi2);
                this.quadCache.put((Object)xi3, list);
            }
        } else {
            list = this.cubeQuads;
        }
        Wf wf2 = db.ja;
        if (bl2) {
            db.jb.m(1, true);
            if (!bl6 && bl3) {
                list2 = this.calculateLines(xX2, list2, list);
                this.modelToProcessedLinesCache.put((Object)xi3, list2);
            }
            for (a a2 : list2) {
                float f2 = a2.x1;
                float f3 = a2.x2;
                float f4 = a2.y1;
                float f5 = a2.y2;
                float f6 = a2.avh;
                float f7 = a2.aSU;
                f2 = (float)((double)f2 + ((double)xk2.getX() - d2));
                f4 = (float)((double)f4 + ((double)xk2.getY() - d3));
                f6 = (float)((double)f6 + ((double)xk2.getZ() - d4));
                f3 = (float)((double)f3 + ((double)xk2.getX() - d2));
                f5 = (float)((double)f5 + ((double)xk2.getY() - d3));
                f7 = (float)((double)f7 + ((double)xk2.getZ() - d4));
                U u2 = this.getColorAtPosition(f2, f4, f6, this.outlineColor);
                U u3 = this.getColorAtPosition(f3, f5, f7, this.outlineColor);
                db.jb.a(f2, f4, f6, f3, f5, f7, u2, u3);
            }
        } else {
            wf2.a(7, Wf.a.POSITION_COLOR);
            for (VD vD2 : list) {
                int[] nArray = vD2.acO();
                int n2 = nArray.length / 4;
                int n3 = 0;
                float f8 = Float.intBitsToFloat(nArray[n3]);
                float f9 = Float.intBitsToFloat(nArray[n3 + 1]);
                float f10 = Float.intBitsToFloat(nArray[n3 + 2]);
                n3 = n2;
                float f11 = Float.intBitsToFloat(nArray[n3]);
                float f12 = Float.intBitsToFloat(nArray[n3 + 1]);
                float f13 = Float.intBitsToFloat(nArray[n3 + 2]);
                n3 = n2 * 2;
                float f14 = Float.intBitsToFloat(nArray[n3]);
                float f15 = Float.intBitsToFloat(nArray[n3 + 1]);
                float f16 = Float.intBitsToFloat(nArray[n3 + 2]);
                n3 = n2 * 3;
                float f17 = Float.intBitsToFloat(nArray[n3]);
                float f18 = Float.intBitsToFloat(nArray[n3 + 1]);
                float f19 = Float.intBitsToFloat(nArray[n3 + 2]);
                f8 = (float)((double)f8 + ((double)xk2.getX() - d2));
                f9 = (float)((double)f9 + ((double)xk2.getY() - d3));
                f10 = (float)((double)f10 + ((double)xk2.getZ() - d4));
                f11 = (float)((double)f11 + ((double)xk2.getX() - d2));
                f12 = (float)((double)f12 + ((double)xk2.getY() - d3));
                f13 = (float)((double)f13 + ((double)xk2.getZ() - d4));
                f14 = (float)((double)f14 + ((double)xk2.getX() - d2));
                f15 = (float)((double)f15 + ((double)xk2.getY() - d3));
                f16 = (float)((double)f16 + ((double)xk2.getZ() - d4));
                f17 = (float)((double)f17 + ((double)xk2.getX() - d2));
                f18 = (float)((double)f18 + ((double)xk2.getY() - d3));
                f19 = (float)((double)f19 + ((double)xk2.getZ() - d4));
                this.addEdge(f8, f9, f10, f11, f12, f13, this.fillColor);
                this.addEdge(f14, f15, f16, f17, f18, f19, this.fillColor);
            }
        }
        this.finishRendering(bl2);
    }

    /*
     * WARNING - void declaration
     */
    public List<a> calculateLines(XX xX2, List<a> list, List<VD> list2) {
        float f2;
        float f3;
        Object object;
        int n2;
        Object object2;
        for (VD object32 : list2) {
            object2 = object32.acO();
            n2 = ((int[])object2).length / 4;
            object = object32.acP();
            int n3 = 0;
            float f4 = Float.intBitsToFloat(object2[n3]);
            float f5 = Float.intBitsToFloat((int)object2[n3 + 1]);
            float f6 = Float.intBitsToFloat((int)object2[n3 + 2]);
            n3 = n2;
            float f7 = Float.intBitsToFloat((int)object2[n3]);
            float f8 = Float.intBitsToFloat((int)object2[n3 + 1]);
            float f9 = Float.intBitsToFloat((int)object2[n3 + 2]);
            n3 = n2 * 2;
            float f10 = Float.intBitsToFloat((int)object2[n3]);
            float f11 = Float.intBitsToFloat((int)object2[n3 + 1]);
            float f12 = Float.intBitsToFloat((int)object2[n3 + 2]);
            n3 = n2 * 3;
            float f13 = Float.intBitsToFloat((int)object2[n3]);
            f3 = Float.intBitsToFloat((int)object2[n3 + 1]);
            f2 = Float.intBitsToFloat((int)object2[n3 + 2]);
            aah.subDivideAndAddLines(list, (Xe)((Object)object), f4, f5, f6, f7, f8, f9);
            aah.subDivideAndAddLines(list, (Xe)((Object)object), f7, f8, f9, f10, f11, f12);
            aah.subDivideAndAddLines(list, (Xe)((Object)object), f10, f11, f12, f13, f3, f2);
            aah.subDivideAndAddLines(list, (Xe)((Object)object), f13, f3, f2, f4, f5, f6);
        }
        HashSet hashSet = Sets.newHashSet();
        if (xX2 != null && xX2.alW().akt()) {
            void var5_8;
            Xe xe2 = xX2.kD();
            if (xX2.alW().aku() && xX2.ama()) {
                Xe xe3 = xe2.getClockWise();
            }
            hashSet.add(var5_8);
            hashSet.add(var5_8.getOpposite());
        }
        Iterator<a> iterator = list.iterator();
        while (iterator.hasNext()) {
            object2 = iterator.next();
            n2 = 0;
            for (a a2 : list) {
                if (object2 == a2 || !((a)object2).a(a2)) continue;
                ++n2;
            }
            if (n2 <= 0) continue;
            if (hashSet.size() > 0) {
                if (hashSet.contains((Object)((a)object2).kJ())) continue;
                iterator.remove();
                continue;
            }
            iterator.remove();
        }
        Iterator<a> iterator2 = list.iterator();
        while (iterator2.hasNext()) {
            object2 = iterator2.next();
            Xe.a a3 = ((a)object2).aph();
            object = ((a)object2).kJ();
            boolean bl2 = false;
            boolean bl3 = false;
            boolean bl4 = a3 == Xe.a.Y;
            boolean bl5 = !bl4 && ((Xe)((Object)object)).getAxis() != Xe.a.Y;
            boolean bl6 = !bl4 && ((Xe)((Object)object)).getAxis() == Xe.a.Y;
            for (VD vD2 : list2) {
                float f14;
                if (object != vD2.acP()) continue;
                Xe.a a4 = vD2.acP().getAxis();
                int[] nArray = vD2.acO();
                int n4 = nArray.length / 4;
                int n5 = 0;
                f3 = Float.intBitsToFloat(nArray[n5]);
                f2 = Float.intBitsToFloat(nArray[n5 + 1]);
                float f15 = Float.intBitsToFloat(nArray[n5 + 2]);
                n5 = n4 * 2;
                float f16 = Float.intBitsToFloat(nArray[n5]);
                float f17 = Float.intBitsToFloat(nArray[n5 + 1]);
                float f18 = Float.intBitsToFloat(nArray[n5 + 2]);
                if (bl4) {
                    if (a4 == Xe.a.X) {
                        if (!aah.isFloatAlmostEqual(((a)object2).x1, f3) || !((f14 = ((a)object2).apk() + (((a)object2).apn() - ((a)object2).apk()) / 2.0f) >= Math.min(f2, f17)) || !(f14 <= Math.max(f2, f17))) continue;
                        if (aah.isFloatAlmostEqual(((a)object2).avh, f15)) {
                            bl3 = true;
                        }
                        if (!aah.isFloatAlmostEqual(((a)object2).avh, f18)) continue;
                        bl2 = true;
                        continue;
                    }
                    if (a4 != Xe.a.Z || !aah.isFloatAlmostEqual(((a)object2).avh, f15) || !((f14 = ((a)object2).apk() + (((a)object2).apn() - ((a)object2).apk()) / 2.0f) >= Math.min(f2, f17)) || !(f14 <= Math.max(f2, f17))) continue;
                    if (aah.isFloatAlmostEqual(((a)object2).x1, f3)) {
                        bl3 = true;
                    }
                    if (!aah.isFloatAlmostEqual(((a)object2).x1, f16)) continue;
                    bl2 = true;
                    continue;
                }
                if (bl5) {
                    if (a4 == Xe.a.X) {
                        if (!aah.isFloatAlmostEqual(((a)object2).x1, f3) || !((f14 = ((a)object2).apl() + (((a)object2).apo() - ((a)object2).apl()) / 2.0f) >= Math.min(f15, f18)) || !(f14 <= Math.max(f15, f18))) continue;
                        if (aah.isFloatAlmostEqual(((a)object2).y1, f2)) {
                            bl3 = true;
                        }
                        if (!aah.isFloatAlmostEqual(((a)object2).y1, f17)) continue;
                        bl2 = true;
                        continue;
                    }
                    if (a4 != Xe.a.Z || !aah.isFloatAlmostEqual(((a)object2).avh, f15) || !((f14 = ((a)object2).apj() + (((a)object2).apm() - ((a)object2).apj()) / 2.0f) >= Math.min(f3, f16)) || !(f14 <= Math.max(f3, f16))) continue;
                    if (aah.isFloatAlmostEqual(((a)object2).y1, f2)) {
                        bl3 = true;
                    }
                    if (!aah.isFloatAlmostEqual(((a)object2).y1, f17)) continue;
                    bl2 = true;
                    continue;
                }
                if (!bl6) continue;
                if (a3 == Xe.a.X) {
                    if (!aah.isFloatAlmostEqual(((a)object2).y1, f2) || !((f14 = ((a)object2).apj() + (((a)object2).apm() - ((a)object2).apj()) / 2.0f) >= Math.min(f3, f16)) || !(f14 <= Math.max(f3, f16))) continue;
                    if (aah.isFloatAlmostEqual(((a)object2).avh, f15)) {
                        bl3 = true;
                    }
                    if (!aah.isFloatAlmostEqual(((a)object2).avh, f18)) continue;
                    bl2 = true;
                    continue;
                }
                if (a3 != Xe.a.Z || !aah.isFloatAlmostEqual(((a)object2).y1, f2) || !((f14 = ((a)object2).apl() + (((a)object2).apo() - ((a)object2).apl()) / 2.0f) >= Math.min(f15, f18)) || !(f14 <= Math.max(f15, f18))) continue;
                if (aah.isFloatAlmostEqual(((a)object2).x1, f3)) {
                    bl3 = true;
                }
                if (!aah.isFloatAlmostEqual(((a)object2).x1, f16)) continue;
                bl2 = true;
            }
            if (!bl2 || !bl3) continue;
            iterator2.remove();
        }
        return list;
    }

    public static void subDivideAndAddLines(List<a> list, Xe xe2, float f2, float f3, float f4, float f5, float f6, float f7) {
        boolean bl2;
        float f8 = 0.0625f;
        boolean bl3 = false;
        float f9 = 0.0f;
        boolean bl4 = !aah.isFloatAlmostEqual(f2, f5);
        boolean bl5 = !aah.isFloatAlmostEqual(f3, f6);
        boolean bl6 = bl2 = !aah.isFloatAlmostEqual(f4, f7);
        if (bl4 && bl5 || bl4 && bl2 || bl5 && bl2) {
            list.add(new a(xe2, f2, f3, f4, f5, f6, f7));
            return;
        }
        if (bl4) {
            if (!aah.isFloatAlmostEqual(f2 * 16.0f % 1.0f, 0.0f, 1.0f)) {
                list.add(new a(xe2, f2, f3, f4, f5, f6, f7));
                return;
            }
        } else if (bl5) {
            if (!aah.isFloatAlmostEqual(f3 * 16.0f % 1.0f, 0.0f, 1.0f)) {
                list.add(new a(xe2, f2, f3, f4, f5, f6, f7));
                return;
            }
        } else if (bl2 && !aah.isFloatAlmostEqual(f4 * 16.0f % 1.0f, 0.0f, 1.0f)) {
            list.add(new a(xe2, f2, f3, f4, f5, f6, f7));
            return;
        }
        Xe.a a2 = null;
        if (bl4) {
            a2 = Xe.a.X;
            bl3 = f2 > f5;
            f9 = bl3 ? f2 - f5 : f5 - f2;
        } else if (bl5) {
            a2 = Xe.a.Y;
            bl3 = f3 > f6;
            f9 = bl3 ? f3 - f6 : f6 - f3;
        } else if (bl2) {
            a2 = Xe.a.Z;
            bl3 = f4 > f7;
            float f10 = f9 = bl3 ? f4 - f7 : f7 - f4;
        }
        if (a2 == null) {
            return;
        }
        int n2 = (int)(f9 / f8);
        for (int i2 = 0; i2 < n2; ++i2) {
            float f11;
            float f12;
            if (a2 == Xe.a.X) {
                f12 = bl3 ? f2 - (float)i2 * f8 : f2 + (float)i2 * f8;
                f11 = bl3 ? f12 - f8 : f12 + f8;
                list.add(new a(xe2, f12, f3, f4, f11, f6, f7));
                continue;
            }
            if (a2 == Xe.a.Y) {
                f12 = bl3 ? f3 - (float)i2 * f8 : f3 + (float)i2 * f8;
                f11 = bl3 ? f12 - f8 : f12 + f8;
                list.add(new a(xe2, f2, f12, f4, f5, f11, f7));
                continue;
            }
            f12 = bl3 ? f4 - (float)i2 * f8 : f4 + (float)i2 * f8;
            f11 = bl3 ? f12 - f8 : f12 + f8;
            list.add(new a(xe2, f2, f3, f12, f5, f6, f11));
        }
    }

    private static boolean isFloatAlmostEqual(float f2, float f3) {
        return Math.abs(f2 - f3) < 1.0E-4f;
    }

    private static boolean isFloatAlmostEqual(float f2, float ... fArray) {
        for (float f3 : fArray) {
            if (!(Math.abs(f2 - f3) < 1.0E-4f)) continue;
            return true;
        }
        return false;
    }

    public void renderUsingHitVec(Vector3dc vector3dc, Xk xk2, XX xX2, float f2, float f3, float f4, boolean bl2, Xi xi2) {
        List<VD> list;
        Xi xi3;
        boolean bl3;
        boolean bl4 = this.useBlockModels.isTrue() && this.isCustomModel(xX2);
        boolean bl5 = bl3 = xi2 != null || bl4;
        if (bl4) {
            xi2 = null;
        }
        Xi xi4 = xi3 = xi2 == null ? db.minecraft.a(xX2, db.minecraft.kA(), xk2).getModel() : xi2;
        if (bl3) {
            list = (List<VD>)this.quadCache.getIfPresent((Object)xi3);
            if (list == null) {
                list = this.buildQuadList(xX2, xk2, xi2);
                this.quadCache.put((Object)xi3, list);
            }
        } else {
            list = this.cubeQuads;
        }
        VZ vZ2 = db.jb;
        if (bl2) {
            List<a> list2;
            vZ2.m(1, true);
            if (bl3) {
                list2 = (List<a>)this.modelToProcessedLinesCache.getIfPresent((Object)xi3);
                if (list2 == null) {
                    list2 = this.calculateLines(xX2, new ArrayList<a>(), list);
                    this.modelToProcessedLinesCache.put((Object)xi3, list2);
                }
            } else {
                list2 = this.cubeLines;
            }
            for (a a2 : list2) {
                boolean bl6;
                float f5 = a2.x1;
                float f6 = a2.x2;
                float f7 = a2.y1;
                float f8 = a2.y2;
                float f9 = a2.avh;
                float f10 = a2.aSU;
                boolean bl7 = aah.isFloatAlmostEqual(f5 += (float)xk2.getX(), (float)vector3dc.x()) && aah.isFloatAlmostEqual(f6 += (float)xk2.getX(), (float)vector3dc.x());
                boolean bl8 = aah.isFloatAlmostEqual(f7 += (float)xk2.getY(), (float)vector3dc.y()) && aah.isFloatAlmostEqual(f8 += (float)xk2.getY(), (float)vector3dc.y());
                boolean bl9 = bl6 = aah.isFloatAlmostEqual(f9 += (float)xk2.getZ(), (float)vector3dc.z()) && aah.isFloatAlmostEqual(f10 += (float)xk2.getZ(), (float)vector3dc.z());
                if (!bl7 && !bl8 && !bl6) continue;
                Xe xe2 = a2.kJ();
                float f11 = 0.002f;
                if (xe2 == Xe.DOWN) {
                    f7 -= f11;
                    f8 -= f11;
                } else if (xe2 == Xe.UP) {
                    f7 += f11;
                    f8 += f11;
                } else if (xe2 == Xe.NORTH) {
                    f9 -= f11;
                    f10 -= f11;
                } else if (xe2 == Xe.SOUTH) {
                    f9 += f11;
                    f10 += f11;
                } else if (xe2 == Xe.EAST) {
                    f5 += f11;
                    f6 += f11;
                } else if (xe2 == Xe.WEST) {
                    f5 -= f11;
                    f6 -= f11;
                }
                U u2 = this.getColorAtPosition(f5 -= f2, f7 -= f3, f9 -= f4, this.outlineColor);
                U u3 = this.getColorAtPosition(f6 -= f2, f8 -= f3, f10 -= f4, this.outlineColor);
                vZ2.a(f5, f7, f9, f6, f8, f10, u2, u3);
            }
        } else {
            db.ja.a(7, Wf.a.POSITION_COLOR);
            for (VD vD2 : list) {
                boolean bl10;
                int[] nArray = vD2.acO();
                Xe xe3 = vD2.acP();
                int n2 = nArray.length / 4;
                int n3 = 0;
                float f12 = Float.intBitsToFloat(nArray[n3]);
                float f13 = Float.intBitsToFloat(nArray[n3 + 1]);
                float f14 = Float.intBitsToFloat(nArray[n3 + 2]);
                n3 = n2;
                float f15 = Float.intBitsToFloat(nArray[n3]);
                float f16 = Float.intBitsToFloat(nArray[n3 + 1]);
                float f17 = Float.intBitsToFloat(nArray[n3 + 2]);
                n3 = n2 * 2;
                float f18 = Float.intBitsToFloat(nArray[n3]);
                float f19 = Float.intBitsToFloat(nArray[n3 + 1]);
                float f20 = Float.intBitsToFloat(nArray[n3 + 2]);
                n3 = n2 * 3;
                float f21 = Float.intBitsToFloat(nArray[n3]);
                float f22 = Float.intBitsToFloat(nArray[n3 + 1]);
                float f23 = Float.intBitsToFloat(nArray[n3 + 2]);
                f12 += (float)xk2.getX();
                f13 += (float)xk2.getY();
                f14 += (float)xk2.getZ();
                f15 += (float)xk2.getX();
                boolean bl11 = aah.isFloatAlmostEqual(f12, (float)vector3dc.x()) && aah.isFloatAlmostEqual(f15, (float)vector3dc.x()) && aah.isFloatAlmostEqual(f18 += (float)xk2.getX(), (float)vector3dc.x()) && aah.isFloatAlmostEqual(f21 += (float)xk2.getX(), (float)vector3dc.x());
                boolean bl12 = aah.isFloatAlmostEqual(f13, (float)vector3dc.y()) && aah.isFloatAlmostEqual(f16 += (float)xk2.getY(), (float)vector3dc.y()) && aah.isFloatAlmostEqual(f19 += (float)xk2.getY(), (float)vector3dc.y()) && aah.isFloatAlmostEqual(f22 += (float)xk2.getY(), (float)vector3dc.y());
                boolean bl13 = bl10 = aah.isFloatAlmostEqual(f14, (float)vector3dc.z()) && aah.isFloatAlmostEqual(f17 += (float)xk2.getZ(), (float)vector3dc.z()) && aah.isFloatAlmostEqual(f20 += (float)xk2.getZ(), (float)vector3dc.z()) && aah.isFloatAlmostEqual(f23 += (float)xk2.getZ(), (float)vector3dc.z());
                if (!bl11 && !bl12 && !bl10) continue;
                float f24 = 1.0E-4f;
                if (xe3 == Xe.DOWN) {
                    f13 -= f24;
                    f16 -= f24;
                    f19 -= f24;
                    f22 -= f24;
                } else if (xe3 == Xe.UP) {
                    f13 += f24;
                    f16 += f24;
                    f19 += f24;
                    f22 += f24;
                } else if (xe3 == Xe.NORTH) {
                    f14 -= f24;
                    f17 -= f24;
                    f20 -= f24;
                    f23 -= f24;
                } else if (xe3 == Xe.SOUTH) {
                    f14 += f24;
                    f17 += f24;
                    f20 += f24;
                    f23 += f24;
                } else if (xe3 == Xe.EAST) {
                    f12 += f24;
                    f15 += f24;
                    f18 += f24;
                    f21 += f24;
                } else if (xe3 == Xe.WEST) {
                    f12 -= f24;
                    f15 -= f24;
                    f18 -= f24;
                    f21 -= f24;
                }
                this.addEdge(f12 - f2, f13 - f3, f14 - f4, f15 - f2, f16 - f3, f17 - f4, this.fillColor);
                this.addEdge(f18 - f2, f19 - f3, f20 - f4, f21 - f2, f22 - f3, f23 - f4, this.fillColor);
            }
        }
        this.finishRendering(bl2);
    }

    private List<VD> buildQuadList(XX xX2, Xk xk2, Xi xi2) {
        List<VD> list;
        Object object;
        if (xi2 == null) {
            object = db.minecraft.a(xX2, db.minecraft.kA(), xk2);
            list = new ArrayList<VD>(object.a(xX2, null, 0L));
            for (Xe object2 : Xe.values()) {
                list.addAll(object.a(xX2, object2, 0L));
            }
        } else {
            list = b.d(xi2);
        }
        object = list.iterator();
        while (object.hasNext()) {
            Xe[] xeArray = (Xe[])object.next();
            int n2 = 0;
            for (VD vD2 : list) {
                if (xeArray == vD2 || !Arrays.equals(xeArray.acO(), vD2.acO())) continue;
                n2 = 1;
                break;
            }
            if (n2 == 0) continue;
            object.remove();
        }
        return list;
    }

    private static class b
    implements VD {
        private final Xe aSV;
        private final int[] aSW;

        public b(Xe xe2) {
            this.aSV = xe2;
            this.aSW = this.app();
        }

        public b(Xe xe2, Xi xi2) {
            this.aSV = xe2;
            this.aSW = this.c(xi2);
        }

        private int[] app() {
            int n2 = 0;
            int[] nArray = new int[12];
            switch (this.aSV) {
                default: {
                    n2 += this.a(nArray, 0.0f, 0.0f, 1.0f, n2);
                    n2 += this.a(nArray, 0.0f, 0.0f, 0.0f, n2);
                    n2 += this.a(nArray, 1.0f, 0.0f, 0.0f, n2);
                    this.a(nArray, 1.0f, 0.0f, 1.0f, n2);
                    break;
                }
                case UP: {
                    n2 += this.a(nArray, 0.0f, 1.0f, 0.0f, n2);
                    n2 += this.a(nArray, 0.0f, 1.0f, 1.0f, n2);
                    n2 += this.a(nArray, 1.0f, 1.0f, 1.0f, n2);
                    this.a(nArray, 1.0f, 1.0f, 0.0f, n2);
                    break;
                }
                case EAST: {
                    n2 += this.a(nArray, 1.0f, 1.0f, 1.0f, n2);
                    n2 += this.a(nArray, 1.0f, 0.0f, 1.0f, n2);
                    n2 += this.a(nArray, 1.0f, 0.0f, 0.0f, n2);
                    this.a(nArray, 1.0f, 1.0f, 0.0f, n2);
                    break;
                }
                case WEST: {
                    n2 += this.a(nArray, 0.0f, 1.0f, 0.0f, n2);
                    n2 += this.a(nArray, 0.0f, 0.0f, 0.0f, n2);
                    n2 += this.a(nArray, 0.0f, 0.0f, 1.0f, n2);
                    this.a(nArray, 0.0f, 1.0f, 1.0f, n2);
                    break;
                }
                case NORTH: {
                    n2 += this.a(nArray, 1.0f, 1.0f, 0.0f, n2);
                    n2 += this.a(nArray, 1.0f, 0.0f, 0.0f, n2);
                    n2 += this.a(nArray, 0.0f, 0.0f, 0.0f, n2);
                    this.a(nArray, 0.0f, 1.0f, 0.0f, n2);
                    break;
                }
                case SOUTH: {
                    n2 += this.a(nArray, 0.0f, 1.0f, 1.0f, n2);
                    n2 += this.a(nArray, 0.0f, 0.0f, 1.0f, n2);
                    n2 += this.a(nArray, 1.0f, 0.0f, 1.0f, n2);
                    this.a(nArray, 1.0f, 1.0f, 1.0f, n2);
                }
            }
            return nArray;
        }

        private int[] c(Xi xi2) {
            int n2 = 0;
            int[] nArray = new int[12];
            float f2 = (float)xi2.aje();
            float f3 = (float)xi2.ajf();
            float f4 = (float)xi2.ajg();
            float f5 = (float)xi2.ajh();
            float f6 = (float)xi2.aji();
            float f7 = (float)xi2.ajj();
            switch (this.aSV) {
                default: {
                    n2 += this.a(nArray, f2, f3, f7, n2);
                    n2 += this.a(nArray, f2, f3, f4, n2);
                    n2 += this.a(nArray, f5, f3, f4, n2);
                    this.a(nArray, f5, f3, f7, n2);
                    break;
                }
                case UP: {
                    n2 += this.a(nArray, f2, f6, f4, n2);
                    n2 += this.a(nArray, f2, f6, f7, n2);
                    n2 += this.a(nArray, f5, f6, f7, n2);
                    this.a(nArray, f5, f6, f4, n2);
                    break;
                }
                case EAST: {
                    n2 += this.a(nArray, f5, f6, f7, n2);
                    n2 += this.a(nArray, f5, f3, f7, n2);
                    n2 += this.a(nArray, f5, f3, f4, n2);
                    this.a(nArray, f5, f6, f4, n2);
                    break;
                }
                case WEST: {
                    n2 += this.a(nArray, f2, f6, f4, n2);
                    n2 += this.a(nArray, f2, f3, f4, n2);
                    n2 += this.a(nArray, f2, f3, f7, n2);
                    this.a(nArray, f2, f6, f7, n2);
                    break;
                }
                case NORTH: {
                    n2 += this.a(nArray, f5, f6, f4, n2);
                    n2 += this.a(nArray, f5, f3, f4, n2);
                    n2 += this.a(nArray, f2, f3, f4, n2);
                    this.a(nArray, f2, f6, f4, n2);
                    break;
                }
                case SOUTH: {
                    n2 += this.a(nArray, f2, f6, f7, n2);
                    n2 += this.a(nArray, f2, f3, f7, n2);
                    n2 += this.a(nArray, f5, f3, f7, n2);
                    this.a(nArray, f5, f6, f7, n2);
                }
            }
            return nArray;
        }

        private int a(int[] nArray, float f2, float f3, float f4, int n2) {
            nArray[n2] = Float.floatToRawIntBits(f2);
            nArray[n2 + 1] = Float.floatToRawIntBits(f3);
            nArray[n2 + 2] = Float.floatToRawIntBits(f4);
            return 3;
        }

        @Override
        public int[] acO() {
            return this.aSW;
        }

        @Override
        public Xe acP() {
            return this.aSV;
        }

        @Override
        public String acQ() {
            return null;
        }

        @Override
        public Object acR() {
            return null;
        }

        public static List<VD> apq() {
            return Arrays.asList(new b(Xe.DOWN), new b(Xe.UP), new b(Xe.NORTH), new b(Xe.SOUTH), new b(Xe.WEST), new b(Xe.EAST));
        }

        public static List<VD> d(Xi xi2) {
            return Arrays.asList(new b(Xe.DOWN, xi2), new b(Xe.UP, xi2), new b(Xe.NORTH, xi2), new b(Xe.SOUTH, xi2), new b(Xe.WEST, xi2), new b(Xe.EAST, xi2));
        }
    }

    private static class a {
        private final Xe facing;
        private final float x1;
        private final float y1;
        private final float avh;
        private final float x2;
        private final float y2;
        private final float aSU;

        public a(Xe xe2, float f2, float f3, float f4, float f5, float f6, float f7) {
            this.facing = xe2;
            this.x1 = f2;
            this.y1 = f3;
            this.avh = f4;
            this.x2 = f5;
            this.y2 = f6;
            this.aSU = f7;
        }

        public Xe kJ() {
            return this.facing;
        }

        public boolean ape() {
            return aah.isFloatAlmostEqual(this.y1, this.y2);
        }

        public boolean apf() {
            return aah.isFloatAlmostEqual(this.x1, this.x2);
        }

        public boolean apg() {
            return aah.isFloatAlmostEqual(this.avh, this.aSU);
        }

        public Xe.a aph() {
            if (!this.apf()) {
                return Xe.a.X;
            }
            if (!this.ape()) {
                return Xe.a.Y;
            }
            if (!this.apg()) {
                return Xe.a.Z;
            }
            return null;
        }

        public float api() {
            return Math.max(this.x1 - this.x2, Math.max(Math.abs(this.y1 - this.y2), Math.abs(this.avh - this.aSU)));
        }

        public float apj() {
            return Math.min(this.x1, this.x2);
        }

        public float apk() {
            return Math.min(this.y1, this.y2);
        }

        public float apl() {
            return Math.min(this.avh, this.aSU);
        }

        public float apm() {
            return Math.max(this.x1, this.x2);
        }

        public float apn() {
            return Math.max(this.y1, this.y2);
        }

        public float apo() {
            return Math.max(this.avh, this.aSU);
        }

        public boolean a(a a2) {
            return aah.isFloatAlmostEqual(this.apj(), a2.apj()) && aah.isFloatAlmostEqual(this.apm(), a2.apm()) && aah.isFloatAlmostEqual(this.apk(), a2.apk()) && aah.isFloatAlmostEqual(this.apn(), a2.apn()) && aah.isFloatAlmostEqual(this.apl(), a2.apl()) && aah.isFloatAlmostEqual(this.apo(), a2.apo());
        }
    }
}

