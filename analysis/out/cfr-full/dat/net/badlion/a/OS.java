/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.Ac;
import net.badlion.a.CY;
import net.badlion.a.Da;
import net.badlion.a.LC;
import net.badlion.a.afK;
import net.badlion.a.db;
import net.badlion.a.or;
import net.badlion.a.ot;
import net.badlion.a.ou;
import net.badlion.a.ov;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class os
extends yM {
    private final CY HS;

    public os() {
        this.aM(true);
        zu[] zuArray = new zu[2];
        zuArray[0] = new Ac(LC.b("Quickplay", new Object[0]));
        this.HS = ((CY)new CY().bT("quickplay-games")).c(new ot(this)).o(this.tr());
        zuArray[1] = this.HS;
        zt zt2 = (zt)((zt)new zt().bT("quickplay-anchor")).d(zuArray);
        this.p(zt2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private Collection<Da> tr() {
        ArrayList<Da> arrayList = new ArrayList<Da>();
        for (afK afK2 : db.getInstance().getActiveModProfile().getQuickPlay().axM()) {
            or or2 = (or)new or(afK2).f(new ou(this, afK2));
            arrayList.add(new Da(or2));
        }
        Da da2 = new Da((zu<?>)new or().f(new ov(this))).bT(false).bW(true);
        arrayList.add(da2);
        return arrayList;
    }

    static /* synthetic */ CY a(os os2) {
        return os2.HS;
    }
}

