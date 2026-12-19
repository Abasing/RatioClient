/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UI;
import net.badlion.a.Vw;
import net.badlion.a.Wj;
import net.badlion.a.Xl;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;

public class Wh {
    private static final Wj aLF = new Wj().dN(true).q(770, 771, 1, 0);
    private static final Wj aLG = new Wj().dO(false).dP(false);
    private static final Wj aLH = new Wj().dP(true);

    public static void k(UI uI2) {
        Wh.l(uI2);
        aF.glRotatef(-db.minecraft.getRenderManager().acy(), 0.0f, 1.0f, 0.0f);
        aF.glRotatef(db.minecraft.getRenderManager().acx(), 1.0f, 0.0f, 0.0f);
        float f2 = Wh.aff();
        aF.glScalef(-f2, -f2, f2);
    }

    public static void a(Xl xl2, int n2, int n3, boolean bl2, int n4, int n5, int n6, float f2, boolean bl3, aCN aCN2) {
        int n7 = db.minecraft.UO().g(xl2);
        float f3 = (float)n2 - (float)n7 / 2.0f;
        int n8 = (int)(f3 - 1.0f);
        int n9 = n3 - 1;
        if (bl3) {
            aLH.setup();
        } else {
            aLG.setup();
        }
        aLF.setup();
        if (f2 != 0.0f) {
            gI.b((float)n8, (float)n9, (float)(n7 + 2), 10.0f, f2, aCN2);
        } else {
            gI.a((float)n8, (float)n9, (float)(n7 + 2), 10.0f, aCN2);
        }
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (db.getInstance().fr().is1_16AndUp()) {
            if (bl3) {
                aLH.clear();
            } else {
                aLG.clear();
            }
        }
        db.minecraft.UO().a(xl2, f3, (float)n3, W.bW(n4, 32), bl2, n6, !bl3);
        if (!db.getInstance().fr().is1_16AndUp()) {
            if (bl3) {
                aLH.clear();
            } else {
                aLG.clear();
            }
        }
        if (!bl3) {
            db.minecraft.UO().a(xl2, f3, (float)n3, n5, bl2, n6, false);
        }
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        aLF.clear();
    }

    public static void l(UI uI2) {
        float f2 = db.minecraft.UR().ake();
        if (db.minecraft.Vs()) {
            f2 = db.minecraft.VT();
        }
        float f3 = uI2.getHeight() + 0.5f;
        double d2 = uI2.Xu() + (uI2.lO() - uI2.Xu()) * (double)f2;
        double d3 = uI2.Xv() + (uI2.lP() - uI2.Xv()) * (double)f2 + (double)f3;
        double d4 = uI2.Xw() + (uI2.lQ() - uI2.Xw()) * (double)f2;
        Vw vw2 = db.minecraft.getRenderManager();
        aF.glTranslatef((float)(d2 - vw2.acs()), (float)(d3 - vw2.act()), (float)(d4 - vw2.acu()));
    }

    public static float aff() {
        if (db.getInstance().fr().is1_12AndUp()) {
            return 0.025f;
        }
        return 0.02666667f;
    }
}

