/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.EI;
import net.badlion.a.IR;
import net.badlion.a.IS;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.xC;
import net.badlion.a.xD;
import net.badlion.a.xE;
import net.badlion.a.xF;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;

public class xB
extends qH {
    private final EI<?> Bp;
    private final cx<Boolean> Ln;

    public xB(IR iR2, cx<Boolean> cx2) {
        this.Ln = cx2;
        IS iS2 = db.getInstance().fI().zX();
        zu[] zuArray = new zu[3];
        zuArray[0] = ((Ab)new Ab().bT("popup-menu-header")).d(new zu[]{new Ah(LC.b("Edit {0}", iR2.getName())).bT("popup-menu-header-title"), new AB("popup-menu").f(new xC(this))});
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = new Ah(LC.b("New Name:", new Object[0])).bT("popup-menu-vertical-label");
        this.Bp = ((EI)((EI)new EI(new xD(this)).bT("popup-menu-input-field")).bk(30)).ch(true);
        zuArray2[1] = this.Bp;
        zuArray[1] = ((zt)new zt().bT("popup-menu-anchor")).d(zuArray2);
        zuArray[2] = ((Ab)new Ab().bT("popup-menu-footer")).d(new zu[]{((AO)new AO(LC.b("Cancel", new Object[0])).f(new xE(this))).bT("popup-menu-btn"), ((AO)new AO(LC.b("Update", new Object[0])).f(new xF(this, iS2, iR2))).bT("popup-menu-btn tab-active")});
        Object t2 = ((Ab)new Ab().bT("popup-menu")).d(zuArray);
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    static /* synthetic */ cx a(xB xB2) {
        return xB2.Ln;
    }

    static /* synthetic */ EI b(xB xB2) {
        return xB2.Bp;
    }
}

