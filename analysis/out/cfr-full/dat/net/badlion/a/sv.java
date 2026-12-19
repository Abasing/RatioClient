/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ac;
import net.badlion.a.Ah;
import net.badlion.a.Ar;
import net.badlion.a.Ho;
import net.badlion.a.Hy;
import net.badlion.a.LC;
import net.badlion.a.Wr;
import net.badlion.a.agB;
import net.badlion.a.db;
import net.badlion.a.qk;
import net.badlion.a.sw;
import net.badlion.a.sx;
import net.badlion.a.sy;
import net.badlion.a.sz;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class sv
extends yM {
    public static boolean No;
    private final agB Np;
    private final Hy<?> Nq;
    private final Ah<?> Nr;
    private final Ah<?> Ns;
    private final Ah<?> Nt;
    private final Ho Nu;
    private boolean Nv;

    public sv() {
        this.aI(false);
        this.Np = db.getInstance().getWrapper().getActiveModProfile().getReplay().azn();
        int n2 = this.Np.azo().aBW();
        int n3 = this.Np.azo().aBX();
        No = true;
        zu[] zuArray = new zu[2];
        zuArray[0] = new Ac().BV();
        zu[] zuArray2 = new zu[2];
        zu[] zuArray3 = new zu[4];
        this.Nu = (Ho)((Ho)new Ho(this.Np).aH(1)).bT("replay-render-menu-preview");
        zuArray3[0] = this.Nu;
        zuArray3[1] = ((zt)new zt().bT("replay-render-menu-preview-top")).d(new zu[]{new Ar(new sw(this), true).bT("replay-render-menu-checkbox"), new Ah(LC.b("Show Preview (Performance might suffer)", new Object[0])).bT("replay-render-menu-text")});
        zu[] zuArray4 = new zu[2];
        this.Ns = (Ah)new Ah(LC.b("Render Time: {0} seconds", this.formatTime(this.Np.aAk()))).bT("replay-render-menu-text");
        zuArray4[0] = this.Ns;
        this.Nt = (Ah)new Ah(LC.b("Time Left: {0} seconds", this.formatTime(this.Np.aAl()))).bT("replay-render-menu-text");
        zuArray4[1] = this.Nt;
        zuArray3[2] = ((zt)new zt().bT("replay-render-menu-preview-middle")).d(zuArray4);
        zu[] zuArray5 = new zu[1];
        this.Nr = (Ah)new Ah(LC.b("Frames Rendered: {0}/{1}", this.Np.frames, this.Np.aAj())).bT("replay-render-menu-text-inverted");
        zuArray5[0] = this.Nr;
        this.Nq = (Hy)((Hy)new Hy().bT("replay-render-menu-preview-bar")).cv(true).d(zuArray5);
        zuArray3[3] = this.Nq;
        zuArray2[0] = ((zt)new zt().bT("replay-render-menu-wrapper-container")).d(zuArray3);
        zuArray2[1] = ((Ab)new Ab().bT("replay-render-menu-preview-bottom")).d(new zu[]{((AO)new AO(LC.b("Cancel Rendering", new Object[0])).f(new sx(this))).bT("replay-render-menu-button"), ((AO)new AO(LC.b("Pause Rendering", new Object[0])).f(new sy(this))).bT("replay-render-menu-button")});
        zuArray[1] = ((zt)new zt().bT("replay-render-menu-main-container")).d(zuArray2);
        Ab ab2 = (Ab)((Ab)new Ab().bT("replay-render-menu-container")).d(zuArray);
        this.Np.azo().fb(this.Nu.isShowing());
        this.p(ab2);
        this.init();
        this.I(n2, n3);
    }

    @Override
    public void render() {
        super.render();
        if (this.isClosed()) {
            return;
        }
        if (this.Np.running) {
            this.Nt.ca(LC.b("Render Time: {0}", this.formatTime(this.Np.aAk())));
            this.Ns.ca(LC.b("Time Left: {0}", this.formatTime(this.Np.aAl())));
            this.Nq.aK((float)this.Np.frames / (float)this.Np.aAj());
            this.Nr.ca(LC.b("Frames Rendered: {0}/{1}", this.Np.frames, this.Np.aAj()));
        } else if (!this.Nv) {
            this.Nv = true;
            String string = this.Np.error == 1 ? LC.b("Video recording was stopped due to window resize. Whatever was recorded is saved.", new Object[0]) : LC.b("Your video was successfully rendered. How would you like to proceed?", new Object[0]);
            qk qk2 = new qk(LC.b("Rendering Complete", new Object[0]), string, LC.b("Open Video Folder", new Object[0]), LC.b("Cancel", new Object[0]), new sz(this));
            yM yM2 = db.getInstance().fI().f(qk2);
            if (yM2 != null) {
                yM2.focus();
            }
        }
    }

    @Override
    public void close(boolean bl2) {
        this.Np.stop();
        super.close(bl2);
        No = false;
        db.minecraft.k((Wr)null);
    }

    private String formatTime(long l2) {
        if (l2 >= Integer.MAX_VALUE) {
            return "...";
        }
        long l3 = l2 / 1000L;
        long l4 = 0L;
        long l5 = 0L;
        if (l3 > 60L) {
            l4 = l3 / 60L;
            l3 %= 60L;
        }
        if (l4 > 60L) {
            l5 = l4 / 60L;
            l4 %= 60L;
        }
        String string = LC.b("{0} seconds", l3);
        if (l4 > 0L) {
            string = LC.b("{0} minutes", l4) + ", " + string;
        }
        if (l5 > 0L) {
            string = LC.b("{0} hours", l5) + ", " + string;
        }
        return string;
    }

    static /* synthetic */ Ho a(sv sv2) {
        return sv2.Nu;
    }

    static /* synthetic */ agB b(sv sv2) {
        return sv2.Np;
    }

    static /* synthetic */ boolean a(sv sv2, boolean bl2) {
        sv2.Nv = bl2;
        return sv2.Nv;
    }
}

