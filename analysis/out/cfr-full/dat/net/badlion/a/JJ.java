/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URISyntaxException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.stream.Collectors;
import net.badlion.a.AB;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.AY;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Ay;
import net.badlion.a.Bx;
import net.badlion.a.EN;
import net.badlion.a.Fl;
import net.badlion.a.IH;
import net.badlion.a.LC;
import net.badlion.a.XR;
import net.badlion.a.aCU;
import net.badlion.a.aNG;
import net.badlion.a.db;
import net.badlion.a.jI;
import net.badlion.a.jK;
import net.badlion.a.jX;
import net.badlion.a.yM;
import net.badlion.a.ye;
import net.badlion.a.yk;
import net.badlion.a.zN;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class jJ
extends yM {
    private zN<?> Ca;

    public jJ(Class<? extends yM> clazz) {
        yk.za().ifPresent(ye2 -> ye2.aB(true));
        List list = db.getInstance().eY().bsi().buK().stream().filter(aCU2 -> aCU2.brv().getCategory() != aNG.OTHER).collect(Collectors.toList());
        String string2 = "https://store.badlion.net/";
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[3];
        zuArray2[0] = ((Ab)new Ab().bT("cosmetics-store-menu-header")).d(new zu[]{((zt)new zt().bT("cosmetics-store-menu-header-left")).d(new Fl("center-menu")), ((zt)new zt().bT("cosmetics-store-menu-header-center")).d(new zu[]{new IH("cosmetics-store-menu-header-center", (String)null, LC.b("Store", new Object[0])).s(() -> true), new IH("cosmetics-store-menu-header-center", (String)null, LC.b("Your Cosmetics", new Object[0])).f(() -> db.getInstance().fI().d(new jX(clazz), true))}), ((zt)new zt().bT("cosmetics-store-menu-header-right")).d(new zu[]{((EN)new EN().bT("cosmetics-store-menu-header-right-search")).B(string -> {
            if (this.Ca != null) {
                this.Ca.aK((String)string);
            }
        }), new AB("cosmetics-store-menu-header-right").f(() -> this.close(true))})});
        zuArray2[1] = ((Ab)new Ab().bT("cosmetics-store-menu-sub-header")).d(new zu[]{new IH("cosmetics-store-menu-sub-header", (String)null, LC.b("Featured", new Object[0])).s(() -> true), new IH("cosmetics-store-menu-sub-header", (String)null, LC.b("Cosmetics", new Object[0])).f(() -> {
            this.close();
            db.getInstance().fI().f(new jI(this.zI()));
        }), new IH("cosmetics-store-menu-sub-header-premium", (String)null, LC.b("Premium", new Object[0])).f(() -> {
            this.close();
            db.getInstance().fI().f(new jK(this.zI()));
        })});
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = ((zt)new zt().bT("cosmetics-store-menu-content-container-left")).d(new zu[]{((AC)new AC("cosmetics-store-menu-content-container-left-image", yk.za().map(ye::getTextureKey).orElse(null)).f(() -> {
            try {
                db.minecraft.dI(XR.a(string2, "store", "minecraft", "mainpromo"));
            }
            catch (URISyntaxException uRISyntaxException) {
                db.minecraft.dI(string2);
            }
        })).b(Ae.a.BOTH), ((Ab)new Ab().bT("cosmetics-store-menu-content-container-left-hot")).d(new zu[]{new Ah(LC.b("What's Hot!", new Object[0])).bT("cosmetics-store-menu-content-container-left-hot-title"), new Ah(LC.b("12d 10h 30m", new Object[0])).bT("cosmetics-store-menu-content-container-left-hot-time"), ((Ab)new Ab().bT("cosmetics-store-menu-content-container-left-hot-content")).l(this.ql())})});
        zu[] zuArray4 = new zu[2];
        this.Ca = (zN)new zN<aCU>(30, 4, list, aCU2 -> this.a((aCU)aCU2, false)).b((T aCU2, String string) -> aCU2.getName().toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT))).bT("cosmetics-store-menu-content-container-right-content");
        zuArray4[0] = this.Ca;
        zuArray4[1] = ((zt)new zt().bT("cosmetics-store-menu-content-container-right-bottom")).d(new zu[]{new AO("cosmetics-store-menu-content-container-right", LC.b("View More", new Object[0])).f(() -> {
            try {
                db.minecraft.dI(XR.a(string2, "store", "minecraft", "viewmore"));
            }
            catch (URISyntaxException uRISyntaxException) {
                db.minecraft.dI(string2);
            }
        })});
        zuArray3[1] = ((zt)new zt().bT("cosmetics-store-menu-content-container-right")).d(zuArray4);
        zuArray2[2] = ((Ab)new Ab().bT("cosmetics-store-menu-content-container")).d(zuArray3);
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

    private List<zu<?>> ql() {
        return db.getInstance().eY().bsi().buK().stream().filter(aCU2 -> Objects.nonNull(aCU2.brw())).filter(aCU2 -> aCU2.brw().has("hot_cosmetic")).filter(aCU2 -> aCU2.brw().get("hot_cosmetic").getAsBoolean()).map(aCU2 -> this.a((aCU)aCU2, true)).collect(Collectors.toList());
    }

    private zu<?> a(aCU aCU2, boolean bl2) {
        return ((Ab)new Ab().bT("cosmetics-store-menu-element" + (bl2 ? "-featured" : ""))).d(new zu[]{((zt)new zt().bT("cosmetics-store-menu-element-header")).d(new zu[]{(aCU2.brq() ? new AY(aCU2.getModColor()).bJ(true) : new zt()).bT("cosmetics-store-menu-element-header-color"), new Ah(aCU2.getName()).bT("cosmetics-store-menu-element-header-title"), new zt().bT("cosmetics-store-menu-element-header-btn")}), new Bx(aCU2).bT("cosmetics-store-menu-element-preview"), ((zt)new zt().bT("cosmetics-store-menu-element-footer")).d(new zu[]{((zu)((Ay)new Ay().bT("cosmetics-store-menu-element-footer-button")).f(() -> this.b(aCU2, bl2))).d(new zu[]{aCU2.brC() != 0 ? new Ah("\u00a7m$" + String.format(Locale.ROOT, "%.2f", (double)aCU2.brC() / 100.0)).bT("cosmetics-store-menu-element-footer-discount-price") : null, new Ah("$" + String.format(Locale.ROOT, "%.2f", (double)aCU2.brB() / 100.0)).bT("cosmetics-store-menu-element-footer-price")})})});
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        yk.za().ifPresent(ye::yN);
    }

    private void b(aCU aCU2, boolean bl2) {
        try {
            db.minecraft.dI(XR.a("https://store.badlion.net/product/" + aCU2.brA(), "store", "minecraft", bl2 ? "whatshot" : "featured"));
        }
        catch (URISyntaxException uRISyntaxException) {
            db.minecraft.dI("https://store.badlion.net/product/" + aCU2.brA());
        }
    }
}

