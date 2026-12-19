/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ac;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.DL;
import net.badlion.a.DM;
import net.badlion.a.DO;
import net.badlion.a.IR;
import net.badlion.a.JB;
import net.badlion.a.LC;
import net.badlion.a.YB;
import net.badlion.a.Yl;
import net.badlion.a._if;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.hY;
import net.badlion.a.hZ;
import net.badlion.a.ia;
import net.badlion.a.ib;
import net.badlion.a.ic;
import net.badlion.a.ie;
import net.badlion.a.ig;
import net.badlion.a.ih;
import net.badlion.a.ii;
import net.badlion.a.ij;
import net.badlion.a.ik;
import net.badlion.a.il;
import net.badlion.a.nd;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.zf;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class hX
extends yM {
    private static final String Aw = db.jl.a("welcome-fps", "blc/textures/gui/firsttime/fps_boost.png", true, true, true);
    private static final String uG = db.jl.a("welcome-cosmetics", "blc/textures/gui/firsttime/cosmetics.png", true, true, true);
    private static final String Ax = db.jl.a("welcome-more-features", "blc/textures/gui/firsttime/more_features.png", true, true, true);
    public static final String Ay = db.jl.a("welcome-transparent-theme", "blc/textures/gui/firsttime/transparent_themee.png", true, true, true);
    public static final String Az = db.jl.a("welcome-transparent-dark-theme", "blc/textures/gui/firsttime/transparent_dark_themee.png", true, true, true);
    private static final String AA = db.jl.a("welcome-sidebar-square-dark", "blc/textures/gui/firsttime/tr_dark_square.png", true, true, true);
    private static final String AB = db.jl.a("welcome-sidebar-dark", "blc/textures/gui/firsttime/tr_dark_list.png", true, true, true);
    private static final String AC = db.jl.a("welcome-center-dark", "blc/textures/gui/firsttime/tr_dark_center.png", true, true, true);
    private static final String AD = db.jl.a("welcome-sidebar-square-transparent", "blc/textures/gui/firsttime/tr_square.png", true, true, true);
    private static final String AE = db.jl.a("welcome-sidebar-transparent", "blc/textures/gui/firsttime/tr_list.png", true, true, true);
    private static final String AF = db.jl.a("welcome-center-transparent", "blc/textures/gui/firsttime/tr_center.png", true, true, true);
    private final zu<?> AG;
    private IR AH = db.getInstance().fI().zX().HX();
    private nd AI = db.getInstance().fu().hl();
    private YB AJ = null;
    private a AK;

    public hX() {
        this(a.WELCOME);
    }

    public hX(a a2) {
        this.aI(false);
        this.g(yQ.Aj());
        this.AK = a2;
        this.TW = db.getInstance().fI().zX().cD("Dark");
        this.aN(true);
        this.aM(true);
        zu[] zuArray = new zu[2];
        zuArray[0] = new Ac().BV();
        this.AG = ((Ab)new Ab().bT("tutorial-menu-content-container")).l(this.getContent());
        zuArray[1] = ((zt)new zt().bT("tutorial-menu-content-wrapper")).y(this.AG);
        Object t2 = ((zt)new zt().bT("tutorial-menu-main-anchor")).d(zuArray);
        this.c(new zu[]{t2});
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private List<zu<?>> getContent() {
        ArrayList arrayList = new ArrayList();
        switch (this.AK) {
            case WELCOME: {
                arrayList.add(this.pe());
                break;
            }
            case THEME: {
                arrayList.add(this.pf());
                break;
            }
            case LAYOUT: {
                arrayList.add(this.pg());
                break;
            }
            case PROFILES: {
                arrayList.add(this.ph());
                break;
            }
            case FINISH: {
                arrayList.add(this.pi());
            }
        }
        arrayList.add(this.pc());
        if (this.AK != a.FINISH) {
            arrayList.add(this.pd());
        }
        if (this.AK == a.FINISH) {
            zf zf2 = db.getInstance().fI().Af();
            zf2.al(3.0f);
            zf2.c(400, 30.0f);
        }
        return arrayList;
    }

    private zu<?> pc() {
        String string = LC.b("Next", new Object[0]);
        if (this.AK == a.WELCOME || this.AK == a.FINISH) {
            string = LC.b("Get Started!", new Object[0]);
        }
        return ((AO)new AO(string).f(new hY(this))).bT("tutorial-menu-button");
    }

    private zu<?> pd() {
        String string = LC.b("Skip this step", new Object[0]);
        if (this.AK == a.WELCOME) {
            string = LC.b("Skip Tutorial", new Object[0]);
        }
        return ((AO)new AO(string).f(new ie(this))).bT("tutorial-menu-button-small");
    }

    private zu<?> pe() {
        return ((zt)new zt().bT("tutorial-menu-step-container")).d(new zu[]{new Ah(LC.b("Welcome to Badlion Client {0}", "4.4")).bT("tutorial-menu-step-text"), ((zt)new zt().bT("tutorial-menu-step-content-container")).d(new zu[]{((zt)new zt().bT("tutorial-menu-step-content-column-container")).d(new zu[]{((Ab)new Ab().bT("tutorial-menu-step-image-text-container")).y((zu<?>)new Ah(LC.b("Over 70 Built In Mods", new Object[0])).bT("tutorial-menu-step-image-text")), new Ae(Ay).bT("tutorial-menu-step-1-image")}), ((zt)new zt().bT("tutorial-menu-step-content-column-container")).d(new zu[]{((Ab)new Ab().bT("tutorial-menu-step-image-text-container")).y((zu<?>)new Ah(LC.b("Cosmetics", new Object[0])).bT("tutorial-menu-step-image-text")), new Ae(uG).bT("tutorial-menu-step-1-image")}), ((zt)new zt().bT("tutorial-menu-step-content-column-container")).d(new zu[]{((Ab)new Ab().bT("tutorial-menu-step-image-text-container")).y((zu<?>)new Ah(LC.b("FPS Improvements", new Object[0])).bT("tutorial-menu-step-image-text")), new Ae(Aw).bT("tutorial-menu-step-1-image")}), ((zt)new zt().bT("tutorial-menu-step-content-column-container")).d(new zu[]{((Ab)new Ab().bT("tutorial-menu-step-image-text-container")).y((zu<?>)new Ah(LC.b("And More", new Object[0])).bT("tutorial-menu-step-image-text")), new Ae(Ax).bT("tutorial-menu-step-1-image")})})});
    }

    private zu<?> pf() {
        return ((zt)new zt().bT("tutorial-menu-step-container")).d(new zu[]{new Ah(LC.b("Menu Style", new Object[0])).bT("tutorial-menu-step-text"), new Ah(LC.b("Choose your theme!", new Object[0])).bT("tutorial-menu-step-description-text"), ((zt)new zt().bT("tutorial-menu-step-content-container")).d(new zu[]{((DO)new DO(new aCN(-855051), LC.b("Transparent Theme", new Object[0]), Ay).f(new ig(this))).j(new _if(this)), ((DO)new DO(new aCN(-14737633), LC.b("Dark Theme", new Object[0]), Az).f(new ii(this))).j(new ih(this))})});
    }

    private zu<?> pg() {
        String string = AA;
        String string2 = AB;
        String string3 = AC;
        if (db.getInstance().fI().zX().HX() instanceof JB) {
            string = AD;
            string2 = AE;
            string3 = AF;
        }
        return ((zt)new zt().bT("tutorial-menu-step-container")).d(new zu[]{new Ah(LC.b("Mod Layouts", new Object[0])).bT("tutorial-menu-step-text"), new Ah(LC.b("Choose your menu style!", new Object[0])).bT("tutorial-menu-step-description-text"), ((zt)new zt().bT("tutorial-menu-step-content-container")).d(new zu[]{((DL)new DL(LC.b("Sidebar Square Menu", new Object[0]), string).j(new ik(this))).f(new ij(this)), ((DL)new DL(LC.b("Sidebar List Menu", new Object[0]), string2).j(new hZ(this))).f(new il(this)), ((DL)new DL(LC.b("Center Menu", new Object[0]), string3).j(new ib(this))).f(new ia(this))})});
    }

    private zu<?> ph() {
        zu[] zuArray = new zu[3];
        zuArray[0] = new Ah(LC.b("Mod Profiles", new Object[0])).bT("tutorial-menu-step-text");
        zuArray[1] = new Ah(LC.b("Get started with a pre-configured mod profile!", new Object[0])).bT("tutorial-menu-step-description-text");
        zt zt2 = (zt)new zt().bT("tutorial-menu-step-content-container");
        zuArray[2] = zt2;
        zt zt3 = (zt)((zt)new zt().bT("tutorial-menu-step-container")).d(zuArray);
        for (YB yB2 : db.getInstance().getModProfileManager().aop()) {
            zt2.y(new DM(this, yB2));
        }
        zt3.y((zu<?>)new Ah(LC.b("Note: You can always create and customize your mod profiles directly in game at any point in time.", new Object[0])).bT("tutorial-menu-step-description-text"));
        return zt3;
    }

    private zu<?> pi() {
        return ((zt)new zt().bT("tutorial-menu-step-container")).d(new zu[]{new Ah(LC.b("Congrats! You are setup!", new Object[0])).bT("tutorial-menu-step-text"), new Ah(LC.b("You can now start using our client and enjoy all its features.", new Object[0])).bT("tutorial-menu-step-description-text")});
    }

    private void Z(boolean bl2) {
        switch (this.AK) {
            case WELCOME: {
                if (bl2 && !db.eX()) {
                    this.AK = a.THEME;
                    break;
                }
                qk qk2 = new qk(LC.b("Are you sure?", new Object[0]), LC.b("Are you sure you want to skip this tutorial? You will still be able to change all these settings individually through the menus.", new Object[0]), LC.b("I am sure", new Object[0]), LC.b("Cancel", new Object[0]), new ic(this));
                db.getInstance().fI().a((yM)qk2, true);
                break;
            }
            case THEME: {
                if (bl2) {
                    db.getInstance().fI().zX().cE(this.AH.getName());
                    db.getInstance().fu().O(this.AH.getName());
                    db.getInstance().fB();
                }
                this.AK = a.LAYOUT;
                break;
            }
            case LAYOUT: {
                List<YB> list;
                if (bl2) {
                    db.getInstance().fu().a(this.AI);
                }
                if ((list = db.getInstance().getModProfileManager().wa()).size() > 1 || !list.get(0).getName().equals("Vanilla")) {
                    this.AK = a.FINISH;
                    break;
                }
                this.AK = a.PROFILES;
                break;
            }
            case PROFILES: {
                if (bl2 && this.AJ != null) {
                    db.getInstance().getModProfileManager().b(this.AJ, (Yl)null);
                }
                this.AK = a.FINISH;
                break;
            }
            case FINISH: {
                db.getInstance().fu().ho();
                db.getInstance().fu().x(false);
                db.getInstance().fu().w(true);
                db.getInstance().fB();
                this.close();
                db.getInstance().fI().k(yQ.Aj());
                return;
            }
        }
        this.pj();
    }

    private void pj() {
        for (zu<?> zu2 : this.AG.getChildren()) {
            zu2.rE();
        }
        this.AG.getChildren().clear();
        this.AG.l(this.getContent());
        for (zu<?> zu2 : this.AG.getChildren()) {
            zu2.k(this);
        }
        this.AG.Bl();
    }

    public IR pk() {
        return this.AH;
    }

    public void au(String string) {
        this.AH = db.getInstance().fI().zX().cD(string);
    }

    public nd pl() {
        return this.AI;
    }

    public void b(nd nd2) {
        this.AI = nd2;
    }

    public YB pm() {
        return this.AJ;
    }

    public void a(YB yB2) {
        this.AJ = yB2;
    }

    static /* synthetic */ void a(hX hX2, boolean bl2) {
        hX2.Z(bl2);
    }

    public static enum a {
        WELCOME,
        THEME,
        LAYOUT,
        PROFILES,
        FINISH;

    }
}

