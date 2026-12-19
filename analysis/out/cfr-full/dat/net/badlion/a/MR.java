/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import net.badlion.a.AC;
import net.badlion.a.AE;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.EA;
import net.badlion.a.LC;
import net.badlion.a.Yq;
import net.badlion.a.Yv;
import net.badlion.a.aHj;
import net.badlion.a.ayS;
import net.badlion.a.db;
import net.badlion.a.gG;
import net.badlion.a.gP;
import net.badlion.a.gz;
import net.badlion.a.mS;
import net.badlion.a.mT;
import net.badlion.a.mU;
import net.badlion.a.mV;
import net.badlion.a.ns;
import net.badlion.a.nt;
import net.badlion.a.nu;
import net.badlion.a.nv;
import net.badlion.a.yM;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class mR
extends yM {
    private final gz DP = new gz();
    private final EA<?> Ga;
    private final zV Gb;
    private Yv Gc = Yv.ALL;

    public mR() {
        LinkedHashSet<Yv> linkedHashSet = new LinkedHashSet<Yv>();
        linkedHashSet.add(Yv.ALL);
        for (Yq yq2 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            if (yq2.isModAdded() || !yq2.isShowInModslist()) continue;
            linkedHashSet.addAll(yq2.getModFilters());
        }
        Yv[] yvArray = linkedHashSet.toArray(new Yv[0]);
        zu[] zuArray = new zu[2];
        zuArray[0] = ((Ab)new Ab().bT("lite-addmod-sub")).d(new zu[]{((AC)new AC(gP.wN).bT("lite-addmod-back")).f(new mS(this)), new Ah(LC.b("Add Extra Mods", new Object[0])).bT("lite-addmod-subtitle"), new AE(gP.vA, yvArray, new mT(this), new mU(this)).bG(true).bT("lite-addmod-filter")});
        this.Gb = (zV)new zV().bT("lite-addmod-content");
        zuArray[1] = this.Gb;
        this.Ga = (EA)new EA().y((zu<?>)((zt)new zt().bT("lite-addmod-anchor")).d(zuArray));
        this.rU();
        this.rV();
        this.aT(true);
        this.aM(true);
        this.zy().bf(true);
        this.p(this.Ga);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private void rU() {
        this.Ga.a(aHj.MODS);
        this.Ga.DJ();
        this.Ga.ss();
        this.Ga.sk().B(new mV(this));
    }

    private void rV() {
        Object object;
        HashSet<ayS> hashSet = new HashSet<ayS>();
        ArrayList<ns> arrayList = new ArrayList<ns>();
        for (Yq object2 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            if (!object2.isShowInModslist()) continue;
            object = object2.getSection();
            if (object != null) {
                if (((ayS)object).bne() || !hashSet.add((ayS)object)) continue;
                arrayList.add(new nv((ayS)object));
                continue;
            }
            if (object2.isModAdded()) continue;
            arrayList.add(new nu(object2, null));
        }
        Collections.sort(arrayList);
        for (nt nt2 : arrayList) {
            if (this.Gc != Yv.ALL && !nt2.sx().contains(this.Gc)) continue;
            object = new StringBuilder(nt2.getDisplayName() + zV.Xn + nt2.getDescription());
            for (Yv yv2 : nt2.sx()) {
                ((StringBuilder)object).append(zV.Xn).append(yv2.getName());
            }
            this.Gb.a(new zV.a(((StringBuilder)object).toString(), nt2.b(this)));
        }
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

    public void refresh() {
        for (zu<?> zu2 : this.Gb.getChildren()) {
            zu2.rE();
        }
        this.Gb.vp();
        this.rV();
        for (zu<?> zu2 : this.Gb.getChildren()) {
            zu2.k(this);
        }
        this.Gb.aK(this.Ga.sk().Eg().DU());
    }

    static /* synthetic */ Yv a(mR mR2, Yv yv2) {
        mR2.Gc = yv2;
        return mR2.Gc;
    }

    static /* synthetic */ zV a(mR mR2) {
        return mR2.Gb;
    }
}

