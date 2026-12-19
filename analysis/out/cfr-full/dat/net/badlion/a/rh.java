/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.CX;
import net.badlion.a.Ew;
import net.badlion.a.Kg;
import net.badlion.a.aHj;
import net.badlion.a.db;
import net.badlion.a.qW;
import net.badlion.a.yX;
import net.badlion.a.zV;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class rh
extends qW {
    private final zV BX;

    public rh() {
        super("profile-side-menu");
        Ew ew2 = new Ew();
        zu[] zuArray = new zu[1];
        this.BX = ((zV)new zV().bT("profile-side-menu-scrollable")).n(this.bo("profile-side-menu-profile"));
        zuArray[0] = this.BX;
        ew2.d(zuArray);
        ew2.a(aHj.PROFILES);
        ew2.sk().B(this.BX::aK);
        ew2.sk().a(new Kg());
        ew2.d(new zu[]{new CX().bT("profile-menu-divider")});
        ew2.d(new zu[]{((zt)new zt().bT("profile-side-menu-main-container")).l(this.au(true))});
        this.p(ew2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.aL(true);
        this.a(new yX(zc.RIGHT, 100L));
    }

    @Override
    public void sF() {
        super.sF();
        this.BX.BN();
        this.BX.n(this.bo("profile-side-menu-profile"));
        this.BX.Bl();
    }
}

