/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.XW;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Xl;
import net.badlion.a.Yc;
import net.badlion.a.ais;
import net.badlion.a.alH;
import net.badlion.a.amh;
import net.badlion.a.aml;
import net.badlion.a.amu;
import net.badlion.a.aqR;
import net.badlion.a.asA;
import net.badlion.a.db;
import net.badlion.a.fR;
import net.badlion.a.fo;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.ab;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class amc {
    private static final List<a> bwM = new ArrayList<a>();
    private static int adj = 0;
    private static alH bvZ = null;

    public static void cZ(float f2) {
        List<int[]> list = ais.biq.aMD();
        ais.biq.aMz().forEach(amh2 -> ais.biq.aMC().a((amh)amh2, f2, list));
        ais.biq.aMI().ifPresent(amb2 -> amb2.aMh().forEach(amh2 -> ais.biq.aMC().a((amh)amh2, f2, list)));
    }

    public static void KO() {
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null) {
            amc.aMq();
            return;
        }
        if (db.minecraft.UP() == null) {
            return;
        }
        UP uP2 = db.minecraft.UP();
        alH alH2 = ais.biq.aMF().orElse(null);
        if (alH2 != bvZ) {
            bvZ = alH2;
            amc.aMq();
        }
        ais.biq.aMB().KO();
        if (++adj > 100) {
            ais.biq.aMu();
            adj = 0;
        }
        if (adj % 5 == 0) {
            ais.biq.aMz().forEach(amh2 -> ais.biq.aMC().i((amh)amh2));
            ais.biq.aMI().ifPresent(amb2 -> amb2.aMh().forEach(amh2 -> ais.biq.aMC().i((amh)amh2)));
            if (!ais.biq.aMB().aMP() && alH2 != null && alH2.aLS()) {
                ais.biq.aMz().forEach(amh2 -> {
                    boolean bl2;
                    if (amh2.aMV().isEmpty()) {
                        return;
                    }
                    Pair<aml, int[]> pair = amh2.aMV().get(amh2.aMV().size() - 1);
                    aml aml2 = pair.getA();
                    boolean bl3 = bl2 = aml2 == aml.SKULL;
                    if (aml2 != aml.ITEM_DROP && !bl2) {
                        return;
                    }
                    int[] nArray = alH2.h(pair.getB());
                    double d2 = Math.pow(uP2.lO() - (double)nArray[0], 2.0) + Math.pow(uP2.lP() - (double)nArray[1], 2.0) + Math.pow(uP2.lQ() - (double)nArray[2], 2.0);
                    if (d2 < 25.0) {
                        XX xX2;
                        if (bl2 && !(xX2 = yc2.k(db.minecraft.Vr().T(nArray[0], nArray[1], nArray[2]))).akK()) {
                            return;
                        }
                        ais.biq.a(nArray, bl2);
                    }
                });
            }
        }
        Iterator<a> iterator = bwM.iterator();
        while (iterator.hasNext()) {
            a a2 = iterator.next();
            if (!a2.aMs().isDead()) continue;
            iterator.remove();
            int[] nArray = new int[]{(int)Math.floor(uP2.lO()), (int)uP2.lP(), (int)Math.floor(uP2.lQ())};
            amc.a(nArray, a2.aMt());
        }
    }

    public static void aMq() {
        if (ais.biq.aMB().aMP()) {
            ais.biq.aMB().aMK();
            if (db.minecraft.UP() != null) {
                Xl xl2 = ab.a(LC.b("{0}[BLC] {1}\u2715 Cancelled route recording: No longer in room", new Object[]{WY.AQUA, WY.RED}), WY.RED);
                db.minecraft.UP().f(xl2);
            }
        }
        ais.biq.aME();
        ais.biq.b(null);
    }

    public static void a(Xk xk2, XW xW2) {
        if (xW2.akK()) {
            return;
        }
        Optional<UX> optional = xW2.alU();
        if (!optional.isPresent()) {
            return;
        }
        UX uX2 = optional.get();
        amu amu2 = amu.from(uX2);
        int[] nArray = new int[]{xk2.getX(), xk2.getY(), xk2.getZ()};
        ais.biq.aMB().a(nArray, aml.BREAK_BLOCK);
        ais.biq.aMB().a(amu2, nArray);
        ais.biq.m(nArray);
    }

    public static void x(Xk xk2) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        String string = asA.ad(uP2.YD());
        if (string != null && (string.equals("ASPECT_OF_THE_END") || string.equals("ASPECT_OF_THE_VOID") || string.equals("NECRONS_BLADE") || string.equals("HYPERION") || string.equals("ASTRAEA") || string.equals("VALKYRIE") || string.equals("SCYLLA"))) {
            ais.biq.aMB().aMM();
        }
        if (xk2 == null) {
            return;
        }
        XX xX2 = db.minecraft.kA().k(xk2);
        int[] nArray = new int[]{xk2.getX(), xk2.getY(), xk2.getZ()};
        if (xX2.amx()) {
            ais.biq.aMB().a(nArray, aml.CHEST);
            ais.biq.a(nArray, true);
            aqR.aXG().b(nArray, aml.CHEST);
        }
        if (xX2.alW().aad()) {
            ais.biq.aMB().a(nArray, aml.SKULL);
            ais.biq.a(nArray, true);
            aqR.aXG().b(nArray, aml.SKULL);
        }
        if (xX2.alW().alk()) {
            ais.biq.aMB().a(nArray, aml.LEVER);
            ais.biq.m(nArray);
            aqR.aXG().b(nArray, aml.LEVER);
        }
        if (xX2.alW().ali()) {
            ais.biq.aMB().a(nArray, aml.MUSHROOM);
            ais.biq.m(nArray);
            aqR.aXG().b(nArray, aml.MUSHROOM);
        }
    }

    public static void B(UI uI2) {
        if (!uI2.WW()) {
            return;
        }
        Vg vg2 = uI2.WY();
        if (vg2 != null) {
            String string = vg2.getDisplayName();
            for (String string2 : x.bGX) {
                if (!string.contains(string2)) continue;
                amc.C(uI2);
            }
        }
    }

    public static void C(UI uI2) {
        int[] nArray = new int[]{(int)uI2.lO(), (int)uI2.lP(), (int)uI2.lQ()};
        ais.biq.aMB().a(nArray, aml.ITEM_DROP);
        alH alH2 = ais.biq.aMF().orElse(null);
        if (!ais.biq.aMB().aMP() && alH2 != null && alH2.aLS()) {
            int[][] nArrayArray = new int[][]{null};
            double[] dArray = new double[]{100.0};
            ais.biq.aMz().forEach(amh2 -> {
                if (amh2.aMV().isEmpty()) {
                    return;
                }
                Pair<aml, int[]> pair = amh2.aMV().get(amh2.aMV().size() - 1);
                if (pair.getA() != aml.ITEM_DROP) {
                    return;
                }
                int[] nArray3 = alH2.h(pair.getB());
                double d2 = Math.pow(nArray[0] - nArray3[0], 2.0) + Math.pow(nArray[1] - nArray3[1], 2.0) + Math.pow(nArray[2] - nArray3[2], 2.0);
                if (d2 < dArray[0]) {
                    nArray2[0] = nArray3;
                    dArray[0] = d2;
                }
            });
            if (nArrayArray[0] == null) {
                ais.biq.m(nArray);
                aqR.aXG().b(nArray, aml.ITEM_DROP);
            } else {
                ais.biq.m(nArrayArray[0]);
                aqR.aXG().b(new int[]{nArrayArray[0][0], nArrayArray[0][1], nArrayArray[0][2]}, aml.ITEM_DROP);
            }
        }
    }

    public static void b(fR fR2) {
        int[] nArray;
        if (fR2.lR() == 1.0f && XG.F(fR2.lS(), 0.53968, 1.0E-4) && (fR2.lM().equals("mob.enderdragon.hit") || fR2.lM().equals("entity.ender_dragon.hurt") || fR2.lM().equals("entity.enderdragon.hurt"))) {
            nArray = new int[]{(int)Math.round(fR2.lO()) - 1, (int)fR2.lP() - 1, (int)Math.round(fR2.lQ()) - 1};
            amc.j(nArray);
        }
        if (fR2.lR() == 1.0f && fR2.lS() != 1.0f && (double)fR2.lS() > 0.76 && (fR2.lM().equals("random.explode") || fR2.lM().equals("entity.generic.explode"))) {
            nArray = new int[]{(int)Math.round(fR2.lO()) - 1, (int)fR2.lP(), (int)Math.round(fR2.lQ()) - 1};
            amc.k(nArray);
        }
        if (fR2.lM().equals("mob.bat.death") || fR2.lM().equals("entity.bat.death")) {
            nArray = new int[]{(int)Math.round(fR2.lO()) - 1, (int)fR2.lP(), (int)Math.round(fR2.lQ()) - 1};
            amc.l(nArray);
            aqR.aXG().b(nArray, aml.BAT);
        }
    }

    public static void aMr() {
        ais.biq.aMr();
    }

    public static void d(fo fo2) {
        UP uP2 = db.minecraft.UP();
        UI uI2 = fo2.kw();
        if (!uI2.XK() || uP2 == null) {
            return;
        }
        Vector3d vector3d = new Vector3d(asA.bbe());
        if (uI2.a((Vector3dc)vector3d) > 25.0) {
            return;
        }
        ais.biq.aMB().aMQ().ifPresent(amh2 -> bwM.add(new a(uI2, (amh)amh2)));
    }

    private static void j(int[] nArray) {
        ais.biq.aMB().a(nArray, aml.ETHERWARP);
        ais.biq.m(nArray);
    }

    private static void k(int[] nArray) {
        ais.biq.aMB().a(nArray, aml.TNT);
        ais.biq.m(nArray);
    }

    private static void l(int[] nArray) {
        ais.biq.aMB().a(nArray, aml.BAT);
        ais.biq.m(nArray);
    }

    private static void a(int[] nArray, amh amh2) {
        ais.biq.aMB().a(nArray, aml.PEARL, amh2);
        ais.biq.m(nArray);
        ais.biq.aMB().aMN();
    }

    private static class a {
        private final UI bwN;
        private final amh bwO;

        public a(UI uI2, amh amh2) {
            this.bwN = uI2;
            this.bwO = amh2;
        }

        public UI aMs() {
            return this.bwN;
        }

        public amh aMt() {
            return this.bwO;
        }
    }
}

