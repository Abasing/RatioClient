/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.Ew;
import net.badlion.a.IJ;
import net.badlion.a.Kg;
import net.badlion.a.aHj;
import net.badlion.a.db;
import net.badlion.a.lV;
import net.badlion.a.yX;
import net.badlion.a.zV;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class mg
extends lV {
    public mg() {
        super("sidebar-insider-menu");
        zu[] zuArray = new zu[1];
        this.Ew = ((zV)new zV().bT("sidebar-insider-menu-container-search")).n((Collection<zV.a>)this.qW());
        zuArray[0] = ((zt)new zt().bT("sidebar-insider-menu-container")).y(this.Ew);
        Ew ew2 = (Ew)new Ew().d(zuArray);
        ew2.a(aHj.PREMIUM);
        this.BI = ew2.sk();
        this.BI.a(new Kg());
        this.BI.B(string -> this.Ew.aK((String)string));
        this.p(ew2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.aL(true);
        this.a(new yX(zc.RIGHT, 100L));
    }

    @Override
    protected IJ.a qZ() {
        return IJ.a.LEFT;
    }
}

