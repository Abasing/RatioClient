/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Xv;
import net.badlion.a.db;
import net.badlion.a.fp;
import net.badlion.a.gq;
import net.badlion.a.gv;

public class gx {
    private final gv kE;

    public gx(gv gv2) {
        this.kE = gv2;
    }

    public void a(fp fp2) {
        if (!this.kE.mV().mN().isEmpty()) {
            double d2 = 0.0;
            double d3 = 0.0;
            if (!db.getInstance().fr().is1_14() || fp2.isPressed()) {
                if (fp2.kO() == db.jG.j(Xv.a.KEY_LEFT)) {
                    d2 = -1.0;
                } else if (fp2.kO() == db.jG.j(Xv.a.KEY_RIGHT)) {
                    d2 = 1.0;
                } else if (fp2.kO() == db.jG.j(Xv.a.KEY_UP)) {
                    d3 = -1.0;
                } else if (fp2.kO() == db.jG.j(Xv.a.KEY_DOWN)) {
                    d3 = 1.0;
                }
            }
            int n2 = this.kE.mV().mJ();
            for (gq gq2 : this.kE.mV().mN()) {
                this.kE.mV().a(gq2.mz(), (double)gq2.mz().getX() + d2, (double)gq2.mz().getY() + d3);
            }
        }
    }
}

