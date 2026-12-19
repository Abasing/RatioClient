/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AM;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.Jg;
import net.badlion.a.Kc;
import net.badlion.a.LC;
import net.badlion.a.aCN;
import net.badlion.a.gP;
import net.badlion.a.sg;
import net.badlion.a.zD;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class Hj<T extends Hj<T>>
extends AM<T> {
    private final sg.a aiV;

    public Hj(sg.a a2) {
        String string;
        String string2;
        this.aiV = a2;
        this.c(Kc.MOUSE_DOUBLE_CLICK);
        if (a2.Ne) {
            string2 = LC.b("Invalid or corrupt!", new Object[0]);
            string = "replay-loading-menu-replay-font-alert";
        } else if (a2.Nf) {
            string2 = LC.b("Incompatible version", new Object[0]);
            string = "replay-loading-menu-replay-font-alert";
        } else {
            string2 = a2.Na.getServerName();
            string = "replay-loading-menu-replay-font";
        }
        zu zu2 = new Ae(a2.Ne ? gP.vG : gP.xb);
        if (this.aiV.MY != null) {
            zu2 = new zD(this.aiV.MY);
            this.aiV.MY = null;
        }
        ((zu)zu2.aH(this.getLayer() + 1)).bT("replay-loading-menu-replay-icon");
        ((Hj)((Hj)this.Bc()).bT("replay-loading-menu-replay")).d(new zu[]{zu2, (zu)((Ah)new Ah(a2.Nb).bT("replay-loading-menu-replay-font")).oc(), ((zt)new zt().bT("replay-loading-menu-replay-inner")).d(new zu[]{new Ah(a2.name).bT("replay-loading-menu-replay-font"), new Ah(string2).bT(string), new Ah(a2.Nc).bT("replay-loading-menu-replay-font")}), this.aiV.Nf ? new II(LC.b("Incompatible version {0}", a2.Na.aCo()), new String[0]).a(IJ.a.UP) : null});
        if (a2.Nf) {
            this.a(new Jg(new aCN(-57312)));
        }
    }

    @Override
    public boolean n(int n2, int n3, int n4) {
        super.n(n2, n3, n4);
        if (!this.aiV.Ne) {
            ((sg)this.Hv).wi();
        }
        return true;
    }

    public sg.a FL() {
        return this.aiV;
    }
}

