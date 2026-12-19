/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ab;
import net.badlion.a.EA;
import net.badlion.a.EN;
import net.badlion.a.Es;
import net.badlion.a.aHj;
import net.badlion.a.db;
import net.badlion.a.lW;
import net.badlion.a.oR;
import net.badlion.a.yX;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class ma
extends lW {
    private final EN<?> BI;
    private final Ab<?> EH;

    public ma() {
        Es<?> es2 = this.rf();
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[1];
        this.EH = this.rd();
        zuArray2[0] = this.EH;
        zt zt2 = (zt)((zt)new zt().bT("lite-center-insider-menu-container")).d(zuArray2);
        zuArray[0] = zt2;
        es2.d(zuArray);
        if (es2 instanceof oR || db.eX()) {
            zt2.bT("skyblock-lite-center-insider-menu-container");
        }
        es2.a(aHj.PREMIUM);
        if (es2 instanceof EA) {
            EA eA2 = (EA)es2;
            eA2.DJ();
            eA2.ss();
        }
        this.BI = es2.sk();
        this.BI.B(string -> {});
        this.p(es2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.zy().bg(false);
        this.zy().bf(true);
        this.aT(this.ri());
        this.aM(true);
        this.aL(true);
        this.a(new yX(zc.CENTER, 100L));
    }

    protected boolean ri() {
        return true;
    }
}

