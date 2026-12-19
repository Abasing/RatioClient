/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.EN;
import net.badlion.a.Fl;
import net.badlion.a.IH;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.jI;
import net.badlion.a.jJ;
import net.badlion.a.jX;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class jK
extends yM {
    public jK(Class<? extends yM> clazz) {
        Object t2 = ((zt)new zt().bT("cosmetics-store-menu-root")).d(new zu[]{((Ab)new Ab().bT("cosmetics-store-menu-main-container")).d(new zu[]{((Ab)new Ab().bT("cosmetics-store-menu-header")).d(new zu[]{((zt)new zt().bT("cosmetics-store-menu-header-left")).d(new Fl("center-menu")), ((zt)new zt().bT("cosmetics-store-menu-header-center")).d(new zu[]{new IH("cosmetics-store-menu-header-center", (String)null, LC.b("Store", new Object[0])).s(() -> true), new IH("cosmetics-store-menu-header-center", (String)null, LC.b("Your Cosmetics", new Object[0])).f(() -> db.getInstance().fI().d(new jX(clazz), true))}), ((zt)new zt().bT("cosmetics-store-menu-header-right")).d(new zu[]{new EN().bT("cosmetics-store-menu-header-right-search"), new AB("cosmetics-store-menu-header-right").f(() -> this.close(true))})}), ((Ab)new Ab().bT("cosmetics-store-menu-sub-header")).d(new zu[]{new IH("cosmetics-store-menu-sub-header", (String)null, LC.b("Featured", new Object[0])).f(() -> {
            this.close();
            db.getInstance().fI().f(new jJ(this.zI()));
        }), new IH("cosmetics-store-menu-sub-header", (String)null, LC.b("Cosmetics", new Object[0])).f(() -> {
            this.close();
            db.getInstance().fI().f(new jI(this.zI()));
        }), new IH("cosmetics-store-menu-sub-header-premium", (String)null, LC.b("Premium", new Object[0])).s(() -> true)}), ((Ab)new Ab().bT("cosmetics-store-menu-content-container")).d(new zu[]{((zu)((Ae)((Ae)new Ae(gP.zV).bT("cosmetics-store-menu-content-container-store-promo")).bx(true)).a(Ae.a.BOTH)).d(new zu[]{((zt)new zt().bT("cosmetics-store-menu-content-container-store-promo-container")).d(new zu[]{new AO("cosmetics-store-menu-content-container-store-promo", LC.b("View More", new Object[0])).f(() -> db.minecraft.dI("https://store.badlion.net/category/premium?utm_campaign=PremESCMenu&utm_medium=Client&utm_source=Cosmetic_Menu"))})})})})});
        this.p((zu<?>)t2);
        this.init();
        this.g(clazz);
        if (db.minecraft.kA() == null) {
            this.aN(true);
        }
        this.aM(true);
        this.aG(false);
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

