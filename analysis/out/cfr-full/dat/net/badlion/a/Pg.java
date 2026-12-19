/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.EJ;
import net.badlion.a.II;
import net.badlion.a.Ig;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.aIR;
import net.badlion.a.aoU;
import net.badlion.a.oG;
import net.badlion.a.oZ;
import net.badlion.a.ph;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.bv;

public class pg
extends ph {
    private final Map<aoU, EJ> JL = new HashMap<aoU, EJ>();

    public pg(oZ oZ2) {
        super(oZ2);
    }

    @Override
    public void uY() {
        this.JL.clear();
    }

    @Override
    public List<zu<?>> a(aIR aIR2) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.a(aoU.REVENANT, LC.b("Revenant", new Object[0]), aIR2.playerSkills.zombieSlayer, aIR2.slayerStats.zombieSlayerExperienceTable, true));
        arrayList.addAll(this.a(aoU.TARANTULA, LC.b("Tarantula", new Object[0]), aIR2.playerSkills.spiderSlayer, aIR2.slayerStats.spiderSlayerExperienceTable));
        arrayList.addAll(this.a(aoU.SVEN, LC.b("Sven", new Object[0]), aIR2.playerSkills.wolfSlayer, aIR2.slayerStats.svenSlayerExperienceTable));
        arrayList.addAll(this.a(aoU.VOIDGLOOM, LC.b("Enderman", new Object[0]), aIR2.playerSkills.endermanSlayer, aIR2.slayerStats.svenSlayerExperienceTable));
        arrayList.addAll(this.a(aoU.INFERNO_DEMONLORD, LC.b("Blaze", new Object[0]), aIR2.playerSkills.blazeSlayer, aIR2.slayerStats.svenSlayerExperienceTable));
        return Arrays.asList(((Ab)new Ab().bT("sba-stats-menu-slayer-container")).d(this.a(LC.b("Revenant Slayer", new Object[0]), aIR2.playerSkills.zombieSlayer, aIR2.slayerStats.zombieKilled1, aIR2.slayerStats.zombieKilled2, aIR2.slayerStats.zombieKilled3, aIR2.slayerStats.zombieKilled4, aIR2.slayerStats.zombieKilled5), this.a(LC.b("Tarantula Slayer", new Object[0]), aIR2.playerSkills.spiderSlayer, aIR2.slayerStats.spiderKilled1, aIR2.slayerStats.spiderKilled2, aIR2.slayerStats.spiderKilled3, aIR2.slayerStats.spiderKilled4)), ((Ab)new Ab().bT("sba-stats-menu-slayer-container")).d(this.a(LC.b("Sven Slayer", new Object[0]), aIR2.playerSkills.wolfSlayer, aIR2.slayerStats.wolfKilled1, aIR2.slayerStats.wolfKilled2, aIR2.slayerStats.wolfKilled3, aIR2.slayerStats.wolfKilled4), this.a(LC.b("Enderman Slayer", new Object[0]), aIR2.playerSkills.endermanSlayer, aIR2.slayerStats.endermanKilled1, aIR2.slayerStats.endermanKilled2, aIR2.slayerStats.endermanKilled3, aIR2.slayerStats.endermanKilled4), this.a(LC.b("Blaze Slayer", new Object[0]), aIR2.playerSkills.blazeSlayer, aIR2.slayerStats.blazeKilled1, aIR2.slayerStats.blazeKilled2, aIR2.slayerStats.blazeKilled3, aIR2.slayerStats.blazeKilled4)), ((Ab)new Ab().bT("sba-stats-menu-container-33-wrapper")).l(arrayList));
    }

    private zu<?> a(String string, aIR.w w2, int ... nArray) {
        Ab ab2 = (Ab)((Ab)new Ab().bT("sba-stats-menu-slayer-50")).d(new zu[]{((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.GOLD) + string).bT("sba-stats-menu-text"), new Ah(Integer.toString(w2.level)).bT("sba-stats-menu-text-right")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new zu[]{new Ig(w2).bT("sba-profile-viewer-exp-bar")})});
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            ab2.y((zu<?>)((zt)new zt().bT("sba-profile-viewer-text-wrapper" + (i2 >= 4 ? "-small" : ""))).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Tier {0}", i2 + 1)).bT("sba-stats-menu-text"), new Ah(bv.aJ(nArray[i2])).bT("sba-stats-menu-text-right")}));
        }
        return ab2;
    }

    private List<zu<?>> a(aoU aoU2, String string, aIR.w w2, List<Integer> list) {
        return this.a(aoU2, string, w2, list, false);
    }

    private List<zu<?>> a(aoU aoU2, String string, aIR.w w2, List<Integer> list, boolean bl2) {
        double d2 = Math.max(0.0, w2.requiredExperience - w2.currentExperience);
        zu[] zuArray = new zu[3];
        Ah ah2 = (Ah)new Ah((Object)((Object)WY.YELLOW) + LC.b("For {0} {1}", string, w2.level + 1, 9)).bT("sba-stats-menu-text");
        zuArray[0] = ah2;
        Ah ah3 = (Ah)new Ah(bv.ax(d2)).bT("sba-stats-menu-text-right");
        zuArray[1] = ah3;
        II iI2 = new II("", "sba-profile-viewer");
        zuArray[2] = iI2;
        zt zt2 = (zt)((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(zuArray);
        EJ eJ2 = this.JL.get((Object)aoU2);
        if (eJ2 == null) {
            eJ2 = (EJ)new EJ(null, "sba-player-viewer-calculator", n2 -> {
                ah2.ca((Object)((Object)WY.YELLOW) + LC.b("For {0} {1}", string, n2));
                int n3 = w2.level;
                if (n2 >= 0 && !list.isEmpty() && list.size() > n3) {
                    if (n2 >= list.size()) {
                        n2 = list.size() - 1;
                        this.JL.get((Object)aoU2).cl(Integer.toString(n2));
                    }
                    int n4 = (Integer)list.get((int)n2);
                    int n5 = (Integer)list.get(n3);
                    double d2 = Math.max(0.0, (double)(n4 - n5) - w2.currentExperience);
                    ah3.ca(bv.ax(d2));
                    oG.a(iI2, d2, bl2);
                    this.JM.uS();
                }
            }).cl(Integer.toString(Math.min(w2.level + 1, 9))).g(w2.level).h(9).bT("sba-profile-viewer-calculator-input-extra-space");
            this.JL.put(aoU2, eJ2);
        }
        zt zt3 = (zt)((zt)new zt().bT("sba-profile-viewer-text-wrapper-big")).d(eJ2);
        oG.a(iI2, d2, bl2);
        return Arrays.asList(zt2, zt3);
    }
}

