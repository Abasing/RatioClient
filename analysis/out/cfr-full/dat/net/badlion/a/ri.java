/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
package net.badlion.a;

import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.badlion.a.AO;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Gw;
import net.badlion.a.IH;
import net.badlion.a.LC;
import net.badlion.a.YB;
import net.badlion.a.db;
import net.badlion.a.gN;
import net.badlion.a.gP;
import net.badlion.a.rj;
import net.badlion.a.rk;
import net.badlion.a.rl;
import net.badlion.a.rm;
import net.badlion.a.rn;
import net.badlion.a.ro;
import net.badlion.a.rp;
import net.badlion.a.yM;
import net.badlion.a.yX;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.a.zz;

public class ri
extends yM {
    private static final Map<String, gN> LW = ImmutableMap.builder().put((Object)"Default", (Object)gP.zs).put((Object)"Survival", (Object)gP.zt).put((Object)"PvP", (Object)gP.zu).put((Object)"Bedwars", (Object)gP.zv).put((Object)"Minigames", (Object)gP.zw).put((Object)"Skyblock", (Object)gP.zx).build();
    private final zt LX;
    private final Gw<?> LY;
    private Ah<?> LZ;
    private Ah<?> Ma;
    private YB Mb = null;

    public ri() {
        zu[] zuArray = new zu[3];
        zuArray[0] = new Aa(LC.b("Pick first time profile", new Object[0]), new zu[0]).BU();
        zu[] zuArray2 = new zu[2];
        this.LX = (zt)new zt().bT("lite-profile-intro-content-left");
        zuArray2[0] = this.LX;
        this.LY = ((Gw)new Gw().bT("lite-profile-intro-content-image")).cp(true);
        zuArray2[1] = this.LY;
        zuArray[1] = ((Ab)new Ab().bT("lite-profile-intro-content")).d(zuArray2);
        zuArray[2] = ((Ab)new Ab().bT("lite-profile-intro-footer")).d(new zu[]{((AO)new AO("lite-profile-intro-footer", LC.b("Confirm", new Object[0])).bT("lite-profile-intro-footer-highlight")).f(new rj(this)), new AO("lite-profile-intro-footer", LC.b("Skip", new Object[0])).f(new rk(this))});
        Object t2 = ((Ab)new Ab().bT("lite-profile-intro-main")).d(zuArray);
        this.vQ();
        this.zy().be(true);
        this.zy().bg(false);
        this.zy().bf(true);
        this.a(new yX(zc.CENTER, 100L));
        this.aR(true);
        this.p((zu<?>)t2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private zu<?> vP() {
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[2];
        this.LZ = (Ah)new Ah(LC.b("Loading...", new Object[0])).bT("lite-profile-intro-content-image-title");
        zuArray2[0] = this.LZ;
        this.Ma = (Ah)new Ah(LC.b("Loading...", new Object[0])).bT("lite-profile-intro-content-image-description");
        zuArray2[1] = this.Ma;
        zuArray[0] = ((zz)new zz().bT("lite-profile-intro-content-image-text-container-gradient")).d(zuArray2);
        return ((Ab)new Ab().bT("lite-profile-intro-content-image-text-container")).d(zuArray);
    }

    private void vQ() {
        List<YB> list = db.getInstance().getWrapper().getModProfileManager().aop();
        Collections.sort(list, new rl(this));
        int n2 = 0;
        for (YB yB2 : list) {
            int n3;
            if ((n3 = n2++) == 0) {
                this.Mb = yB2;
            }
            this.LX.y((zu<?>)new IH("lite-profile-intro-content-left", (String)null, yB2.getName()).s(new rn(this, n3)).f(new rm(this, yB2, n3)));
            this.LY.cx(ri.e(yB2).nz());
        }
    }

    private void b(YB yB2) {
        this.LZ.ca(yB2.getName());
        this.Ma.ca(yB2.getDescription());
    }

    private void c(YB yB2) {
        if (yB2 != null) {
            db.getInstance().getWrapper().getModProfileManager().a(yB2, null, new ro(this));
        }
    }

    private void d(YB yB2) {
        db.minecraft.q(new rp(this, yB2));
    }

    private static gN e(YB yB2) {
        gN gN2 = LW.get(yB2.getName());
        return gN2 != null ? gN2 : gP.zs;
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
    }

    static /* synthetic */ YB a(ri ri2) {
        return ri2.Mb;
    }

    static /* synthetic */ void a(ri ri2, YB yB2) {
        ri2.c(yB2);
    }

    static /* synthetic */ YB b(ri ri2, YB yB2) {
        ri2.Mb = yB2;
        return ri2.Mb;
    }

    static /* synthetic */ Gw b(ri ri2) {
        return ri2.LY;
    }

    static /* synthetic */ void c(ri ri2, YB yB2) {
        ri2.d(yB2);
    }
}

