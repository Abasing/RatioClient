/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.UI;
import net.badlion.a.UO;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.Yc;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.ft;
import net.badlion.clientcommon.util.ci;
import net.badlion.clientcommon.util.p;

public class aoc
extends aiP {
    private static final aCN bDf = new aCN(-65536);
    private final Map<UI, p[]> bDg = new HashMap<UI, p[]>();

    @aiG
    private void a(ft ft2) {
        ais ais2 = aiP.getSkyblockAddons();
        if (!ft2.lq().XZ() || !asw.isInTheRift() || asw.getCurrentRiftArea() != asw.a.WYLD_WOODS || ais2.riftOdonataHighlight.isFalse()) {
            return;
        }
        Yc yc2 = db.minecraft.kA();
        UP uP2 = db.minecraft.UP();
        if (yc2 == null || uP2 == null) {
            return;
        }
        double d2 = Double.POSITIVE_INFINITY;
        UI uI2 = null;
        for (UI uI3 : yc2.e(ft2.lk() - 2.0, ft2.ll(), ft2.lm() - 2.0, ft2.lk() + 2.0, ft2.ll() + 2.0, ft2.lm() + 2.0)) {
            Vg vg2;
            double d3;
            if (!uI3.WL() || !((d3 = Math.pow(uI3.lO() - ft2.lk(), 2.0) + Math.pow(uI3.lQ() - ft2.lm(), 2.0)) < d2) || (vg2 = ((UO)uI3).cI(0)).isEmpty()) continue;
            d2 = d3;
            uI2 = uI3;
        }
        if (uI2 != null) {
            if (!this.bDg.containsKey(uI2)) {
                this.bDg.put(uI2, new p[]{new p(ft2.lk(), p.a.LINEAR), new p(ft2.ll(), p.a.LINEAR), new p(ft2.lm(), p.a.LINEAR)});
            }
            this.bDg.get(uI2)[0].d(ft2.lk(), 100L);
            this.bDg.get(uI2)[1].d(ft2.ll(), 100L);
            this.bDg.get(uI2)[2].d(ft2.lm(), 100L);
        }
    }

    @aiG
    private void c(fY fY2) {
        ais ais2 = aiP.getSkyblockAddons();
        if (ais2.riftOdonataHighlight.isFalse() || !asw.isInTheRift()) {
            return;
        }
        for (p[] pArray : this.bDg.values()) {
            ci.a(pArray[0].getValue() - 0.1, pArray[1].getValue() - 0.1, pArray[2].getValue() - 0.1, 0.2, 0.2, 0.2, bDf, false, true, fY2.lY());
        }
    }

    @aiG
    private void e(fT fT2) {
        if (!asw.isInTheRift()) {
            this.bDg.clear();
            return;
        }
        ArrayList<UI> arrayList = new ArrayList<UI>();
        for (UI uI2 : this.bDg.keySet()) {
            if (!uI2.isDead()) continue;
            arrayList.add(uI2);
        }
        for (UI uI2 : arrayList) {
            this.bDg.remove(uI2);
        }
    }
}

