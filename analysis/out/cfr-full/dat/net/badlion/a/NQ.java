/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Es;
import net.badlion.a.LC;
import net.badlion.a.Yl;
import net.badlion.a.aHj;
import net.badlion.a.db;
import net.badlion.a.nh;
import net.badlion.a.ni;
import net.badlion.a.qW;
import net.badlion.a.qZ;
import net.badlion.a.rE;
import net.badlion.a.rM;
import net.badlion.a.rP;
import net.badlion.a.ry;
import net.badlion.a.yM;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class nq
extends qZ {
    public nq() {
        this.aT(false);
        this.DP.setEnabled(false);
        if (db.minecraft.kA() == null) {
            this.aN(true);
        }
    }

    @Override
    public Es<?> rJ() {
        return new nh();
    }

    @Override
    protected String sD() {
        return super.sD();
    }

    @Override
    protected zV sE() {
        return ((zV)new zV().bT("lite-profile-center-menu-center-scrollable")).n(this.vJ());
    }

    @Override
    protected void pO() {
        this.FJ.st().d(new zu[]{new ni(LC.b("New Profile", new Object[0])).f(() -> {
            db.getInstance().getWrapper().getModProfileManager().aob();
            this.close();
            yM yM2 = db.getInstance().fI().k(qW.rb());
            yM2.b(this.zH());
        }), new ni(LC.b("Presets", new Object[0])).f(() -> {
            yM yM2 = db.getInstance().fI().a(ry.class, true);
            yM2.g(qW.rb());
        }), new ni(LC.b("Search", new Object[0])).f(() -> {
            yM yM2 = db.getInstance().fI().a(rM.class, true);
            yM2.g(qW.rb());
        }), new ni(LC.b("Uploaded", new Object[0])).f(() -> {
            yM yM2 = db.getInstance().fI().a(rP.class, true);
            yM2.g(qW.rb());
        }), new ni(LC.b("Open Folder", new Object[0])).f(() -> db.minecraft.k(db.getInstance().getModProfileManager().aoo())), new ni(LC.b("Settings", new Object[0])).f(() -> {
            Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
            db.getInstance().fI().f(new rE(yl2));
        })});
        this.FJ.y((zu<?>)((zt)new zt().bT(this.sD())).d(this.BX));
        ((nh)this.FJ).am(false);
        this.FJ.a(aHj.PROFILES);
        this.FJ.sk().B(this.BX::aK);
    }

    @Override
    public void sF() {
        super.sF();
        this.BX.BN();
        this.BX.n(this.vJ());
        this.BX.Bl();
    }
}

