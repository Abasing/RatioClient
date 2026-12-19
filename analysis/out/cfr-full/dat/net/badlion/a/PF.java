/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.II;
import net.badlion.a.Ig;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.aIR;
import net.badlion.a.oZ;
import net.badlion.a.ph;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class pf
extends ph {
    public pf(oZ oZ2) {
        super(oZ2);
    }

    @Override
    public List<zu<?>> a(aIR aIR2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add((zu<?>)((Ab)new Ab().bT("sba-stats-menu-main-container")).d(new zu[]{((Ab)new Ab().bT("sba-profile-viewer-container-25")).l(pf.b(aIR2, true)), ((Ab)new Ab().bT("sba-stats-menu-container-50")).l(pf.a(aIR2, true))}));
        return arrayList;
    }

    public static List<? extends zu<?>> a(aIR aIR2, boolean bl2) {
        String string = bl2 ? "sba-profile-viewer-text-wrapper-exp-small" : "sba-profile-viewer-text-wrapper-exp";
        return Arrays.asList((zt)((zt)new zt().bT("sba-profile-viewer-container-sub-25")).d(new zu[]{((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.LIGHT_PURPLE) + LC.b("Taming", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.taming.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2, aIR2.playerSkills.taming).bT("sba-profile-viewer-exp-bar")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.GRAY) + LC.b("Mining", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.mining.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2, aIR2.playerSkills.mining).bT("sba-profile-viewer-exp-bar")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.DARK_GREEN) + LC.b("Foraging", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.foraging.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2, aIR2.playerSkills.foraging).bT("sba-profile-viewer-exp-bar")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.GREEN) + LC.b("Enchanting", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.enchanting.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2, aIR2.playerSkills.enchanting).bT("sba-profile-viewer-exp-bar")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.DARK_RED) + LC.b("Carpentry", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.carpentry.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2, aIR2.playerSkills.carpentry).bT("sba-profile-viewer-exp-bar")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.YELLOW) + LC.b("Farming", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.farming.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2, aIR2.playerSkills.farming).bT("sba-profile-viewer-exp-bar")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.RED) + LC.b("Combat", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.combat.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2, aIR2.playerSkills.combat).bT("sba-profile-viewer-exp-bar")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + LC.b("Fishing", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.fishing.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2, aIR2.playerSkills.fishing).bT("sba-profile-viewer-exp-bar")})}), (zt)((zt)new zt().bT("sba-profile-viewer-container-sub-25")).d(new zu[]{((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.BLUE) + LC.b("Alchemy", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.alchemy.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2, aIR2.playerSkills.alchemy).bT("sba-profile-viewer-exp-bar")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.DARK_PURPLE) + LC.b("Runecrafting", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.runecrafting.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2, aIR2.playerSkills.runecrafting).bT("sba-profile-viewer-exp-bar")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.GREEN) + LC.b("Social", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.social.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2, aIR2.playerSkills.social).bT("sba-profile-viewer-exp-bar")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.GOLD) + LC.b("Revenant Slayer", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.zombieSlayer.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2.playerSkills.zombieSlayer).bT("sba-profile-viewer-exp-bar")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.GOLD) + LC.b("Tarantula Slayer", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.spiderSlayer.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2.playerSkills.spiderSlayer).bT("sba-profile-viewer-exp-bar")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.GOLD) + LC.b("Sven Slayer", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.wolfSlayer.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2.playerSkills.wolfSlayer).bT("sba-profile-viewer-exp-bar")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.GOLD) + LC.b("Enderman Slayer", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.endermanSlayer.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2.playerSkills.endermanSlayer).bT("sba-profile-viewer-exp-bar")}), ((zt)new zt().bT("sba-profile-viewer-text-wrapper")).d(new zu[]{new Ah((Object)((Object)WY.GOLD) + LC.b("Blaze Slayer", new Object[0])).bT("sba-profile-viewer-text"), new Ah(Integer.toString(aIR2.playerSkills.blazeSlayer.level)).bT("sba-profile-viewer-text-right")}), ((zt)new zt().bT(string)).d(new zu[]{new Ig(aIR2.playerSkills.blazeSlayer).bT("sba-profile-viewer-exp-bar")})}));
    }

    public static List<? extends zu<?>> b(aIR aIR2, boolean bl2) {
        String string = bl2 ? "sba-profile-viewer-text-wrapper-small" : "sba-profile-viewer-text-wrapper";
        String string2 = "";
        zt[] ztArray = new zt[15];
        zu[] zuArray = new zu[4];
        string2 = "Health";
        zuArray[0] = pf.f("Health", bl2);
        zuArray[1] = new Ah((Object)((Object)WY.RED) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray[2] = new Ah(Integer.toString(XG.cx(aIR2.playerStats.health.total))).bT("sba-profile-viewer-text-right");
        zuArray[3] = pf.a(aIR2.playerStats.health, LC.b(string2, new Object[0]));
        ztArray[0] = (zt)((zt)new zt().bT(string)).d(zuArray);
        zu[] zuArray2 = new zu[4];
        string2 = "Defence";
        zuArray2[0] = pf.f("Defence", bl2);
        zuArray2[1] = new Ah((Object)((Object)WY.GREEN) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray2[2] = new Ah(Integer.toString(XG.cx(aIR2.playerStats.defense.total))).bT("sba-profile-viewer-text-right");
        zuArray2[3] = pf.a(aIR2.playerStats.defense, LC.b(string2, new Object[0]));
        ztArray[1] = (zt)((zt)new zt().bT(string)).d(zuArray2);
        zu[] zuArray3 = new zu[4];
        string2 = "Strength";
        zuArray3[0] = pf.f("Strength", bl2);
        zuArray3[1] = new Ah((Object)((Object)WY.RED) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray3[2] = new Ah(Integer.toString(XG.cx(aIR2.playerStats.strength.total))).bT("sba-profile-viewer-text-right");
        zuArray3[3] = pf.a(aIR2.playerStats.strength, LC.b(string2, new Object[0]));
        ztArray[2] = (zt)((zt)new zt().bT(string)).d(zuArray3);
        zu[] zuArray4 = new zu[4];
        string2 = "Speed";
        zuArray4[0] = pf.f("Speed", bl2);
        zuArray4[1] = new Ah((Object)((Object)WY.WHITE) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray4[2] = new Ah(Integer.toString(XG.cx(aIR2.playerStats.speed.total))).bT("sba-profile-viewer-text-right");
        zuArray4[3] = pf.a(aIR2.playerStats.speed, LC.b(string2, new Object[0]));
        ztArray[3] = (zt)((zt)new zt().bT(string)).d(zuArray4);
        zu[] zuArray5 = new zu[4];
        string2 = "Crit Chance";
        zuArray5[0] = pf.f("Crit Chance", bl2);
        zuArray5[1] = new Ah((Object)((Object)WY.DARK_BLUE) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray5[2] = new Ah(Integer.toString(XG.cx(aIR2.playerStats.critChance.total))).bT("sba-profile-viewer-text-right");
        zuArray5[3] = pf.a(aIR2.playerStats.critChance, LC.b(string2, new Object[0]));
        ztArray[4] = (zt)((zt)new zt().bT(string)).d(zuArray5);
        zu[] zuArray6 = new zu[4];
        string2 = "Crit Damage";
        zuArray6[0] = pf.f("Crit Damage", bl2);
        zuArray6[1] = new Ah((Object)((Object)WY.DARK_BLUE) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray6[2] = new Ah(Integer.toString(XG.cx(aIR2.playerStats.critDamage.total))).bT("sba-profile-viewer-text-right");
        zuArray6[3] = pf.a(aIR2.playerStats.critDamage, LC.b(string2, new Object[0]));
        ztArray[5] = (zt)((zt)new zt().bT(string)).d(zuArray6);
        zu[] zuArray7 = new zu[4];
        string2 = "Attack Speed";
        zuArray7[0] = pf.f("Attack Speed", bl2);
        zuArray7[1] = new Ah((Object)((Object)WY.YELLOW) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray7[2] = new Ah(Integer.toString(XG.cx(aIR2.playerStats.attackSpeed.total))).bT("sba-profile-viewer-text-right");
        zuArray7[3] = pf.a(aIR2.playerStats.attackSpeed, LC.b(string2, new Object[0]));
        ztArray[6] = (zt)((zt)new zt().bT(string)).d(zuArray7);
        zu[] zuArray8 = new zu[4];
        string2 = "Intelligence";
        zuArray8[0] = pf.f("Intelligence", bl2);
        zuArray8[1] = new Ah((Object)((Object)WY.AQUA) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray8[2] = new Ah(Integer.toString(XG.cx(aIR2.playerStats.intelligence.total))).bT("sba-profile-viewer-text-right");
        zuArray8[3] = pf.a(aIR2.playerStats.intelligence, LC.b(string2, new Object[0]));
        ztArray[7] = (zt)((zt)new zt().bT(string)).d(zuArray8);
        zu[] zuArray9 = new zu[4];
        string2 = "SC Chance";
        zuArray9[0] = pf.f("SC Chance", bl2);
        zuArray9[1] = new Ah((Object)((Object)WY.BLUE) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray9[2] = new Ah(Integer.toString(XG.cx(aIR2.playerStats.seaCreatureChance.total))).bT("sba-profile-viewer-text-right");
        zuArray9[3] = pf.a(aIR2.playerStats.seaCreatureChance, LC.b(string2, new Object[0]));
        ztArray[8] = (zt)((zt)new zt().bT(string)).d(zuArray9);
        zu[] zuArray10 = new zu[4];
        string2 = "Magic Find";
        zuArray10[0] = pf.f("Magic Find", bl2);
        zuArray10[1] = new Ah((Object)((Object)WY.AQUA) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray10[2] = new Ah(Integer.toString(XG.cx(aIR2.playerStats.magicFind.total))).bT("sba-profile-viewer-text-right");
        zuArray10[3] = pf.a(aIR2.playerStats.magicFind, LC.b(string2, new Object[0]));
        ztArray[9] = (zt)((zt)new zt().bT(string)).d(zuArray10);
        zu[] zuArray11 = new zu[4];
        string2 = "Pet Luck";
        zuArray11[0] = pf.f("Pet Luck", bl2);
        zuArray11[1] = new Ah((Object)((Object)WY.LIGHT_PURPLE) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray11[2] = new Ah(Integer.toString(XG.cx(aIR2.playerStats.petLuck.total))).bT("sba-profile-viewer-text-right");
        zuArray11[3] = pf.a(aIR2.playerStats.petLuck, LC.b(string2, new Object[0]));
        ztArray[10] = (zt)((zt)new zt().bT(string)).d(zuArray11);
        zu[] zuArray12 = new zu[4];
        string2 = "Ferocity";
        zuArray12[0] = pf.f("Ferocity", bl2);
        zuArray12[1] = new Ah((Object)((Object)WY.RED) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray12[2] = new Ah(Integer.toString(XG.cx(aIR2.playerStats.ferocity.total))).bT("sba-profile-viewer-text-right");
        zuArray12[3] = pf.a(aIR2.playerStats.ferocity, LC.b(string2, new Object[0]));
        ztArray[11] = (zt)((zt)new zt().bT(string)).d(zuArray12);
        zu[] zuArray13 = new zu[4];
        string2 = "Ability Dmg";
        zuArray13[0] = pf.f("Ability Dmg", bl2);
        zuArray13[1] = new Ah((Object)((Object)WY.RED) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray13[2] = new Ah(Integer.toString(XG.cx(aIR2.playerStats.abilityDamage.total))).bT("sba-profile-viewer-text-right");
        zuArray13[3] = pf.a(aIR2.playerStats.abilityDamage, LC.b(string2, new Object[0]));
        ztArray[12] = (zt)((zt)new zt().bT(string)).d(zuArray13);
        zu[] zuArray14 = new zu[3];
        string2 = "Soulflow";
        zuArray14[0] = pf.f("Soulflow", bl2);
        zuArray14[1] = new Ah((Object)((Object)WY.DARK_AQUA) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray14[2] = new Ah(Integer.toString(XG.w(aIR2.playerStats.soulflow))).bT("sba-profile-viewer-text-right");
        ztArray[13] = (zt)((zt)new zt().bT(string)).d(zuArray14);
        zu[] zuArray15 = new zu[4];
        string2 = "Magical Power";
        zuArray15[0] = pf.f("Magical Power", bl2);
        zuArray15[1] = new Ah((Object)((Object)WY.GOLD) + LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        zuArray15[2] = new Ah(Integer.toString(XG.cx(aIR2.playerStats.magicalPower.total))).bT("sba-profile-viewer-text-right");
        zuArray15[3] = new II(LC.b("Common: {0}", Integer.toString(aIR2.playerStats.magicalPower.common)) + "\n" + LC.b("Uncommon: {0}", Integer.toString(aIR2.playerStats.magicalPower.uncommon)) + "\n" + LC.b("Rare: {0}", Integer.toString(aIR2.playerStats.magicalPower.rare)) + "\n" + LC.b("Epic: {0}", Integer.toString(aIR2.playerStats.magicalPower.epic)) + "\n" + LC.b("Legendary: {0}", Integer.toString(aIR2.playerStats.magicalPower.legendary)) + "\n" + LC.b("Mythic: {0}", Integer.toString(aIR2.playerStats.magicalPower.mythic)) + "\n" + LC.b("Special: {0}", Integer.toString(aIR2.playerStats.magicalPower.special)) + "\n" + LC.b("Rift Prism: {0}", Integer.toString(aIR2.playerStats.magicalPower.riftPrism)) + "\n" + LC.b("Total: {0}", Integer.toString(aIR2.playerStats.magicalPower.total)), "sba-profile-viewer");
        ztArray[14] = (zt)((zt)new zt().bT(string)).d(zuArray15);
        return Arrays.asList(ztArray);
    }

    private static zu<?> f(String string, boolean bl2) {
        if (bl2) {
            return null;
        }
        String string2 = "";
        switch (string) {
            case "Health": {
                string2 = (Object)((Object)WY.RED) + "\u2764";
                break;
            }
            case "Defence": {
                string2 = (Object)((Object)WY.GREEN) + "\u2748";
                break;
            }
            case "Strength": {
                string2 = (Object)((Object)WY.RED) + "\u2741";
                break;
            }
            case "Speed": {
                string2 = (Object)((Object)WY.WHITE) + "\u2726";
                break;
            }
            case "Crit Chance": {
                string2 = (Object)((Object)WY.DARK_BLUE) + "\u2623";
                break;
            }
            case "Crit Damage": {
                string2 = (Object)((Object)WY.DARK_BLUE) + "\u2620";
                break;
            }
            case "Attack Speed": {
                string2 = (Object)((Object)WY.YELLOW) + "\u2694";
                break;
            }
            case "Intelligence": {
                string2 = (Object)((Object)WY.AQUA) + "\u270e";
                break;
            }
            case "SC Chance": {
                string2 = (Object)((Object)WY.BLUE) + "\u03b1";
                break;
            }
            case "Magic Find": {
                string2 = (Object)((Object)WY.AQUA) + "\u272f";
                break;
            }
            case "Pet Luck": {
                string2 = (Object)((Object)WY.LIGHT_PURPLE) + "\u2663";
                break;
            }
            case "Ferocity": {
                string2 = (Object)((Object)WY.RED) + "\u2afd";
                break;
            }
            case "Ability Dmg": {
                string2 = (Object)((Object)WY.RED) + "\u0e51";
                break;
            }
            case "Soulflow": {
                string2 = (Object)((Object)WY.DARK_AQUA) + "\u2e0e";
                break;
            }
            case "Magical Power": {
                string2 = (Object)((Object)WY.LIGHT_PURPLE) + "\ud83d\udd2e";
            }
        }
        return new Ah(string2).bT("sba-profile-viewer-text-prefix");
    }

    private static zu<?> a(aIR.y y2, String string) {
        return new II(LC.b("Base {0}: {1}", string, Integer.toString(XG.cx(y2.base))) + "\n" + LC.b("Passive {0} bonus: {1}", string, Integer.toString(XG.cx(y2.passive))) + "\n" + LC.b("Item {0} bonus: {1}", string, Integer.toString(XG.cx(y2.bonus))) + "\n" + LC.b("Final {0}: {1}", string, Integer.toString(XG.cx(y2.total))), "sba-profile-viewer");
    }
}

