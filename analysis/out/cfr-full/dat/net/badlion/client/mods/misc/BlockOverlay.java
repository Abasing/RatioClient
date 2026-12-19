/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adq
 *  alz
 *  arm
 *  auh
 *  auh$a
 *  cj
 */
package net.badlion.client.mods.misc;

import net.badlion.a.Xi;
import net.badlion.a.aBP;
import net.badlion.a.aQE;
import net.badlion.a.aQs;
import net.badlion.a.aQt;
import net.badlion.a.aah;
import net.badlion.a.db;

@aBP
public class BlockOverlay
extends aah {
    private static final Xi DEFAULT_BOX = new aQs(new aug(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));

    @aBP
    public static boolean drawSelectionBox(auh auh2, int n2) {
        if (n2 == 0 && auh2.a == auh.a.b && !db.getInstance().eY().bsE().bwG()) {
            cj cj2 = auh2.a();
            alz alz2 = ave.A().f.p(cj2);
            afh afh2 = alz2.c();
            Xi xi2 = null;
            if (afh2.t() != arm.a && ave.A().f.af().a(cj2)) {
                afh2.a((adq)ave.A().f, cj2);
                xi2 = new aQs(afh2.b(ave.A().f, cj2)).D(-cj2.n(), -cj2.o(), -cj2.p());
                if (!xi2.equals(DEFAULT_BOX)) {
                    xi2.C(0.002f, 0.002f, 0.002f);
                } else {
                    xi2 = null;
                }
            }
            aah aah2 = db.getInstance().getWrapper().getActiveModProfile().getBlockOverlay();
            aQE aQE2 = new aQE(alz2);
            aQt aQt2 = new aQt(cj2);
            return aah2.renderBlockOverlay(aQE2, aQt2, xi2);
        }
        return false;
    }
}

