/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 */
package net.badlion.a;

import net.badlion.a.AC;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.LC;
import net.badlion.a.XT;
import net.badlion.a.aCN;
import net.badlion.a.awk;
import net.badlion.a.db;
import net.badlion.a.gN;
import net.badlion.a.gP;
import net.badlion.a.mo;
import net.badlion.a.mq;
import net.badlion.a.mr;
import net.badlion.a.ms;
import net.badlion.a.mt;
import net.badlion.a.mu;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.joml.Vector2i;

public class mp
extends yM {
    private static final aCN Fz = new aCN(1.0f, 1.0f, 1.0f, 0.2f);
    private static final aCN FA = new aCN(1.0f, 1.0f, 1.0f, 1.0f);
    private final awk Fw;
    private final Ah<?> FB;
    private final zt FC;
    private final mo FD;

    public mp(awk awk2) {
        this.Fw = awk2;
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[1];
        zu[] zuArray3 = new zu[3];
        zuArray3[0] = ((zt)new zt().bT("full-map-menu-header-anchor")).d(new zu[]{((Ab)new Ab().bT("full-map-menu-header")).d(this.a(XT.OVERWORLD), this.a(XT.NETHER), this.a(XT.END))});
        zuArray3[1] = ((zt)new zt().bT("full-map-menu-sidebar-anchor")).d(new zu[]{((Ab)new Ab().bT("full-map-menu-sidebar")).d(new zu[]{((AC)((AC)new AC(gP.zB).bT("full-map-menu-icon-button")).f(new mr(this))).d(new zu[]{new II(LC.b("Open Waypoints", new Object[0]), new String[0]).a(IJ.a.MOUSE_BOTTOM)}), ((AC)((AC)new AC(gP.zz).bT("full-map-menu-icon-button")).f(new ms(this, awk2))).d(new zu[]{new II(LC.b("Center to Player", new Object[0]), new String[0]).a(IJ.a.MOUSE_BOTTOM)})})});
        zu[] zuArray4 = new zu[1];
        zu[] zuArray5 = new zu[1];
        this.FB = (Ah)new Ah("").bT("full-map-header-info");
        zuArray5[0] = this.FB;
        zuArray4[0] = ((Ab)new Ab().bT("full-map-menu-footer")).d(zuArray5);
        this.FC = (zt)((zt)new zt().bT("full-map-menu-footer-anchor")).d(zuArray4);
        zuArray3[2] = this.FC;
        this.FD = (mo)((mo)new mo(awk2).bT("full-map-menu-map")).a(new mq(this, awk2)).d(zuArray3);
        zuArray2[0] = this.FD;
        zuArray[0] = ((Ab)new Ab().bT("full-map-full-screen-menu-container")).d(zuArray2);
        Object t2 = ((zt)new zt().bT("full-map-menu-root")).d(zuArray);
        this.aO(false);
        this.p((zu<?>)t2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        awk2.a(new Vector2i((int)db.minecraft.UP().lO(), (int)db.minecraft.UP().lQ()));
    }

    private AC<?> a(XT xT2) {
        gN gN2;
        switch (xT2) {
            case OVERWORLD: {
                gN2 = gP.zC;
                break;
            }
            case NETHER: {
                gN2 = gP.zD;
                break;
            }
            case END: {
                gN2 = gP.zE;
                break;
            }
            default: {
                throw new IllegalStateException("Unhandled dimension type " + (Object)((Object)xT2));
            }
        }
        return (AC)((AC)((zu)((AC)new AC(gN2).f(new mu(this, xT2))).h(new mt(this, xT2))).bT("full-map-menu-icon-button")).d(new zu[]{new II(xT2.getDisplay(), new String[0]).a(IJ.a.MOUSE_BOTTOM)});
    }

    static /* synthetic */ mo a(mp mp2) {
        return mp2.FD;
    }

    static /* synthetic */ Ah b(mp mp2) {
        return mp2.FB;
    }

    static /* synthetic */ zt c(mp mp2) {
        return mp2.FC;
    }

    static /* synthetic */ awk d(mp mp2) {
        return mp2.Fw;
    }

    static /* synthetic */ aCN rF() {
        return FA;
    }

    static /* synthetic */ aCN rG() {
        return Fz;
    }
}

