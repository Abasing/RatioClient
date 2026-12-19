/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.AB;
import net.badlion.a.AC;
import net.badlion.a.AE;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.CX;
import net.badlion.a.DR;
import net.badlion.a.DT;
import net.badlion.a.DW;
import net.badlion.a.DZ;
import net.badlion.a.EN;
import net.badlion.a.HJ;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.Jm;
import net.badlion.a.KV;
import net.badlion.a.Ku;
import net.badlion.a.LC;
import net.badlion.a.LJ;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.aBV;
import net.badlion.a.aBZ;
import net.badlion.a.aCd;
import net.badlion.a.aGa;
import net.badlion.a.aGf;
import net.badlion.a.aHT;
import net.badlion.a.aza;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.iE;
import net.badlion.a.in;
import net.badlion.a.io;
import net.badlion.a.ip;
import net.badlion.a.pL;
import net.badlion.a.qp;
import net.badlion.a.wF;
import net.badlion.a.wx;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.yX;
import net.badlion.a.zV;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.main.Launch;

public class im
extends yM {
    @aBV
    public static final String AN = LC.b("Friends", new Object[0]);
    @aBV
    public static final String AO = LC.b("Friend Requests", new Object[0]);
    private final KV ko;
    private final zu<?> AP;
    private final DZ AQ;
    private final Ah<?> AR;
    private final AO<?> AS;
    private final AO<?> AT;
    private final DR AU;
    private final DR AV;
    private final zV AW;
    private final zt AX;
    private final zt AY;
    private HJ AZ;
    private a Ba = a.FRIENDS;

    public im() {
        this.ko = db.getInstance().eZ();
        zu[] zuArray = new zu[4];
        zu[] zuArray2 = new zu[2];
        zu[] zuArray3 = new zu[2];
        this.AQ = (DZ)new DZ(this.ko.LD().Fm(), this.ko.LD().bxo().getIconColor()).bT("friends-menu-avatar-player-head");
        zuArray3[0] = this.AQ;
        zu[] zuArray4 = new zu[2];
        zuArray4[0] = new Ah(Launch.BADLION_USERNAME).bT("friends-menu-avatar-username");
        zu[] zuArray5 = new zu[2];
        this.AR = (Ah)((Ah)new Ah(this.ko.LD().bxo().toString()).bT("friends-menu-avatar-online-status")).a(new Jm(this.ko.LD().bxo().getTextColor()));
        zuArray5[0] = this.AR;
        zuArray5[1] = new AE("friends-menu-avatar-online", gP.vj, KV.aqI, new in(this));
        zuArray4[1] = ((zt)new zt().bT("friends-menu-avatar-status")).d(zuArray5);
        zuArray3[1] = ((zt)new zt().bT("friends-menu-avatar-container-info")).d(zuArray4);
        zuArray2[0] = ((zt)new zt().bT("friends-menu-avatar-container")).d(zuArray3);
        zuArray2[1] = new AB("friends-menu").f(this::close);
        zuArray[0] = ((Ab)new Ab().bT("friends-menu-header")).d(zuArray2);
        zu[] zuArray6 = new zu[2];
        this.AS = (AO)((AO)new AO("friends-menu-submenu", AN).f(() -> this.a(a.FRIENDS))).bT("tab-active");
        zuArray6[0] = this.AS;
        this.AT = (AO)new AO("friends-menu-submenu", this.po()).f(() -> this.a(a.REQUESTS));
        zuArray6[1] = this.AT;
        zuArray[1] = ((Ab)new Ab().bT("friends-menu-submenu-container")).d(zuArray6);
        zu[] zuArray7 = new zu[5];
        zuArray7[0] = new EN(new io(this)).bT("friends-menu-search-container-search");
        zuArray7[1] = ((AC)new AC("friends-menu-search-container-button", gP.wv).f(() -> {
            qp qp2 = new qp(LC.b("Add Friend", new Object[0]), LC.b("BLC Username:", new Object[0]), LC.b("Cancel", new Object[0]), LC.b("Add", new Object[0]), new ip(this));
            db.getInstance().fI().a((yM)qp2, true);
        })).y((zu<?>)new II(LC.b("Add friend", new Object[0]), new String[0]).a(IJ.a.DOWN));
        zuArray7[2] = ((AC)new AC("friends-menu-search-container-button", gP.yB).f(() -> {
            db.getInstance().fI().zW();
            db.getInstance().fI().k(pL.class);
        })).y((zu<?>)new II(LC.b("Open Party Menu", new Object[0]), new String[0]).a(IJ.a.DOWN));
        zuArray7[3] = ((AC)new AC("friends-menu-search-container-button", gP.wf).f(aza.bnA()::bng)).y((zu<?>)new II(LC.b("Open Voice Mod", new Object[0]), new String[0]).a(IJ.a.DOWN));
        zuArray7[4] = ((AC)new AC("friends-menu-search-container-button", gP.vv).f(() -> {
            db.getInstance().fI().zW();
            wx wx2 = (wx)db.getInstance().fI().k(wx.rb());
            wx2.g(im.class);
            wx2.b(wF.FRIENDS);
        })).y((zu<?>)new II(LC.b("Friend Settings", new Object[0]), new String[0]).a(IJ.a.DOWN));
        zuArray[2] = ((Ab)new Ab().bT("friends-menu-search-container")).d(zuArray7);
        zu[] zuArray8 = new zu[3];
        this.AU = new DR(this, LC.b("Favorites", new Object[0]), this.ko, true);
        zuArray8[0] = this.AU;
        zuArray8[1] = new CX().bT("friends-menu-friends-container-divider");
        this.AV = new DR(this, AN, this.ko, false);
        zuArray8[2] = this.AV;
        this.AX = (zt)((zt)new zt().bT("friends-menu-friends-parent-container")).d(zuArray8);
        zuArray[3] = this.AX;
        this.AP = ((Ab)new Ab().bT("friends-menu-container")).d(zuArray);
        zu[] zuArray9 = new zu[1];
        this.AW = ((zV)new zV().bT("friends-menu-friends-request-search-container")).n((Collection<zV.a>)this.pq());
        zuArray9[0] = this.AW;
        this.AY = (zt)((zt)new zt().bT("friends-menu-friends-parent-container")).d(zuArray9);
        this.zy().be(true).v(this.AP);
        this.p(this.AP);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.a(new yX(zc.RIGHT, 100L));
    }

    private void pn() {
        this.AQ.m(this.ko.LD().bxo().getIconColor());
        this.AR.a(new Jm(this.ko.LD().bxo().getTextColor()));
        this.AR.ca(this.ko.LD().bxo().toString());
        this.AR.Bd().Bl();
    }

    private String po() {
        List<aGf> list = this.ko.LF();
        int n2 = 0;
        for (aGf aGf2 : list) {
            if (!aGf2.bxv()) continue;
            ++n2;
        }
        String string = n2 > 99 ? "99+" : String.valueOf(n2);
        return LC.b("Requests ({0})", string);
    }

    public void pp() {
        this.Ba = a.REQUESTS;
        this.AP.getChildren().remove(this.AX);
        this.AX.rE();
        this.AP.getChildren().add(this.AY);
        this.AY.k(this);
        this.AP.Bl();
    }

    private List<zV.a> pq() {
        ArrayList<zV.a> arrayList = new ArrayList<zV.a>();
        for (aGf aGf2 : this.ko.LF()) {
            arrayList.add(new zV.a(aGf2.getUsername(), new DW(this, aGf2)));
        }
        return arrayList;
    }

    public void pr() {
        if (this.Ba == a.FRIENDS) {
            this.AU.refresh();
            this.AV.refresh();
            this.AX.Bl();
        }
    }

    public void ps() {
        if (this.Ba == a.REQUESTS) {
            this.AW.BN();
            this.AW.n((Collection<zV.a>)this.pq());
            this.AW.Bl();
            this.AT.setLabel(this.po());
        }
    }

    public void a(aGf aGf2, int n2, int n3) {
        if (this.AZ != null) {
            this.AZ.rE();
            this.getElements().remove(this.AZ);
            this.AZ = null;
        }
        if (aGf2 != null) {
            this.AZ = (HJ)((HJ)new HJ(250, 400, () -> this.a((aGa)null, 0, 0)).a(new Ku(n2), new Ku(n3 + 10))).bT("right-click-right-margin");
            this.AZ.a(() -> db.getInstance().eZ().c(aGf2), new zu[]{new Ah(LC.b("Accept", new Object[0])).bT("right-click-option-text")});
            this.AZ.FZ();
            this.AZ.a(() -> db.getInstance().eZ().d(aGf2), new zu[]{new Ah(LC.b("Deny", new Object[0])).bT("right-click-option-text")});
            this.p(this.AZ);
            this.AZ.k(this);
            this.AZ.Bl();
        }
    }

    private void a(a a2) {
        if (this.Ba == a2) {
            return;
        }
        this.Ba = a2;
        if (this.Ba == a.FRIENDS) {
            this.AP.getChildren().remove(this.AY);
            this.AY.rE();
            this.AP.getChildren().add(this.AX);
            this.AX.k(this);
            this.AP.Bl();
            this.AS.bT("tab-active");
            this.AT.bU("tab-active");
        } else {
            this.AP.getChildren().remove(this.AX);
            this.AX.rE();
            this.AP.getChildren().add(this.AY);
            this.AY.k(this);
            this.AP.Bl();
            this.AS.bU("tab-active");
            this.AT.bT("tab-active");
        }
    }

    public DT a(aGa aGa2) {
        if (db.eX()) {
            return new DT("lite", this, aGa2);
        }
        return new DT(this, aGa2);
    }

    public void b(aGa aGa2) {
        LJ lJ2 = db.jF;
        boolean bl2 = lJ2.MI() != aBZ.BLC_DM;
        boolean bl3 = true;
        lJ2.b(aBZ.BLC_DM);
        aCd aCd2 = lJ2.i(aGa2.getUuid());
        if (aCd2 == null) {
            if (!lJ2.a(aGa2.getUsername(), aGa2.getUuid())) {
                return;
            }
            bl2 = true;
        } else if (aCd2.isSelected()) {
            bl3 = false;
        } else {
            aCd2.setHidden(false);
            bl2 = true;
            aBZ.BLC_DM.setSelectedChat(aCd2);
            lJ2.c(aCd2);
        }
        yQ yQ2 = db.getInstance().fI();
        iE iE2 = yQ2.r(iE.class);
        if (iE2 == null) {
            yQ2.k(iE.class);
        } else {
            iE iE3 = iE2;
            if (bl2) {
                iE3.pE();
            }
            if (bl2 || bl3) {
                iE3.pF();
            }
        }
    }

    public void a(aGa aGa2, int n2, int n3) {
        if (this.AZ != null) {
            this.AZ.rE();
            this.getElements().remove(this.AZ);
            this.AZ = null;
        }
        if (aGa2 != null) {
            this.AZ = (HJ)((HJ)new HJ(250, 400, () -> this.a((aGa)null, 0, 0)).a(new Ku(n2), new Ku(n3 + 10))).bT("right-click-right-margin");
            this.AZ.a(() -> this.b(aGa2), new zu[]{((zt)new zt().bT("friends-menu-friends-rc-anchor")).d(new zu[]{new Ae(gP.vw).bT("friends-menu-friends-rc-send"), new Ah(LC.b("Send Message", new Object[0])).bT("friends-menu-friends-rc-text")})});
            this.AZ.FZ();
            boolean bl2 = aGa2.isFavorite();
            this.AZ.a(() -> db.getInstance().eZ().n(aGa2), new zu[]{((zt)new zt().bT("friends-menu-friends-rc-anchor")).d(new zu[]{new Ae(bl2 ? gP.vy : gP.vx).bT("friends-menu-friends-rc-fav"), new Ah(bl2 ? LC.b("Unfavorite", new Object[0]) : LC.b("Favorite", new Object[0])).bT("friends-menu-friends-rc-text")})});
            aHT aHT2 = db.getInstance().fl().Ru();
            if (aHT2 == null || aHT2.bza().getUuid().equals(Launch.BADLION_UUID) && aHT2.O(aGa2.getUuid()) == null) {
                this.AZ.FZ();
                this.AZ.a(() -> db.jp.l(() -> db.getInstance().fl().Rx().l(aGa2.getUuid())), new zu[]{((zt)new zt().bT("friends-menu-friends-rc-anchor")).d(new zu[]{new Ae(gP.wx).bT("friends-menu-friends-rc-fav"), new Ah(LC.b("Invite to Party", new Object[0])).bT("friends-menu-friends-rc-text")})});
            } else if (aHT2.bza().getUuid().equals(Launch.BADLION_UUID) && aHT2.O(aGa2.getUuid()) != null) {
                this.AZ.FZ();
                this.AZ.a(() -> db.jp.l(() -> db.getInstance().fl().Rx().m(aGa2.getUuid())), new zu[]{((zt)new zt().bT("friends-menu-friends-rc-anchor")).d(new zu[]{new Ae(gP.wA).bT("friends-menu-friends-rc-remove"), new Ah(LC.b("Kick from party", new Object[0])).bT("friends-menu-friends-rc-text")})});
            }
            if (aGa2.getServer() != null && !aGa2.getServer().isEmpty()) {
                this.AZ.FZ();
                this.AZ.a(() -> {
                    String string = aGa2.getServer();
                    if (string != null && !string.isEmpty()) {
                        db.minecraft.k(db.jd.abP().a(db.jd.abP().acM(), string, false));
                    }
                }, new zu[]{((zt)new zt().bT("friends-menu-friends-rc-anchor")).d(new zu[]{new Ae(gP.vz).bT("friends-menu-friends-rc-connect"), new Ah(LC.b("Connect To Server", new Object[0])).bT("friends-menu-friends-rc-text")})});
            }
            this.AZ.FZ();
            this.AZ.a(() -> db.getInstance().eZ().m(aGa2), new zu[]{((zt)new zt().bT("friends-menu-friends-rc-anchor")).d(new zu[]{new Ae(gP.wr).bT("friends-menu-friends-rc-remove"), new Ah(LC.b("Remove Friend", new Object[0])).bT("friends-menu-friends-rc-text")})});
            this.p(this.AZ);
            this.AZ.k(this);
            this.AZ.Bl();
        }
    }

    @Override
    protected void open() {
        super.open();
        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Friends").Qr());
    }

    static /* synthetic */ KV a(im im2) {
        return im2.ko;
    }

    static /* synthetic */ void b(im im2) {
        im2.pn();
    }

    static /* synthetic */ a c(im im2) {
        return im2.Ba;
    }

    static /* synthetic */ DR d(im im2) {
        return im2.AV;
    }

    static /* synthetic */ DR e(im im2) {
        return im2.AU;
    }

    static /* synthetic */ zt f(im im2) {
        return im2.AX;
    }

    static /* synthetic */ zV g(im im2) {
        return im2.AW;
    }

    private static enum a {
        FRIENDS,
        REQUESTS;

    }
}

