/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.badlion.a.AI;
import net.badlion.a.AO;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.CX;
import net.badlion.a.Ci;
import net.badlion.a.Cj;
import net.badlion.a.Ck;
import net.badlion.a.EN;
import net.badlion.a.Fg;
import net.badlion.a.JW;
import net.badlion.a.LC;
import net.badlion.a.aCU;
import net.badlion.a.aNH;
import net.badlion.a.dP;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.gm;
import net.badlion.a.kk;
import net.badlion.a.kl;
import net.badlion.a.km;
import net.badlion.a.kn;
import net.badlion.a.ko;
import net.badlion.a.kp;
import net.badlion.a.yM;
import net.badlion.a.yX;
import net.badlion.a.zV;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.a.zw;

public abstract class kj
extends yM {
    private dP Cy;
    private zV BX;
    private final List<Cj> Cz = new ArrayList<Cj>();
    private int CA;
    private String CB;
    private Fg<?> CC;
    private Fg<?> CD;
    private EN<?> CE;
    private Ae<?> CF;
    private Ah<?> CG;
    private Ck CI;
    private final Set<String> BQ;
    private final aNH type;
    private zt CJ;

    public kj(aNH aNH2) {
        Object v14;
        String string;
        this.aM(true);
        this.BQ = db.getInstance().fu().hi();
        this.type = aNH2;
        switch (aNH2) {
            case EMOTE: {
                this.CB = LC.b("Emote", new Object[0]);
                string = LC.b("Emotes", new Object[0]);
                this.Cy = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
                break;
            }
            case SPRAY: {
                this.CB = LC.b("Spray", new Object[0]);
                string = LC.b("Sprays", new Object[0]);
                this.Cy = db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
                break;
            }
            default: {
                return;
            }
        }
        this.Cy.validate();
        String string2 = this.Cy.U(this.CA);
        String string3 = this.Cy.T(string2);
        String string4 = this.aH(string2);
        this.aI(string2);
        zu<?> zu2 = null;
        Ab ab2 = (Ab)new Ab().bT("abstract-cosmetic-menu-container");
        zu[] zuArray = new zu[2];
        zuArray[0] = new Aa();
        zt zt2 = (zt)new zt().bT("abstract-cosmetic-menu-main-container");
        zu[] zuArray2 = new zu[2];
        Ab ab3 = (Ab)new Ab().bT("abstract-cosmetic-menu-left-container");
        zu[] zuArray3 = new zu[5];
        zuArray3[0] = ((zt)new zt().bT("abstract-cosmetic-menu-left-title-container")).d(new zu[]{new Ah(LC.b("Current {0}", this.CB)).bT("abstract-cosmetic-menu-left-title")});
        zuArray3[1] = new CX().bT("abstract-cosmetic-menu-divider");
        zu[] zuArray4 = new zu[2];
        zu[] zuArray5 = new zu[2];
        zu[] zuArray6 = new zu[1];
        this.CF = ((Ae)new Ae(string4).bT("abstract-cosmetic-menu-current-cosmetic-icon")).bx(true);
        zuArray6[0] = this.CF;
        zuArray5[0] = ((zt)new zt().bT("abstract-cosmetic-menu-current-cosmetic-icon-container")).d(zuArray6);
        this.CG = (Ah)new Ah(string3 != null ? string3 : "").bT("abstract-cosmetic-menu-current-cosmetic-name");
        zuArray5[1] = this.CG;
        zuArray4[0] = ((zt)new zt().bT("abstract-cosmetic-menu-current-cosmetic-container")).d(zuArray5);
        zu[] zuArray7 = new zu[3];
        zuArray7[0] = ((AO)new AO(LC.b("Remove", new Object[0])).bT("abstract-cosmetic-menu-current-cosmetic-remove-btn")).f(new kk(this));
        this.CC = (Fg)new Fg("abstract-cosmetic-menu-current-cosmetic-keybind", LC.b("{0} Keybind", this.CB), this.Cy.R(this.CA), this.CB).bT("abstract-cosmetic-menu-current-cosmetic-keybind-element");
        zuArray7[1] = this.CC;
        zuArray7[2] = this.Cy.S(this.CA) != null ? (this.CD = (Fg)new Fg("abstract-cosmetic-menu-current-auto-cosmetic-keybind", LC.b("Auto Keybind", this.CB), this.Cy.S(this.CA), this.CB).bT("abstract-cosmetic-menu-current-auto-cosmetic-keybind")) : null;
        this.CJ = (zt)((zt)new zt().bT("abstract-cosmetic-menu-current-cosmetic-manage-container")).d(zuArray7);
        zuArray4[1] = this.CJ;
        zuArray3[2] = ((zt)new zt().bT("abstract-cosmetic-menu-left-icon-keybinds")).d(zuArray4);
        zu[] zuArray8 = new zu[1];
        this.CI = (Ck)new Ck(false, this.Cy, 3, new kl(this)).bT("abstract-cosmetic-menu-wheel");
        zuArray8[0] = this.CI;
        zuArray3[3] = ((zt)new zt().bT("abstract-cosmetic-menu-wheel-container")).d(zuArray8);
        zt zt3 = (zt)new zt().bT("abstract-cosmetic-menu-buy-container");
        zu[] zuArray9 = new zu[2];
        zuArray9[0] = new AI("abstract-cosmetic-menu-buy", gP.uD, LC.b("Buy {0}", string)).f(new km(this));
        if (this.type == aNH.EMOTE) {
            Object t2 = new AI("abstract-cosmetic-menu-buy", gP.vv, LC.b("Settings", new Object[0])).f(new kn(this));
            v14 = t2;
            zu2 = (zu<?>)t2;
        } else {
            v14 = null;
        }
        zuArray9[1] = v14;
        zuArray3[4] = zt3.d(zuArray9);
        zuArray2[0] = ab3.d(zuArray3);
        zu[] zuArray10 = new zu[4];
        zu[] zuArray11 = new zu[2];
        zuArray11[0] = new Ah(LC.b("Available {0}", string)).bT("abstract-cosmetic-menu-right-header-title");
        this.CE = (EN)new EN(new ko(this)).bT("abstract-cosmetic-menu-right-header-search");
        zuArray11[1] = this.CE;
        zuArray10[0] = ((zt)new zt().bT("abstract-cosmetic-menu-right-header-container")).d(zuArray11);
        zuArray10[1] = new CX().bT("abstract-cosmetic-menu-divider");
        this.BX = ((zV)new zV().bT("abstract-cosmetic-menu-right-elements-search-container")).n(this.qy());
        zuArray10[2] = ((Ab)new Ab().bT("abstract-cosmetic-menu-right-elements-container")).y(this.BX);
        zuArray10[3] = ((zt)new zt().bT("abstract-cosmetic-menu-right-footer-container")).d(new zu[]{new Fg("abstract-cosmetic-menu-right-wheel-keybind", LC.b("Wheel Keybind", new Object[0]), this.Cy.iQ(), this.CB).bT("abstract-cosmetic-menu-right-wheel-keybind"), new Fg("abstract-cosmetic-menu-right-emote-menu-keybind", LC.b("{0} Menu Keybind", this.CB), this.Cy.iR(), this.CB).bT("abstract-cosmetic-menu-right-emote-menu-keybind")});
        zuArray2[1] = ((zt)new zt().bT("abstract-cosmetic-menu-right-container")).d(zuArray10);
        zuArray[1] = zt2.d(zuArray2);
        Ab ab4 = (Ab)ab2.d(zuArray);
        ((zu)this.CI.CQ().a(zw.c.FLEX_START, zw.d.VISIBLE, zw.d.VISIBLE)).y((zu<?>)this.CI.CO().bT("abstract-cosmetic-menu-wheel-navigation"));
        this.CI.m(new kp(this));
        if (this.type == aNH.EMOTE) {
            this.bQ("emote-menu");
            this.a(1, new JW(LC.b("New Emote Settings", new Object[0]), LC.b("We added new options for emotes for you to use", new Object[0]), zu2));
        }
        this.p(ab4);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
        this.al(this.CA);
        this.a(new yX(zc.CENTER, 100L));
    }

    @Override
    protected void open() {
        super.open();
        if (this.Cy != null) {
            this.Cy.validate();
        }
    }

    private Collection<zV.a> qy() {
        this.Cz.clear();
        List<aCU> list = db.getInstance().eY().bsc().i(this.type);
        ArrayList<zV.a> arrayList = new ArrayList<zV.a>();
        for (String object : this.Cy.iU()) {
            if (!this.aG(object)) continue;
            String string = this.Cy.T(object);
            String string2 = this.aH(object);
            boolean bl3 = false;
            if (this.type == aNH.EMOTE) {
                int n2 = db.getInstance().fk().ac(object);
                Optional<aCU> optional = list.stream().filter(aCU2 -> aCU2.bru() == n2).findFirst();
                if (!optional.isPresent()) continue;
                aCU aCU3 = optional.get();
                bl3 = aCU3.isLocked();
            }
            Cj cj4 = new Cj(this.type, object, string, string2, this.BQ.contains(object), () -> this.aF(object), void_ -> this.aI(object), bl3);
            cj4.l(bl2 -> {
                if (Boolean.TRUE.equals(bl2)) {
                    this.BQ.add(object);
                } else {
                    this.BQ.remove(object);
                }
                this.BX.BN();
                this.BX.n(this.qy());
                this.BX.aK(this.CE.Eg().DU());
                db.getInstance().fB();
            });
            this.Cz.add(cj4);
        }
        this.Cz.sort((cj2, cj3) -> {
            if (cj2.isFavorite() && cj3.isFavorite()) {
                return 0;
            }
            if (cj2.isFavorite()) {
                return -1;
            }
            if (cj3.isFavorite()) {
                return 1;
            }
            return 0;
        });
        for (Cj cj5 : this.Cz) {
            arrayList.add(new zV.a(cj5.getName(), cj5));
        }
        return arrayList;
    }

    private void al(int n2) {
        this.CA = n2;
        int n3 = 0;
        for (Ci object2 : this.CI.CP()) {
            object2.setSelected(n3 == n2 % 6);
            ++n3;
        }
        String string = this.Cy.U(n2);
        String string2 = this.Cy.T(string);
        String string3 = this.aH(string);
        this.CG.ca(string2 != null ? string2 : "");
        this.CF.cb(string3);
        this.CC.Ex().e(this.Cy.R(n2));
        this.b(this.Cy.S(n2));
    }

    private void aF(String string) {
        String string2 = this.Cy.T(string);
        this.CG.ca(string2);
        for (Cj zu22 : this.Cz) {
            zu22.setSelected(zu22.CM().equals(string));
        }
        this.Cy.c(this.CA, string);
        this.b(this.Cy.S(this.CA));
        String string3 = this.aH(string);
        this.CF.cb(string3);
        Ci ci2 = this.CI.CP().get(this.CA % 6);
        ci2.Ca().cb(string3);
        ci2.Ce().ca(string2);
    }

    public abstract boolean aG(String var1);

    public abstract String aH(String var1);

    public abstract void aI(String var1);

    public abstract String qz();

    private void b(gm gm2) {
        if (gm2 != null) {
            if (this.CD == null) {
                this.CD = (Fg)new Fg("abstract-cosmetic-menu-current-auto-cosmetic-keybind", LC.b("Auto Keybind", this.CB), this.Cy.S(this.CA), this.CB).bT("abstract-cosmetic-menu-current-auto-cosmetic-keybind");
            }
            if (!this.CJ.getChildren().contains(this.CD)) {
                this.CJ.y(this.CD);
                this.CD.k(this);
                this.CJ.Bl();
            }
            this.CD.Ex().e(gm2);
        } else if (this.CD != null) {
            this.CD.rE();
            this.CJ.x(this.CD);
            this.CJ.Bl();
        }
    }

    static /* synthetic */ void a(kj kj2, String string) {
        kj2.aF(string);
    }

    static /* synthetic */ zV a(kj kj2) {
        return kj2.BX;
    }

    static /* synthetic */ dP b(kj kj2) {
        return kj2.Cy;
    }

    static /* synthetic */ void a(kj kj2, int n2) {
        kj2.al(n2);
    }
}

