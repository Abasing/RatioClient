/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AJ;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Ay;
import net.badlion.a.ayS;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.mW;
import net.badlion.a.nc;
import net.badlion.a.np;
import net.badlion.a.oU;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class nm
extends Ay<nm> {
    private final nc GV;
    private final ayS GW;
    protected AJ<?> GU;
    protected Ae<?> CF;

    public nm(nc nc2, ayS ayS2) {
        this.GV = nc2;
        this.GW = ayS2;
        String string = "blc4-mods-container-mod-section";
        if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
            string = "blc4-compact-mods-container-mod-section";
        }
        this.bT(string);
        this.d(nc2);
    }

    protected void d(nc nc2) {
        String string = "blc4";
        if (db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
            string = string + "-compact";
        }
        zu[] zuArray = new zu[3];
        zuArray[0] = ((zt)new zt().bT("lite-mods-container-anchor")).d(new zu[]{((Ah)new Ah(this.GW.getName()).bT("mods-container-mod-text")).bT(string + "-mods-container-mod-text")});
        this.CF = ((Ae)((Ae)((Ae)new Ae(this.GW.getIconTextureKey()).bT("mods-container-mod-icon")).bT(string + "-mods-container-mod-icon")).bx(true)).a(Ae.a.BOTH);
        zuArray[1] = this.CF;
        zuArray[2] = this.sA();
        this.d(zuArray);
    }

    @Override
    public void onClick() {
        if (this.GV instanceof mW) {
            ((mW)this.GV).a(this.GW);
        }
        if (this.GV instanceof oU) {
            ((oU)this.GV).a(this.GW);
        }
        if (this.GV instanceof np) {
            ((np)this.GV).a(this.GW);
        }
    }

    @Override
    public boolean d(int n2, int n3, boolean bl2) {
        boolean bl3;
        boolean bl4 = this.H(n2, n3);
        boolean bl5 = this.GW.isFavorite();
        boolean bl6 = bl3 = bl4 || bl5;
        if (this.GU != null && bl3 == this.GU.isHidden()) {
            this.GU.bj(!bl3);
            this.GU.nL();
        }
        return super.d(n2, n3, bl2);
    }

    protected zt sA() {
        String string = "blc4";
        if (db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
            string = string + "-compact";
        }
        zu[] zuArray = new zu[1];
        this.GU = (AJ)((AJ)new AJ(gP.vy, gP.vx, this.GW.isFavorite(), () -> {
            this.GW.setFavorite(!this.GW.isFavorite());
            this.GV.sa();
            this.GV.sh();
        }).bT(string + "-mods-container-mod-favorite")).bj(!this.GW.isFavorite());
        zuArray[0] = this.GU;
        return (zt)((zt)new zt().bT(string + "-mods-container-anchor")).d(zuArray);
    }
}

