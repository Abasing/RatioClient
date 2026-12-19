/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.AB;
import net.badlion.a.AI;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.LC;
import net.badlion.a.UE;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.kW;
import net.badlion.a.ln;
import net.badlion.a.lo;
import net.badlion.a.lp;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class lm
extends qH {
    public lm(kW kW2) {
        super(false);
        List<UE> list = db.minecraft.VM().Wn();
        zu[] zuArray = new zu[3];
        zuArray[0] = ((Ab)new Ab().bT("popup-menu-header")).d(new zu[]{new Ah(LC.b("Select Data Pack", new Object[0])).bT("popup-menu-header-title"), new AB("popup-menu").f(new ln(this, kW2))});
        zt zt2 = (zt)new zt().bT("popup-menu-anchor data-pack-menu-select-popup");
        zuArray[1] = zt2;
        zuArray[2] = ((Ab)new Ab().bT("popup-menu-footer")).d(new zu[]{((AO)new AO(LC.b("Close", new Object[0])).bT("popup-menu-btn")).f(new lo(this, kW2))});
        Object t2 = ((Ab)new Ab().bT("popup-menu")).d(zuArray);
        for (int i2 = 1; i2 < list.size(); ++i2) {
            UE uE2 = list.get(i2);
            zt2.y((zu<?>)new AI("data-pack-menu-select-popup", gP.zd, uE2.Wt().ajo()).f(new lp(this, kW2, uE2)));
        }
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

