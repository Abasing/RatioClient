/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adp
 *  adp$a
 *  adr
 *  ads
 *  ady
 *  afi
 *  alz
 *  amv
 *  arm
 *  cj
 *  oj
 *  org.apache.logging.log4j.LogManager
 */
package net.badlion.a;

import net.badlion.a.UT;
import net.badlion.a.XH;
import net.badlion.a.Xk;
import net.badlion.a.aOy;
import net.badlion.a.aQE;
import net.badlion.a.awF;
import net.badlion.a.awP;
import net.badlion.a.awQ;
import net.badlion.a.cf;
import net.badlion.a.df;
import org.apache.logging.log4j.LogManager;

public class ce
extends bdb
implements awP {
    private static final adp gN = new adp(0L, adp.a.c, false, false, adr.c);
    private awF gO;
    private final XH gP = new XH();
    private boolean gQ = false;
    private awQ gR = awQ.ALL;
    private int gS = 0;

    public ce(awF awF2) {
        super(null, gN, 0, oj.a, ave.A().A);
        this.gO = awF2;
        for (UT uT2 : awF2.bkN()) {
            this.a(uT2);
        }
    }

    private static XH eg() {
        return df.gf().kZ;
    }

    @Override
    public alz p(cj cj2) {
        if (!this.gR.shouldUseLayer(this, cj2.o())) {
            return afi.a.Q();
        }
        XH xH2 = ce.eg();
        xH2.Q(cj2.n(), cj2.o(), cj2.p());
        return ((aQE)this.gO.k(xH2)).bJL();
    }

    @Override
    public boolean a(cj cj2, alz alz2, int n2) {
        XH xH2 = ce.eg();
        xH2.Q(cj2.n(), cj2.o(), cj2.p());
        return this.gO.a((Xk)xH2, new aQE(alz2));
    }

    @Override
    public akw s(cj cj2) {
        if (!this.gR.shouldUseLayer(this, cj2.o())) {
            return null;
        }
        XH xH2 = ce.eg();
        xH2.Q(cj2.n(), cj2.o(), cj2.p());
        UT uT2 = this.gO.l(xH2);
        if (uT2 == null) {
            return null;
        }
        return ((aOy)uT2).bJg();
    }

    @Override
    public void a(cj cj2, akw akw2) {
        XH xH2 = ce.eg();
        xH2.Q(cj2.n(), cj2.o(), cj2.p());
        this.gO.a((Xk)xH2, new aOy(akw2));
    }

    @Override
    public void t(cj cj2) {
        XH xH2 = ce.eg();
        xH2.Q(cj2.n(), cj2.o(), cj2.p());
        this.gO.J(xH2);
    }

    @Override
    public int getLightFromNeighborsFor(ads ads2, int n2, int n3, int n4) {
        return 15;
    }

    @Override
    public int a(ads ads2, cj cj2) {
        return 15;
    }

    @Override
    public float o(cj cj2) {
        return 1.0f;
    }

    @Override
    public boolean d(cj cj2, boolean bl2) {
        return this.p(cj2).c().u();
    }

    @Override
    public void B() {
    }

    @Override
    protected void C() {
    }

    @Override
    public void B(cj cj2) {
    }

    @Override
    protected int q() {
        return 0;
    }

    @Override
    public boolean d(cj cj2) {
        alz alz2 = this.p(cj2);
        return alz2.c().t() == arm.a;
    }

    @Override
    public ady b(cj cj2) {
        return ady.K;
    }

    @Override
    public int U() {
        return this.gO.getHeight();
    }

    @Override
    protected amv k() {
        this.v = new cf(this);
        return this.v;
    }

    @Override
    public pk a(int n2) {
        return null;
    }

    @Override
    public void a(awF awF2) {
        this.gO = awF2;
    }

    @Override
    public awF eh() {
        return this.gO;
    }

    @Override
    public boolean ei() {
        return this.gQ;
    }

    @Override
    public awQ ej() {
        return this.gR;
    }

    @Override
    public void a(awQ awQ2) {
        this.gR = awQ2;
    }

    @Override
    public void a(UT uT2) {
        akw akw2 = ((aOy)uT2).bJg();
        akw2.a(this);
        akw2.w();
        try {
            akw2.y();
            akw2.D();
        }
        catch (Exception exception) {
            LogManager.getLogger().warn("TileEntity validation for " + akw2.getClass() + " failed!", (Throwable)exception);
        }
    }

    @Override
    public boolean ek() {
        this.gQ = !this.gQ;
        return this.gQ;
    }

    @Override
    public int el() {
        return this.gS;
    }

    @Override
    public void H(int n2) {
        this.gS = n2;
    }

    @Override
    public XH em() {
        return this.gP;
    }

    public boolean I(cj cj2) {
        int n2 = cj2.n();
        int n3 = cj2.o();
        int n4 = cj2.p();
        return n2 >= 0 && n3 >= 0 && n4 >= 0 && n2 < this.eh().getWidth() && n3 < this.U() && n4 < this.eh().getLength();
    }
}

