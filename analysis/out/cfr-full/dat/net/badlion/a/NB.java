/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.badlion.a.AB;
import net.badlion.a.Ah;
import net.badlion.a.CX;
import net.badlion.a.CY;
import net.badlion.a.Da;
import net.badlion.a.Df;
import net.badlion.a.EB;
import net.badlion.a.Ew;
import net.badlion.a.Fu;
import net.badlion.a.LC;
import net.badlion.a.Yq;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.ayS;
import net.badlion.a.db;
import net.badlion.a.mE;
import net.badlion.a.mW;
import net.badlion.a.nc;
import net.badlion.a.nt;
import net.badlion.a.nw;
import net.badlion.a.nx;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.bo;

public class nb
extends mE {
    private static ayS Ge = null;
    private List<nt> Gg;
    private Set<ayS> Gh;

    public nb() {
        this.zy().bg(false);
        this.zy().bf(true);
        this.ak(false);
        this.aT(true);
    }

    @Override
    protected void open() {
        super.open();
        if (Ge != null && db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo() == nc.Gm) {
            this.a(Ge);
        }
    }

    @Override
    public void ah(boolean bl2) {
        super.ah(bl2);
        if (bl2) {
            nc.Gl = null;
            Ge = null;
        }
        this.BI.Eg().cb(true);
    }

    @Override
    protected CY rN() {
        this.Gz = ((CY)new CY().bT("smm-mods-container-dragdrop-row")).a((Da da2, Da da3, CY cY2) -> false).b((Da da2, Da da3, CY cY2) -> false).c((Da da2, Da da3, CY cY2) -> false);
        this.Gg = new ArrayList<nt>();
        this.Gh = new HashSet<ayS>();
        for (bo object : db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCi()) {
            this.a(object);
        }
        Collections.sort(this.Gg);
        for (nt nt2 : this.Gg) {
            this.Gz.d(new Da(nt2.b(this)).g(nt2.getDisplayName()));
        }
        return this.Gz;
    }

    @Override
    protected void a(bo bo2) {
        for (Yq yq2 : bo2.bCp()) {
            if (!this.Go.contains(yq2) || mW.Gf != Yv.ALL && !yq2.getModFilters().contains(mW.Gf)) continue;
            ayS ayS2 = yq2.getSection();
            if (ayS2 != null) {
                if (this.sg().isEmpty()) {
                    if (!this.Gh.add(ayS2)) continue;
                    this.Gg.add(new nx(ayS2));
                    continue;
                }
                this.Gg.add(new nw(yq2, bo2, true));
                continue;
            }
            this.Gg.add(new nw(yq2, bo2));
        }
    }

    public void a(ayS ayS2) {
        super.se();
        zu[] zuArray = new zu[4];
        zuArray[0] = ((zt)new zt().bT("smm-mod-options-header")).d(new zu[]{new Ah(ayS2.getName()).bT("smm-mod-options-header-title"), ((zt)new zt().bT("sidebar-mod-options-info-container")).d(new zu[]{new AB("mod-options").f(() -> this.ah(true))})});
        zuArray[1] = new Ah(LC.translate(ayS2.getDescription(), new Object[0])).bT("smm-mod-options-desc");
        zuArray[2] = new CX().bT("smm-mod-options-div");
        this.GC = (zV)new zV().bT("smm-mods-container-main");
        zuArray[3] = this.GC;
        this.GB = (zt)((zt)new zt().bT("smm-mod-options")).d(zuArray);
        ArrayList<nw> arrayList = new ArrayList<nw>();
        bo bo2 = db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCj();
        for (Yq object : ayS2.bnc()) {
            arrayList.add(new nw(object, bo2));
        }
        Collections.sort(arrayList);
        for (nw nw2 : arrayList) {
            Fu fu2 = new Fu(true, this, nw2.sy(), nw2.getCategory(), "side-lite", false);
            this.GC.a(new zV.a(nw2.getDisplayName(), fu2));
        }
        if (this.Gx != null) {
            this.Gx.rE();
            this.Gw.getChildren().remove(this.Gx);
        }
        this.Gw.y(this.GB);
        this.GB.k(this);
        this.Gw.Bl();
        this.BI.Eg().cf("");
        Ge = ayS2;
        nc.Gm = db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo();
    }

    @Override
    public void d(Yq yq2) {
        super.d(yq2);
        Ge = null;
    }

    @Override
    protected zu<?> g(Yq yq2) {
        return (zu)((AB)new AB("mod-options").f(() -> {
            Ys ys2 = (Ys)yq2;
            if (ys2.isShouldUseSettingsCategorySquares()) {
                if (ys2.getCurrentCategoryShown().isEmpty()) {
                    this.ah(true);
                } else {
                    ys2.setCurrentCategoryShown("");
                    this.d(yq2);
                }
                return;
            }
            if (yq2.getSection() != null) {
                nc.Gl = null;
                this.a(yq2.getSection());
                return;
            }
            this.ah(true);
        })).R(8.0f);
    }

    @Override
    protected Ew<?> rO() {
        Df[] dfArray = new Yv[Yv.values().length];
        int n2 = 0;
        Yv[] yvArray = Yv.values();
        int n3 = yvArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            Yv yv3;
            dfArray[n2] = yv3 = yvArray[i2];
            ++n2;
        }
        zu[] zuArray = new zu[1];
        this.Gw = (zt)new zt().bT("smm-mods-container");
        zuArray[0] = this.Gw;
        return (Ew)new EB(LC.b("Filter", new Object[0]), (Df)Yv.ALL, dfArray, yv2 -> {
            this.Gu = yv2;
            if (this.GB == null) {
                this.Gy.Bj().Bz().nF();
            }
        }, Yv::getName).d(zuArray);
    }

    @Override
    protected /* synthetic */ zu rK() {
        return this.rN();
    }
}

