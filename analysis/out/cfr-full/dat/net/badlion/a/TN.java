/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.db;
import net.badlion.a.tI;
import net.badlion.a.tO;
import net.badlion.a.yM;
import net.badlion.a.zu;

public abstract class tN
extends yM {
    protected zu<?> EY;

    protected tN() {
        this.aK(false);
        this.aG(false);
        this.aH(false);
        this.aM(false);
        this.aI(false);
        this.aJ(false);
        this.aP(true);
    }

    protected abstract zu<?> wH();

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        if (!(this instanceof tO) && !db.getInstance().fI().q(tI.class)) {
            db.getInstance().fI().k(tO.class);
        }
    }
}

