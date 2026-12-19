/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.UI;
import net.badlion.a.UJ;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.aBN;
import net.badlion.a.aCN;
import net.badlion.a.aeQ;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajX;
import net.badlion.a.amy;
import net.badlion.a.anO;
import net.badlion.a.aoz;
import net.badlion.a.asA;
import net.badlion.a.asf;
import net.badlion.a.asw;
import net.badlion.a.asy;
import net.badlion.a.db;
import net.badlion.a.eV;
import net.badlion.a.eZ;
import net.badlion.a.fO;
import net.badlion.a.fY;
import net.badlion.a.ft;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.FishingData;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bi;
import net.badlion.clientcommon.util.cB;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class c
extends aiP {
    private static final int byx = 3;
    private static final int byy = 200;
    private a byz = null;
    private long byA = 0L;
    private boolean byB = false;
    private double byC = -1.0;
    private long byD = -1L;
    private double byE;
    private double byF;
    private double byG;
    private boolean byH;
    private final Map<Integer, UI> byI = new HashMap<Integer, UI>();
    private final List<d> byJ = new ArrayList<d>();
    private UI byK;

    private boolean L(double d2, double d3, double d4) {
        double d5 = Math.abs(d2 - d3);
        if (d5 > 180.0) {
            d5 = 360.0 - d5;
        }
        return d5 <= d4;
    }

    private double f(double d2, double d3) {
        double d4;
        double d5 = Math.toDegrees(Math.acos(d2 / (double)0.04f));
        double d6 = Math.toDegrees(Math.asin(d3 / (double)0.04f));
        if (d2 < 0.0) {
            d6 = 180.0 - d6;
        }
        if (d3 < 0.0) {
            d5 = 360.0 - d5;
        }
        d5 %= 360.0;
        d6 %= 360.0;
        if (d5 < 0.0) {
            d5 += 360.0;
        }
        if (d6 < 0.0) {
            d6 += 360.0;
        }
        if ((d4 = d5 - d6) < -180.0) {
            d4 += 360.0;
        }
        if (d4 > 180.0) {
            d4 -= 360.0;
        }
        return d6 + d4 / 2.0;
    }

    public void aOc() {
        if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().enableBaitList.isTrue()) {
            ais.bhw.aEs();
        }
        if (!this.aOe()) {
            this.aOd();
        }
    }

    @aiG
    private void c(eV eV2) {
        UI uI2 = eV2.kw();
        if (uI2.XJ()) {
            this.byI.put(uI2.Wy(), uI2);
        }
    }

    @aiG
    private void a(eZ eZ2) {
        UI uI2 = eZ2.kw();
        if (uI2.XJ()) {
            this.byI.remove(uI2.Wy());
        }
    }

    private void aOd() {
        if (ais.bhw.aEm() && this.byz == null && asw.isOnSkyblock() && !asw.isInDungeon()) {
            this.byz = new a(asw.getCurrentIsland());
        }
    }

    public boolean aOe() {
        return this.byz != null;
    }

    @aiK(aDT=20)
    private boolean aOf() {
        if (this.byz == null) {
            return true;
        }
        if (!asw.isOnSkyblock()) {
            asf.aRT().aRP().P(this.byz.aOp());
            ais.bhq.save();
            this.byz = null;
            return true;
        }
        asw.b b2 = asw.getCurrentIsland();
        boolean bl2 = b2 != null && (this.byz.aOm() == null || this.byz.aOm() != b2);
        int n2 = 120000;
        if (bl2 || !this.byB && this.byA + (long)n2 < System.currentTimeMillis()) {
            asf.aRT().aRP().P(this.byz.aOp());
            ais.bhq.save();
            this.byz = null;
            this.byI.clear();
            return true;
        }
        return false;
    }

    @aiK(aDT=20)
    private void tick() {
        long l2 = System.currentTimeMillis();
        ArrayList<d> arrayList = new ArrayList<d>();
        for (d d2 : this.byJ) {
            if (l2 - d2.aOq().tL <= 700L) continue;
            arrayList.add(d2);
        }
        this.byJ.retainAll(arrayList);
    }

    private b a(UI uI2, double d2, double d3, double d4, double d5, double d6) {
        double d7;
        float f2;
        double d8 = d3 - uI2.lP();
        float f3 = f2 = this.byH ? 1.5f : 0.5f;
        if (Math.abs(d8) > (double)f2) {
            return b.NONE;
        }
        double d9 = d2 - uI2.lO();
        double d10 = Math.sqrt(d9 * d9 + (d7 = d4 - uI2.lQ()) * d7);
        if (d10 < 0.2) {
            return b.EITHER;
        }
        float f4 = (float)Math.toDegrees(Math.atan2(0.03125, d10)) * 1.5f;
        float f5 = (float)Math.toDegrees(Math.atan2(d9, d7));
        if ((f5 %= 360.0f) < 0.0f) {
            f5 += 360.0f;
        }
        if (this.L(d5, f5, f4)) {
            return b.ANGLE1;
        }
        if (this.L(d6, f5, f4)) {
            return b.ANGLE2;
        }
        return b.NONE;
    }

    @aiG
    private void c(ft ft2) {
        boolean bl2;
        if (!aiP.getSkyblockAddons().enableFishTracker.isTrue() && !aiP.getSkyblockAddons().aCU()) {
            return;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null || this.byI.isEmpty()) {
            return;
        }
        UJ uJ2 = ft2.lq();
        if (uJ2 == null) {
            return;
        }
        double d2 = XG.d(uP2.lO(), uP2.lP(), uP2.lQ(), uJ2.lO(), uJ2.lP(), uJ2.lQ());
        boolean bl3 = bl2 = this.aOl() ? uJ2.XW() : uJ2.XV();
        if (d2 <= 250.0 && this.aOi() && bl2 && Math.abs(ft2.lo() - (double)0.01f) < (double)0.001f) {
            double d3 = this.f(ft2.ln(), -ft2.lp());
            double d4 = this.f(-ft2.ln(), ft2.lp());
            ArrayList<Integer> arrayList = new ArrayList<Integer>();
            ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
            for (UI uI2 : this.byI.values()) {
                if (uI2.isDead() || arrayList.contains(uI2.Wy()) || arrayList2.contains(uI2.Wy())) continue;
                b b2 = this.a(uI2, ft2.lk(), ft2.ll(), ft2.lm(), d3, d4);
                if (b2 == b.ANGLE1) {
                    arrayList.add(uI2.Wy());
                    continue;
                }
                if (b2 == b.ANGLE2) {
                    arrayList2.add(uI2.Wy());
                    continue;
                }
                if (b2 != b.EITHER) continue;
                arrayList.add(uI2.Wy());
                arrayList2.add(uI2.Wy());
            }
            if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
                boolean bl4 = false;
                long l2 = System.currentTimeMillis();
                for (d iterator : this.byJ) {
                    double d5;
                    ArrayList<Integer> arrayList3;
                    c c2 = iterator.aOq();
                    if (l2 - c2.tL > 200L) continue;
                    if (this.L(c2.byM, d3, 16.0)) {
                        arrayList3 = arrayList;
                        d5 = d3;
                    } else {
                        if (!this.L(c2.byM, d4, 16.0)) continue;
                        arrayList3 = arrayList2;
                        d5 = d4;
                    }
                    if (Collections.disjoint(iterator.aOr(), arrayList3)) continue;
                    HashSet<Integer> hashSet = new HashSet<Integer>();
                    Iterator iterator2 = arrayList3.iterator();
                    while (iterator2.hasNext()) {
                        UI uI2;
                        int n2 = (Integer)iterator2.next();
                        if (!iterator.aOr().contains(n2) || !c2.byP.containsKey(n2) || (uI2 = this.byI.get(n2)) == null || uI2.isDead()) continue;
                        double d6 = c2.byP.get(n2);
                        double d7 = uI2.lO() - ft2.lk();
                        double d8 = uI2.lQ() - ft2.lm();
                        double d9 = Math.sqrt(d7 * d7 + d8 * d8);
                        double d10 = d6 - d9;
                        if (!(d9 < 0.2) && (!(d10 > -0.1) || !(d10 < 0.3))) continue;
                        if (uP2.Zd() != null && uP2.Zd().Wy() == n2 && c2.byL > 3) {
                            double d11 = XG.d(uI2.lO(), uI2.lP(), uI2.lQ(), uJ2.lO(), uJ2.lP(), uJ2.lQ());
                            if (this.byC <= -1.0 || this.byD <= -1L) {
                                this.byC = d11;
                                this.byD = System.currentTimeMillis();
                                continue;
                            }
                            if (d11 > this.byC && System.currentTimeMillis() - this.byD >= 200L) {
                                this.byC = -1.0;
                                this.byD = -1L;
                                continue;
                            }
                            if (d11 < this.byC) {
                                this.byC = d11;
                                this.byD = System.currentTimeMillis();
                                this.byE = uJ2.lO();
                                this.byF = uJ2.lP();
                                this.byG = uJ2.lQ();
                                ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                                if (d11 <= 0.15 && (ais2.playFishNotificationSound.isTrue() || ais2.aCU())) {
                                    uP2.b("note.pling", 1.0f, 1.0f);
                                }
                            }
                        }
                        c2.byP.put(n2, d9);
                        hashSet.add(n2);
                    }
                    if (hashSet.isEmpty()) continue;
                    iterator.aOr().retainAll(hashSet);
                    c2.byP.keySet().retainAll(hashSet);
                    c2.tL = l2;
                    ++c2.byL;
                    c2.byM = d5;
                    bl4 = true;
                }
                if (!bl4) {
                    Object object;
                    arrayList.removeAll(arrayList2);
                    if (!arrayList.isEmpty()) {
                        object = new c(l2, d3, ft2.lk(), ft2.lm());
                        for (Integer n3 : arrayList) {
                            UI uI3 = this.byI.get(n3);
                            if (n3 == null || uI3.isDead()) continue;
                            double d12 = uI3.lO() - ft2.lk();
                            double d13 = uI3.lQ() - ft2.lm();
                            double d14 = Math.sqrt(d12 * d12 + d13 * d13);
                            ((c)object).byP.put(n3, d14);
                        }
                        this.byJ.add(new d((c)object, arrayList));
                    } else if (!arrayList2.isEmpty()) {
                        object = new c(l2, d4, ft2.lk(), ft2.lm());
                        for (Integer n4 : arrayList2) {
                            UI uI4 = this.byI.get(n4);
                            if (n4 == null || uI4.isDead()) continue;
                            double d15 = uI4.lO() - ft2.lk();
                            double d16 = uI4.lQ() - ft2.lm();
                            double d17 = Math.sqrt(d15 * d15 + d16 * d16);
                            ((c)object).byP.put(n4, d17);
                        }
                        this.byJ.add(new d((c)object, arrayList2));
                    }
                }
            }
        }
    }

    @aiG
    private void a(fY fY2) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!ais2.enableFishTracker.isTrue()) {
            return;
        }
        if (!(ais.bhw.aEm() && this.aOi() || !(this.byC > 0.0) && this.byD <= 0L)) {
            this.byC = -1.0;
            this.byD = -1L;
            return;
        }
        if (this.byC > 0.0 && this.byC < 8.5 && this.byD > 0L && this.aOi()) {
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b b2 = ais2.fishTrackerMarker;
            aCN aCN2 = this.byC <= 0.15 ? WY.DARK_RED.getModColor() : (this.byC <= 2.0 ? WY.RED.getModColor() : (this.byC <= 5.0 ? WY.GOLD.getModColor() : WY.GRAY.getModColor()));
            if (b2 == net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b.NUMBERS) {
                cB.a(new cB.a((int)this.byC + "m", aCN2), false, true, this.byE, this.byF, this.byG);
            } else {
                try (aF.b b3 = aF.push(true);){
                    db.iW.aes();
                    db.iW.adZ();
                    db.iW.n(770, 771, 1, 0);
                    db.iW.dg(7425);
                    db.iW.i(516, 0.0f);
                    db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
                    db.iW.dM(false);
                    db.iW.adX();
                    db.jl.lZ(aeQ.DANGER.getTextureKey());
                    float f2 = XG.v((float)(1.0 / this.byC), 0.45f, 1.0f);
                    Vector3f vector3f = bi.N(f2 / 2.0f, f2 / 2.0f, 0.0f);
                    Vector3f vector3f2 = bi.N(f2 / 2.0f, -f2 / 2.0f, 0.0f);
                    Vector3f vector3f3 = bi.N(-f2 / 2.0f, -f2 / 2.0f, 0.0f);
                    Vector3f vector3f4 = bi.N(-f2 / 2.0f, f2 / 2.0f, 0.0f);
                    float f3 = 0.0f;
                    float f4 = (float)Math.toRadians(-90.0);
                    if (db.minecraft.kA() != null) {
                        f3 = (float)Math.toRadians(-db.minecraft.getRenderManager().getPlayerViewY());
                        f4 = (float)Math.toRadians(db.minecraft.getRenderManager().getPlayerViewX());
                    }
                    Quaternionf quaternionf = bi.a(bi.H(f3, 0.0f, 1.0f, 0.0f));
                    Quaternionf quaternionf2 = bi.a(bi.H(f4, 1.0f, 0.0f, 0.0f));
                    float f5 = (float)db.minecraft.getRenderManager().acs();
                    float f6 = (float)db.minecraft.getRenderManager().act();
                    float f7 = (float)db.minecraft.getRenderManager().acu();
                    Vector3f vector3f5 = bi.N(f5, f6, f7);
                    Vector3f vector3f6 = bi.N((float)this.byE, (float)this.byF, (float)this.byG);
                    vector3f.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f6).sub((Vector3fc)vector3f5);
                    vector3f2.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f6).sub((Vector3fc)vector3f5);
                    vector3f3.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f6).sub((Vector3fc)vector3f5);
                    vector3f4.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f6).sub((Vector3fc)vector3f5);
                    db.ja.A(vector3f.x, vector3f.y, vector3f.z).b(0.0, 0.0).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
                    db.ja.A(vector3f2.x, vector3f2.y, vector3f2.z).b(0.0, 1.0).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
                    db.ja.A(vector3f3.x, vector3f3.y, vector3f3.z).b(1.0, 1.0).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
                    db.ja.A(vector3f4.x, vector3f4.y, vector3f4.z).b(1.0, 0.0).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
                    db.ja.RH();
                    db.iW.adY();
                    db.iW.dM(true);
                    db.iW.aet();
                }
            }
        }
    }

    public void c(aoz aoz2) {
        FishingData.Event event = ais.bhK.aOg();
        FishingData.a a2 = asf.aRT().aRP().a(event);
        FishingData.a a3 = asf.aRT().fK(true).a(event);
        if (aoz2.getId().equals("YETI") || aoz2.getId().equals("SEA_EMPEROR") || aoz2.getId().equals("LORD_JAWBUS")) {
            a2.Q(System.currentTimeMillis());
            a2.fH(0);
            a3.Q(System.currentTimeMillis());
            a3.fH(0);
        }
        a2.b(aoz2);
        a3.b(aoz2);
        a2.fD(a2.aNW() + 1);
        if (asf.bas()) {
            a3.fD(a3.aNW() + 1);
        }
        ais.bhq.save();
    }

    @aiG
    private void a(fO fO2) {
        if (fO2.lH() && fO2.lI().bau() == ajX.FISHING && this.byz != null) {
            this.byz.Q(this.byz.aOp() + fO2.lJ());
        }
    }

    public boolean a(anO anO2) {
        return anO2.aQB().e(ajX.FISHING);
    }

    public FishingData.Event aOg() {
        int n2;
        long l2 = asA.baU();
        if (l2 >= 243L && l2 <= 251L) {
            return FishingData.Event.SPOOKY;
        }
        if (ais.bhL.a(amy.c.FISHING_FESTIVAL) ? (n2 = asA.baW()) <= 3 : ais.bhL.a(amy.c.EXTRA_EVENT) && l2 >= 177L && l2 <= 179L) {
            return FishingData.Event.FESTIVAL;
        }
        asw asw2 = asw.getCurrentLocation();
        if (asw2 == asw.JERRY_POND || asw2 == asw.JERRYS_WORKSHOP) {
            return FishingData.Event.WINTER;
        }
        if (asw2 != null && asw2.isInNether()) {
            return FishingData.Event.CRIMSON_ISLE;
        }
        if (asw2 != null && asw2.isCrystalHollows()) {
            return FishingData.Event.CRYSTAL_HOLLOWS;
        }
        if (asw2 == asw.OASIS) {
            return FishingData.Event.OASIS;
        }
        return FishingData.Event.NORMAL;
    }

    public boolean D(UI uI2) {
        if (this.byK == null || !uI2.Wz() || uI2.lb()) {
            return false;
        }
        boolean bl2 = asy.aa(uI2);
        if (!bl2) {
            return false;
        }
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (ais2.hidePlayersNearFishingBob.isFalse()) {
            return false;
        }
        int n2 = ais2.hidePlayersNearFishingBobRadius.intValue();
        return uI2.f(this.byK) < (double)(n2 * n2);
    }

    public void E(UI uI2) {
        this.byK = uI2;
    }

    public a aOh() {
        return this.byz;
    }

    public void R(long l2) {
        this.byA = l2;
    }

    public void fB(boolean bl2) {
        this.byB = bl2;
    }

    public boolean aOi() {
        if (this.byB && !ais.bhw.aEm()) {
            this.byB = false;
            return false;
        }
        return this.byB;
    }

    public long aOj() {
        return this.byA;
    }

    public double aOk() {
        return asf.aRT().aRP().aNV();
    }

    public void fC(boolean bl2) {
        this.byH = bl2;
    }

    public boolean aOl() {
        return this.byH;
    }

    private static enum b {
        NONE,
        EITHER,
        ANGLE1,
        ANGLE2;

    }

    public static class c {
        public int byL = 0;
        public long tL;
        public double byM;
        public double byN;
        public double byO;
        public final Map<Integer, Double> byP = new HashMap<Integer, Double>();

        public c(long l2, double d2, double d3, double d4) {
            this.tL = l2;
            this.byM = d2;
            this.byN = d3;
            this.byO = d4;
        }
    }

    public static class d {
        private final c byQ;
        private final List<Integer> byR;

        public d(c c2, List<Integer> list) {
            this.byQ = c2;
            this.byR = list;
        }

        public c aOq() {
            return this.byQ;
        }

        public List<Integer> aOr() {
            return this.byR;
        }
    }

    @aBN
    public static class a {
        private final asw.b locationStartedAt;
        private final long timeStarted;
        private double xpGained;
        private int seaCreaturesCaught;

        public a(asw.b b2) {
            this.locationStartedAt = b2;
            this.timeStarted = System.currentTimeMillis();
        }

        public asw.b aOm() {
            return this.locationStartedAt;
        }

        public int aOn() {
            return this.seaCreaturesCaught;
        }

        public void fI(int n2) {
            this.seaCreaturesCaught = n2;
        }

        public long aOo() {
            return this.timeStarted;
        }

        public double aOp() {
            return this.xpGained;
        }

        public void Q(double d2) {
            this.xpGained = d2;
        }
    }
}

