/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ac;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Ay;
import net.badlion.a.Fe;
import net.badlion.a.LC;
import net.badlion.a.afK;
import net.badlion.a.afL;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.gm;
import net.badlion.a.oo;
import net.badlion.a.op;
import net.badlion.a.oq;
import net.badlion.a.os;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class on
extends yM {
    public on(afK afK2) {
        this.g(os.class);
        this.aM(true);
        zt zt2 = (zt)((zt)new zt().bT("quickplay-anchor")).d(new zu[]{new Ac(LC.b("Quickplay", new Object[0])).BV(), ((zt)new zt().bT("quickplay-game-title")).d(new zu[]{new Ae(afK2.axZ()).bT("quickplay-game-title-icon"), new Ah(afK2.getName()).bT("quickplay-game-title-text")}), ((zt)new zt().bT("quickplay-game-buttons")).l(this.a(afK2))});
        this.p(zt2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private Collection<zu<?>> a(afK afK2) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, afL> entry : afK2.axY().entrySet()) {
            gm gm2 = entry.getValue().aye();
            Ay ay2 = (Ay)new AC("quickplay-game-buttons-reset", gP.vL).bj(!gm2.mn());
            ay2.f(new oo(this, gm2, ay2));
            arrayList.add((zu<?>)((zt)new zt().bT("quickplay-game-buttons-anchor")).d(new zu[]{((AO)new AO(entry.getKey()).bT("quickplay-game-buttons-btn")).f(new op(this, entry)), ((Fe)new Fe(gm2, LC.b("QuickPlay", new Object[0])).bT("quickplay-game-buttons-keybind")).C(new oq(this, ay2)), ay2}));
        }
        return arrayList;
    }
}

