/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.AO;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.BW;
import net.badlion.a.Bk;
import net.badlion.a.Bz;
import net.badlion.a.Ch;
import net.badlion.a.EN;
import net.badlion.a.IH;
import net.badlion.a.LC;
import net.badlion.a.aCU;
import net.badlion.a.aDc;
import net.badlion.a.aNG;
import net.badlion.a.jT;
import net.badlion.a.jU;
import net.badlion.a.jV;
import net.badlion.a.jW;
import net.badlion.a.jn;
import net.badlion.a.yM;
import net.badlion.a.zN;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.jetbrains.annotations.NotNull;

public class jS
extends jn {
    public jS(Class<? extends yM> clazz, jn.a a2) {
        super(clazz, a2);
    }

    @Override
    protected <T extends zu<?>> zu<?> a(T ... TArray) {
        return ((zt)new zt().bT("lite-cosmetics-menu-root")).d(new zu[]{((Ab)new Ab().bT("lite-full-screen-menu-container")).d((zu<?>[])TArray)});
    }

    @Override
    protected BW qc() {
        return (BW)new BW(-0.15f, true).bT("cosmetics-menu-player-preview");
    }

    @Override
    @NotNull
    protected Bk a(aCU aCU2, boolean bl2, Ch ch2) {
        return new Bz(this, aCU2, bl2, ch2);
    }

    @Override
    protected zu<?> qd() {
        return ((Aa)new Aa(LC.b("Cosmetics", new Object[0]), new zu[0]).bT("cosmetics-menu-header-container")).BU();
    }

    @Override
    protected zN<aCU> qb() {
        return (zN)((zN)super.qb().bU("cosmetics-menu-cosmetics-container")).bT("lite-cosmetics-menu-cosmetics-container");
    }

    @Override
    protected zu<?> qe() {
        zu[] zuArray = new zu[2];
        zuArray[0] = ((Ab)new Ab().bT("cosmetics-menu-outfits-container")).d(new zu[]{new AO("cosmetics-menu-outfits-button", LC.b("Outfits", new Object[0])).f(new jT(this))});
        this.BK = (zt)((zt)new zt().bT("cosmetics-menu-category-container")).l(this.pW());
        zuArray[1] = this.BK;
        return ((Ab)new Ab().bT("lite-cosmetics-menu-left-container")).d(zuArray);
    }

    @Override
    protected zu<?> a(aNG aNG2) {
        return ((IH)new IH("lite-cosmetics-menu-category-tab", this.c(aNG2), aDc.i(aNG2)).f(new jV(this, aNG2))).s(new jU(this, aNG2));
    }

    @Override
    protected EN<?> qf() {
        return (EN)new EN(new jW(this)).bT("lite-cosmetics-menu-cosmetics-search");
    }

    @Override
    protected zu<?> a(zu<?> zu2) {
        return ((Ab)new Ab().bT("cosmetics-menu-right-container")).d(zu2);
    }
}

