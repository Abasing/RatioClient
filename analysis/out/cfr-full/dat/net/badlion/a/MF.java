/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ab;
import net.badlion.a.EN;
import net.badlion.a.Et;
import net.badlion.a.aHj;
import net.badlion.a.db;
import net.badlion.a.lW;
import net.badlion.a.yX;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class mf
extends lW {
    private final EN<?> BI;
    private final Ab<?> EH;

    public mf() {
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[1];
        this.EH = this.rd();
        zuArray2[0] = this.EH;
        zuArray[0] = ((zt)new zt().bT("center-insider-menu-container")).d(zuArray2);
        Et et2 = (Et)new Et(null).d(zuArray);
        et2.a(aHj.PREMIUM);
        this.BI = et2.sk();
        this.BI.B(string -> {});
        this.p(et2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.aM(true);
        this.aL(true);
        this.a(new yX(zc.CENTER, 100L));
    }
}

