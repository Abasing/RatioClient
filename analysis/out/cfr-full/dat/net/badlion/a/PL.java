/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AB;
import net.badlion.a.AC;
import net.badlion.a.AI;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.EN;
import net.badlion.a.GL;
import net.badlion.a.GQ;
import net.badlion.a.HJ;
import net.badlion.a.Ku;
import net.badlion.a.LC;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.OG;
import net.badlion.a.aBV;
import net.badlion.a.aHT;
import net.badlion.a.aHU;
import net.badlion.a.aHW;
import net.badlion.a.aHX;
import net.badlion.a.aeR;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.pM;
import net.badlion.a.pN;
import net.badlion.a.pO;
import net.badlion.a.pP;
import net.badlion.a.pQ;
import net.badlion.a.pR;
import net.badlion.a.pT;
import net.badlion.a.pV;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.main.Launch;

public class pL
extends yM {
    @aBV
    public static final String KJ = LC.b("Your Party", new Object[0]);
    private final OG kq = db.getInstance().fl();
    private final zu<?> AP;
    private final EN<?> BY;
    private final zt KK;
    private HJ KL;

    public pL() {
        this.aM(true);
        zu[] zuArray = new zu[3];
        zuArray[0] = ((Ab)new Ab().bT("party-menu-header")).d(new zu[]{new Ah(KJ).bT("party-menu-header-title"), new AB("party-menu").f(new pM(this))});
        zu[] zuArray2 = new zu[2];
        this.BY = (EN)new EN(LC.b("Invite Player", new Object[0]), null).bT("party-menu-search-container-search");
        zuArray2[0] = this.BY;
        zuArray2[1] = new AC("party-menu-search-container-button", gP.wx).f(new pN(this));
        zuArray[1] = ((Ab)new Ab().bT("party-menu-search-container")).d(zuArray2);
        this.KK = (zt)new zt().bT("party-menu-parent-container");
        zuArray[2] = this.KK;
        this.AP = ((Ab)new Ab().bT("party-menu-container")).d(zuArray);
        this.vC();
        this.zy().v(this.AP);
        this.p(this.AP);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private void vC() {
        aHT aHT2 = this.kq.Ru();
        if (aHT2 == null) {
            this.vD();
            this.KK.y((zu<?>)new Ah(LC.b("You are currently not in a party!", new Object[0])).bT("party-menu-no-party"));
            return;
        }
        this.KK.d(new zu[]{new Ah(LC.b("Leader", new Object[0])).bT("party-menu-role-title"), new GQ(aHT2.bza(), false), new Ah(LC.b("Members", new Object[0])).bT("party-menu-role-title")});
        boolean bl2 = Launch.BADLION_UUID.equals(aHT2.bza().getUuid());
        for (aHW aHW2 : aHT2.bzb().values()) {
            if (aHW2.bzh() == aHX.LEADER) continue;
            this.KK.y(new GQ(aHW2, bl2));
        }
        this.vD();
        this.AP.y((zu<?>)((Ab)new Ab().bT("party-menu-footer-container")).d(new zu[]{new AI("party-menu-button", gP.wy, LC.b("Leave Party", new Object[0])).f(new pO(this))}));
        if (aHT2.bza().getUuid().equals(Launch.BADLION_UUID)) {
            this.AP.y((zu<?>)((Ab)new Ab().bT("party-menu-footer-container")).d(new zu[]{new AI("party-menu-button", gP.wB, LC.b("Disband Party", new Object[0])).f(new pP(this))}));
        }
    }

    private void vD() {
        if (this.kq.Rt().size() > 0) {
            this.KK.d(new zu[]{new Ah(LC.b("Pending Invites", new Object[0])).bT("party-menu-role-title")});
            for (aHU aHU2 : this.kq.Rt()) {
                this.KK.y(new GL(aHU2, aHU2.bzf().equals(Launch.BADLION_UUID)));
            }
        }
    }

    public void a(aHW aHW2, int n2, int n3) {
        if (this.KL != null) {
            this.KL.rE();
            this.getElements().remove(this.KL);
            this.KL = null;
        }
        if (aHW2 == null || aHW2.getUuid().equals(Launch.BADLION_UUID)) {
            return;
        }
        aHT aHT2 = this.kq.Ru();
        if (aHT2 == null || !aHT2.bza().getUuid().equals(Launch.BADLION_UUID)) {
            return;
        }
        this.KL = (HJ)((HJ)new HJ(250, 400, new pQ(this)).a(new Ku(n2), new Ku(n3 + 10))).bT("right-click-right-margin");
        this.KL.a(new pR(this, aHW2), new zu[]{((zt)new zt().bT("party-menu-member-rc-anchor")).d(new zu[]{new Ae(gP.wA).bT("party-menu-member-rc-icon"), new Ah(LC.b("Kick Member", new Object[0])).bT("party-menu-member-rc-text")})});
        this.KL.FZ();
        this.KL.a(new pT(this, aHW2), new zu[]{((zt)new zt().bT("party-menu-member-rc-anchor")).d(new zu[]{new Ae(gP.wz).bT("party-menu-member-rc-icon"), new Ah(LC.b("Make Leader", new Object[0])).bT("party-menu-member-rc-text")})});
        this.KL.FZ();
        aeR aeR2 = db.getInstance().getWrapper().getActiveModProfile().getTacticalMarkers();
        boolean bl2 = aeR2.v(aHW2.getUuid());
        this.KL.a(new pV(this, aeR2, aHW2), new zu[]{((zt)new zt().bT("party-menu-member-rc-anchor")).d(new zu[]{new Ae(gP.wA).bT("party-menu-member-rc-icon"), new Ah(bl2 ? LC.b("Unmute Pings", new Object[0]) : LC.b("Mute Pings", new Object[0])).bT("party-menu-member-rc-text")})});
        this.p(this.KL);
        this.KL.k(this);
        this.KL.Bl();
    }

    @Override
    protected void open() {
        super.open();
        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Party").Qr());
    }

    static /* synthetic */ EN a(pL pL2) {
        return pL2.BY;
    }

    static /* synthetic */ OG b(pL pL2) {
        return pL2.kq;
    }
}

