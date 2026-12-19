/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afi
 *  ahh
 *  alz
 *  cj
 *  cj$a
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  yo
 *  zy
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Vg;
import net.badlion.a.aOO;
import net.badlion.a.awO;
import net.badlion.a.bY;
import net.badlion.a.ce;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bX {
    private static final Logger LOGGER = LogManager.getLogger(bX.class);

    public List<awO> a(wn wn2, ce ce2, adm adm2) {
        Object object;
        int n2;
        Object object2;
        Object object3;
        ArrayList<awO> arrayList = new ArrayList<awO>();
        if (wn2 == null || ce2 == null || adm2 == null) {
            return arrayList;
        }
        cj.a a2 = new cj.a();
        for (cj.a object4 : cj.b((cj)cj.a, (cj)new cj(ce2.eh().getWidth() - 1, ce2.U() - 1, ce2.eh().getLength() - 1))) {
            if (!ce2.ej().shouldUseLayer(ce2, object4.o()) || (object3 = (object2 = ce2.p((cj)object4)).c()) == afi.a || ce2.d((cj)object4)) continue;
            a2.c(ce2.em().getX() + object4.n(), ce2.em().getY() + object4.o(), ce2.em().getZ() + object4.p());
            alz alz2 = adm2.p((cj)a2);
            n2 = bY.a((alz)object2, alz2) ? 1 : 0;
            zx n5 = null;
            try {
                zw n3 = ((afh)object3).c(ce2, (cj)object4);
                if (n3 != null) {
                    object = n3 instanceof yo && !((afh)object3).M() ? ((yo)n3).d() : object3;
                    n5 = new zx(n3, 1, ((afh)object).j(ce2, (cj)object4));
                }
            }
            catch (Exception i2) {
                LOGGER.debug("Could not get the pick block for: {}", object2, (Object)i2);
            }
            if (object3 == afi.l || object3 == afi.k) {
                n5 = new zx(zy.ay);
            } else if (object3 == afi.j || object3 == afi.i) {
                n5 = new zx(zy.ax);
            }
            if (n5 == null || n5.b() == null) {
                LOGGER.debug("Could not find the item for: {}", object2);
                continue;
            }
            int n3 = 1;
            if (object3 instanceof ahh && ((ahh)object3).l()) {
                n3 = 2;
            }
            object = this.a(arrayList, n5.getBadlionItemStack());
            if (n2 != 0) {
                ((awO)object).clg += n3;
            }
            ((awO)object).total += n3;
        }
        for (awO awO2 : arrayList) {
            if (wn2.bA.d) {
                awO2.clh = -1;
                continue;
            }
            object2 = ((aOO)awO2.itemStack).bJi();
            if (object2 == null) continue;
            object3 = ((zx)object2).b();
            int n4 = awO2.itemStack.aaI();
            n2 = wn2.bi.o_();
            int n5 = 0;
            for (int i2 = 0; i2 < n2; ++i2) {
                object = wn2.bi.a(i2);
                if (object == null || ((zx)object).b() != object3 || n4 != -1 && n4 != ((zx)object).h()) continue;
                n5 += ((zx)object).b;
            }
            awO2.clh = n5;
        }
        return arrayList;
    }

    private awO a(List<awO> list, Vg vg2) {
        for (awO awO2 : list) {
            if (!awO2.itemStack.l(vg2)) continue;
            return awO2;
        }
        awO awO3 = new awO(vg2.aaL());
        list.add(awO3);
        return awO3;
    }
}

