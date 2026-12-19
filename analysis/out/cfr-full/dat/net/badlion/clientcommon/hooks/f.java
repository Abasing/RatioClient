/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import net.badlion.a.Mb;
import net.badlion.a.aCX;
import net.badlion.a.aMa;
import net.badlion.a.aNF;
import net.badlion.a.aNx;
import net.badlion.a.awB;
import net.badlion.a.db;
import net.badlion.a.yM;
import net.badlion.clientcommon.hooks.c;
import net.badlion.clientcommon.hooks.d;
import net.badlion.clientcommon.hooks.g;

public class f {
    private static int Xk;
    public static int Se;
    private static int aoL;

    public static void cU(boolean bl2) {
        d.SERVER_VIEW_DISTANCE = -1;
        db db2 = db.getInstance();
        db2.getPlayerVisManager().LW();
        db2.getWrapper().getActiveModProfile().getNewMiniMap().bjB();
        db.jT.clearCache();
        aNx.bGZ();
        if (bl2) {
            if (aNF.isAvailable()) {
                aNF.bHw().bHt();
            }
            aMa.clearCache();
            db.jY.clearCache();
            c.aoz.clear();
            aCX aCX2 = db2.eY();
            aCX2.bsa().invalidateAll();
            aCX2.bsb().clear();
            aCX2.bsn();
            aCX2.bsg();
            aCX2.bsr().cleanUp();
            db2.fa().boY();
            db.jn.clearCache();
            db.customFontManager.clearCache();
        }
    }

    public static void KN() {
        db.minecraft.q(new g());
        Mb.Nb().MY();
        awB.reloadTextures();
    }

    public static void KO() {
        ++Xk;
        db.jT.KO();
        db.jV.tick();
        if (aNF.isAvailable()) {
            aNF.bHw().bHu();
        }
        if (!db.minecraft.Vs()) {
            ++aoL;
        }
    }

    public static void KP() {
        yM.TF = 0;
    }

    public static int KQ() {
        return Xk;
    }

    public static void KR() {
        ++Se;
    }

    public static int yi() {
        return Se;
    }

    public static int KS() {
        return aoL;
    }
}

