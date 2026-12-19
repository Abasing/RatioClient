/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ab;
import net.badlion.a.Es;
import net.badlion.a.Et;
import net.badlion.a.LC;
import net.badlion.a.aHj;
import net.badlion.a.db;
import net.badlion.a.qW;
import net.badlion.a.qY;
import net.badlion.a.yX;
import net.badlion.a.zV;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class qX
extends qW {
    protected final Es<?> FJ = this.rJ();
    protected zV BX = this.sE();

    public qX() {
        super("profile-center-menu");
        this.pO();
        this.p(this.FJ);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.a(new yX(zc.CENTER, 100L));
    }

    protected Es<?> rJ() {
        return (Es)new Et(LC.b("Profiles", new Object[0])).d(new zu[]{((zt)new zt().bT("center-blcs-menu-container")).y((zu<?>)((zt)new zt().bT("profile-center-menu-main-container")).l(this.au(false)))});
    }

    protected zV sE() {
        return ((zV)new zV().bT("profile-center-menu-left-scrollable")).n(this.vJ());
    }

    protected void pO() {
        ((Ab)((Ab)((Ab)this.FJ.st().Bi()).bU("center-igm-filter-box")).bT("profile-center-menu-left-container")).y(this.BX);
        this.FJ.a(aHj.PROFILES);
        this.FJ.sk().B(new qY(this));
    }
}

