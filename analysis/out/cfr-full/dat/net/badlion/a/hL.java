/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.AC;
import net.badlion.a.Ae;
import net.badlion.a.Ec;
import net.badlion.a.Fl;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.LC;
import net.badlion.a.Wr;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.hM;
import net.badlion.a.hP;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.bf;

public class hL
extends yM {
    private AC<?> Al;
    private II Am;
    private Ec<?> Ar;

    public hL() {
        this.aM(false);
        zu[] zuArray = new zu[2];
        zu[] zuArray2 = new zu[3];
        zu[] zuArray3 = new zu[1];
        this.Am = (II)new II(LC.b("Extra Settings", new Object[0]), new String[0]).a(IJ.a.MOUSE_BOTTOM);
        zuArray3[0] = this.Am;
        this.Al = (AC)((zu)((AC)((AC)new AC("escape-overlay", gP.vA).bT("escape-overlay-top-left")).f(new hM(this))).b(Ae.a.BOTH)).d(zuArray3);
        zuArray2[0] = this.Al;
        zuArray2[1] = ((zt)new zt().bT("escape-overlay-header")).d(new zu[]{((zt)new zt().bT("escape-overlay-header-logo")).d(new Fl("escape-overlay"))});
        zuArray2[2] = new zt().bT("escape-overlay-spacer");
        zuArray[0] = ((zt)((zt)new zt().bT("escape-overlay-top")).L(db.getInstance().fr().is1_21AndUp() ? 0.25f : 0.3f)).d(zuArray2);
        zu[] zuArray4 = new zu[2];
        zuArray4[0] = new zt().bT("escape-overlay-bottom-left-half");
        zu[] zuArray5 = new zu[1];
        this.Ar = !bf.hP ? null : (Ec)new Ec(true).bT("escape-menu-search-field-container-mc");
        zuArray5[0] = ((zt)new zt().bT("escape-menu-search-container-mc")).y(this.Ar);
        zuArray4[1] = ((zt)new zt().bT("escape-overlay-bottom-right-half")).d(zuArray5);
        zuArray[1] = ((zt)new zt().bT("escape-overlay-bottom")).d(zuArray4);
        this.p((zu<?>)((zt)new zt().bT("escape-overlay-main")).d(zuArray));
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    public void X(boolean bl2) {
        this.Al.f(bl2, true);
        if (!bl2) {
            this.Am.cD(true);
        }
    }

    @Override
    protected void oT() {
        List<String> list = db.getInstance().getWrapper().getPermissions();
        if (list.contains("insider") || list.contains("premiumplus")) {
            return;
        }
        db.getInstance().fI().a(hP.class, false);
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        db.getInstance().fI().o(hP.class);
    }

    @Override
    public void oZ() {
        Wr wr2 = db.jd.abP().acL();
        Wr wr3 = db.minecraft.US();
        if (!wr2.getClass().isInstance(wr3)) {
            db.minecraft.k(wr2);
        }
    }

    @Override
    public void Y(boolean bl2) {
        db.minecraft.k((Wr)null);
    }

    public Ec<?> pa() {
        return this.Ar;
    }
}

