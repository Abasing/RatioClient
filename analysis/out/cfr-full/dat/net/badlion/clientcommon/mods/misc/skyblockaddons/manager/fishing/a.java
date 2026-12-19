/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing;

import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c;
import net.badlion.clientcommon.util.ab;

public class a {
    public void da(float f2) {
        String string = this.aNU();
        if (string == null) {
            return;
        }
        UP uP2 = db.minecraft.UP();
        UI uI2 = uP2.Zd();
        aCN aCN2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fishBobTimerTextColor;
        if (db.kG != null && db.kG.a(null) && !db.getInstance().fr().is1_17AndUp()) {
            double d2 = db.minecraft.getRenderManager().acs();
            double d3 = db.minecraft.getRenderManager().act();
            double d4 = db.minecraft.getRenderManager().acu();
            double d5 = uI2.Xu() + (uI2.lO() - uI2.Xu()) * (double)f2;
            double d6 = uI2.Xv() + (uI2.lP() - uI2.Xv()) * (double)f2;
            double d7 = uI2.Xw() + (uI2.lQ() - uI2.Xw()) * (double)f2;
            if (db.getInstance().fr() != aBS.v1_7) {
                d6 += 0.5;
            }
            db.kG.a(uI2.WI(), uI2.XF().aBu, ab.mp(string), d5 - d2, d6 - d3 + (double)uI2.getHeight(), d7 - d4, aCN2.brc(), false, aCN2.brj());
        } else {
            uI2.dO(string);
            uI2.B(aCN2);
            uI2.refreshDisplayNameCache();
        }
    }

    public String aNU() {
        c c2 = ais.bhK;
        if (!c2.aOi()) {
            return null;
        }
        UP uP2 = db.minecraft.UP();
        UI uI2 = uP2.Zd();
        if (uI2 == null) {
            return null;
        }
        double d2 = (double)(System.currentTimeMillis() - c2.aOj()) / 1000.0;
        return this.O(d2);
    }

    private String O(double d2) {
        long l2 = (int)Math.round(d2 * 100.0);
        long l3 = l2 % 100L;
        if (l3 == 0L) {
            return l2 / 100L + ".00";
        }
        if (l3 % 10L == 0L) {
            return l2 / 100L + "." + l3;
        }
        StringBuilder stringBuilder = new StringBuilder(l2 / 100L + ".");
        if (l3 < 10L) {
            stringBuilder.append("0").append(l3);
        } else {
            stringBuilder.append(l3);
        }
        return stringBuilder.toString();
    }
}

