/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AO;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.EI;
import net.badlion.a.Go;
import net.badlion.a.HJ;
import net.badlion.a.Ku;
import net.badlion.a.LC;
import net.badlion.a.VJ;
import net.badlion.a.db;
import net.badlion.a.pA;
import net.badlion.a.pB;
import net.badlion.a.pC;
import net.badlion.a.pD;
import net.badlion.a.pE;
import net.badlion.a.pF;
import net.badlion.a.pG;
import net.badlion.a.pz;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class py
extends yM
implements pG {
    private static final long Kk = 1000L;
    private VJ Kl;
    private final Go<?> Km;
    private final EI<?> Kn;
    private Ab<?> JB;
    private HJ Ko;
    private long Kp;

    public py() {
        this.aN(true);
        this.aM(true);
        zu[] zuArray = new zu[4];
        zuArray[0] = new Aa(LC.b("Direct Connect", new Object[0]), new zu[0]).BU();
        zuArray[1] = ((Ab)new Ab().bT("direct-connect-menu-header-container")).d(new zu[]{new Ah(LC.b("Connect directly to a server", new Object[0])).bT("direct-connect-menu-header-text")});
        zu[] zuArray2 = new zu[2];
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = new Ah(LC.b("Server Preview", new Object[0])).bT("direct-connect-menu-text-label");
        this.Km = new Go(null).b(this);
        zuArray3[1] = this.Km;
        zuArray2[0] = ((zt)new zt().bT("direct-connect-menu-preview-container")).d(zuArray3);
        zu[] zuArray4 = new zu[2];
        zuArray4[0] = new Ah(LC.b("Server Address", new Object[0])).bT("direct-connect-menu-text-label");
        this.Kn = (EI)new EI(new pz(this)).bT("direct-connect-menu-server-address-input-field");
        zuArray4[1] = this.Kn;
        zuArray2[1] = ((zt)new zt().bT("direct-connect-menu-server-address-container")).d(zuArray4);
        zuArray[2] = ((Ab)new Ab().bT("direct-connect-menu-main-container")).d(zuArray2);
        zuArray[3] = ((Ab)new Ab().bT("direct-connect-menu-footer-container")).d(new zu[]{((AO)new AO(LC.b("Cancel", new Object[0])).bT("direct-connect-menu-footer-button")).f(new pA(this)), ((AO)((AO)new AO(LC.b("Join Server", new Object[0])).bT("direct-connect-menu-footer-button")).bT("direct-connect-menu-footer-join-button")).f(new pB(this))});
        this.JB = (Ab)((Ab)new Ab().bT("direct-connect-menu-container")).d(zuArray);
        this.Kn.Eg().cf(db.minecraft.getGameSettings().ahj());
        this.c(this.JB);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void tick() {
        super.tick();
        this.Km.b(this.Kl);
        this.Km.ct(this.Kl.getServerName());
        this.Km.e(this.Kl.adf());
        this.Km.a(this.Kl.adc(), this.Kl.add());
        this.Km.cu(this.Kl.adg());
        this.Km.b(this.Kl.adi() ? -2L : this.Kl.adj(), this.Kl.getVersion());
        this.Km.d(this.Kl.adk(), this.Kl.adl());
        if (System.currentTimeMillis() - this.Kp >= 1000L) {
            db.jf.c(this.Kl);
        }
    }

    @Override
    public void a(Go<?> go2, boolean bl2, int n2, int n3) {
        if (this.Ko != null) {
            this.Ko.rE();
            this.getElements().remove(this.Ko);
            this.Ko = null;
        }
        if (go2 != null) {
            this.Ko = (HJ)((HJ)new HJ(500, 800, new pC(this)).a(new Ku(n2), new Ku(n3 + 10))).bT("right-click-right-margin");
            this.Ko.a(new pD(this, go2), new zu[]{new Ah(LC.b("Connect", new Object[0])).bT("right-click-option-text")});
            boolean bl3 = false;
            for (VJ vJ2 : db.jf.adq()) {
                if (!go2.EX().Vy().equals(vJ2.Vy())) continue;
                bl3 = true;
                break;
            }
            if (bl3) {
                this.Ko.a(new pE(this, go2), new zu[]{new Ah(LC.b("Edit", new Object[0])).bT("right-click-option-text")});
            } else {
                this.Ko.a(new pF(this, go2), new zu[]{new Ah(LC.b("Add Server", new Object[0])).bT("right-click-option-text")});
            }
            this.p(this.Ko);
            this.Ko.k(this);
            this.Ko.Bl();
        }
    }

    static /* synthetic */ long a(py py2, long l2) {
        py2.Kp = l2;
        return py2.Kp;
    }

    static /* synthetic */ VJ a(py py2, VJ vJ2) {
        py2.Kl = vJ2;
        return py2.Kl;
    }

    static /* synthetic */ EI a(py py2) {
        return py2.Kn;
    }
}

