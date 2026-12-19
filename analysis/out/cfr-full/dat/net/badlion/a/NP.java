/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.Es;
import net.badlion.a.FW;
import net.badlion.a.JV;
import net.badlion.a.Kg;
import net.badlion.a.LC;
import net.badlion.a.Yq;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.asw;
import net.badlion.a.ayS;
import net.badlion.a.db;
import net.badlion.a.gG;
import net.badlion.a.gP;
import net.badlion.a.gz;
import net.badlion.a.mx;
import net.badlion.a.nc;
import net.badlion.a.nh;
import net.badlion.a.nj;
import net.badlion.a.nk;
import net.badlion.a.nl;
import net.badlion.a.nt;
import net.badlion.a.oK;
import net.badlion.a.qS;
import net.badlion.a.yM;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.a.zw;
import net.badlion.clientcommon.util.bo;

public class np
extends mx {
    public static ayS Ge = null;
    public static Yv Gf = Yv.ALL;
    private final gz DP = new gz();
    private List<nt> Gg;
    private Set<ayS> Gh;
    private boolean Gi = false;
    private zt GX = null;

    public np() {
        this.zy().bg(false);
        this.zy().bf(true);
        this.ak(false);
        this.aT(true);
    }

    @Override
    protected void open() {
        if (db.getInstance().fu().hz().isTrue() && asw.isOnSkyblock()) {
            db.getInstance().fI().a(oK.class, false);
        }
        super.open();
        if (Ge != null && db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo() == nc.Gm) {
            this.a(Ge);
        }
    }

    @Override
    public void ah(boolean bl2) {
        if (this.Gx == null) {
            zu[] zuArray = new zu[1];
            this.Gy = (zt)((zt)new zt().bT("blc4-cmm-mods-container-main")).y(this.rK());
            zuArray[0] = this.Gy;
            this.Gx = (zt)((zt)new zt().bT("lite-cmm-mods-container-anchor")).d(zuArray);
        }
        this.rW();
        this.se();
        this.GA = null;
        this.Gw.y(this.Gx);
        if (bl2) {
            this.Gx.k(this);
            this.Gw.Bl();
        }
        this.BI.Eg().cf(this.Gp);
        this.Gr = null;
        this.Gs = "";
        if (bl2) {
            nc.Gl = null;
            Ge = null;
        }
        this.BI.Eg().cb(true);
    }

    @Override
    protected Es<?> rJ() {
        zu[] zuArray = new zu[1];
        this.Gw = (zt)new zt().bT("cmm-mods-container");
        zuArray[0] = this.Gw;
        return (Es)new nh(false, true).d(zuArray);
    }

    @Override
    public void sa() {
        zu<?> zu2 = this.Gy.getChildren().get(0);
        List<zu<?>> list = zu2.getChildren();
        for (zu<?> zu3 : list) {
            zu3.an(true);
        }
        zu2.Bi();
        this.b(zu2);
        zu2.Bl();
    }

    @Override
    protected zu<?> rK() {
        Object t2 = new Ab().bT("cmm-mods-container-dragdrop");
        if (db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
            ((zu)t2).bT("cmm-compact-mods-container-dragdrop");
        }
        this.b((zu<?>)t2);
        return t2;
    }

    private void b(zu<?> zu2) {
        this.Gg = new ArrayList<nt>();
        this.Gh = new HashSet<ayS>();
        for (bo object : db.getInstance().getActiveModProfile().getModCategories().bCi()) {
            this.a(object);
        }
        Collections.sort(this.Gg);
        for (nt nt2 : this.Gg) {
            zu2.y(nt2.b(this));
        }
    }

    @Override
    protected void a(bo bo2) {
        for (Yq yq2 : bo2.bCp()) {
            if (!this.Go.contains(yq2) || Gf != Yv.ALL && !yq2.getModFilters().contains(Gf)) continue;
            ayS ayS2 = yq2.getSection();
            bo bo3 = yq2.getCategory();
            if (bo3 == null) {
                bo3 = db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCj();
            }
            if (ayS2 != null) {
                if (this.sg().isEmpty()) {
                    if (!this.Gh.add(ayS2)) continue;
                    this.Gg.add(new nk(ayS2));
                    continue;
                }
                this.Gg.add(new nj(yq2, bo3, true));
                continue;
            }
            this.Gg.add(new nj(yq2, bo3, false));
        }
    }

    @Override
    protected FW a(Yq yq2, bo bo2) {
        return new nl(this, yq2, bo2);
    }

    @Override
    protected void qr() {
        super.qr();
        this.DP.render();
    }

    @Override
    public boolean e(int n2, int n3, boolean bl2) {
        boolean bl3 = super.e(n2, n3, bl2);
        this.DP.c(n2, n3, bl3 || this.H(n2, n3));
        return bl3;
    }

    @Override
    public boolean p(int n2, int n3, int n4) {
        boolean bl2 = super.p(n2, n3, n4);
        if (!bl2 && !this.H(n2, n3)) {
            this.DP.z(n2, n3);
        }
        return bl2;
    }

    @Override
    public gG.a B(int n2, int n3) {
        gG.a a2 = super.B(n2, n3);
        if (a2 == null) {
            a2 = this.DP.B(n2, n3);
        }
        return a2;
    }

    @Override
    protected void a(Ys ys2) {
        if (ys2.isShouldUseSettingsCategorySquares()) {
            this.rW();
            return;
        }
        super.a(ys2);
        ((nh)this.FJ).ss();
    }

    @Override
    public void aQ(String string) {
        if (this.GX == null) {
            this.GX = (zt)((zt)((zt)((zt)((zt)((zt)new zt().a(new JV(zw.b.COLUMN, zw.c.FLEX_START, zw.d.HIDDEN, zw.d.SCROLL))).K(1.0f)).Z(12.0f)).L(false)).K(false)).b(new Kg());
            this.FJ.st().y(this.GX);
        }
        this.GX.y((zu<?>)new AO("lite-center-igm-filter-button-to", string).f(() -> {
            Ys ys2;
            boolean bl2;
            Yq yq2 = this.GA;
            boolean bl3 = bl2 = yq2 != null;
            if (bl2 && (ys2 = (Ys)yq2).isShouldUseSettingsCategorySquares()) {
                ys2.setCurrentCategoryShown(string);
                this.d(yq2);
                return;
            }
            this.aT(string);
        }));
        this.GX.Bb();
    }

    @Override
    public void d(Yq yq2) {
        if (yq2 == null || !yq2.hasModOptions()) {
            return;
        }
        super.d(yq2);
        Ge = null;
    }

    public void a(ayS ayS2) {
        super.se();
        zu[] zuArray = new zu[2];
        zuArray[0] = ((Ab)((Ab)new Ab().bT("cmm-mod-options-header-main")).bT("lite-cmm-mod-options-header-main")).d(new zu[]{((zt)new zt().bT("lite-cmm-mod-options-header")).d(new zu[]{new AC("lite-cmm-mod-options-header-back", gP.wN).f(() -> this.ah(true)), new Ah(ayS2.getName()).bT("cmm-mod-options-header-title"), new Ah(" | " + LC.translate(ayS2.getDescription(), new Object[0])).bT("cmm-mod-options-desc")})});
        this.GC = (zV)new zV().bT("cmm-mod-category-squares-options-search");
        zuArray[1] = this.GC;
        this.GB = (zt)((zt)new zt().bT("cmm-mod-options")).d(zuArray);
        ArrayList<nj> arrayList = new ArrayList<nj>();
        bo bo2 = db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCj();
        for (Yq object : ayS2.bnc()) {
            arrayList.add(new nj(object, bo2));
        }
        Collections.sort(arrayList);
        for (nj nj2 : arrayList) {
            nl nl2 = new nl(true, this, nj2.sy(), nj2.getCategory());
            this.GC.a(new zV.a(nj2.getDisplayName(), nl2));
        }
        if (this.Gx != null) {
            this.Gx.rE();
            this.Gw.getChildren().remove(this.Gx);
        }
        this.Gw.y(this.GB);
        this.GB.k(this);
        this.Gw.Bl();
        this.rW();
        this.BI.Eg().cf("");
        Ge = ayS2;
        nc.Gm = db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo();
    }

    @Override
    protected zu<?> g(Yq yq2) {
        return null;
    }

    @Override
    protected zu<?> h(Yq yq2) {
        return new AC("lite-mod-options-info-mod-help", gP.vD).f(() -> db.minecraft.dI(yq2.getWikiUrl()));
    }

    @Override
    protected zu<?> a(Ys ys2, zu<?> zu2) {
        return ((Ab)((Ab)new Ab().bT("cmm-mod-options-header-main")).bT("lite-cmm-mod-options-header-main")).d(new zu[]{((zt)new zt().bT("lite-cmm-mod-options-header")).d(new zu[]{new AC("lite-cmm-mod-options-header-back", gP.wN).f(() -> {
            At.a a2 = ys2.getCustomBackButtonCallback();
            if (a2 != null) {
                a2.onClick();
                return;
            }
            if (ys2.isShouldUseSettingsCategorySquares() && !ys2.getCurrentCategoryShown().isEmpty()) {
                ys2.setCurrentCategoryShown("");
                this.d(ys2);
                return;
            }
            ayS ayS2 = ys2.getSection();
            if (ys2.getSection() != null) {
                nc.Gl = null;
                this.a(ayS2);
                return;
            }
            this.ah(true);
        }), new Ah(ys2.getDisplayName() + (!ys2.getCurrentCategoryShown().isEmpty() ? " - " + ys2.getCurrentCategoryShown() : "")).bT("cmm-mod-options-header-title"), zu2, (zu)((Ah)new Ah("| " + LC.translate(ys2.getDescription(), new Object[0])).bT("cmm-mod-options-desc")).oc(), this.k(ys2)})});
    }

    @Override
    protected zu<?> b(Ys ys2, zu<?> zu2) {
        return ((Ab)new Ab().bT("lite-cmm-mod-options-footer-container")).d(new zu[]{((AO)new AO(LC.b("Reset Mod", new Object[0])).bT("cmm-mod-options-footer-reset-btn")).f(() -> {
            if (!ys2.isShouldUseSettingsCategorySquares() || !ys2.getCurrentCategoryShown().isEmpty()) {
                // empty if block
            }
            qS qS2 = new qS(ys2);
            db.getInstance().fI().a((yM)qS2, true);
        }), zu2});
    }

    private void rW() {
        if (!this.Gi) {
            this.rL();
            ((nh)this.FJ).sr();
            ((nh)this.FJ).ss();
            if (this.FJ.st().isRegistered()) {
                this.FJ.st().Bl();
            }
        }
        this.Gi = true;
    }

    @Override
    public void rL() {
        super.aj(true);
        this.Gi = false;
        if (this.GX != null) {
            this.GX.getChildren().forEach(zu::rE);
            this.GX.Bi();
            this.GX = null;
        }
    }

    @Override
    public void sd() {
        List<Yq> list = db.getInstance().getWrapper().getActiveModProfile().getAllMods();
        this.Go.clear();
        String string = this.sg();
        for (Yq yq2 : list) {
            if (!this.d(yq2, string)) continue;
            this.Go.add(yq2);
        }
    }
}

