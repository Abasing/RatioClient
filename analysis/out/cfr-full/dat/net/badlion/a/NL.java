/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AJ;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Aw;
import net.badlion.a.FW;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.Jc;
import net.badlion.a.Jd;
import net.badlion.a.LC;
import net.badlion.a.YL;
import net.badlion.a.Yq;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.gM;
import net.badlion.a.gP;
import net.badlion.a.nc;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.bo;

public class nl
extends FW {
    private AJ<?> GU;

    public nl(nc nc2, Yq yq2, bo bo2) {
        this(false, nc2, yq2, bo2);
    }

    public nl(boolean bl2, nc nc2, Yq yq2, bo bo2) {
        super(nc2, yq2, bo2, db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue() ? "blc4-compact" : "blc4");
        if (yq2 instanceof YL) {
            this.agY.bj(true);
        }
        if (bl2) {
            this.x(this.GU);
            this.GU = null;
        }
        if (yq2 instanceof ais && asw.isOnSkyblock()) {
            this.bV("skyblock-mod-glow");
            this.a(new Jc().a(Jd.NEW_USER));
        }
    }

    @Override
    protected void a(nc nc2, bo bo2, String string, boolean bl2, boolean bl3) {
        zu[] zuArray = new zu[5];
        zuArray[0] = ((zt)new zt().bT("lite-mods-container-anchor")).d(new zu[]{((Ah)new Ah(this.GR.getDisplayName()).bT("mods-container-mod-text")).bT(string + "-mods-container-mod-text")});
        zuArray[1] = bl2 || bl3 ? (this.aha = (Ab)((Ab)new Ab().bT("mods-container-mod-text-new-container")).d(new zu[]{new Ah(bl2 ? LC.b("New", new Object[0]) : LC.b("Updated", new Object[0])).bT("mods-container-mod-text-new")})) : null;
        this.CF = (Ae)((gM)((Ae)((Ae)((Ae)new Ae(this.GR.getIconTextureKey()).bT("mods-container-mod-icon")).bT(string + "-mods-container-mod-icon")).bx(true)).a(Ae.a.BOTH)).O(bl2 || bl3 ? -15.0f : 0.0f);
        zuArray[2] = this.CF;
        zuArray[3] = this.c(bo2);
        zuArray[4] = new II(this.GR.getDescription(), new String[0]).a(IJ.a.MOUSE_BOTTOM);
        this.d(zuArray);
    }

    @Override
    public boolean d(int n2, int n3, boolean bl2) {
        boolean bl3 = this.H(n2, n3);
        boolean bl4 = this.getCategory().getName().equals("Favorites");
        if (this.GU != null && bl3 == this.GU.isHidden()) {
            this.GU.bj(!bl3 && !bl4);
            this.GU.nL();
        }
        return super.d(n2, n3, bl2);
    }

    protected zt c(bo bo2) {
        String string = "blc4";
        if (db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
            string = string + "-compact";
        }
        zu[] zuArray = new zu[2];
        this.agY = (Aw)new Aw(this.enabled, mutableBoolean -> {
            this.GR.setEnabled(mutableBoolean.getValue());
            if (this.GV != null) {
                this.GV.sa();
                this.GV.sh();
            }
        }).bT(string + "-mods-container-mod-toggle");
        zuArray[0] = this.agY;
        this.GU = (AJ)((AJ)new AJ(gP.vy, gP.vx, bo2.getName().equals("Favorites"), () -> {
            bo2.w(this.GR);
            String string = bo2.getName().equals("Favorites") ? "Default" : "Favorites";
            bo bo3 = db.getInstance().getWrapper().getActiveModProfile().getModCategories().my(string);
            bo3.u(this.GR);
            this.GR.setFavorite("Favorites".equals(bo3.getName()));
            this.GV.sa();
            this.GV.sh();
        }).bT(string + "-mods-container-mod-favorite")).bj(!bo2.getName().equals("Favorites"));
        zuArray[1] = this.GU;
        zt zt2 = (zt)((zt)new zt().bT(string + "-mods-container-anchor")).d(zuArray);
        if (this.enabled.bBu()) {
            this.agY.y(((II)new II(LC.translate(this.GR.getForceReason(), new Object[0]), new String[0]).a(IJ.a.UP)).cC(true));
        }
        return zt2;
    }

    @Override
    protected void cQ() {
        super.cQ();
        if (this.dd != null && this.dd.Ii()) {
            db.getInstance().fu().S(this.Bp());
            this.a((Jc)null);
        }
    }
}

