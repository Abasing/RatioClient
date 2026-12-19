/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Aw;
import net.badlion.a.Ay;
import net.badlion.a.Yq;
import net.badlion.a.agf;
import net.badlion.a.db;
import net.badlion.a.tF;
import net.badlion.a.tG;
import net.badlion.a.tH;
import net.badlion.a.tI;
import net.badlion.a.tN;
import net.badlion.a.tx;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.co;

public class tE
extends tN {
    private final tx Ol;

    public tE(tx tx2) {
        this.Ol = tx2;
        this.p(this.wH());
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    protected zu<?> wH() {
        Ab ab2 = (Ab)new Ab().bT("replay-effects-menu-center-container");
        List<co<Yq>> list = agf.bdC.get((Object)this.Ol);
        for (co<Yq> co2 : list) {
            Yq yq2 = co2.get();
            if (yq2 == null) continue;
            Ay ay2 = (Ay)((Ay)((zu)new Ay().f(new tF(this, yq2))).bT("button default-outline default-rounding")).bT("replay-effects-row-mods-container-mod");
            az az2 = new az(yq2.isEnabled());
            ay2.d(new zu[]{((Ae)new Ae(yq2.getIconTextureKey()).bT("smm-row-mods-container-mod-icon")).bx(true), new Ah(yq2.getDisplayName()).bT("replay-effects-mods-container-mod-text"), new Aw(az2, new tG(this, yq2)).bT("smm-row-mods-container-mod-toggle")});
            ab2.d(new zu[]{ay2});
        }
        return ((zt)new zt().bT("replay-effects-menu-container")).d(new zu[]{new Aa(this.Ol.toString(), new zu[0]).d(new tH(this)), ab2});
    }

    private void q(Yq yq2) {
        tI tI2 = new tI(yq2);
        db.getInstance().fI().c(tI2, false);
        this.close();
    }

    static /* synthetic */ void a(tE tE2, Yq yq2) {
        tE2.q(yq2);
    }
}

