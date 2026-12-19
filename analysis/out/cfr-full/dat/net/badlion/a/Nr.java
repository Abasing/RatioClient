/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.Iterator;
import net.badlion.a.Es;
import net.badlion.a.nh;
import net.badlion.a.wD;
import net.badlion.a.wF;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class nr
extends wD {
    public nr() {
        this.aT(false);
        this.DP.setEnabled(false);
    }

    @Override
    protected Es<?> sM() {
        return new nh();
    }

    @Override
    protected Es<?> sN() {
        String string = "center-blcs-menu-container";
        Es<?> es2 = this.sM();
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[1];
        this.Ew = ((zV)new zV().bT("lite-settings-center-blcs-menu-container-search")).n((Collection<zV.a>)this.c(this.Rk));
        zuArray2[0] = this.Ew;
        zuArray[0] = ((zt)new zt().bT(string)).d(zuArray2);
        return (Es)es2.d(zuArray);
    }

    @Override
    protected wF sO() {
        return wF.GENERAL;
    }

    public void rL() {
        if (!this.FJ.st().isRegistered()) {
            return;
        }
        Iterator<zu<?>> iterator = this.FJ.st().getChildren().iterator();
        while (iterator.hasNext()) {
            zu<?> zu2 = iterator.next();
            zu2.rE();
            iterator.remove();
        }
    }

    @Override
    protected void sP() {
        this.rL();
        ((nh)this.FJ).a(this);
        ((nh)this.FJ).am(false);
        if (this.FJ.st().isRegistered()) {
            this.FJ.st().Bl();
        }
    }
}

