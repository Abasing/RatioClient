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
import net.badlion.a.pb;
import net.badlion.a.ph;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.bv;

public class pa
extends ph {
    private static final Map<String, String> JK = new pb();

    public pa(oZ oZ2) {
        super(oZ2);
    }

    @Override
    public List<zu<?>> a(aIR aIR2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add((zu<?>)((Ab)new Ab().bT("skyblock-mod-menu-stats-crimsonisle-scroll-container")).d((zu)pa.c(aIR2).N(120.0f), (zu)pa.d(aIR2).N(210.0f), (zu)pa.e(aIR2).N(170.0f), (zu)pa.f(aIR2).N(170.0f)));
        arrayList.add((zu<?>)pa.g(aIR2).bT("skyblock-mod-menu-stats-crimsonisle-trophyfish-container"));
        return arrayList;
    }

    public static List<? extends zu<?>> b(aIR aIR2) {
        return Arrays.asList(((Ab)new Ab().bT("sba-profile-viewer-overall-stats-column")).d(pa.c(aIR2), pa.d(aIR2)), ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-column")).d(pa.e(aIR2), pa.f(aIR2)), pa.g(aIR2));
    }

    public static zu<?> c(aIR aIR2) {
        String string = "mages".equals(aIR2.crimsonIsleStats.selectedFaction) ? LC.translate("Mages", new Object[0]) : ("barbarians".equals(aIR2.crimsonIsleStats.selectedFaction) ? LC.translate("Barbarians", new Object[0]) : LC.translate("None", new Object[0]));
        return ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container")).d(new zu[]{((zt)new zt().bT("sba-profile-viewer-title-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + LC.b("Factions", new Object[0])).bT("sba-profile-viewer-title")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Selected", new Object[0])).bT("sba-profile-viewer-text"), new Ah(string).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Mage Rep", new Object[0])).bT("sba-profile-viewer-text"), new Ah(bv.ax(aIR2.crimsonIsleStats.magesReputation)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Barb Rep", new Object[0])).bT("sba-profile-viewer-text"), new Ah(bv.ax(aIR2.crimsonIsleStats.barbarianReputation)).bT("sba-profile-viewer-text-right")})});
    }

    public static zu<?> d(aIR aIR2) {
        return ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container")).d(new zu[]{((zt)new zt().bT("sba-profile-viewer-title-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + LC.b("Dojo", new Object[0])).bT("sba-profile-viewer-title")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Force", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.crimsonIsleStats.dojoStats.forcePoints)).bT("sba-profile-viewer-text-right"), new Ah(pa.ax(aIR2.crimsonIsleStats.dojoStats.forcePoints)).bT("sba-profile-viewer-text-right-dojo")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Stamina", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.crimsonIsleStats.dojoStats.staminaPoints)).bT("sba-profile-viewer-text-right"), new Ah(pa.ax(aIR2.crimsonIsleStats.dojoStats.staminaPoints)).bT("sba-profile-viewer-text-right-dojo")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Mastery", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.crimsonIsleStats.dojoStats.masteryPoints)).bT("sba-profile-viewer-text-right"), new Ah(pa.ax(aIR2.crimsonIsleStats.dojoStats.masteryPoints)).bT("sba-profile-viewer-text-right-dojo")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Discipline", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.crimsonIsleStats.dojoStats.disciplinePoints)).bT("sba-profile-viewer-text-right"), new Ah(pa.ax(aIR2.crimsonIsleStats.dojoStats.disciplinePoints)).bT("sba-profile-viewer-text-right-dojo")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Swiftness", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.crimsonIsleStats.dojoStats.swiftnessPoints)).bT("sba-profile-viewer-text-right"), new Ah(pa.ax(aIR2.crimsonIsleStats.dojoStats.swiftnessPoints)).bT("sba-profile-viewer-text-right-dojo")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Control", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.crimsonIsleStats.dojoStats.controlPoints)).bT("sba-profile-viewer-text-right"), new Ah(pa.ax(aIR2.crimsonIsleStats.dojoStats.controlPoints)).bT("sba-profile-viewer-text-right-dojo")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Tenacity", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.crimsonIsleStats.dojoStats.tenacityPoints)).bT("sba-profile-viewer-text-right"), new Ah(pa.ax(aIR2.crimsonIsleStats.dojoStats.tenacityPoints)).bT("sba-profile-viewer-text-right-dojo")})});
    }

    public static zu<?> e(aIR aIR2) {
        return ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container")).d(new zu[]{((zt)new zt().bT("sba-profile-viewer-title-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + LC.b("Kuudra", new Object[0])).bT("sba-profile-viewer-title")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Basic", new Object[0])).bT("sba-profile-viewer-text"), new Ah(bv.aJ(aIR2.crimsonIsleStats.kuudraStats.basicCompletions)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Hot", new Object[0])).bT("sba-profile-viewer-text"), new Ah(bv.aJ(aIR2.crimsonIsleStats.kuudraStats.hotCompletions)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Burning", new Object[0])).bT("sba-profile-viewer-text"), new Ah(bv.aJ(aIR2.crimsonIsleStats.kuudraStats.burningCompletions)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Fiery", new Object[0])).bT("sba-profile-viewer-text"), new Ah(bv.aJ(aIR2.crimsonIsleStats.kuudraStats.fieryCompletions)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Infernal", new Object[0])).bT("sba-profile-viewer-text"), new Ah(bv.aJ(aIR2.crimsonIsleStats.kuudraStats.infernalCompletions)).bT("sba-profile-viewer-text-right")})});
    }

    public static zu<?> f(aIR aIR2) {
        return ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container")).d(new zu[]{((zt)new zt().bT("sba-profile-viewer-title-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + LC.b("Boss kills", new Object[0])).bT("sba-profile-viewer-title")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Bladesoul", new Object[0])).bT("sba-profile-viewer-text"), new Ah(bv.aJ(aIR2.crimsonIsleStats.bladeSoulKills)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Mage Outlaw", new Object[0])).bT("sba-profile-viewer-text"), new Ah(bv.aJ(aIR2.crimsonIsleStats.mageOutlawKills)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Barb. Duke X", new Object[0])).bT("sba-profile-viewer-text"), new Ah(bv.aJ(aIR2.crimsonIsleStats.barbarianDukeKills)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Magma Boss", new Object[0])).bT("sba-profile-viewer-text"), new Ah(bv.aJ(aIR2.crimsonIsleStats.magmaBossKills)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Ashfang", new Object[0])).bT("sba-profile-viewer-text"), new Ah(bv.aJ(aIR2.crimsonIsleStats.ashfangKills)).bT("sba-profile-viewer-text-right")})});
    }

    public static zu<?> g(aIR aIR2) {
        Ab ab2 = (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-50")).d(new zu[]{((zt)new zt().bT("sba-profile-viewer-title-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + LC.b("Trophy Fish", new Object[0])).bT("sba-profile-viewer-title")})});
        for (Map.Entry<String, String> entry : JK.entrySet()) {
            String string;
            long l2;
            aIR.C c2 = aIR2.crimsonIsleStats.trophyFish.get(entry.getKey());
            if (c2 == null) {
                l2 = 0L;
                string = (Object)((Object)WY.RED) + "None";
            } else {
                l2 = c2.bronzeCount + c2.silverCount + c2.goldCount + c2.diamondCount;
                string = c2.diamondCount > 0 ? (Object)((Object)WY.AQUA) + "Diamond" : (c2.goldCount > 0 ? (Object)((Object)WY.GOLD) + "Gold" : (c2.silverCount > 0 ? (Object)((Object)WY.GRAY) + "Silver" : (c2.bronzeCount > 0 ? (Object)((Object)WY.DARK_GRAY) + "Bronze" : (Object)((Object)WY.RED) + "None")));
            }
            ab2.y((zu<?>)((zt)new zt().bT("sba-profile-viewer-text-wrapper-trophy-fish")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.translate(entry.getValue(), new Object[0])).bT("sba-profile-viewer-text-left-trophy-fish"), new Ah(bv.aJ(l2)).bT("sba-profile-viewer-text-middle-trophy-fish"), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-right-trophy-fish")).d(new zu[]{new Ah(string).bT("sba-profile-viewer-text-right-trophy-fish")})}));
        }
        return ab2;
    }

    private static String ax(int n2) {
        if (n2 < 200) {
            return (Object)((Object)WY.RED) + "F";
        }
        if (n2 < 400) {
            return (Object)((Object)WY.YELLOW) + "D";
        }
        if (n2 < 600) {
            return (Object)((Object)WY.GREEN) + "C";
        }
        if (n2 < 800) {
            return (Object)((Object)WY.BLUE) + "B";
        }
        if (n2 < 1000) {
            return (Object)((Object)WY.LIGHT_PURPLE) + "A";
        }
        return (Object)((Object)WY.GOLD) + "S";
    }
}

