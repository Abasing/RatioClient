/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.Vw;
import net.badlion.a.aCN;
import net.badlion.a.aOk;
import net.badlion.a.ais;
import net.badlion.a.alH;
import net.badlion.a.amd;
import net.badlion.a.amh;
import net.badlion.a.aml;
import net.badlion.a.amm;
import net.badlion.a.amo;
import net.badlion.a.amq;
import net.badlion.a.asq;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.bi;
import net.badlion.clientcommon.util.ci;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class amf {
    private static final double[] bxe = new double[]{0.5, 0.2, 0.5};
    private static final aCN bxf = new aCN(-65536);
    private static final double bxg = 2.0;
    private static final double bxh = 1.0;
    private final amd bxb;
    private Vg bxi;

    public amf(amd amd2) {
        this.bxb = amd2;
        if (db.getInstance().fr().is1_14AndUp()) {
            bxe[1] = bxe[1] + 0.3;
        }
    }

    public void a(amh amh2, float f2, List<int[]> list) {
        Pair pair;
        Object object2;
        Optional<alH> optional = this.bxb.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            return;
        }
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        Object object3 = amh2.aMX().aNd().iterator();
        while (object3.hasNext()) {
            object2 = object3.next();
            double[] object4 = optional.get().J(((amq.a)object2).pos.x, ((amq.a)object2).pos.y, ((amq.a)object2).pos.z);
            ci.a(object4[0] + 0.5, object4[1] + 1.7, object4[2] + 0.5, ((amq.a)object2).text, false, true, false, false, 1.0f, aCN.afV, f2);
        }
        if (amh2.getIndex() > 0 && !((amh)(object3 = amh2.aMW().aMh().get(amh2.getIndex() - 1))).aMV().isEmpty() && ((Pair)(object2 = ((amh)object3).aMV().get(((amh)object3).aMV().size() - 1))).getA() == aml.ITEM_DROP) {
            this.a(f2, list, optional.get(), (Pair<aml, int[]>)object2, false, false);
        }
        if (!amh2.aMU().isEmpty() && (this.bxb.aMA() || ais2.secretRoutesNamesAtStart.isTrue() && amh2.getIndex() == 0)) {
            object3 = amh2.aMU().get(0);
            object2 = optional.get().J((double)object3[0] - 0.5, (double)(object3[1] + 2), (double)object3[2] - 0.5);
            ci.a((double)object2[0], (double)object2[1], (double)object2[2], amh2.aMW().aMm(), false, true, false, true, 1.0f, ais2.secretRoutesNameColor, f2);
        }
        if (ais2.secretRoutesPathType != amm.PARTICLES && ais2.secretRoutesPathType != amm.NONE) {
            amf.a(amh2.aMU(), optional.get(), ais2.secretRoutesPathType, bxf, f2);
        }
        object3 = new ArrayList();
        for (Pair pair2 : amh2.aMV()) {
            if (pair2.getA() != aml.PEARL) continue;
            object3.add(pair2);
        }
        for (Pair pair3 : amh2.aMV()) {
            if (pair3.getA() == aml.PEARL) continue;
            object3.add(pair3);
        }
        object2 = new HashSet();
        HashSet<Pair> hashSet = new HashSet<Pair>();
        HashSet<String> hashSet2 = new HashSet<String>();
        ArrayList<int[]> arrayList = new ArrayList<int[]>();
        ArrayList<int[]> arrayList2 = new ArrayList<int[]>();
        Iterator iterator = object3.iterator();
        while (iterator.hasNext()) {
            pair = (Pair)iterator.next();
            if (this.a(list, optional.get(), pair, arrayList, arrayList2)) {
                object2.add(pair);
            }
            if (hashSet2.add(((int[])pair.getB())[0] + "," + ((int[])pair.getB())[1] + "," + ((int[])pair.getB())[2])) continue;
            hashSet.add(pair);
        }
        for (int i2 = object3.size() - 1; i2 >= 0; --i2) {
            pair = (Pair)object3.get(i2);
            this.a(f2, list, optional.get(), pair, object2.contains(pair), hashSet.contains(pair));
        }
    }

    private boolean a(List<int[]> list, alH alH2, Pair<aml, int[]> pair, List<int[]> list2, List<int[]> list3) {
        aml aml2 = pair.getA();
        if (!aml2.shouldRender()) {
            return false;
        }
        int[] nArray = pair.getB();
        int[] nArray3 = alH2.h(nArray);
        boolean bl2 = list.stream().anyMatch(nArray2 -> nArray2[0] == nArray3[0] && nArray2[1] == nArray3[1] && nArray2[2] == nArray3[2]);
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        boolean bl3 = ais2.secretRoutesDisableHelpText.isFalse();
        if (bl3) {
            for (int[] nArray4 : list3) {
                if (nArray4[0] != nArray3[1] || nArray4[1] != nArray3[1] || nArray4[2] != nArray3[2]) continue;
                bl3 = false;
                break;
            }
        }
        if (bl3 && aml2 == aml.BREAK_BLOCK) {
            for (int[] nArray4 : list2) {
                double d2 = Math.pow(nArray4[0] - nArray3[0], 2.0) + Math.pow(nArray4[1] - nArray3[1], 2.0) + Math.pow(nArray4[2] - nArray3[2], 2.0);
                if (!(d2 < 100.0)) continue;
                bl3 = false;
                break;
            }
            if (bl3) {
                list2.add(nArray3);
            }
        }
        if (!bl2 && bl3) {
            list3.add(nArray3);
            return true;
        }
        return false;
    }

    private void a(float f2, List<int[]> list, alH alH2, Pair<aml, int[]> pair, boolean bl2, boolean bl3) {
        double d2;
        aml aml2 = pair.getA();
        if (!aml2.shouldRender()) {
            return;
        }
        int[] nArray = pair.getB();
        int[] nArray3 = alH2.h(nArray);
        boolean bl4 = list.stream().anyMatch(nArray2 -> nArray2[0] == nArray3[0] && nArray2[1] == nArray3[1] && nArray2[2] == nArray3[2]);
        double d3 = (double)nArray3[0] + (bl3 ? 0.1 : 0.0);
        double d4 = (double)nArray3[1] + (bl3 ? 0.1 : 0.0);
        double d5 = (double)nArray3[2] + (bl3 ? 0.1 : 0.0);
        double d6 = d2 = bl3 ? 0.8 : 1.0;
        if (!bl4 && aml2 != aml.BREAK_BLOCK) {
            ci.a(d3, d4, d5, d2, d2, d2, aml2.getColorAlpha(), true, 1.0f, true, f2);
        }
        ci.a(d3, d4, d5, d2, d2, d2, bl4 ? aml2.getColorAlpha() : aml2.getColor(), false, 3.0f, false, f2);
        if (bl2) {
            ci.a((double)nArray3[0] + 0.5, (double)nArray3[1] + (bl3 ? 0.3 : 0.5), (double)nArray3[2] + 0.5, aml2.getText(), false, true, false, f2);
        }
        if (aml2 == aml.PEARL) {
            Vector3d vector3d;
            UP uP2 = db.minecraft.UP();
            Vector3d vector3d2 = new Vector3d(uP2.lO(), uP2.lP(), uP2.lQ());
            boolean bl5 = vector3d2.distanceSquared((Vector3dc)(vector3d = new Vector3d((double)nArray3[0] + 0.5, (double)nArray3[1] + 0.5, (double)nArray3[2] + 0.5))) > 25.0;
            asq.a a2 = null;
            if (bl5 && (a2 = asq.a(new Vector3d((double)nArray3[0] + 0.5, (double)nArray3[1] + 0.5, (double)nArray3[2] + 0.5), true)).baJ() != null && vector3d.distanceSquared((Vector3dc)a2.baJ()) > 4.0) {
                bl5 = false;
            }
            if (bl5) {
                Vector3d vector3d3 = a2.baH().normalize(2.0);
                double d7 = db.minecraft.UP().bV(f2) + vector3d3.x;
                double d8 = db.minecraft.UP().bW(f2) + (double)db.minecraft.UP().Zq() + vector3d3.y;
                double d9 = db.minecraft.UP().bX(f2) + vector3d3.z;
                ci.a((double)nArray3[0] + 0.5, (double)nArray3[1] + 0.5, (double)nArray3[2] + 0.5, d7, d8, d9, aml2.getColor(), 2.0f, false, f2);
                db.iW.aes();
                Vector3d vector3d4 = bi.l(db.ja.afe());
                db.iW.b((Vector3dc)vector3d4.negate());
                db.iW.z(d7, d8, d9);
                db.iW.adX();
                db.iW.dM(false);
                Vw vw2 = db.minecraft.getRenderManager();
                float f3 = -vw2.getPlayerViewY();
                float f4 = vw2.getPlayerViewX();
                db.iW.A(f3, 0.0f, 1.0f, 0.0f);
                db.iW.A(f4, 1.0f, 0.0f, 0.0f);
                db.iW.y(0.01, 0.01, 0.01);
                if (this.bxi == null) {
                    this.bxi = db.minecraft.UW().b(Vl.ENDER_PEARL);
                }
                db.minecraft.UV().a(this.bxi, -8, -8, false, true);
                db.iW.adY();
                db.iW.dM(true);
                db.iW.aet();
            }
        }
    }

    public void i(amh amh2) {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (ais2.secretRoutesPathType != amm.PARTICLES) {
            return;
        }
        Optional<alH> optional = this.bxb.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            return;
        }
        int[] nArray = null;
        for (int[] nArray2 : amh2.aMU()) {
            int[] nArray3 = optional.get().h(nArray2);
            if (nArray != null) {
                amo.a(nArray, nArray3, bxe, aOk.FLAME);
            }
            nArray = nArray3;
        }
    }

    public static void a(List<int[]> list, alH alH2, amm amm2, aCN aCN2, float f2) {
        boolean bl2 = amm2 == amm.ARROW || amm2 == amm.ARROW_DASHED;
        boolean bl3 = amm2 == amm.ARROW_DASHED || amm2 == amm.LINE_DASHED;
        int[] nArray = null;
        double d2 = 3.0;
        double d3 = (double)(-System.currentTimeMillis()) / 1000.0 % d2 + d2;
        boolean bl4 = false;
        for (int[] nArray2 : list) {
            if (nArray != null) {
                d3 -= Math.sqrt(Math.pow(nArray2[0] - nArray[0], 2.0) + Math.pow(nArray2[1] - nArray[1], 2.0) + Math.pow(nArray2[2] - nArray[2], 2.0));
            }
            nArray = nArray2;
        }
        if ((d3 = d3 % d2 + d2) > 2.0 && bl3) {
            bl4 = true;
            d3 -= 2.0;
        }
        nArray = null;
        Iterator<int[]> iterator = list.iterator();
        while (iterator.hasNext()) {
            int[] nArray2;
            int[] nArray3 = nArray2 = iterator.next();
            if (alH2 != null) {
                nArray3 = alH2.h(nArray2);
            }
            if (nArray != null) {
                Vector3d vector3d = new Vector3d((double)nArray[0] + bxe[0], (double)nArray[1] + bxe[1], (double)nArray[2] + bxe[2]);
                Vector3d vector3d2 = new Vector3d((double)nArray3[0] + bxe[0], (double)nArray3[1] + bxe[1], (double)nArray3[2] + bxe[2]);
                double d4 = vector3d.distance((Vector3dc)vector3d2);
                d3 += d4;
                while (bl3) {
                    double d5 = bl4 ? 1.0 : 2.0;
                    if (!(d3 > d5)) break;
                    double d6 = bl4 ? 1.0 : 2.0;
                    double d7 = d3 - d6;
                    Vector3d vector3d3 = vector3d2.sub((Vector3dc)vector3d, new Vector3d());
                    Vector3d vector3d4 = vector3d.add((Vector3dc)vector3d3.normalize(d4 - d7, new Vector3d()), new Vector3d());
                    d3 -= d3 - d7;
                    if (!bl4) {
                        ci.a((Vector3dc)vector3d, (Vector3dc)vector3d4, aCN2, 2.0f, true, bl2, f2);
                    }
                    bl4 = !bl4;
                    vector3d = vector3d4;
                    d4 = vector3d.distance((Vector3dc)vector3d2);
                }
                if (!bl4) {
                    ci.a((Vector3dc)vector3d, (Vector3dc)vector3d2, aCN2, 2.0f, true, bl2 && !bl3, f2);
                }
            }
            nArray = nArray3;
        }
    }
}

