/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.AO;
import net.badlion.a.Ac;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.oB;
import net.badlion.a.oC;
import net.badlion.a.os;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class oA
extends yM {
    public oA() {
        this.g(os.class);
        this.aM(true);
        zt zt2 = (zt)((zt)new zt().bT("quickplay-anchor")).d(new zu[]{new Ac(LC.b("Quickplay", new Object[0])).BV(), ((zt)new zt().bT("quickplay-game-title")).d(new zu[]{new Ae(gP.xr).bT("quickplay-game-title-icon"), new Ah(LC.b("Party Mode", new Object[0])).bT("quickplay-game-title-text")}), ((zt)new zt().bT("quickplay-game-buttons")).l(this.tt())});
        this.p(zt2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private Collection<zu<?>> tt() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((zu<?>)((AO)new AO(LC.cW("Configuration")).bT("quickplay-game-party-buttons")).f(new oB(this)));
        arrayList.add((zu<?>)((AO)new AO(LC.cW("Launch")).bT("quickplay-game-party-buttons")).f(new oC(this)));
        return arrayList;
    }
}

