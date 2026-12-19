/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Set;
import net.badlion.a.AB;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.CY;
import net.badlion.a.FW;
import net.badlion.a.LC;
import net.badlion.a.Yq;
import net.badlion.a.db;
import net.badlion.a.nc;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.bo;

public class ne
extends nc {
    private final long GK = System.currentTimeMillis();
    private Yq GL;

    public ne() {
        Object t2 = ((Ab)new Ab().bT("popup-new-mods-menu")).d(new zu[]{((Ab)new Ab().bT("popup-menu-header")).d(new zu[]{new Ah(LC.b("Check out these new features in {0}!", "BLC 4.4.4")).bT("popup-menu-header-title-small"), new AB("popup-new-mods-menu").f(() -> this.close())}), ((zt)new zt().bT("cmm-mods-container-anchor")).y(this.so())});
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private zt so() {
        zt zt2 = (zt)new zt().bT("new-mods-container-main");
        Set<Class<? extends Yq>> set = db.getInstance().getWrapper().getModProfileManager().aol();
        for (bo bo2 : db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCi()) {
            for (Yq yq2 : bo2.bCp()) {
                if (!set.contains(yq2.getClass())) continue;
                zt2.y(new FW(yq2, bo2, "cmm"));
            }
        }
        return zt2;
    }

    @Override
    public void close(boolean bl2) {
        nc nc2;
        super.close(bl2);
        db.getInstance().getWrapper().getModProfileManager().aoe();
        db.getInstance().fI().k(nc.rb());
        if (this.GL != null && (nc2 = db.getInstance().fI().r(nc.rb())) instanceof nc) {
            nc2.d(this.GL);
        }
    }

    @Override
    public boolean p(int n2, int n3, int n4) {
        if (n4 == 0 && this.GK + 100L < System.currentTimeMillis() && !this.H(n2, n3) && !db.getInstance().fI().Ah()) {
            this.close();
            return true;
        }
        return super.p(n2, n3, n4);
    }

    @Override
    public void d(Yq yq2) {
        this.GL = yq2;
    }

    protected CY rN() {
        return null;
    }

    protected /* synthetic */ zu rK() {
        return this.rN();
    }
}

