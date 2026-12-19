/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import net.badlion.a.AB;
import net.badlion.a.AI;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.CX;
import net.badlion.a.Gs;
import net.badlion.a.LC;
import net.badlion.a.aFS;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.kB;
import net.badlion.a.kM;
import net.badlion.a.kN;
import net.badlion.a.kQ;
import net.badlion.a.kR;
import net.badlion.a.kU;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class kL
extends yM {
    private final AO<?> Dg;
    private final Ah<?> Dh;
    private final Ah<?> Di;
    private final AO<?> Dj;
    private AO<?> Dk;

    public kL(aFS aFS2, kB kB2) {
        String string2;
        this.aN(true);
        this.aM(true);
        this.b(kB2);
        AI aI2 = null;
        AO aO2 = null;
        boolean bl2 = db.getInstance().fT().d(aFS2);
        boolean bl3 = db.getInstance().fT().e(aFS2);
        if (aFS2.bxa() != null && !aFS2.bxa().isEmpty()) {
            aI2 = (AI)((AI)new AI("data-pack-view-menu-preview", gP.yX, LC.b("View Preview", new Object[0])).bT("data-pack-view-menu-download data-pack-youtube")).f(new kM(this, aFS2));
        }
        if (aFS2.bxc() != null && !aFS2.bxc().isEmpty()) {
            this.Dk = aO2 = (AO)((AO)new AO(LC.b("Download Resource Pack", new Object[0])).bT("data-pack-view-menu-download")).f(new kN(this, aFS2));
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        int n2 = 0;
        for (String string2 : aFS2.Fe()) {
            String string3 = aFS2.bxj().get(string2);
            if (string3 == null && !string2.isEmpty()) {
                string3 = "datapack-" + aFS2.getId() + "-image-" + n2;
                db.jl.d(string3, string2, true);
                aFS2.bxj().put(string2, string3);
            }
            arrayList.add(string3);
            ++n2;
        }
        Gs gs2 = (Gs)new Gs().bT("data-pack-view-menu-images");
        gs2.p(arrayList);
        zu[] zuArray = new zu[2];
        zuArray[0] = ((Ab)new Ab().bT("data-pack-view-menu-title-container")).d(new zu[]{new Ah(aFS2.getName()).bT("data-pack-view-menu-title"), new AB("data-pack-view-menu").f(new kQ(this))});
        zu[] zuArray2 = new zu[5];
        zuArray2[0] = gs2;
        zu[] zuArray3 = new zu[2];
        zu[] zuArray4 = new zu[6];
        zuArray4[0] = new Ah(LC.b("Published By {0}", aFS2.amY())).bT("data-pack-view-menu-stat");
        zuArray4[1] = new Ah(LC.b("Created On {0}", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(aFS2.bxg())))).bT("data-pack-view-menu-stat");
        zuArray4[2] = new Ah(LC.b("Updated On {0}", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(aFS2.bxh())))).bT("data-pack-view-menu-stat");
        zuArray4[3] = ((zt)new zt().bT("data-pack-view-menu-stat-anchor")).d(new zu[]{((Ae)((Ae)new Ae(gP.yU).bT("data-pack-view-menu-stat-icon")).bx(true)).a(Ae.a.BOTH), new Ah(LC.b("{0} views", aFS2.bxf() + (bl2 ? 1 : 0))).bT("data-pack-view-menu-stat")});
        zu[] zuArray5 = new zu[2];
        zuArray5[0] = ((Ae)((Ae)new Ae(gP.yV).bT("data-pack-view-menu-stat-icon")).bx(true)).a(Ae.a.BOTH);
        this.Dh = (Ah)new Ah(LC.b("{0} downloads", aFS2.anN() + (bl3 ? 1 : 0))).bT("data-pack-view-menu-stat");
        zuArray5[1] = this.Dh;
        zuArray4[4] = ((zt)new zt().bT("data-pack-view-menu-stat-anchor")).d(zuArray5);
        zu[] zuArray6 = new zu[2];
        zuArray6[0] = ((Ae)((Ae)new Ae(gP.yW).bT("data-pack-view-menu-stat-icon")).bx(true)).a(Ae.a.BOTH);
        this.Di = (Ah)new Ah(LC.b("{0} likes", aFS2.bxe())).bT("data-pack-view-menu-stat");
        zuArray6[1] = this.Di;
        zuArray4[5] = ((zt)new zt().bT("data-pack-view-menu-stat-anchor")).d(zuArray6);
        zuArray3[0] = ((zt)new zt().bT("data-pack-view-menu-stats-side")).d(zuArray4);
        zu[] zuArray7 = new zu[4];
        zuArray7[0] = aI2;
        this.Dj = (AO)((AO)new AO(LC.b("Download Pack", new Object[0])).bT("data-pack-view-menu-download")).f(new kR(this, aFS2));
        zuArray7[1] = this.Dj;
        zuArray7[2] = aO2;
        this.Dg = (AO)((AO)new AO(aFS2.bxi() ? LC.b("Unlike Pack", new Object[0]) : LC.b("Like Pack", new Object[0])).bT("data-pack-view-menu-download")).f(new kU(this, aFS2));
        zuArray7[3] = this.Dg;
        zuArray3[1] = ((zt)new zt().bT("data-pack-view-menu-stats-side")).d(zuArray7);
        zuArray2[1] = ((zt)new zt().bT("data-pack-view-menu-stats")).d(zuArray3);
        zuArray2[2] = new CX().bT("data-pack-view-menu-divider");
        zuArray2[3] = new Ah(LC.b("Description", new Object[0])).bT("data-pack-view-menu-description-title");
        zuArray2[4] = new Ah(aFS2.getDescription()).bT("data-pack-view-menu-description");
        zuArray[1] = ((zt)new zt().bT("data-pack-view-menu-content")).d(zuArray2);
        string2 = ((Ab)new Ab().bT("data-pack-view-menu")).d(zuArray);
        this.p((zu<?>)((Object)string2));
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    static /* synthetic */ AO a(kL kL2) {
        return kL2.Dk;
    }

    static /* synthetic */ AO b(kL kL2) {
        return kL2.Dj;
    }

    static /* synthetic */ Ah c(kL kL2) {
        return kL2.Dh;
    }

    static /* synthetic */ Ah d(kL kL2) {
        return kL2.Di;
    }

    static /* synthetic */ AO e(kL kL2) {
        return kL2.Dg;
    }
}

