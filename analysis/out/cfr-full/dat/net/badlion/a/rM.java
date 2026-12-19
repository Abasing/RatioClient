/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.badlion.a.Ah;
import net.badlion.a.Dz;
import net.badlion.a.EN;
import net.badlion.a.GU;
import net.badlion.a.Gz;
import net.badlion.a.IH;
import net.badlion.a.LC;
import net.badlion.a.YB;
import net.badlion.a.YK;
import net.badlion.a.aBV;
import net.badlion.a.aHx;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.rD;
import net.badlion.a.rN;
import net.badlion.a.rO;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class rM
extends rD {
    @aBV
    public static final String My = LC.b("Search Online Profiles", new Object[0]);
    private zu<?> Mz;
    private EN<?> BI;
    private Gz HF;
    private Ah<?> MA;
    private List<YB> MB = new ArrayList<YB>();
    private final List<String> tags = new ArrayList<String>();
    private aHx.a sortOrder = aHx.a.MOST_POPULAR;

    public rM() {
        this.bp(My);
        this.bq("");
    }

    @Override
    public Collection<zu<?>> vR() {
        zu[] zuArray = new zu[2];
        zu[] zuArray2 = new zu[2];
        zu[] zuArray3 = new zu[2];
        this.BI = (EN)new EN().B(this::bq).bT("profile-search-modal-search");
        zuArray3[0] = this.BI;
        zuArray3[1] = new Dz<aHx.a>(aHx.a.MOST_POPULAR, aHx.a.values(), a2 -> {
            this.sortOrder = a2;
            this.bq(this.BI.Eg().DU());
        }, aHx.a::getNiceName).bT("profile-search-modal-dropdown");
        zuArray2[0] = ((zt)new zt().bT("profile-search-modal-line")).d(zuArray3);
        zuArray2[1] = ((zt)new zt().bT("profile-search-modal-button-container")).l(this.vX());
        zuArray[0] = ((zt)new zt().bT("profile-search-modal-top-container")).d(zuArray2);
        zu[] zuArray4 = new zu[1];
        this.HF = this.ta();
        zuArray4[0] = this.HF;
        this.Mz = ((zt)new zt().bT("profile-search-modal-center-container")).d(zuArray4);
        zuArray[1] = this.Mz;
        return Arrays.asList(zuArray);
    }

    private Collection<zu<?>> vX() {
        ArrayList arrayList = new ArrayList();
        for (YK yK2 : YK.values()) {
            if (yK2 == YK.ALL) continue;
            arrayList.add((zu<?>)((IH)new IH(yK2.getTagName()).s(new rO(this, yK2)).f(new rN(this, yK2))).bT("profile-search-modal-button"));
        }
        return arrayList;
    }

    private Gz ta() {
        ArrayList arrayList = new ArrayList();
        Object t2 = new zt().bT("profile-search-modal-page");
        if (this.MB != null) {
            for (int i2 = 0; i2 < this.MB.size(); ++i2) {
                YB yB2;
                if (i2 > 0 && i2 % 25 == 0) {
                    arrayList.add((zu<?>)t2);
                    t2 = new zt().bT("profile-search-modal-page");
                }
                if ((yB2 = this.MB.get(i2)).anR() == null) {
                    yB2.fb(gP.wE.nz());
                }
                ((zu)t2).y(new GU(this, yB2, db.minecraft.lT().getPlayerUUID().equals(yB2.anH())));
            }
        }
        arrayList.add((zu<?>)t2);
        return ((Gz)new Gz(Math.min(5, arrayList.size())).bT("profile-search-modal-page-element")).q(arrayList);
    }

    public void qG() {
        if (this.HF != null) {
            this.HF.Fh();
            this.HF.rE();
            this.Mz.getChildren().remove(this.HF);
            this.HF = null;
        }
        if (this.MA != null) {
            this.MA.rE();
            this.Mz.getChildren().remove(this.MA);
            this.MA = null;
        }
        if (this.MB != null) {
            this.HF = this.ta();
            this.Mz.y(this.HF);
            this.HF.k(this);
            this.Mz.Bl();
        } else {
            this.br(LC.b("No profiles found", new Object[0]));
        }
    }

    public void vY() {
        this.bq(this.BI.Eg().DU());
    }

    private void bq(String string) {
        if (this.HF != null) {
            this.HF.rE();
            this.Mz.getChildren().remove(this.HF);
            this.HF = null;
        }
        if (this.MA == null) {
            this.br(LC.b("Loading...", new Object[0]));
        }
        db.getInstance().fU().a(string, this.tags, null, this.sortOrder, 0, 30);
    }

    private void br(String string) {
        this.MA = (Ah)new Ah(string).bT("profile-search-modal-text");
        this.Mz.y(this.MA);
        this.MA.k(this);
        this.Mz.Bl();
    }

    public List<YB> vZ() {
        return this.MB;
    }

    static /* synthetic */ List a(rM rM2) {
        return rM2.tags;
    }

    static /* synthetic */ EN b(rM rM2) {
        return rM2.BI;
    }

    static /* synthetic */ void a(rM rM2, String string) {
        rM2.bq(string);
    }
}

