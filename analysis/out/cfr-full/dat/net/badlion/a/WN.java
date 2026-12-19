/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.Ae;
import net.badlion.a.IH;
import net.badlion.a.II;
import net.badlion.a.LC;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.Wr;
import net.badlion.a.aNF;
import net.badlion.a.aza;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.hL;
import net.badlion.a.hm;
import net.badlion.a.qk;
import net.badlion.a.wO;
import net.badlion.a.xa;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.zu;

public class wN
extends wO {
    @Override
    protected Collection<zu<?>> xJ() {
        boolean bl2 = db.getInstance().fr().is1_16AndUp() && db.minecraft.Vt();
        zu[] zuArray = new zu[12];
        zuArray[0] = ((IH)new IH("side-settings-tab", gP.yv, LC.b("Achievements", new Object[0])).f(() -> {
            this.xK();
            db.jg.cO();
        })).c(Ae.a.BOTH);
        zuArray[1] = ((IH)new IH("side-settings-tab", gP.yt, LC.b("Statistics", new Object[0])).f(() -> {
            this.xK();
            db.jg.cN();
        })).c(Ae.a.BOTH);
        zuArray[2] = db.minecraft.Vt() ? ((IH)new IH("side-settings-tab", gP.yu, LC.b("Open to LAN", new Object[0])).f(() -> {
            if (!db.minecraft.Vt()) {
                db.getInstance().fI().a((yM)new qk(LC.b("LAN Server Unavailable", new Object[0]), LC.b("You must be in single player to open to LAN.", new Object[0]), LC.b("OK", new Object[0]), null, qk.a.CONFIRM, null), true);
                return;
            }
            if (db.minecraft.Vu()) {
                db.getInstance().fI().a((yM)new qk(LC.b("LAN Server", new Object[0]), LC.b("This world is already open to LAN.", new Object[0]), LC.b("OK", new Object[0]), null, qk.a.CONFIRM, null), true);
                return;
            }
            if (aNF.isAvailable() && !aNF.bHw().bHv()) {
                db.getInstance().fI().a((yM)new qk(LC.b("LAN Server", new Object[0]), LC.b("Can't open to LAN while world hosting is active!", new Object[0]), LC.b("OK", new Object[0]), null, qk.a.CONFIRM, null), true);
                return;
            }
            this.xK();
            db.jg.cP();
        })).c(Ae.a.BOTH) : null;
        zuArray[3] = ((IH)new IH("side-settings-tab", gP.ww, LC.b("Friends", new Object[0])).f(() -> db.jg.abB())).c(Ae.a.BOTH);
        zuArray[4] = ((IH)new IH("side-settings-tab", gP.yB, LC.b("Party Menu", new Object[0])).f(() -> db.jg.abC())).c(Ae.a.BOTH);
        zuArray[5] = ((IH)new IH("side-settings-tab", gP.yC, LC.b("BLC Messages", new Object[0])).f(() -> db.jg.abD())).c(Ae.a.BOTH).c(() -> db.jF.ML());
        zuArray[6] = bl2 ? ((IH)new IH("side-settings-tab", gP.wc, LC.b("Data Packs", new Object[0])).f(() -> db.jg.abE())).c(Ae.a.BOTH) : null;
        zuArray[7] = ((IH)new IH("side-settings-tab", gP.uM, xa.RK).f(() -> db.jg.abF())).c(Ae.a.BOTH);
        zuArray[8] = ((IH)new IH("side-settings-tab", gP.uN, LC.b("Sprays", new Object[0])).f(() -> db.jg.abG())).c(Ae.a.BOTH);
        zuArray[9] = new IH("side-settings-tab", gP.wf, "Voice").f(() -> {
            db.minecraft.k((Wr)null);
            if (aza.bnA().bng()) {
                this.close(false);
            }
        });
        zu zu2 = !aNF.isAvailable() ? null : (zuArray[10] = (zu)((IH)new IH("side-settings-tab", gP.vz, "Host World").f(aNF.bHw()::bHq)).y(new II(aNF.bHw().bHs(), new String[0])));
        zuArray[11] = !aNF.isAvailable() ? null : new IH("side-settings-tab", gP.vw, "Join Hosted World").f(aNF.bHw()::bHr);
        return Arrays.asList(zuArray);
    }

    @Override
    public void close(boolean bl2) {
        hL hL2;
        super.close(bl2);
        hm hm2 = db.getInstance().fI().r(hm.class);
        if (hm2 != null) {
            hm2.X(false);
        }
        if ((hL2 = db.getInstance().fI().r(hL.class)) != null) {
            hL2.X(false);
        }
    }

    public void xK() {
        this.close();
        db.getInstance().fI().o(yQ.Am());
    }

    @Override
    protected void open() {
        super.open();
        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Extra Settings").Qr());
    }
}

