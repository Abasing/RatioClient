/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.AO;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Ay;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.hQ;
import net.badlion.a.hR;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class hP
extends yM {
    public hP() {
        this.c(new zu[]{((zt)new zt().bT("escape-premium-upgrade-header-main")).d(new zu[]{((zt)new zt().bT("escape-premium-upgrade-header")).d(new zu[]{((Ae)new Ae(gP.zR).bT("escape-premium-upgrade-header-body")).l(this.pb())})})});
        this.aX(true);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private List<zu<?>> pb() {
        ArrayList arrayList = new ArrayList();
        int n2 = 0;
        arrayList.add((zu<?>)((Ae)new Ae(gP.zM).bT("escape-premium-upgrade-header-body-icon")).bx(true));
        arrayList.add((zu<?>)new AO("escape-premium-upgrade-header-body" + (n2 > 0 ? "-discount" : ""), LC.b("UPGRADE", new Object[0])).f(new hQ(this)));
        if (n2 > 0) {
            arrayList.add((zu<?>)((zu)((Ay)((Ay)new Ay().Ba()).bT("escape-premium-upgrade-header-body-discount-side-btn")).f(new hR(this))).y((zu<?>)((zt)new zt().bT("escape-premium-upgrade-header-body-discount-side")).d(new zu[]{new Ah(n2 + "%").bT("escape-premium-upgrade-header-body-discount-side-btn-text"), (zu)((Ah)new Ah("OFF").bT("escape-premium-upgrade-header-body-discount-side-btn-text-bottom")).oA()})));
        }
        return arrayList;
    }
}

