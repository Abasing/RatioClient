/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AJ;
import net.badlion.a.AO;
import net.badlion.a.Ah;
import net.badlion.a.BW;
import net.badlion.a.Id;
import net.badlion.a.Kc;
import net.badlion.a.LC;
import net.badlion.a.No;
import net.badlion.a.Np;
import net.badlion.a.aAn;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.xa;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class Ic
extends Id {
    private zu<?> ake;
    protected zu<?> ZW;

    public Ic(BW bW2, aAn aAn2, xa xa2) {
        super(bW2, aAn2, xa2);
        this.a(new Kc[]{Kc.MOUSE_HOVER});
    }

    @Override
    public boolean d(int n2, int n3, boolean bl2) {
        boolean bl3 = this.H(n2, n3);
        if (this.ZW != null) {
            this.ZW.bj(!this.akf.isFavorite() && !bl3);
            this.ZW.nL();
        }
        if (this.ake != null) {
            this.ake.bj(!bl3);
            this.ake.nL();
        }
        return super.d(n2, n3, bl2);
    }

    @Override
    protected void Gf() {
        ((Id)this.bT("lite-skin-element-skin-container")).M(236.0f);
        zu[] zuArray = new zu[3];
        zu[] zuArray2 = new zu[3];
        this.ake = ((AJ)new AJ(gP.vG, gP.vG, true, this.akj).bj(true)).bT("lite-skin-element-cross-icon");
        zuArray2[0] = this.ake;
        zuArray2[1] = new Ah(this.akf.getName()).bT("lite-skin-element-title");
        this.ZW = ((AJ)((AJ)new AJ(gP.vy, gP.vx, this.akf.isFavorite(), this.aki).bj(true)).bT("lite-skin-element-favorite-icon")).bx(true);
        zuArray2[2] = this.ZW;
        zuArray[0] = ((zt)new zt().bT("lite-skin-element-title-container")).d(zuArray2);
        zuArray[1] = ((zt)new zt().bT("skin-element-skin-preview-container")).d(this.BO);
        this.akm = (zt)((zt)new zt().bT("skin-element-bottom-row")).d(new zu[]{((AO)new AO(LC.b("Use", new Object[0])).f(() -> {
            db.getInstance().fn().a(No.CLIENT_SKIN_MENU_USE_CLICKED, new Np().Qr());
            this.akk.onClick();
        })).bT("lite-skin-element-skin-btn")});
        zuArray[2] = this.akm;
        this.d(zuArray);
    }
}

