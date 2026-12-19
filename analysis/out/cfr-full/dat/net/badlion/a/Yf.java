/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AC;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Ak;
import net.badlion.a.Gv;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.JW;
import net.badlion.a.LC;
import net.badlion.a.dE;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.yZ;
import net.badlion.a.yc;
import net.badlion.a.yg;
import net.badlion.a.yh;
import net.badlion.a.yi;
import net.badlion.a.yj;
import net.badlion.a.za;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class yf
extends yc {
    public static volatile boolean SO = false;
    public static volatile int SP = 0;
    private static boolean SQ = false;
    private AC<?> SR;
    private II ST;

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void open() {
        super.open();
    }

    @Override
    protected zu<?> yq() {
        this.SM = ((Ah)new Ah(LC.b("Badlion Client {0}", db.minecraft.getVersionName())).bT("amm-client-version")).c(new yZ(300L, 100L));
        return this.SM;
    }

    @Override
    protected zu<?> yp() {
        this.SM = super.yp();
        return this.SM;
    }

    @Override
    protected zt ys() {
        AC aC2;
        zt zt2 = (zt)new zt().bT("full-screen-topleft-anchor");
        zu[] zuArray = new zu[2];
        this.SL = (II)new II(LC.b("Advanced Settings", new Object[0]), new String[0]).a(IJ.a.LEFT);
        this.SK = (AC)((zu)((AC)((AC)((AC)new AC("lite-top-left-icon", gP.vA).c(new yZ(300L, 100L))).c(new za(-100.0f, 0.0f, 500L))).f(new yg(this))).b(Ae.a.BOTH)).y(this.SL);
        zuArray[0] = this.SK;
        if (this.yW()) {
            this.ST = (II)new II(LC.b("Share your BLC Lite access codes", new Object[0]), new String[0]).a(IJ.a.LEFT);
            aC2 = (AC)((zu)((AC)((AC)((AC)new AC("lite-top-left-icon", gP.vz).c(new yZ(300L, 100L))).c(new za(-100.0f, 0.0f, 500L))).f(new yh(this))).b(Ae.a.BOTH)).y(this.ST);
        } else {
            aC2 = null;
        }
        this.SR = aC2;
        zuArray[1] = aC2;
        return (zt)zt2.d(zuArray);
    }

    @Override
    protected zt yr() {
        return (zt)((zt)new zt().bT("full-screen-right-anchor")).d(new zu[]{((Ak)((Ak)new Ak("lite", db.minecraft.lT()).bT("lite-amm-alt")).c(new yZ(300L, 100L))).c(new za(100.0f, 0.0f, 500L))});
    }

    @Override
    protected zt yt() {
        return this.bB("lite-");
    }

    @Override
    protected Gv<?> yu() {
        return (Gv)((Gv)new Gv(40.0f).bT("lite-amm-image-ad")).aH(2);
    }

    @Override
    protected zu<?> yv() {
        return ((zt)new zt().bT("lite-amm-logo-text-container")).d(new zu[]{((Ah)((Ah)new Ah("BADLION CLIENT").bT("lite-amm-logo-text")).c(new yZ(300L, 100L))).c(new za(0.0f, -100.0f, 500L)), ((Ah)((Ah)new Ah(LC.b("The most complete all-in-one mod library for Minecraft", new Object[0])).bT("lite-amm-logo-text-sub")).c(new yZ(300L, 100L))).c(new za(0.0f, -100.0f, 500L))});
    }

    @Override
    protected void yw() {
        this.close();
        db.getInstance().fI().k(yQ.Al());
    }

    @Override
    protected void yx() {
        this.bQ("lite-title-menu");
        if (this.yV()) {
            this.a(1, new JW(LC.b("Switch back to original BLC", new Object[0]), LC.b("You can switch back to the original Badlion Client using the button at the bottom of this menu", new Object[0]), this.SK));
        }
        if (this.yW()) {
            this.a(2, new JW(LC.b("Share your BLC Lite access codes!", new Object[0]), LC.b("As an insider you can share access to BLC Lite with {0} other player(s)!", this.yY() ? 2 : 1), this.SR));
        }
    }

    @Override
    public void X(boolean bl2) {
        if (this.yW()) {
            this.SR.f(bl2, true);
        }
        if (!bl2 && this.yW()) {
            this.ST.cD(true);
        }
        super.X(bl2);
    }

    private void yT() {
        if (!db.getInstance().fI().p(yQ.Al())) {
            dE dE2 = db.getInstance().fu();
            if (!SQ && dE2.ha() == 4) {
                this.yU();
                SQ = true;
            }
        }
    }

    private void yU() {
        db.getInstance().fI().a((yM)new qk(LC.b("Feedback Survey", new Object[0]), LC.b("Thank you so much for using BLC Lite!\n\nWe are gathering feedback to improve BLC Lite and would love to hear from you! Let us know what you think and what you believe should be changed!", new Object[0]), LC.b("Enter", new Object[0]), LC.b("No Thanks", new Object[0]), new yi(this)).ar(false), true);
    }

    private boolean yV() {
        return false;
    }

    private boolean yW() {
        return false;
    }

    private void yX() {
        if (SO) {
            db.getInstance().fI().f(new qk(LC.b("BLC Lite Access Codes", new Object[0]), LC.b("You still have {0} unclaimed access codes available to share! Enter the website to view them.", SP), LC.b("Enter", new Object[0]), LC.b("Cancel", new Object[0]), new yj(this)));
            SO = false;
        }
    }

    private boolean yY() {
        return db.getInstance().getWrapper().getPermissions().contains("insider");
    }
}

