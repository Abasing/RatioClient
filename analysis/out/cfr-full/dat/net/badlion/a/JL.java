/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AO;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ay;
import net.badlion.a.BH;
import net.badlion.a.LC;
import net.badlion.a.aDt;
import net.badlion.a.db;
import net.badlion.a.jM;
import net.badlion.a.jN;
import net.badlion.a.jP;
import net.badlion.a.jQ;
import net.badlion.a.jR;
import net.badlion.a.jS;
import net.badlion.a.je;
import net.badlion.a.jn;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;

public class jL
extends je {
    public jL() {
        yM yM2 = db.minecraft.kA() != null ? yQ.a(yQ.Am(), jn.a.YOUR_COSMETICS) : yQ.a(yQ.Aj(), jn.a.YOUR_COSMETICS);
        this.b(yM2);
        this.aM(true);
        this.aN(db.minecraft.kA() == null);
    }

    public jL(jS jS2) {
        this.b(jS2);
        this.aM(true);
        this.aN(db.minecraft.kA() == null);
    }

    @Override
    protected void pO() {
        Ab ab2 = (Ab)((Ab)new Ab().bT("lite-cosmetics-outfit-menu-container")).d(new zu[]{new Aa(LC.b("Cosmetic Outfits", new Object[0]), new zu[0]).BU(), ((zt)((zt)new zt().bT("lite-cosmetics-outfit-menu-outfits-anchor")).l(this.pP())).y(this.pR()), ((Ab)new Ab().bT("lite-cosmetics-outfit-menu-footer-container")).d(new zu[]{((AO)new AO(LC.b("Cancel", new Object[0])).bT("lite-cosmetics-outfit-menu-footer-cancel-btn")).f(new jM(this)), ((AO)new AO(LC.b("Apply", new Object[0])).bT("lite-cosmetics-outfit-menu-footer-apply-btn")).f(new jN(this))})});
        this.p(ab2);
    }

    @Override
    protected Ay<?> pR() {
        cx<Boolean> cx2 = this.pQ();
        return new AO("lite-cosmetics-add-outfit", LC.b("Create New Outfit", new Object[0])).f(new jP(this, cx2));
    }

    @Override
    protected zu<?> a(aDt aDt2, cx<String> cx2, cx<Boolean> cx3) {
        return ((BH)new BH(aDt2, cx2, cx3).f(new jR(this, aDt2))).j(new jQ(this, aDt2));
    }

    @Override
    public void qr() {
    }
}

