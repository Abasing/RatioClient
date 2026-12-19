/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ac;
import net.badlion.a.Ah;
import net.badlion.a.Dz;
import net.badlion.a.EN;
import net.badlion.a.Gz;
import net.badlion.a.Hv;
import net.badlion.a.LC;
import net.badlion.a.aIC;
import net.badlion.a.aID;
import net.badlion.a.aIM;
import net.badlion.a.db;
import net.badlion.a.uN;
import net.badlion.a.uO;
import net.badlion.a.uP;
import net.badlion.a.uQ;
import net.badlion.a.uR;
import net.badlion.a.uS;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class uM
extends yM {
    private static String Ps = db.jl.ad("debug-pack-icon", "blc/textures/gui/modprofile/default_icon.png");
    private static final int Pt = 9;
    private static final int Pu = 9;
    private static final String[] Pv = new String[]{"PvP", "Realistic", "Default", "Modern", "Simplistic", "Cartoon", "Themed", "Fpsboost", "Animated", "Modsupport", "Sound", "Other"};
    private final Gz HF;
    private volatile List<aIM> Pw = null;
    private String Px = "PvP";

    public uM() {
        this.aN(true);
        this.aM(true);
        zu[] zuArray = new zu[2];
        zuArray[0] = new Ac(LC.b("Search Packs", new Object[0])).BV();
        zu[] zuArray2 = new zu[3];
        zuArray2[0] = ((Ab)new Ab().bT("resource-pack-search-menu-header-container")).d(new zu[]{new Ah(LC.b("Search For Packs Online", new Object[0])).bT("resource-pack-search-menu-header-title"), new EN(new uN(this)).bT("resource-pack-search-menu-search"), new Dz<String>(this.Px, Pv, new uO(this)).bT("resource-pack-search-menu-category-dropdown")});
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = ((Ab)new Ab().bT("resource-pack-search-menu-left-container")).d(new zu[]{new AO("resource-pack-search-menu-left-button", LC.b("Random Resources", new Object[0])).f(new uP(this)), new AO("resource-pack-search-menu-left-button", LC.b("Trending Resources", new Object[0])).f(new uQ(this)), new AO("resource-pack-search-menu-left-button", LC.b("Packs of the Week", new Object[0])).f(new uR(this))});
        this.HF = ((Gz)new Gz(false, 9).bT("resource-pack-search-menu-page-container")).f(this.wT());
        zuArray3[1] = this.HF;
        zuArray2[1] = ((zt)new zt().bT("resource-pack-search-menu-bottom-container")).d(zuArray3);
        zuArray2[2] = ((Ab)new Ab().bT("resource-pack-search-menu-page-footer-container")).d(new zu[]{new Ah(LC.b("Information provided by our friends at ", new Object[0])).bT("resource-pack-search-menu-page-footer-text"), ((Ah)new Ah(LC.b("resourcepacks24.de", new Object[0])).bT("resource-pack-search-menu-page-footer-text")).bT("resource-pack-search-menu-page-footer-text-link")});
        zuArray[1] = ((Ab)new Ab().bT("resource-pack-search-menu-main-container")).d(zuArray2);
        Ab ab2 = (Ab)((Ab)new Ab().bT("full-screen-menu-container")).d(zuArray);
        this.HF.Fj().bT("resource-pack-search-menu-page-navigation");
        this.p(ab2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
        this.a(aIC.GET_RANDOM_RESOURCE_PACKS);
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        if (bl2) {
            db.getInstance().fI().k(yQ.Ak());
        }
    }

    private zu<?> wT() {
        return this.i(Collections.singletonList(((zt)new zt().bT("resource-pack-search-menu-blank-page")).d(new zu[]{new Ah(LC.b("Loading...", new Object[0])).bT("resource-pack-search-menu-blank-page-text")})));
    }

    private zu<?> wU() {
        return this.i(Collections.singletonList(((zt)new zt().bT("resource-pack-search-menu-blank-page")).d(new zu[]{new Ah(LC.b("Couldn't load resource packs. Please try again later...", new Object[0])).bT("resource-pack-search-menu-blank-page-text")})));
    }

    private zu<?> i(Collection<zu<?>> collection) {
        return ((zt)new zt().bT("resource-pack-search-menu-blank-page")).d(new zu[]{((zt)new zt().bT("resource-pack-search-menu-entries-container")).l(collection)});
    }

    private Collection<zu<?>> j(Collection<aIM> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (aIM aIM2 : collection) {
            arrayList.add(new Hv(aIM2, aIM2.ingame_name, aIM2.creator_name, aIM2.description, aIM2.tags, aIM2.created_at, aIM2.size, (int)aIM2.download, aIM2.rating));
        }
        return arrayList;
    }

    @Override
    public void tick() {
        super.tick();
        this.wV();
    }

    private void wV() {
        if (this.Pw != null) {
            if (this.Pw.size() > 0) {
                ArrayList arrayList = new ArrayList(9);
                for (int i2 = 0; i2 < 9 && i2 * 9 < this.Pw.size(); ++i2) {
                    arrayList.add(this.i(this.j(this.Pw.subList(i2 * 9, Math.min((i2 + 1) * 9, this.Pw.size())))));
                }
                this.k(arrayList);
            } else {
                this.k(Collections.singletonList(this.wU()));
            }
            this.Pw = null;
        }
    }

    private void k(Collection<zu<?>> collection) {
        this.HF.Fh().q(collection);
    }

    private void a(aIC aIC2) {
        aID aID2 = new aID();
        aID2.requestType = aIC2;
        this.a(aID2);
    }

    private void a(aID aID2) {
        this.k(Collections.singletonList(this.wT()));
        aID2.page = 1;
        int n2 = 9;
        if (aID2.requestType == aIC.GET_RANDOM_RESOURCE_PACKS) {
            n2 = 1;
        }
        this.a(aID2, n2, new ArrayList<aIM>(81));
    }

    private void a(aID aID2, int n2, List<aIM> list) {
        db.jL.a(aID2, new uS(this, list, aID2, n2));
    }

    static /* synthetic */ void a(uM uM2, aID aID2) {
        uM2.a(aID2);
    }

    static /* synthetic */ String a(uM uM2, String string) {
        uM2.Px = string;
        return uM2.Px;
    }

    static /* synthetic */ void a(uM uM2, aIC aIC2) {
        uM2.a(aIC2);
    }

    static /* synthetic */ void a(uM uM2, aID aID2, int n2, List list) {
        uM2.a(aID2, n2, list);
    }

    static /* synthetic */ List a(uM uM2, List list) {
        uM2.Pw = list;
        return uM2.Pw;
    }
}

