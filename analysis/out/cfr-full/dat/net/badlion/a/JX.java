/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import net.badlion.a.AB;
import net.badlion.a.Ab;
import net.badlion.a.BK;
import net.badlion.a.BW;
import net.badlion.a.EN;
import net.badlion.a.Fl;
import net.badlion.a.IH;
import net.badlion.a.LC;
import net.badlion.a.Lt;
import net.badlion.a.No;
import net.badlion.a.OP;
import net.badlion.a.aCU;
import net.badlion.a.aCX;
import net.badlion.a.aDa;
import net.badlion.a.aDc;
import net.badlion.a.aNG;
import net.badlion.a.db;
import net.badlion.a.jJ;
import net.badlion.a.yM;
import net.badlion.a.zN;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.type.cosmetics.response.a;

public class jX
extends yM {
    private aNG BL = aNG.OTHER;
    private final zN<aCU> BJ;
    private final EN<?> BI;
    private final BW BZ;
    private aCU BN;

    public jX(Class<? extends yM> clazz) {
        OP.aEk = true;
        this.BJ = new zN<aCU>(50, 4, this.pU(), aCU2 -> (BK)new BK((aCU)aCU2).f(() -> {
            this.BN = aCU2;
        })).b((T aCU2, String string) -> aCU2.getName().toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT)));
        this.BI = new EN(this.BJ::aK);
        this.BZ = (BW)new BW(-0.4f, true).bT("cosmetics-menu-player-preview");
        Object t2 = ((zt)new zt().bT("cosmetics-store-menu-root")).d(new zu[]{((Ab)new Ab().bT("cosmetics-store-menu-main-container")).d(new zu[]{((Ab)new Ab().bT("cosmetics-store-menu-header")).d(new zu[]{((zt)new zt().bT("cosmetics-store-menu-header-left")).d(new Fl("center-menu")), ((zt)new zt().bT("cosmetics-store-menu-header-center")).d(new zu[]{new IH("cosmetics-store-menu-header-center", (String)null, LC.b("Store", new Object[0])).f(() -> db.getInstance().fI().d(new jJ(clazz), true)), new IH("cosmetics-store-menu-header-center", (String)null, LC.b("Your Cosmetics", new Object[0])).s(() -> true)}), ((zt)new zt().bT("cosmetics-store-menu-header-right")).d(new zu[]{this.BI.bT("cosmetics-store-menu-header-right-search"), new AB("cosmetics-store-menu-header-right").f(() -> this.close(true))})}), ((Ab)new Ab().bT("cosmetics-store-menu-content-container")).d(new zu[]{((Ab)new Ab().bT("new-cosmetics-menu-left-container")).l(this.qs()), ((Ab)new Ab().bT("new-cosmetics-menu-middle-container")).d(new zu[]{this.BJ.bT("new-cosmetics-menu-cosmetics-container")}), ((Ab)new Ab().bT("new-cosmetics-menu-right-container")).d(new zu[]{this.BZ})})})});
        this.p((zu<?>)t2);
        this.init();
        this.g(clazz);
        this.aO(false);
        if (db.minecraft.kA() == null) {
            this.aN(true);
        }
        this.aM(true);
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

    @Override
    protected void open() {
        super.open();
        jX.qt();
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        OP.aEk = false;
        db.getInstance().eY().bsg();
    }

    @Override
    public void render() {
        super.render();
        db.getInstance().eY().bsh().G(8.0f, 3.0f);
    }

    private void pS() {
        this.BJ.m(this.pU());
        this.BI.Eg().cf("");
        this.BN = null;
    }

    private List<aCU> pU() {
        aCX aCX2 = db.getInstance().eY();
        a a2 = aCX2.bsc();
        if (a2 == null) {
            return Collections.emptyList();
        }
        List<aCU> list = a2.buK();
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList<aCU> arrayList = new ArrayList<aCU>(list);
        if (this.BL == aNG.PREMIUM) {
            arrayList.removeIf(aCU2 -> {
                aDa aDa2 = aCU2.brR();
                return aCU2.getName() == null || aDa2 != aDa.PREMIUM && aDa2 != aDa.PREMIUM_PLUS && aDa2 != aDa.COSMETIC_ROTATION || aCU2.isLocked() && aCU2.brQ();
            });
        } else {
            arrayList.removeIf(aCU2 -> aCU2.getName() == null || aCU2.isLocked() && aCU2.brQ() || aCU2.brv().getCategory() == aNG.OTHER || this.BL != aNG.OTHER && aCU2.brv().getCategory() != this.BL);
        }
        arrayList.sort((aCU2, aCU3) -> Boolean.compare(aCU3.isActive(), aCU2.isActive()));
        return arrayList;
    }

    private List<zu<?>> qs() {
        ArrayList arrayList = new ArrayList();
        for (aNG aNG2 : aNG.values()) {
            IH<?> iH2 = ((IH)new IH("new-cosmetics-menu-category-tab", this.c(aNG2), aDc.i(aNG2)).f(() -> {
                if (this.BL != aNG2) {
                    this.BL = aNG2;
                    this.pS();
                }
            })).s(() -> this.BL == aNG2);
            if (aNG2 == aNG.OTHER) {
                iH2.bT("new-cosmetics-menu-category-tab-centered");
            }
            arrayList.add(iH2);
        }
        return arrayList;
    }

    private String c(aNG aNG2) {
        if (aNG2 == aNG.OTHER) {
            return null;
        }
        String string = aNG2.getIconName();
        String string2 = "cosmetics-category-icon-" + string;
        if (!db.jl.md(string2)) {
            db.jl.ad(string2, "blc/textures/slideout/cosmetics/" + aNG2.getIconName() + ".png");
        }
        return string2;
    }

    private static void qt() {
        Lt lt2 = db.getInstance().fn();
        lt2.a(No.CLIENT_COSMETIC_MENU_OPEN, new JsonObject());
    }
}

