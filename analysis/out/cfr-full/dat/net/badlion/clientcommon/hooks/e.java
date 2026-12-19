/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.hooks;

import net.badlion.a.Kb;
import net.badlion.a.Mu;
import net.badlion.a.OS;
import net.badlion.a.Yl;
import net.badlion.a.aBP;
import net.badlion.a.db;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class e {
    private static Logger aoK = LogManager.getLogger(e.class);

    @aBP
    public static void MinecraftHandleDisplayResize(int n2, int n3) {
        Yl yl2;
        if (n2 == 0 || n3 == 0) {
            return;
        }
        int n4 = db.minecraft.UH();
        int n5 = db.minecraft.UI();
        int n6 = db.minecraft.UF();
        int n7 = db.minecraft.UG();
        if (n6 > 0 && n7 > 0) {
            Kb.DISPLAY_MULTIPLIER = (float)n5 / (float)n7;
        } else {
            aoK.warn("Invalid canvas dimensions! " + n2 + " : " + n3 + " : " + n4 + " : " + n5 + " : " + n6 + " : " + n7);
        }
        db db2 = db.getInstance();
        if (db2 == null) {
            return;
        }
        if (db2.getModProfileManager() != null) {
            db2.getModProfileManager().aon().j(n4, n5);
        }
        if ((yl2 = db2.getActiveModProfile()) != null) {
            yl2.getReplay().azn().bl(n2, n3);
        }
        db2.fI().j(n4, n5);
        if (db.getInstance().fr().is1_18AndUp()) {
            OS.aD(n2, n3);
        }
        if (yl2 != null && db.getInstance().fY().lC != null) {
            MutableDouble mutableDouble = yl2.getBetterframesConfig().getAmdfsrRes();
            db.getInstance().fY().lC.as((int)((double)n2 * mutableDouble.doubleValue()), (int)((double)n3 * mutableDouble.doubleValue()));
        }
        Mu.awC.resize(n4, n5);
    }
}

