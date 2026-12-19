/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.EA;
import net.badlion.a.Es;
import net.badlion.a.GT;
import net.badlion.a.Hc;
import net.badlion.a.LC;
import net.badlion.a.YB;
import net.badlion.a.aHj;
import net.badlion.a.db;
import net.badlion.a.gG;
import net.badlion.a.gz;
import net.badlion.a.qX;
import net.badlion.a.ra;
import net.badlion.a.rb;
import net.badlion.a.rc;
import net.badlion.a.rd;
import net.badlion.a.re;
import net.badlion.a.rf;
import net.badlion.a.rg;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class qZ
extends qX {
    protected final gz DP = new gz();

    public qZ() {
        this.zy().bg(false);
        this.zy().bf(true);
        this.aT(true);
    }

    @Override
    public Es<?> rJ() {
        EA eA2 = new EA();
        eA2.DJ();
        eA2.ss();
        return eA2;
    }

    @Override
    protected zV sE() {
        return ((zV)new zV().bT("lite-profile-center-menu-center-scrollable")).n(this.vJ());
    }

    @Override
    protected Hc<?> a(YB yB2, String string) {
        db.getInstance().getWrapper().getModProfileManager().n(yB2);
        GT gT2 = new GT(yB2);
        if (string != null) {
            gT2.bT(string);
        }
        return gT2;
    }

    protected String sD() {
        return "lite-profile-center-menu-center-main";
    }

    @Override
    protected void pO() {
        this.FJ.y((zu<?>)((zt)new zt().bT(this.sD())).d(new zu[]{((Ab)new Ab().bT("lite-settings-center-blcs-menu-container-profiles-header")).d(new zu[]{new AO("lite-profile-menu-button", LC.b("New Profile", new Object[0])).f(new ra(this)), new AO("lite-profile-menu-button", LC.b("Presets", new Object[0])).f(new rb(this)), new AO("lite-profile-menu-button", LC.b("Search", new Object[0])).f(new rc(this)), new AO("lite-profile-menu-button", LC.b("Uploaded", new Object[0])).f(new rd(this)), new AO("lite-profile-menu-button", LC.b("Open Folder", new Object[0])).f(new re(this)), new AO("lite-profile-menu-button", LC.b("Settings", new Object[0])).f(new rf(this))}), this.BX}));
        this.FJ.a(aHj.PROFILES);
        this.FJ.sk().B(new rg(this));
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
}

