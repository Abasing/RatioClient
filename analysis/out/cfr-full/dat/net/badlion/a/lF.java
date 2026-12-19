/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.IH;
import net.badlion.a.LC;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.a.lG;
import net.badlion.a.lH;
import net.badlion.a.lI;
import net.badlion.a.lJ;
import net.badlion.a.lK;
import net.badlion.a.lM;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class lF
extends yM {
    public lF() {
        dF dF2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        Object t2 = ((zt)new zt().bT("lite-editing-popup")).d(new zu[]{((zt)new zt().bT("lite-editing-anchor-popup")).d(new zu[]{new IH("lite-editing-anchor-popup", (String)null, LC.b("Mod Snapping", new Object[0])).s(new lH(this, dF2)).f(new lG(this, dF2)), new IH("lite-editing-anchor-popup", (String)null, LC.b("Manual Alignment", new Object[0])).s(new lJ(this, dF2)).f(new lI(this, dF2)), new IH("lite-editing-anchor-popup", (String)null, LC.b("Reset Mods", new Object[0])).f(new lK(this)), new IH("lite-editing-anchor-popup", (String)null, LC.b("Help", new Object[0])).f(new lM(this))})});
        this.zy().be(true).bf(true);
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public boolean p(int n2, int n3, int n4) {
        boolean bl2 = super.p(n2, n3, n4);
        if (!bl2) {
            this.close();
        }
        return bl2;
    }
}

