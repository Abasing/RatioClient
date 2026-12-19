/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.Es;
import net.badlion.a.Et;
import net.badlion.a.IH;
import net.badlion.a.JW;
import net.badlion.a.LC;
import net.badlion.a.aHj;
import net.badlion.a.db;
import net.badlion.a.wA;
import net.badlion.a.wB;
import net.badlion.a.wC;
import net.badlion.a.wF;
import net.badlion.a.wx;
import net.badlion.a.yX;
import net.badlion.a.zV;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class wz
extends wx {
    protected final Es<?> FJ;
    protected zu<?> Ro;

    public wz() {
        super("center-blcs-menu");
        this.xy();
        this.FJ = this.sN();
        this.FJ.a(aHj.SETTINGS);
        this.BI = this.FJ.sk();
        this.BI.B(new wA(this));
        this.sP();
        this.p(this.FJ);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.aL(true);
        this.a(new yX(zc.CENTER, 100L));
        this.bQ("settings-menu");
        this.a(1, new JW(LC.b("New Emote Settings", new Object[0]), LC.b("We added new options for emotes for you to use", new Object[0]), this.Ro));
    }

    public zu<?> d(wF wF2) {
        Object t2 = new IH("center-igm-filter-tab", wF2.getTexture(), wF2.getName()).s(new wC(this, wF2)).f(new wB(this, wF2));
        this.FJ.st().y((zu<?>)t2);
        if (wF2 == wF.EMOTES) {
            this.Ro = t2;
        }
        return t2;
    }

    protected Es<?> sN() {
        zu[] zuArray = new zu[1];
        this.Ew = ((zV)new zV().bT("center-blcs-menu-container-search")).n((Collection<zV.a>)this.c(this.Rk));
        zuArray[0] = ((zt)new zt().bT("center-blcs-menu-container")).y(this.Ew);
        return (Es)new Et(LC.b("Categories", new Object[0])).d(zuArray);
    }

    protected void sP() {
        for (wF wF2 : wF.settings()) {
            if (wF2 == wF.NONE) continue;
            this.d(wF2);
        }
    }

    @Override
    protected wF sO() {
        return wF.GENERAL;
    }
}

