/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import net.badlion.a.AB;
import net.badlion.a.AM;
import net.badlion.a.AY;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Ay;
import net.badlion.a.BW;
import net.badlion.a.Bx;
import net.badlion.a.EN;
import net.badlion.a.Fl;
import net.badlion.a.IH;
import net.badlion.a.LC;
import net.badlion.a.MG;
import net.badlion.a.XR;
import net.badlion.a.aCU;
import net.badlion.a.aDc;
import net.badlion.a.aNG;
import net.badlion.a.db;
import net.badlion.a.jJ;
import net.badlion.a.jK;
import net.badlion.a.jX;
import net.badlion.a.jd;
import net.badlion.a.yM;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.cef.b;
import net.badlion.clientcommon.type.cosmetics.response.a;

public class jI
extends yM {
    private aNG category = aNG.OTHER;
    private zV BX;
    private EN<?> BY;
    private BW BZ;
    private aCU BN;

    public jI(Class<? extends yM> clazz) {
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[3];
        zu[] zuArray3 = new zu[3];
        zuArray3[0] = ((zt)new zt().bT("cosmetics-store-menu-header-left")).d(new Fl("center-menu"));
        zuArray3[1] = ((zt)new zt().bT("cosmetics-store-menu-header-center")).d(new zu[]{new IH("cosmetics-store-menu-header-center", (String)null, LC.b("Store", new Object[0])).s(() -> true), new IH("cosmetics-store-menu-header-center", (String)null, LC.b("Your Cosmetics", new Object[0])).f(() -> db.getInstance().fI().d(new jX(clazz), true))});
        zu[] zuArray4 = new zu[2];
        this.BY = ((EN)new EN().bT("cosmetics-store-menu-header-right-search")).B(string -> {
            if (this.BX != null) {
                this.BX.aK((String)string);
            }
        });
        zuArray4[0] = this.BY;
        zuArray4[1] = new AB("cosmetics-store-menu-header-right").f(() -> this.close(true));
        zuArray3[2] = ((zt)new zt().bT("cosmetics-store-menu-header-right")).d(zuArray4);
        zuArray2[0] = ((Ab)new Ab().bT("cosmetics-store-menu-header")).d(zuArray3);
        zuArray2[1] = ((Ab)new Ab().bT("cosmetics-store-menu-sub-header")).d(new zu[]{new IH("cosmetics-store-menu-sub-header", (String)null, LC.b("Featured", new Object[0])).f(() -> {
            this.close();
            db.getInstance().fI().f(new jJ(this.zI()));
        }), new IH("cosmetics-store-menu-sub-header", (String)null, LC.b("Cosmetics", new Object[0])).s(() -> true), new IH("cosmetics-store-menu-sub-header-premium", (String)null, LC.b("Premium", new Object[0])).f(() -> {
            this.close();
            db.getInstance().fI().f(new jK(this.zI()));
        })});
        zu[] zuArray5 = new zu[3];
        zuArray5[0] = ((Ab)new Ab().bT("cosmetics-store-menu-content-container-cosmetic-selector")).l(this.qg());
        this.BX = ((zV)new zV().bT("cosmetics-store-menu-content-container-cosmetic-search")).n((Collection<zV.a>)this.qh());
        zuArray5[1] = this.BX;
        zu[] zuArray6 = new zu[1];
        this.BZ = (BW)new BW().bT("cosmetics-store-menu-content-container-player-viewer");
        zuArray6[0] = this.BZ;
        zuArray5[2] = ((Ab)new Ab().bT("cosmetics-store-menu-content-container-player-viewer-container")).d(zuArray6);
        zuArray2[2] = ((Ab)new Ab().bT("cosmetics-store-menu-content-container")).d(zuArray5);
        zuArray[0] = ((Ab)new Ab().bT("cosmetics-store-menu-main-container")).d(zuArray2);
        Object t2 = ((zt)new zt().bT("cosmetics-store-menu-root")).d(zuArray);
        this.p((zu<?>)t2);
        this.init();
        this.g(clazz);
        this.aO(false);
        if (db.minecraft.kA() == null) {
            this.aN(true);
        }
        this.aM(true);
        this.aG(false);
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void tick() {
        a a2;
        super.tick();
        ArrayList<aCU> arrayList = new ArrayList<aCU>();
        if (this.BN != null) {
            arrayList.add(this.BN);
        }
        if ((a2 = db.getInstance().eY().bsc()) != null) {
            for (aCU aCU2 : a2.bwP().buE()) {
                if (this.BN != null && this.BN.brv() == aCU2.brv()) continue;
                arrayList.add(aCU2);
            }
        }
        this.BZ.o(arrayList);
    }

    private List<zu<?>> qg() {
        Set set = db.getInstance().eY().bsi().buK().stream().map(aCU2 -> aCU2.brv().getCategory()).collect(Collectors.toSet());
        ArrayList arrayList = new ArrayList();
        for (aNG aNG2 : aNG.values()) {
            if (aNG2 != aNG.OTHER && !set.contains((Object)aNG2)) continue;
            IH iH2 = new IH("new-cosmetics-menu-category-tab", this.c(aNG2), aDc.i(aNG2));
            arrayList.add((zu<?>)iH2.s(() -> this.category.equals((Object)aNG2)).f(() -> {
                this.category = aNG2;
                this.BX.BN();
                this.BX.n((Collection<zV.a>)this.qh());
                this.BX.aK(this.BY.Eg().DU());
            }));
            if (aNG2 != aNG.OTHER) continue;
            iH2.bT("new-cosmetics-menu-category-tab-centered");
        }
        return arrayList;
    }

    private List<zV.a> qh() {
        List<aCU> list = db.getInstance().eY().bsi().buK();
        if (Objects.requireNonNull(this.category) == aNG.OTHER) {
            ArrayList<zV.a> arrayList = new ArrayList<zV.a>();
            for (aNG aNG2 : aNG.values()) {
                List list2;
                if (aNG2 == aNG.OTHER || aNG2 == aNG.NAMETAG_ICONS || (list2 = list.stream().filter(aCU2 -> aCU2.brv().getCategory().equals((Object)aNG2)).collect(Collectors.toList())).isEmpty()) continue;
                arrayList.add(this.d(aNG2));
                list2.stream().map(this::e).forEach(arrayList::add);
            }
            return arrayList;
        }
        return list.stream().filter(aCU2 -> aCU2.brv().getCategory().equals((Object)this.category)).map(this::e).collect(Collectors.toList());
    }

    private zV.a d(aNG aNG2) {
        Object t2 = ((zt)new zt().bT("cosmetics-store-menu-category-separator")).d(new zu[]{new Ab().bT("cosmetics-store-menu-category-separator-line"), new Ah(aDc.i(aNG2)).bT("cosmetics-store-menu-category-separator-text"), new Ab().bT("cosmetics-store-menu-category-separator-line")});
        return new zV.a("", (zu<?>)t2, aNG2.name(), true);
    }

    private zV.a e(aCU aCU2) {
        return new zV.a(aCU2.getName(), this.f(aCU2), aCU2.brv().getCategory().name());
    }

    private zu<?> f(aCU aCU2) {
        boolean bl2 = b.gE() && MG.dh("in-game-purchase");
        return ((AM)((AM)((Ay)new AM().j(() -> Objects.equals(this.BN, aCU2))).f(() -> {
            this.BN = aCU2;
        })).bT("cosmetics-store-menu-element-cosmetics")).d(new zu[]{((zt)new zt().bT("cosmetics-store-menu-element-header")).d(new zu[]{(aCU2.brq() ? new AY(aCU2.getModColor()).bJ(true) : new zt()).bT("cosmetics-store-menu-element-header-color"), new Ah(aCU2.getName()).bT("cosmetics-store-menu-element-header-title"), new zt().bT("cosmetics-store-menu-element-header-btn")}), new Bx(aCU2).bT("cosmetics-store-menu-element-preview"), ((zt)((zt)((zt)new zt().bT("cosmetics-store-menu-element-footer")).bT("cosmetics-store-menu-element-footer" + (bl2 ? "-large" : ""))).y(bl2 ? (zu<?>)((zu)((Ay)new Ay().bT("cosmetics-store-menu-element-footer-button")).f(() -> db.getInstance().fI().a((yM)new jd(aCU2.brA()), true))).d(new zu[]{new Ah(LC.b("Buy Now", new Object[0])).bT("cosmetics-store-menu-element-footer-price")}) : null)).d(new zu[]{((zu)((Ay)new Ay().bT("cosmetics-store-menu-element-footer-button")).f(() -> this.g(aCU2))).d(new zu[]{aCU2.brC() != 0 ? new Ah("\u00a7m$" + String.format(Locale.ROOT, "%.2f", (double)aCU2.brC() / 100.0)).bT("cosmetics-store-menu-element-footer-discount-price") : null, new Ah("$" + String.format(Locale.ROOT, "%.2f", (double)aCU2.brB() / 100.0)).bT("cosmetics-store-menu-element-footer-price")})})});
    }

    private String c(aNG aNG2) {
        if (aNG2 == aNG.OTHER) {
            return null;
        }
        String string = "cosmetics-category-icon-" + aNG2.getIconName();
        if (!db.jl.md(string)) {
            db.jl.ad(string, "blc/textures/slideout/cosmetics/" + aNG2.getIconName() + ".png");
        }
        return string;
    }

    private void g(aCU aCU2) {
        try {
            db.minecraft.dI(XR.a("https://store.badlion.net/product/" + aCU2.brA(), "store", "minecraft", "cosmetics"));
        }
        catch (URISyntaxException uRISyntaxException) {
            db.minecraft.dI("https://store.badlion.net/product/" + aCU2.brA());
        }
    }
}

