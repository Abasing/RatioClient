/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AJ;
import net.badlion.a.AM;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.DZ;
import net.badlion.a.Hl;
import net.badlion.a.Hm;
import net.badlion.a.Hn;
import net.badlion.a.UP;
import net.badlion.a.VH;
import net.badlion.a.WJ;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.sr;
import net.badlion.a.zu;

public class Hk<T extends Hk<T>>
extends AM<T> {
    private final UP ri;
    private final AJ<?> aiW;
    private final sr aiX;

    public Hk(sr sr2, UP uP2, boolean bl2) {
        this.aiX = sr2;
        this.ri = uP2;
        WJ wJ2 = db.jl.eN();
        VH vH2 = db.minecraft.UY().o(uP2.WI());
        if (vH2 != null) {
            wJ2 = vH2.acZ();
        } else if ((uP2.WI().hashCode() & 1) == 1) {
            wJ2 = db.jl.bAd();
        }
        zu[] zuArray = new zu[3];
        zuArray[0] = new DZ(wJ2, null).bT("replay-players-menu-player-head");
        zuArray[1] = new Ah(uP2.getName()).bT("replay-players-menu-player-text");
        this.aiW = (AJ)new AJ(gP.vH, gP.vI, bl2, (At.a)new Hl(this, sr2, uP2)).bT("replay-players-menu-player-toggle");
        zuArray[2] = this.aiW;
        ((Hk)((Hk)((Hk)this.f(new Hn(this, uP2))).j(new Hm(this, uP2))).bT("replay-players-menu-player-container")).d(zuArray);
    }

    public void ct(boolean bl2) {
        this.aiW.bH(bl2);
        this.aiX.wr().a(this.ri.WI(), bl2);
    }
}

