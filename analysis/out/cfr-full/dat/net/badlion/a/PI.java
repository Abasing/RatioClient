/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.EI;
import net.badlion.a.EV;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.pj;
import net.badlion.a.pk;
import net.badlion.a.pl;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.mods.render.dh;

public class pi
extends qH {
    private final EI<?> JN;
    private final EI<?> JO;
    private final EI<?> Cw;

    public pi() {
        String string = "";
        String string2 = "";
        String string3 = "";
        dh.a a2 = db.getInstance().getActiveModProfile().getTeamSpeak().bgv();
        if (a2 != null) {
            string = a2.getAddress();
            string2 = a2.getPassword();
            string3 = a2.bgw();
        }
        zu[] zuArray = new zu[5];
        zuArray[0] = ((Ab)new Ab().bT("popup-menu-header")).d(new zu[]{new Ah(LC.b("Connect", new Object[0])).bT("popup-menu-header-title"), new AB("popup-menu").f(new pj(this))});
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = new Ah(LC.b("Server Nickname or Address:", new Object[0])).bT("popup-menu-vertical-label");
        this.JN = (EI)((EI)((zu)new EI().ck(string)).bT("popup-menu-input-field")).bT("popup-account-input-field");
        zuArray2[1] = this.JN;
        zuArray[1] = ((zt)((zt)new zt().bT("popup-menu-anchor")).bT("popup-account-anchor")).d(zuArray2);
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = new Ah(LC.b("Server password:", new Object[0])).bT("popup-menu-vertical-label");
        this.JO = (EI)((EI)((zu)new EI("", EV.aff).ck(string2)).bT("popup-menu-input-field")).bT("popup-account-input-field");
        zuArray3[1] = this.JO;
        zuArray[2] = ((zt)((zt)new zt().bT("popup-menu-anchor")).bT("popup-account-anchor")).d(zuArray3);
        zu[] zuArray4 = new zu[2];
        zuArray4[0] = new Ah(LC.b("Nickname:", new Object[0])).bT("popup-menu-vertical-label");
        this.Cw = (EI)((EI)((zu)new EI().ck(string3)).bT("popup-menu-input-field")).bT("popup-account-input-field");
        zuArray4[1] = this.Cw;
        zuArray[3] = ((zt)((zt)new zt().bT("popup-menu-anchor")).bT("popup-account-anchor")).d(zuArray4);
        zuArray[4] = ((Ab)new Ab().bT("popup-menu-footer")).d(new zu[]{((AO)new AO(LC.b("Cancel", new Object[0])).f(new pk(this))).bT("popup-menu-btn"), ((AO)new AO(LC.b("Connect", new Object[0])).f(new pl(this))).bT("popup-menu-btn popup-confirm")});
        Object t2 = ((Ab)new Ab().bT("popup-menu")).d(zuArray);
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    static /* synthetic */ EI a(pi pi2) {
        return pi2.JN;
    }

    static /* synthetic */ EI b(pi pi2) {
        return pi2.JO;
    }

    static /* synthetic */ EI c(pi pi2) {
        return pi2.Cw;
    }
}

