/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.badlion.a.AB;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Aq;
import net.badlion.a.CX;
import net.badlion.a.CY;
import net.badlion.a.Da;
import net.badlion.a.Es;
import net.badlion.a.FZ;
import net.badlion.a.Fu;
import net.badlion.a.IH;
import net.badlion.a.LC;
import net.badlion.a.YC;
import net.badlion.a.Yq;
import net.badlion.a.Ys;
import net.badlion.a.aHj;
import net.badlion.a.ais;
import net.badlion.a.ayS;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.lB;
import net.badlion.a.mx;
import net.badlion.a.nc;
import net.badlion.a.nt;
import net.badlion.a.nu;
import net.badlion.a.nv;
import net.badlion.a.oK;
import net.badlion.a.oR;
import net.badlion.a.oV;
import net.badlion.a.qS;
import net.badlion.a.yM;
import net.badlion.a.yX;
import net.badlion.a.zV;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.mods.render.aB;
import net.badlion.clientcommon.util.bo;

public class oU
extends nc {
    private static oV Jy = oV.ALL;
    protected final Es<?> FJ = this.rJ();
    protected oV Jz = null;
    private List<nt> Gg;
    private Set<ayS> Gh;

    public oU() {
        this.BI = this.FJ.sk();
        this.BI.B(this::aK);
        this.FJ.a(aHj.MODS);
        this.p(this.FJ);
        this.ah(false);
        this.zy().bg(false);
        this.zy().bf(true);
        this.ak(false);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.a(new yX(zc.CENTER, 100L));
    }

    @Override
    public void ah(boolean bl2) {
        if (bl2) {
            this.sl();
        }
        if (this.Gx == null) {
            zu[] zuArray = new zu[1];
            this.Gy = (zt)((zt)new zt().bT("cmm-mods-container-main")).y(this.rN());
            this.Gy = (zt)((zt)new zt().bT("cmm-mods-container-main")).y(this.Gy);
            zuArray[0] = this.Gy;
            this.Gx = (zt)((zt)new zt().bT("lite-cmm-mods-container-anchor")).d(zuArray);
        }
        this.rL();
        for (oV oV2 : oV.getFilters()) {
            this.a(oV2);
        }
        zt zt2 = (zt)new zt().bT("skyblock-center-igm-filter-tab-btn-editgui-anchor");
        this.FJ.st().y(zt2);
        zu<?> zu2 = mx.ai(false);
        if (zu2 != null) {
            this.aO(false);
            zt2.y(zu2);
        }
        zt2.d(new zu[]{((AO)new AO(LC.b("Edit GUI", new Object[0])).f(() -> db.getInstance().fI().l(lB.qS()))).bT("skyblock-center-igm-filter-tab-btn-editgui")});
        if (this.FJ.st().isRegistered()) {
            this.FJ.st().Bl();
        }
        this.se();
        this.Gw.y(this.Gx);
        if (bl2) {
            this.GA = null;
            this.Gx.k(this);
            this.Gw.Bl();
            nc.Gl = null;
        }
        this.BI.Eg().cf(this.Gp);
        this.Gr = null;
        this.Gs = "";
    }

    @Override
    protected void open() {
        if (db.getInstance().fu().hz().isTrue()) {
            db.getInstance().fI().a(oK.class, false);
        }
        super.open();
        if (nc.Gl != null && db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo() == nc.Gm) {
            this.d(nc.Gl);
        }
    }

    @Override
    public void d(Yq yq2) {
        super.se();
        boolean bl2 = !(yq2 instanceof ais) || !((ais)yq2).getCurrentCategoryShown().isEmpty();
        String string = yq2.isEnabled() ? LC.b("Enabled", new Object[0]) : LC.b("Disabled", new Object[0]);
        String string2 = yq2.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
        Ys ys2 = (Ys)yq2;
        String string3 = ys2.isShouldUseSettingsCategorySquares() && ys2.getCurrentCategoryShown().isEmpty() ? "cmm-mod-category-squares-options-search" : "cmm-mod-options-search";
        Aq<?> aq2 = null;
        if (!(ys2 instanceof ais)) {
            aq2 = (Aq<?>)((AO)new AO(string).bT(string2)).f(() -> {
                if (!yq2.isForceDisabled() && !yq2.isForceEnabled()) {
                    yq2.setEnabled(!yq2.isEnabled());
                    this.d(yq2);
                    this.Gx = null;
                }
            });
        }
        this.a(yq2, aq2);
        YC yC2 = db.getInstance().getModProfileManager();
        boolean bl3 = false;
        boolean bl4 = false;
        if (!db.getInstance().fu().a(yq2)) {
            if (yq2 instanceof aB || yC2.aok().containsKey(yq2.getClass())) {
                bl3 = true;
            } else if (yC2.v(yq2.getClass()) && !db.getInstance().fu().c(yq2)) {
                bl4 = true;
            }
        }
        zu<?> zu2 = null;
        if (bl3 || bl4) {
            zu2 = (zu<?>)((Ab)new Ab().bT("cmm-new-mod-tag-container")).d(new zu[]{new Ah(bl3 ? LC.b("New", new Object[0]) : LC.b("Updated", new Object[0])).bT("cmm-new-mod-tag-container-text")});
        }
        this.GB = (zt)new zt().bT("cmm-mod-options");
        if (bl2) {
            this.GB.y(this.a(ys2, zu2));
        }
        this.GC = (zV)new zV().bT(string3);
        this.GB.y(this.GC);
        if (bl2) {
            this.GB.y(this.b(ys2, aq2));
        }
        this.a(yq2, Jy::shouldInclude);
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
        return (Es)new oR(true).d(zuArray);
    }

    private List<zV.a> uL() {
        ArrayList<zV.a> arrayList = new ArrayList<zV.a>();
        this.Gg = new ArrayList<nt>();
        this.Gh = new HashSet<ayS>();
        for (Yq object : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            if (object instanceof ais) continue;
            this.p(object);
        }
        Collections.sort(this.Gg);
        for (nt nt2 : this.Gg) {
            arrayList.add(new zV.a(nt2.getDisplayName(), nt2.b(this)));
        }
        return arrayList;
    }

    protected CY rN() {
        this.Gz = ((CY)new CY().bT("cmm-mods-container-dragdrop")).a((Da da2, Da da3, CY cY2) -> false).b((Da da2, Da da3, CY cY2) -> false).c((Da da2, Da da3, CY cY2) -> false);
        this.Gg = new ArrayList<nt>();
        this.Gh = new HashSet<ayS>();
        for (Yq object : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            if (object instanceof ais) continue;
            this.p(object);
        }
        Collections.sort(this.Gg);
        for (nt nt2 : this.Gg) {
            this.Gz.d(new Da(nt2.b(this)).g(nt2.getDisplayName()));
        }
        return this.Gz;
    }

    @Override
    protected boolean a(Da da2, Da da3) {
        return true;
    }

    protected void p(Yq yq2) {
        if (!this.Go.contains(yq2)) {
            return;
        }
        ayS ayS2 = yq2.getSection();
        bo bo2 = yq2.getCategory();
        if (bo2 == null) {
            bo2 = db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCj();
        }
        if (ayS2 != null) {
            if (this.sg().isEmpty()) {
                if (this.Gh.add(ayS2)) {
                    this.Gg.add(new nv(ayS2, true));
                }
            } else {
                this.Gg.add(new nu(yq2, bo2, true, true));
            }
        } else {
            this.Gg.add(new nu(yq2, bo2, false, true));
        }
    }

    protected zu<?> a(Ys ys2, zu<?> zu2) {
        return ((Ab)new Ab().bT("cmm-mod-options-header-main")).d(new zu[]{((zt)new zt().bT("cmm-mod-options-header")).d(new zu[]{new Ah(ys2.getDisplayName() + (!ys2.getCurrentCategoryShown().isEmpty() ? " - " + ys2.getCurrentCategoryShown() : "")).bT("cmm-mod-options-header-title"), zu2, this.k(ys2)}), new Ah(LC.translate(ys2.getDescription(), new Object[0])).bT("cmm-mod-options-desc"), new CX().bT("cmm-mod-options-div")});
    }

    public void a(ayS ayS2) {
        super.se();
        zu[] zuArray = new zu[2];
        zuArray[0] = ((Ab)((Ab)new Ab().bT("cmm-mod-options-header-main")).bT("lite-cmm-mod-options-header-main")).d(new zu[]{((zt)new zt().bT("lite-cmm-mod-options-header")).d(new zu[]{new AC("lite-cmm-mod-options-header-back", gP.wN).f(() -> {
            this.Jz = oV.NONE;
        }), new Ah(ayS2.getName()).bT("cmm-mod-options-header-title")}), new Ah(LC.translate(ayS2.getDescription(), new Object[0])).bT("cmm-mod-options-desc"), new CX().bT("cmm-mod-options-div")});
        this.GC = (zV)new zV().bT("cmm-mod-category-squares-options-search");
        zuArray[1] = this.GC;
        this.GB = (zt)((zt)new zt().bT("cmm-mod-options")).d(zuArray);
        ArrayList<nu> arrayList = new ArrayList<nu>();
        bo bo2 = db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCj();
        for (Yq object : ayS2.bnc()) {
            arrayList.add(new nu(object, bo2));
        }
        Collections.sort(arrayList);
        for (nu nu2 : arrayList) {
            Fu fu2 = new Fu(true, this, nu2.sy(), nu2.getCategory(), "lite", false);
            this.GC.a(new zV.a(nu2.getDisplayName(), fu2));
        }
        if (this.Gx != null) {
            this.Gx.rE();
            this.Gw.getChildren().remove(this.Gx);
        }
        this.Gw.y(this.GB);
        this.GB.k(this);
        this.Gw.Bl();
        this.BI.Eg().cf("");
    }

    @Override
    protected zu<?> g(Yq yq2) {
        return (zu)((AB)new AB("mod-options").f(() -> {
            nc.Gl = null;
            this.Jz = oV.NONE;
        })).R(8.0f);
    }

    protected zu<?> b(Ys ys2, zu<?> zu2) {
        Object t2 = ((Ab)new Ab().bT("cmm-mod-options-footer-container")).y((zu<?>)((AO)new AO(LC.b("Reset Mod", new Object[0])).bT("cmm-mod-options-footer-reset-btn")).f(() -> {
            qS qS2 = new qS(ys2);
            db.getInstance().fI().a((yM)qS2, true);
        }));
        if (zu2 != null) {
            ((zu)t2).y(zu2);
        }
        return t2;
    }

    public void rL() {
        if (!this.FJ.st().isRegistered()) {
            return;
        }
        Iterator<zu<?>> iterator = this.FJ.st().getChildren().iterator();
        while (iterator.hasNext()) {
            zu<?> zu2 = iterator.next();
            if (zu2 instanceof Ah) continue;
            zu2.rE();
            iterator.remove();
        }
    }

    public void a(oV oV2) {
        IH iH2 = (IH)new IH("center-igm-filter-tab", (String)null, oV2.getName()).s(() -> oV2 == Jy).f(() -> {
            Jy = oV2;
            if (this.GB == null) {
                this.Gy.Bj().Bz().nF();
            }
        });
        this.FJ.st().y(iH2);
        iH2.bT("skyblock-center-igm-filter-tab-btn");
    }

    @Override
    protected void a(FZ<?> fZ2) {
        fZ2.bT("skyblock-center-igm-container-settingscategory");
        for (zu<?> zu2 : fZ2.getChildren()) {
            if (zu2 instanceof Ah) {
                zu2.bT("lite-mods-container-mod-text");
                continue;
            }
            if (!(zu2 instanceof Ae)) continue;
            zu2.bT("lite-mods-container-mod-icon");
        }
    }

    @Override
    public void sa() {
        this.Jz = null;
    }

    @Override
    public boolean sc() {
        if (this.Jz != Jy) {
            Iterator<Object> iterator;
            if (this.Jz == null && nc.Gl != null) {
                boolean bl2 = true;
                if (nc.Gl instanceof ais && (!((Ys)((Object)(iterator = (ais)nc.Gl))).isShouldUseSettingsCategorySquares() || ((Ys)((Object)iterator)).getCurrentCategoryShown().isEmpty())) {
                    bl2 = false;
                }
                if (bl2) {
                    this.Jz = Jy;
                    this.d(nc.Gl);
                    return false;
                }
            }
            this.Jz = Jy;
            Yq yq2 = this.GA;
            if (yq2 instanceof ais && ((Ys)((Object)(iterator = (ais)yq2))).isShouldUseSettingsCategorySquares() && !((Ys)((Object)iterator)).getCurrentCategoryShown().isEmpty()) {
                ((Ys)((Object)iterator)).setCurrentCategoryShown("");
            }
            if (Jy == oV.ALL) {
                for (zu<?> object : this.Gy.getChildren()) {
                    object.rE();
                }
                this.Gy.getChildren().clear();
                this.uM();
                this.sd();
                this.GC.d(new zu[]{new CX().bT("skyblock-all-mods-divider")});
                for (zV.a a2 : this.uL()) {
                    this.GC.a(a2);
                    a2.BP().bT("skyblock-all-mods-container-mod");
                }
                this.GC.Bl();
                return false;
            }
            if (Jy == oV.DEFAULT) {
                this.ah(true);
                this.sd();
                return true;
            }
            for (zu<?> zu2 : this.Gy.getChildren()) {
                zu2.rE();
            }
            this.Gy.getChildren().clear();
            this.uM();
            return false;
        }
        return false;
    }

    private void uM() {
        this.Go.clear();
        this.d(db.getInstance().getActiveModProfile().getSkyblockAddons());
    }

    @Override
    protected boolean d(Yq yq2, String string) {
        if (!yq2.isShowInModslist()) {
            return false;
        }
        if (!string.isEmpty()) {
            Object object;
            boolean bl2 = false;
            ArrayList<String> arrayList = new ArrayList<String>(yq2.getNames());
            if (db.eX() && (object = yq2.getSection()) != null) {
                arrayList.add(((ayS)object).getName());
            }
            for (String string2 : arrayList) {
                if (!(string2 = string2.toLowerCase(Locale.ROOT).replaceAll(" ", "")).contains(string)) continue;
                bl2 = true;
                break;
            }
            if (!bl2) {
                return false;
            }
        }
        return Jy == oV.DEFAULT || Jy == oV.ALL;
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        db.getInstance().fh().bxR();
        db.getInstance().fI().o(oK.class);
    }

    protected /* synthetic */ zu rK() {
        return this.rN();
    }
}

