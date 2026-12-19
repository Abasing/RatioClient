/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.AC;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.wP;
import net.badlion.a.yM;
import net.badlion.a.yZ;
import net.badlion.a.za;
import net.badlion.a.zb;
import net.badlion.a.zu;

public abstract class wO
extends yM {
    public wO() {
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[2];
        Object t2 = ((Ab)new Ab().bT("side-settings-main-container")).l(this.xJ());
        zuArray2[0] = t2;
        zuArray2[1] = ((zu)((AC)((AC)((AC)new AC("side-settings-left-icon", gP.vA).c(new yZ(300L, 100L))).c(new za(-100.0f, 0.0f, 500L))).f(new wP(this))).b(Ae.a.BOTH)).y((zu<?>)new II(LC.b("Click to close", new Object[0]), new String[0]).a(IJ.a.LEFT));
        zuArray[0] = ((Ab)new Ab().bT("side-settings-anchor")).d(zuArray2);
        this.c(zuArray);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.a(new za(-((zu)t2).width, 0.0f, 200L));
        this.b(new zb(-((zu)t2).width, 0.0f, 200L));
        this.aQ(true);
    }

    protected abstract Collection<zu<?>> xJ();

    @Override
    public boolean p(int n2, int n3, int n4) {
        boolean bl2 = super.p(n2, n3, n4);
        if (!bl2 && !this.H(n2, n3)) {
            this.zq();
        }
        return bl2;
    }
}

