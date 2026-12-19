/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AC;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.LC;
import net.badlion.a.Wr;
import net.badlion.a.Xv;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.a.gG;
import net.badlion.a.gP;
import net.badlion.a.gq;
import net.badlion.a.lA;
import net.badlion.a.lC;
import net.badlion.a.lt;
import net.badlion.a.lu;
import net.badlion.a.lv;
import net.badlion.a.lw;
import net.badlion.a.lx;
import net.badlion.a.lz;
import net.badlion.a.yM;
import net.badlion.a.zq;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class ls
extends yM
implements lC {
    private final II DG;
    private final II DH;
    private final zq DI;
    private final zt DJ;
    private final zu<?> DK;
    private final zu<?> DL;
    private final zu<?> DM;
    private boolean sz;
    private final dF betterframesConfig = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();

    public ls() {
        this.DM = ((Ab)new Ab().bT("editing-tutorial")).d(new zu[]{new Ah(LC.b("Gui Editing Explained", new Object[0])).bT("editing-tutorial-title"), new Ah(LC.b("Mouse 1 - Hold | drag mod(s) or select multiple mods", new Object[0])).bT("editing-tutorial-info"), new Ah(LC.b("Mouse 1 - Click | select mod", new Object[0])).bT("editing-tutorial-info"), new Ah(LC.b("CTRL + Mouse 1 - Click | select multiple mods", new Object[0])).bT("editing-tutorial-info"), new Ah(LC.b("Arrow keys to move selected mod(s) with precision", new Object[0])).bT("editing-tutorial-info"), new Ah(LC.b("Select multiple mods to lock them together", new Object[0])).bT("editing-tutorial-info"), new Ah(LC.b("Click anywhere to close", new Object[0])).bT("editing-tutorial-info-bottom")});
        zu[] zuArray = new zu[2];
        this.DK = new zt().bT("editing-anchor-popup");
        zuArray[0] = this.DK;
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = ((AC)new AC(gP.vA).bT("editing-anchor-button-btn")).f(new lu(this));
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = new Ah(LC.b("Alignment", new Object[0])).bT("editing-align-text");
        this.DI = new zq(null, null).a(new lt(this));
        zuArray3[1] = this.DI;
        this.DJ = (zt)((zt)((zt)new zt().bT("editing-align-anchor")).d(zuArray3)).bj(db.getInstance().fD().mV().mN().size() <= 0);
        zuArray2[1] = this.DJ;
        zuArray[1] = ((zt)new zt().bT("editing-anchor-button")).d(zuArray2);
        Object t2 = ((zt)new zt().bT("editing-full-screen-anchor")).y((zu<?>)((zt)new zt().bT("editing-anchor")).d(zuArray));
        zu[] zuArray4 = new zu[5];
        this.DG = (II)new II(this.betterframesConfig.getSnapFitting().isTrue() ? LC.b("Disable mod snapping", new Object[0]) : LC.b("Enable mod snapping", new Object[0]), new String[0]).a(IJ.a.RIGHT);
        zuArray4[0] = ((AC)new AC("editing-anchor-popup-button", gP.wP).f(new lv(this))).y(this.DG);
        this.DH = (II)new II(this.betterframesConfig.getEditAlignment().isTrue() ? LC.b("Hide alignment editor", new Object[0]) : LC.b("Show alignment editor", new Object[0]), new String[0]).a(IJ.a.RIGHT);
        zuArray4[1] = ((AC)new AC("editing-anchor-popup-button", gP.wO).f(new lw(this))).y(this.DH);
        zuArray4[2] = ((AC)new AC("editing-anchor-popup-button", gP.vF).f(new lx(this))).y((zu<?>)new II(LC.b("Reset Defaults", new Object[0]), new String[0]).a(IJ.a.RIGHT));
        zuArray4[3] = ((AC)new AC("editing-anchor-popup-button", gP.vC).f(new lz(this))).y((zu<?>)new II(LC.b("Back", new Object[0]), new String[0]).a(IJ.a.RIGHT));
        zuArray4[4] = ((AC)new AC("editing-anchor-popup-button", gP.vD).f(new lA(this))).y((zu<?>)new II(LC.b("Help", new Object[0]), new String[0]).a(IJ.a.RIGHT));
        this.DL = ((Ab)new Ab().bT("editing-anchor-popup-container")).d(zuArray4);
        this.p(this.DM);
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public gG.a B(int n2, int n3) {
        gG.a a2 = super.B(n2, n3);
        if (a2 == null) {
            return db.getInstance().fD().mW().na();
        }
        return a2;
    }

    @Override
    public boolean p(int n2, int n3, int n4) {
        if (this.DM.isRegistered()) {
            this.DM.rE();
            this.getElements().remove(this.DM);
        }
        return super.p(n2, n3, n4);
    }

    @Override
    public void tick() {
        super.tick();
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
        if (n2 == 0 && n3 == 0) {
            return;
        }
        for (gq gq2 : db.getInstance().fD().mV().mN()) {
            db.getInstance().fD().mV().a(gq2.mz(), gq2.mz().getX() + (float)n2, gq2.mz().getY() + (float)n3);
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
        db.minecraft.k((Wr)null);
        if (db.getInstance().fD().isOpen()) {
            db.getInstance().fD().close();
        }
    }

    static /* synthetic */ boolean a(ls ls2, boolean bl2) {
        ls2.sz = bl2;
        return ls2.sz;
    }

    static /* synthetic */ boolean a(ls ls2) {
        return ls2.sz;
    }

    static /* synthetic */ zu b(ls ls2) {
        return ls2.DL;
    }

    static /* synthetic */ zu c(ls ls2) {
        return ls2.DK;
    }

    static /* synthetic */ zq d(ls ls2) {
        return ls2.DI;
    }

    static /* synthetic */ dF e(ls ls2) {
        return ls2.betterframesConfig;
    }

    static /* synthetic */ II f(ls ls2) {
        return ls2.DG;
    }

    static /* synthetic */ II g(ls ls2) {
        return ls2.DH;
    }

    static /* synthetic */ zu h(ls ls2) {
        return ls2.DM;
    }
}

