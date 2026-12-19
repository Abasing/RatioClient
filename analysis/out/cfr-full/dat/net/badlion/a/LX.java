/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.Et;
import net.badlion.a.aHj;
import net.badlion.a.db;
import net.badlion.a.lV;
import net.badlion.a.yX;
import net.badlion.a.zV;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class lX
extends lV {
    public lX() {
        super("center-insider-menu");
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[1];
        this.Ew = ((zV)new zV().bT("center-insider-menu-container-search")).n((Collection<zV.a>)this.qW());
        zuArray2[0] = this.Ew;
        zuArray[0] = ((zt)new zt().bT("center-insider-menu-container")).d(zuArray2);
        Et et2 = (Et)new Et(null).d(zuArray);
        et2.a(aHj.PREMIUM);
        this.BI = et2.sk();
        this.BI.B(string -> this.Ew.aK((String)string));
        this.p(et2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.aL(true);
        this.a(new yX(zc.CENTER, 100L));
    }
}

