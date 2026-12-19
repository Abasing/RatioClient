/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AO;
import net.badlion.a.Fl;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.hT;
import net.badlion.a.hU;
import net.badlion.a.hV;
import net.badlion.a.hW;
import net.badlion.a.tN;
import net.badlion.a.tX;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class hS
extends yM {
    public hS() {
        this.aM(true);
        this.c(new zu[]{((zt)new zt().bT("full-screen-anchor-center-top")).d(new zu[]{((zt)new zt().bT("esc-menu-container")).d(new zu[]{((zt)new zt().bT("esc-menu-header")).d(new Fl("esc-menu")), ((zt)new zt().bT("esc-menu-buttons-container")).d(new zu[]{new AO("esc-menu-large-button", db.jg.cM()).f(new hT(this)), new AO("esc-menu-button", db.jg.getOptions()).f(new hU(this)), new AO("esc-menu-button", LC.b("Replay Options", new Object[0])).f(new hV(this)), new AO("esc-menu-large-button", LC.b("Exit Replay", new Object[0])).f(new hW(this))})})})});
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    protected void open() {
        for (yM yM2 : db.getInstance().fI().zZ()) {
            if (yM2 instanceof tX) {
                tX tX2 = (tX)yM2;
                tX2.az(true);
                tX2.close();
            }
            if (!(yM2 instanceof tN)) continue;
            yM2.close();
        }
        super.open();
    }
}

