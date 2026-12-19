/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AC;
import net.badlion.a.Ah;
import net.badlion.a.LC;
import net.badlion.a.Wr;
import net.badlion.a.Xv;
import net.badlion.a.db;
import net.badlion.a.gG;
import net.badlion.a.gP;
import net.badlion.a.gq;
import net.badlion.a.gz;
import net.badlion.a.lC;
import net.badlion.a.lE;
import net.badlion.a.lF;
import net.badlion.a.nc;
import net.badlion.a.yM;
import net.badlion.a.zQ;
import net.badlion.a.zq;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class lD
extends yM
implements lC {
    private final gz DP = new gz();
    private final zq DI;
    private final zt DJ;
    private boolean DQ = true;
    private boolean DR = false;
    private int DS;

    public lD() {
        zu[] zuArray = new zu[3];
        zuArray[0] = ((AC)new AC(gP.vA).bT("editing-anchor-button-btn")).f(() -> db.getInstance().fI().a(lF.class, true));
        zuArray[1] = ((AC)new AC(gP.wN).c("editing-anchor-button-btn", "editing-anchor-button-below")).f(() -> {
            this.DQ = false;
            this.close();
            db.getInstance().fI().k(nc.rb()).aY(true);
        });
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = new Ah(LC.b("Alignment", new Object[0])).bT("editing-align-text");
        this.DI = new zQ(null, null).a(new lE(this));
        zuArray2[1] = this.DI;
        this.DJ = (zt)((zt)((zt)new zt().bT("editing-align-anchor")).d(zuArray2)).bj(db.getInstance().fD().mV().mN().size() <= 0);
        zuArray[2] = this.DJ;
        Object t2 = ((zt)new zt().bT("lite-editing-full-screen-anchor")).y((zu<?>)((zt)new zt().bT("lite-editing-anchor")).d(zuArray));
        this.zy().be(true).bf(true);
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public gG.a B(int n2, int n3) {
        gG.a a2 = super.B(n2, n3);
        if (a2 == null && (a2 = this.DP.B(n2, n3)) == null) {
            a2 = db.getInstance().fD().mW().na();
        }
        return a2;
    }

    @Override
    public void tick() {
        super.tick();
        this.DS = this.DR ? ++this.DS : 0;
        int n2 = 0;
        int n3 = 0;
        if (db.jG.k(Xv.a.KEY_LEFT)) {
            n2 = -1;
        } else if (db.jG.k(Xv.a.KEY_RIGHT)) {
            n2 = 1;
        } else if (db.jG.k(Xv.a.KEY_UP)) {
            n3 = -1;
        } else if (db.jG.k(Xv.a.KEY_DOWN)) {
            n3 = 1;
        }
        if (n2 != 0 || n3 != 0) {
            if (this.DS > 10 || !this.DR) {
                for (gq gq2 : db.getInstance().fD().mV().mN()) {
                    db.getInstance().fD().mV().a(gq2.mz(), gq2.mz().getX() + (float)n2, gq2.mz().getY() + (float)n3);
                }
            }
            this.DR = true;
        } else {
            this.DR = false;
        }
    }

    @Override
    public zq qR() {
        return this.DI;
    }

    @Override
    public void af(boolean bl2) {
        if (this.DJ != null) {
            this.DJ.bj(bl2);
        }
    }

    @Override
    protected void open() {
        super.open();
        db.getInstance().fD().open();
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        if (this.DQ) {
            db.minecraft.k((Wr)null);
        }
        if (db.getInstance().fD().isOpen()) {
            db.getInstance().fD().close();
        }
    }

    @Override
    protected void qr() {
        super.qr();
        this.DP.render();
    }

    @Override
    public boolean e(int n2, int n3, boolean bl2) {
        boolean bl3 = super.e(n2, n3, bl2);
        this.DP.c(n2, n3, bl3);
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

    static /* synthetic */ zq a(lD lD2) {
        return lD2.DI;
    }
}

