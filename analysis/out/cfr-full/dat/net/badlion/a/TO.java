/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.tE;
import net.badlion.a.tK;
import net.badlion.a.tN;
import net.badlion.a.tP;
import net.badlion.a.tQ;
import net.badlion.a.tR;
import net.badlion.a.tS;
import net.badlion.a.tT;
import net.badlion.a.tx;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class tO
extends tN {
    public tO() {
        this.p(this.wH());
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    protected zu<?> wH() {
        return ((zt)new zt().bT("replay-effects-menu-container")).d(new zu[]{new Aa(LC.b("Effects Panel", new Object[0]), new zu[0]).d(new tP(this)), ((Ab)new Ab().bT("replay-effects-menu-center-container")).d(new zu[]{((tK)new tK(LC.b("Camera", new Object[0]), gP.vU).bT("replay-effects-menu-entry")).f(new tQ(this)), ((tK)new tK(tx.ENVIRONMENT.toString(), gP.xq).bT("replay-effects-menu-entry")).f(new tR(this)), ((tK)new tK(tx.VISUAL.toString(), gP.vH).bT("replay-effects-menu-entry")).f(new tS(this)), ((tK)new tK(tx.PLAYER.toString(), gP.yF).bT("replay-effects-menu-entry")).f(new tT(this))})});
    }

    private void a(tx tx2) {
        tE tE2 = new tE(tx2);
        db.getInstance().fI().c(tE2, false);
        this.close();
    }

    static /* synthetic */ void a(tO tO2, tx tx2) {
        tO2.a(tx2);
    }
}

