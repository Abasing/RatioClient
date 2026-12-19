/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Dz;
import net.badlion.a.EI;
import net.badlion.a.IR;
import net.badlion.a.IS;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.xA;
import net.badlion.a.xx;
import net.badlion.a.xy;
import net.badlion.a.xz;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;

public class xw
extends qH {
    private final EI<?> Bp;
    private final Dz<String> Iq;
    private final cx<Boolean> Ln;

    public xw(cx<Boolean> cx2) {
        this.Ln = cx2;
        IS iS2 = db.getInstance().fI().zX();
        ArrayList<String> arrayList = new ArrayList<String>();
        for (IR iR2 : iS2.HY()) {
            arrayList.add(iR2.getName());
        }
        arrayList.remove(iS2.HX().getName());
        arrayList.add(0, iS2.HX().getName());
        zu[] zuArray = new zu[4];
        zuArray[0] = ((Ab)new Ab().bT("popup-menu-header")).d(new zu[]{new Ah(LC.b("Create New Menu Style", new Object[0])).bT("popup-menu-header-title"), new AB("popup-menu").f(new xx(this))});
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = new Ah(LC.b("Style Name:", new Object[0])).bT("popup-menu-vertical-label");
        this.Bp = ((EI)((EI)new EI(new xy(this)).bT("popup-menu-input-field")).bk(30)).ch(true);
        zuArray2[1] = this.Bp;
        zuArray[1] = ((zt)new zt().bT("popup-menu-anchor")).d(zuArray2);
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = new Ah(LC.b("Style Base:", new Object[0])).bT("popup-menu-vertical-label");
        this.Iq = (Dz)new Dz<String>((String)arrayList.get(0), (T[])arrayList.toArray(new String[0])).bT("create-theme-dropdown");
        zuArray3[1] = this.Iq;
        zuArray[2] = ((zt)new zt().bT("popup-menu-anchor")).d(zuArray3);
        zuArray[3] = ((Ab)new Ab().bT("popup-menu-footer")).d(new zu[]{((AO)new AO(LC.b("Cancel", new Object[0])).f(new xz(this))).bT("popup-menu-btn"), ((AO)new AO(LC.b("Create", new Object[0])).f(new xA(this, iS2))).bT("popup-menu-btn tab-active")});
        Iterator<IR> iterator = ((Ab)new Ab().bT("popup-menu")).d(zuArray);
        this.p((zu<?>)((Object)iterator));
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    static /* synthetic */ cx a(xw xw2) {
        return xw2.Ln;
    }

    static /* synthetic */ EI b(xw xw2) {
        return xw2.Bp;
    }

    static /* synthetic */ Dz c(xw xw2) {
        return xw2.Iq;
    }
}

