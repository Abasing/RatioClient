/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.aIR;
import net.badlion.a.oZ;
import net.badlion.a.ph;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.bv;

public class pe
extends ph {
    public pe(oZ oZ2) {
        super(oZ2);
    }

    @Override
    public List<zu<?>> a(aIR aIR2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add((zu<?>)((Ab)new Ab().bT("sba-stats-menu-overall-stats-container")).l(this.h(aIR2)));
        return arrayList;
    }

    private List<? extends zu<?>> h(aIR aIR2) {
        return Arrays.asList(this.i(aIR2), this.k(aIR2), this.j(aIR2), this.l(aIR2), this.m(aIR2), this.n(aIR2), this.o(aIR2), this.p(aIR2));
    }

    private zu<?> i(aIR aIR2) {
        return ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + LC.b("Banking", new Object[0])).bT("sba-profile-viewer-title"), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.GOLD) + LC.b("Bank Balance", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.ax(aIR2.overallStats.bankBalance)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.GOLD) + LC.b("Purse", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.ax(aIR2.overallStats.coinPurse)).bT("sba-stats-menu-text-right")})});
    }

    private zu<?> j(aIR aIR2) {
        Object t2 = ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + LC.b("Top Kills", new Object[0])).bT("sba-profile-viewer-title")});
        for (Map.Entry<String, Double> entry : aIR2.overallStats.topKills.entrySet()) {
            ((zu)t2).d(new zu[]{((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + entry.getKey()).bT("sba-stats-menu-text"), new Ah(bv.aJ(entry.getValue().longValue())).bT("sba-stats-menu-text-right")})});
        }
        return t2;
    }

    private zu<?> k(aIR aIR2) {
        return ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + LC.b("Auctions", new Object[0])).bT("sba-profile-viewer-title"), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Auction Bids", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.aJ(aIR2.overallStats.auctionBids)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Highest Bid", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.ax(aIR2.overallStats.highestBid)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Auctions Won", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.aJ(aIR2.overallStats.auctionsWon)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Auctions Made", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.aJ(aIR2.overallStats.auctionsCreated)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Gold Spent", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.ax(aIR2.overallStats.goldSpent)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Gold Earned", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.ax(aIR2.overallStats.goldEarned)).bT("sba-stats-menu-text-right")})});
    }

    private zu<?> l(aIR aIR2) {
        Object t2 = ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + LC.b("Top Deaths", new Object[0])).bT("sba-profile-viewer-title")});
        for (Map.Entry<String, Double> entry : aIR2.overallStats.topDeaths.entrySet()) {
            ((zu)t2).d(new zu[]{((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + entry.getKey()).bT("sba-stats-menu-text"), new Ah(bv.aJ(entry.getValue().longValue())).bT("sba-stats-menu-text-right")})});
        }
        return t2;
    }

    private zu<?> m(aIR aIR2) {
        Object t2 = ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + LC.b("Top Crops", new Object[0])).bT("sba-profile-viewer-title")});
        for (Map.Entry<String, Integer> entry : aIR2.overallStats.topCrops.entrySet()) {
            ((zu)t2).d(new zu[]{((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + entry.getKey()).bT("sba-stats-menu-text"), new Ah(bv.aJ(entry.getValue().longValue())).bT("sba-stats-menu-text-right")})});
        }
        return t2;
    }

    private zu<?> n(aIR aIR2) {
        return ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + LC.b("Mining", new Object[0])).bT("sba-profile-viewer-title"), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Ores Mined", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.aJ(aIR2.overallStats.oresMined)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Sea Creatures", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.aJ(aIR2.overallStats.seaCreaturesKilled)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Items Fished", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.aJ(aIR2.overallStats.itemsFished)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Treasures", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.aJ(aIR2.overallStats.treasureFished)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Large Treasures", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.aJ(aIR2.overallStats.largeTreasures)).bT("sba-stats-menu-text-right")})});
    }

    private zu<?> o(aIR aIR2) {
        return ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + LC.b("Jacob", new Object[0])).bT("sba-profile-viewer-title"), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Jacob's Contests", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.aJ(aIR2.overallStats.jacobContests)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Unique Golds", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.aJ(aIR2.overallStats.uniqueGoldMedals)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Current Gold", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.aJ(aIR2.overallStats.currentGold)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Current Silver", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.aJ(aIR2.overallStats.currentSilver)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Current Bronze", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.aJ(aIR2.overallStats.currentBronze)).bT("sba-stats-menu-text-right")})});
    }

    private zu<?> p(aIR aIR2) {
        return ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + LC.b("Other", new Object[0])).bT("sba-profile-viewer-title"), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Fairy Souls", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.aJ(aIR2.overallStats.fairySouls)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("AVG Skill Level", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.ax(aIR2.overallStats.averageSkillLevel)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-small")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("AVG Slayer Level", new Object[0])).bT("sba-stats-menu-text"), new Ah(bv.ax(aIR2.overallStats.averageSlayerLevel)).bT("sba-stats-menu-text-right")})});
    }
}

