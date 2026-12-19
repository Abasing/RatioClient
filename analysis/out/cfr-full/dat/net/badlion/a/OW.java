/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ac;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Aw;
import net.badlion.a.LC;
import net.badlion.a.afK;
import net.badlion.a.afL;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.oA;
import net.badlion.a.ox;
import net.badlion.a.oy;
import net.badlion.a.oz;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class ow
extends yM {
    public ow() {
        this.g(oA.class);
        this.aM(true);
        zt zt2 = (zt)((zt)new zt().bT("quickplay-anchor")).d(new zu[]{new Ac(LC.b("Quickplay", new Object[0])).BV(), ((zt)new zt().bT("quickplay-game-title")).d(new zu[]{new Ae(gP.xr).bT("quickplay-game-title-icon"), new Ah(LC.b("Party Mode Games Configuration", new Object[0])).bT("quickplay-game-title-text")}), ((zt)new zt().bT("quickplay-game-party-config-buttons")).d(new zu[]{((AO)new AO(LC.cW("Launch")).bT("quickplay-game-party-buttons")).f(new ox(this)), ((AO)new AO(LC.cW("Toggle All On")).bT("quickplay-game-party-buttons")).f(new oy(this)), ((AO)new AO(LC.cW("Toggle All Off")).bT("quickplay-game-party-buttons")).f(new oz(this))}), ((zt)new zt().bT("quickplay-game-party-config-options")).l(this.ts())});
        this.p(zt2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private void ap(boolean bl2) {
        for (afK afK2 : db.getInstance().getActiveModProfile().getQuickPlay().axM()) {
            for (afL afL2 : afK2.axY().values()) {
                afL2.ayb().setValue(bl2);
            }
        }
    }

    private Collection<zu<?>> ts() {
        ArrayList arrayList = new ArrayList();
        for (afK afK2 : db.getInstance().getActiveModProfile().getQuickPlay().axM()) {
            if (afK2.getName().equalsIgnoreCase(LC.cW("Main Lobby")) || afK2.getName().equalsIgnoreCase(LC.cW("Housing")) || afK2.getName().equalsIgnoreCase(LC.cW("Skyblock"))) continue;
            for (Map.Entry<String, afL> entry : afK2.axY().entrySet()) {
                if (entry.getValue().getName().toLowerCase(Locale.ROOT).contains(LC.cW("go to lobby"))) continue;
                arrayList.add((zu<?>)((Ab)new Ab().bT("quickplay-game-party-config-options-option")).d(new zu[]{new Ah(afK2.getName() + " - " + entry.getKey()).bT("quickplay-game-party-config-options-option-txt"), new Aw(entry.getValue().ayb()).bT("quickplay-game-party-config-options-option-toggle")}));
            }
        }
        return arrayList;
    }

    @Override
    public void close(boolean bl2) {
        db.getInstance().getModProfileManager().aoe();
        super.close(bl2);
    }

    static /* synthetic */ void a(ow ow2, boolean bl2) {
        ow2.ap(bl2);
    }
}

