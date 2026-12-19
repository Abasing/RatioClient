/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  boq
 *  jy
 *  zy
 */
package net.badlion.a;

import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;

public class aT {
    private static final jy fn = new jy("skyblockaddons", "blank.png");

    public static void b(boq boq2, zx zx2) {
        if (aT.m(zx2)) {
            bmj bmj2 = ave.A().P();
            bfl.a(false);
            bfl.c(514);
            bfl.f();
            bfl.b(768, 1);
            bmj2.a(fn);
            bfl.n(5890);
            bfl.E();
            ave.A().ag().a(boq2, 538753601);
            bfl.F();
            bfl.n(5888);
            bfl.b(770, 771);
            bfl.e();
            bfl.c(515);
            bfl.a(true);
            bmj2.a(bmh.g);
        }
    }

    public static boolean m(zx zx2) {
        bew bew2 = ave.A().h;
        if (bew2 == null || !zx.b(zx2, bew2.bA())) {
            return false;
        }
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && asw.isOnSkyblock() && !ais2.turnBowGreenToxicArrowPoison.isFalse() && ais.bhb.aFW() && zx2 != null && zx2.b() == zy.f;
    }
}

