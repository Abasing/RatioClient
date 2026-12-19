/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.Random;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Aq;
import net.badlion.a.Ay;
import net.badlion.a.CX;
import net.badlion.a.CY;
import net.badlion.a.Da;
import net.badlion.a.Es;
import net.badlion.a.Et;
import net.badlion.a.FA;
import net.badlion.a.FW;
import net.badlion.a.IH;
import net.badlion.a.Jc;
import net.badlion.a.Jd;
import net.badlion.a.LC;
import net.badlion.a.XR;
import net.badlion.a.YC;
import net.badlion.a.Yq;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aHj;
import net.badlion.a.db;
import net.badlion.a.gN;
import net.badlion.a.gP;
import net.badlion.a.mA;
import net.badlion.a.mB;
import net.badlion.a.mC;
import net.badlion.a.mD;
import net.badlion.a.my;
import net.badlion.a.mz;
import net.badlion.a.nc;
import net.badlion.a.yX;
import net.badlion.a.zV;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.mods.render.aB;
import net.badlion.clientcommon.util.bo;

public class mx
extends nc {
    protected final Es<?> FJ = this.rJ();

    public mx() {
        this.BI = this.FJ.sk();
        this.BI.B(this::aK);
        this.FJ.a(aHj.MODS);
        this.p(this.FJ);
        this.ah(false);
        this.zy().v(this.FJ);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.a(new yX(zc.CENTER, 100L));
    }

    @Override
    public void ah(boolean bl2) {
        if (this.Gx == null) {
            zu[] zuArray = new zu[1];
            this.Gy = (zt)((zt)new zt().bT("cmm-mods-container-main")).y(this.rK());
            zuArray[0] = this.Gy;
            this.Gx = (zt)((zt)new zt().bT("cmm-mods-container-anchor")).d(zuArray);
        }
        this.rL();
        this.FJ.aW(LC.b("Filters", new Object[0]));
        for (Yv yv2 : Yv.values()) {
            if (yv2 == Yv.HYPIXEL && !db.getInstance().fr().is1_8AndUp()) continue;
            this.a(yv2);
        }
        zu<?> zu2 = mx.ai(false);
        if (zu2 != null) {
            this.aO(false);
            this.FJ.st().y(zu2);
        }
        if (this.FJ.st().isRegistered()) {
            this.FJ.st().Bl();
        }
        super.ah(bl2);
    }

    public static zu<?> ai(boolean bl2) {
        String string;
        AC aC2;
        String string2;
        if (db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
            return null;
        }
        boolean bl3 = db.getInstance().getWrapper().getPermissions().contains("insider");
        int n2 = new Random(db.getInstance().getWrapper().getBadlionUUID().hashCode()).nextInt(3) + 1;
        String string3 = bl2 ? "mod-menu-ad" : "mod-menu-ad" + n2;
        String string4 = string2 = bl2 ? "premium-sales" : "premium-test";
        gN gN2 = bl2 || n2 == 1 ? (bl3 ? gP.zL : gP.zJ) : (n2 == 2 ? gP.zT : gP.zU);
        AC aC3 = aC2 = bl2 || n2 == 1 ? new AC() : new AC("center-igm-premium-upsell", gN2);
        if (db.getInstance().fh().bxS()) {
            string = ((Ab)new Ab().bT("lite-center-igm-premium-upsell-sale")).d(new zu[]{((zu)new Ae(gP.zS).a(Ae.a.VERTICAL)).bT("lite-center-igm-premium-upsell-sale-icon"), new Ah(LC.b("20% Sale", new Object[0])).bT("lite-center-igm-premium-upsell-sale-text")});
            if (bl2 || n2 == 1) {
                aC2.y((zu<?>)((Object)string));
            } else {
                aC2.a(0, (zu<?>)((Object)string));
            }
        }
        ((Ay)((Ay)((Ay)((zu)aC2.bE(true)).a(new Jc().a(Jd.NEW_USER))).bT(bl2 ? "left-center-igm-premium-upsell" : "center-igm-premium-upsell")).bV("premium+UpsellAd")).f(() -> {
            try {
                db.minecraft.dI(XR.a("https://store.badlion.net/category/premium", string2, "minecraft-client", string3));
            }
            catch (URISyntaxException uRISyntaxException) {
                db.minecraft.dI("https://store.badlion.net/category/premium");
            }
        });
        if (bl2 || n2 == 1) {
            string = bl3 ? LC.b("Premium+", new Object[0]) : LC.b("Premium", new Object[0]);
            aC2.y((zu<?>)((Ab)new Ab().bT("lite-center-igm-premium-upsell-icon-container")).d(new zu[]{new Ae(gN2).bT("lite-center-igm-premium-upsell-icon"), ((Ah)new Ah(string + LC.b(" Features", new Object[0])).N(true)).bT("lite-center-igm-premium-upsell-title"), bl2 ? ((Ah)new Ah(LC.b(db.getInstance().fh().bxQ(), new Object[0])).N(true)).bT("left-lite-center-igm-premium-upsell-text") : null}));
        }
        if (!bl2 && n2 == 1) {
            aC2.y((zu<?>)((Ab)new Ab().bT("lite-center-igm-premium-upsell-text-container")).d(new zu[]{((Ah)new Ah(LC.b(db.getInstance().fh().bxQ(), new Object[0])).N(true)).bT("lite-center-igm-premium-upsell-text")}));
        }
        return aC2;
    }

    @Override
    public void d(Yq yq2) {
        super.se();
        String string = yq2.isEnabled() ? LC.b("Enabled", new Object[0]) : LC.b("Disabled", new Object[0]);
        String string2 = yq2.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
        Ys ys2 = (Ys)yq2;
        String string3 = ys2.isShouldUseSettingsCategorySquares() && ys2.getCurrentCategoryShown().isEmpty() ? "cmm-mod-category-squares-options-search" : "cmm-mod-options-search";
        Object t2 = ((AO)new AO(string).bT(string2)).f(() -> {
            if (!yq2.isForceDisabled() && !yq2.isForceEnabled()) {
                yq2.setEnabled(!yq2.isEnabled());
                this.d(yq2);
                this.Gx = null;
            }
        });
        this.a(yq2, (Aq<?>)t2);
        YC yC2 = db.getInstance().getModProfileManager();
        boolean bl2 = false;
        boolean bl3 = false;
        if (!db.getInstance().fu().a(yq2)) {
            if (yq2 instanceof aB || yC2.aok().containsKey(yq2.getClass())) {
                bl2 = true;
            } else if (yC2.v(yq2.getClass()) && !db.getInstance().fu().c(yq2)) {
                bl3 = true;
            }
        }
        zu<?> zu2 = null;
        if (bl2 || bl3) {
            zu2 = (zu<?>)((Ab)new Ab().bT("cmm-new-mod-tag-container")).d(new zu[]{new Ah(bl2 ? LC.b("New", new Object[0]) : LC.b("Updated", new Object[0])).bT("cmm-new-mod-tag-container-text")});
        }
        zu[] zuArray = new zu[3];
        zuArray[0] = this.a(ys2, zu2);
        this.GC = (zV)new zV().bT(string3);
        zuArray[1] = this.GC;
        zuArray[2] = this.b(ys2, (zu<?>)t2);
        this.GB = (zt)((zt)new zt().bT("cmm-mod-options")).d(zuArray);
        this.l(yq2);
        this.rL();
        this.FJ.aW(LC.b("Go To", new Object[0]));
        this.a((Ys)yq2);
        if (this.Gx != null) {
            this.Gx.rE();
            this.Gw.getChildren().remove(this.Gx);
        }
        this.Gw.y(this.GB);
        this.GB.k(this);
        this.Gw.Bl();
        this.FJ.st().Bl();
        super.d(yq2);
    }

    protected Es<?> rJ() {
        zu[] zuArray = new zu[1];
        this.Gw = (zt)new zt().bT("cmm-mods-container");
        zuArray[0] = this.Gw;
        return (Es)new Et(LC.b("Filters", new Object[0])).d(zuArray);
    }

    protected FW a(Yq yq2, bo bo2) {
        return new FW(this, yq2, bo2, "cmm");
    }

    @Override
    protected zu<?> rK() {
        this.Gz = ((CY)new CY().bT("cmm-mods-container-dragdrop")).b(new mz(this)).c(new my(this));
        for (bo bo2 : db.getInstance().getActiveModProfile().getModCategories().bCi()) {
            this.a(bo2);
        }
        return this.Gz;
    }

    protected void a(bo bo2) {
        this.Gz.d(new Da(new FA(this, bo2)));
        if (bo2.isOpen()) {
            for (Yq yq2 : bo2.bCp()) {
                if (!this.Go.contains(yq2)) continue;
                this.Gz.d(new Da(this.a(yq2, bo2)).g(yq2.getClass()));
            }
        }
    }

    protected zu<?> a(Ys ys2, zu<?> zu2) {
        return ((Ab)new Ab().bT("cmm-mod-options-header-main")).d(new zu[]{((zt)new zt().bT("cmm-mod-options-header")).d(new zu[]{new Ah(ys2.getDisplayName() + (!ys2.getCurrentCategoryShown().isEmpty() ? " - " + ys2.getCurrentCategoryShown() : "")).bT("cmm-mod-options-header-title"), zu2, this.k(ys2)}), new Ah(LC.translate(ys2.getDescription(), new Object[0])).bT("cmm-mod-options-desc"), new CX().bT("cmm-mod-options-div")});
    }

    protected zu<?> b(Ys ys2, zu<?> zu2) {
        return ((Ab)new Ab().bT("cmm-mod-options-footer-container")).d(new zu[]{((AO)new AO(LC.b("Reset Mod", new Object[0])).bT("cmm-mod-options-footer-reset-btn")).f(new mA(this, ys2)), zu2});
    }

    public void rL() {
        this.aj(false);
    }

    public void aj(boolean bl2) {
        if (!this.FJ.st().isRegistered()) {
            return;
        }
        Iterator<zu<?>> iterator = this.FJ.st().getChildren().iterator();
        while (iterator.hasNext()) {
            zu<?> zu2 = iterator.next();
            if (zu2 instanceof Ah && !bl2) continue;
            zu2.rE();
            iterator.remove();
        }
    }

    public void a(Yv yv2) {
        this.FJ.st().y((zu<?>)new IH("center-igm-filter-tab", yv2.getTexture(), yv2.getName()).s(new mC(this, yv2)).f(new mB(this, yv2)));
    }

    protected void a(Ys ys2) {
        this.rL();
        this.FJ.aW(LC.b("Go To", new Object[0]));
        for (String string : this.GF.keySet()) {
            this.aQ(string);
        }
    }

    public void aQ(String string) {
        this.FJ.st().y((zu<?>)new IH("center-igm-filter-tab-to", (String)null, string).f(new mD(this, string)));
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        db.getInstance().fh().bxR();
    }

    public Es<?> rM() {
        return this.FJ;
    }
}

