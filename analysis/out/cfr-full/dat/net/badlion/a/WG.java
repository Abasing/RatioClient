/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.AB;
import net.badlion.a.Ag;
import net.badlion.a.Ah;
import net.badlion.a.CX;
import net.badlion.a.Df;
import net.badlion.a.Ew;
import net.badlion.a.JW;
import net.badlion.a.Kg;
import net.badlion.a.LC;
import net.badlion.a.aHj;
import net.badlion.a.db;
import net.badlion.a.wF;
import net.badlion.a.wH;
import net.badlion.a.wI;
import net.badlion.a.wJ;
import net.badlion.a.wK;
import net.badlion.a.wL;
import net.badlion.a.wM;
import net.badlion.a.wx;
import net.badlion.a.yX;
import net.badlion.a.zV;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;

public class wG
extends wx {
    private final zt Rw;
    private final Ew<?> FO;
    private zu<?> Ro;

    public wG() {
        super("left-blcs-menu");
        this.xy();
        this.Rw = (zt)((zt)new zt().bT("left-blcs-menu-container")).y(this.b(false, this.Rk));
        this.FO = (Ew)new Ew(LC.b("Category", new Object[0]), (Df)wF.NONE, (Df[])wF.settings(), (cx)new wH(this), (Function)new wI(this)).y(this.Rw);
        this.FO.a(aHj.SETTINGS);
        this.BI = this.FO.sk();
        this.BI.B(new wJ(this));
        this.BI.a(new Kg());
        this.p(this.FO);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.aL(true);
        this.a(new yX(zc.RIGHT, 100L));
        this.bQ("settings-menu");
        this.a(1, new JW(LC.b("New Emote Settings", new Object[0]), LC.b("We added new options for emotes for you to use", new Object[0]), this.Ro));
    }

    public Ew<?> xH() {
        return this.FO;
    }

    public void aA(boolean bl2) {
        this.a(bl2, null);
    }

    @Override
    protected wF sO() {
        return wF.NONE;
    }

    @Override
    public void b(wF wF2) {
        this.a(false, wF2);
    }

    public void a(boolean bl2, wF wF2) {
        wF2 = wF2 == null ? this.Rk : wF2;
        for (zu<?> zu2 : this.Rw.getChildren()) {
            zu2.rE();
        }
        this.Rw.getChildren().clear();
        this.Rw.y(this.b(bl2, wF2));
        for (zu<?> zu2 : this.Rw.getChildren()) {
            zu2.k(this);
        }
        this.Rw.Bl();
        this.FO.a(LC.b("Category", new Object[0]), wF2, wF.settings(), new wK(this), new wL(this));
        super.b(wF2);
    }

    private zu<?> b(boolean bl2, wF wF2) {
        if (!bl2 && wF2 == wF.NONE) {
            return ((zt)new zt().bT("smm-mods-container-main")).l(this.xI());
        }
        zu[] zuArray = new zu[3];
        zuArray[0] = ((zt)new zt().bT("smm-mod-options-header")).d(new zu[]{new Ah(wF2.getName()).bT("smm-mod-options-header-title"), new AB("mod-options").f(new wM(this))});
        zuArray[1] = new CX().bT("smm-mod-options-div");
        this.Ew = (zV)new zV().bT("left-blcs-menu-container-search");
        zuArray[2] = this.Ew;
        return ((zt)new zt().bT("left-blcs-menu-container")).d(zuArray);
    }

    private Collection<zu<?>> xI() {
        ArrayList arrayList = new ArrayList();
        for (wF wF2 : wF.settings()) {
            if (wF2 == wF.NONE) continue;
            Ag ag2 = new Ag(this, wF2);
            arrayList.add(ag2);
            if (wF2 != wF.EMOTES) continue;
            this.Ro = ag2;
        }
        return arrayList;
    }
}

