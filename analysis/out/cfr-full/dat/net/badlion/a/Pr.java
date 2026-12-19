/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AK;
import net.badlion.a.AO;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.EI;
import net.badlion.a.LC;
import net.badlion.a.VJ;
import net.badlion.a.db;
import net.badlion.a.ps;
import net.badlion.a.pt;
import net.badlion.a.pu;
import net.badlion.a.pv;
import net.badlion.a.pw;
import net.badlion.a.px;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class pr
extends yM {
    private final VJ Kf;
    private String name;
    private String ip;
    private VJ.b Kg;
    private final boolean Kh;

    public pr() {
        this((VJ)null);
    }

    public pr(VJ vJ2) {
        this(vJ2, false);
    }

    public pr(VJ vJ2, boolean bl2) {
        String string;
        this.aN(true);
        this.aM(true);
        this.Kf = vJ2;
        this.Kh = bl2;
        String string2 = string = bl2 ? LC.b("Edit Server Info", new Object[0]) : LC.b("Add Server", new Object[0]);
        if (vJ2 != null) {
            this.name = vJ2.getServerName();
            this.ip = vJ2.Vy();
            this.Kg = vJ2.ado();
        } else {
            this.name = LC.b("Minecraft Server", new Object[0]);
            this.ip = "";
            this.Kg = VJ.b.PROMPT;
        }
        Ab ab2 = (Ab)((Ab)new Ab().bT("add-edit-server-menu-container")).d(new zu[]{new Aa(string, new zu[0]).BU(), ((Ab)new Ab().bT("add-edit-server-menu-header-container")).d(new zu[]{new Ah(LC.b("Configure your Multiplayer Server", new Object[0])).bT("add-edit-server-menu-header-text")}), ((Ab)new Ab().bT("add-edit-server-menu-main-container")).d(new zu[]{((zt)new zt().bT("add-edit-server-menu-input-container")).d(new zu[]{new Ah(LC.b("Server Name", new Object[0])).bT("add-edit-server-menu-text-label"), new EI("", this.name, new ps(this)).bT("add-edit-server-menu-input-field")}), ((zt)new zt().bT("add-edit-server-menu-input-container")).d(new zu[]{new Ah(LC.b("Server Address", new Object[0])).bT("add-edit-server-menu-text-label"), new EI("", this.ip, new pt(this)).bT("add-edit-server-menu-input-field")}), ((zt)new zt().bT("add-edit-server-menu-input-container")).d(new zu[]{new AK(LC.cW("Server Resource Packs: {0}"), this.Kg, VJ.b.values(), new pu(this), new pv(this)).bT("add-edit-server-menu-list-button")})}), ((Ab)new Ab().bT("add-edit-server-menu-footer-container")).d(new zu[]{((AO)new AO(LC.b("Cancel", new Object[0])).bT("add-edit-server-menu-footer-button")).f(new pw(this)), ((AO)((AO)new AO(LC.b("Done", new Object[0])).bT("add-edit-server-menu-footer-button")).bT("add-edit-server-menu-footer-join-button")).f(new px(this, vJ2))})});
        this.c(ab2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    static /* synthetic */ String a(pr pr2, String string) {
        pr2.name = string;
        return pr2.name;
    }

    static /* synthetic */ String b(pr pr2, String string) {
        pr2.ip = string;
        return pr2.ip;
    }

    static /* synthetic */ VJ.b a(pr pr2, VJ.b b2) {
        pr2.Kg = b2;
        return pr2.Kg;
    }

    static /* synthetic */ String a(pr pr2) {
        return pr2.ip;
    }

    static /* synthetic */ boolean b(pr pr2) {
        return pr2.Kh;
    }

    static /* synthetic */ String c(pr pr2) {
        return pr2.name;
    }

    static /* synthetic */ VJ.b d(pr pr2) {
        return pr2.Kg;
    }
}

