/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.EI;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.uA;
import net.badlion.a.uT;
import net.badlion.a.ux;
import net.badlion.a.uy;
import net.badlion.a.uz;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class uw
extends qH {
    private final String Pn;
    private final uT Po;
    private final EI<?> Bp;

    public uw(uT uT2, String string) {
        this.Pn = string;
        this.Po = uT2;
        zu[] zuArray = new zu[3];
        zuArray[0] = ((Ab)new Ab().bT("popup-menu-header")).d(new zu[]{new Ah(this.Pn).bT("popup-menu-header-title"), new AB("popup-menu").f(new ux(this))});
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = new Ah(LC.b("Profile Name:", new Object[0])).bT("popup-menu-label");
        this.Bp = (EI)new EI(LC.b("Name", new Object[0]), this.Pn).bT("popup-menu-input-field");
        zuArray2[1] = this.Bp;
        zuArray[1] = ((zt)new zt().bT("popup-menu-anchor")).d(zuArray2);
        zuArray[2] = ((Ab)new Ab().bT("popup-menu-footer")).d(new zu[]{((AO)new AO(LC.translate("Delete", new Object[0])).f(new uy(this))).c("popup-menu-btn", "popup-delete"), ((AO)new AO(LC.b("Close", new Object[0])).f(new uz(this))).bT("popup-menu-btn"), ((AO)new AO(LC.b("Update", new Object[0])).f(new uA(this))).c("popup-menu-btn", "popup-confirm")});
        Object t2 = ((Ab)new Ab().bT("popup-menu")).d(zuArray);
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    static /* synthetic */ String a(uw uw2) {
        return uw2.Pn;
    }

    static /* synthetic */ uT b(uw uw2) {
        return uw2.Po;
    }

    static /* synthetic */ EI c(uw uw2) {
        return uw2.Bp;
    }
}

