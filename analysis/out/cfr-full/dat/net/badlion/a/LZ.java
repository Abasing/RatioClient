/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.EA;
import net.badlion.a.Es;
import net.badlion.a.aHj;
import net.badlion.a.db;
import net.badlion.a.gG;
import net.badlion.a.gz;
import net.badlion.a.lV;
import net.badlion.a.oR;
import net.badlion.a.yX;
import net.badlion.a.zV;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class lZ
extends lV {
    private final gz DP = new gz();

    public lZ() {
        super("center-insider-menu");
        Es<?> es2 = this.rf();
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[1];
        this.Ew = ((zV)new zV().bT("center-insider-menu-container-search")).n((Collection<zV.a>)this.qW());
        zuArray2[0] = this.Ew;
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
        this.BI.B(string -> this.Ew.aK((String)string));
        this.p(es2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.zy().bg(false);
        this.zy().bf(true);
        this.aT(this.ri());
        this.aL(true);
        this.a(new yX(zc.CENTER, 100L));
    }

    @Override
    protected void qr() {
        super.qr();
        this.DP.render();
    }

    @Override
    public boolean e(int n2, int n3, boolean bl2) {
        boolean bl3 = super.e(n2, n3, bl2);
        this.DP.c(n2, n3, bl3 || this.H(n2, n3));
        return bl3;
    }

    @Override
    public boolean p(int n2, int n3, int n4) {
        boolean bl2 = super.p(n2, n3, n4);
        if (!bl2 && !this.H(n2, n3)) {
            this.DP.z(n2, n3);
        }
        return bl2;
    }

    @Override
    public gG.a B(int n2, int n3) {
        gG.a a2 = super.B(n2, n3);
        if (a2 == null) {
            a2 = this.DP.B(n2, n3);
        }
        return a2;
    }

    protected Es<?> rf() {
        return new EA();
    }

    protected boolean ri() {
        return true;
    }
}

