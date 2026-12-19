/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.Vk;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.asp;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.gI;

public class aso {
    private static final Set<String> bWP = new HashSet<String>();

    public static void a(float f2, float f3, Vk vk2) {
        UZ uZ2;
        String string;
        Va va2;
        if (vk2 == null) {
            return;
        }
        Vg vg2 = vk2.la();
        if (vg2 == null) {
            return;
        }
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (asw.isOnSkyblock() && ais2.isEnabled() && ais2.highlightTrashDungeonsLootInTrade.booleanValue() && (va2 = db.minecraft.UP().Zb()) instanceof UZ && ((string = WY.getTextWithoutFormattingCodes((uZ2 = (UZ)va2).ZQ())).equals("Booster Cookie") || string.equals("Trades") || string.equals("Ophelia"))) {
            boolean bl2;
            String string2 = asp.ad(vg2);
            if (string2 == null) {
                return;
            }
            Optional<VN> optional = vg2.aaO();
            if (!optional.isPresent()) {
                return;
            }
            VN vN2 = optional.get();
            if (vk2.kX() == vk2.abs()) {
                return;
            }
            boolean bl3 = vN2.ej("dungeon_item_level");
            boolean bl4 = vN2.ej("upgrade_level");
            boolean bl5 = bl2 = !(bl3 && vN2.ek("dungeon_item_level") != 0 || bl4 && vN2.ek("upgrade_level") != 0);
            if (bl2 && bWP.contains(string2)) {
                gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, ais2.highlightTrashDungeonsLootColor);
            }
        }
    }

    static {
        bWP.add("MIDAS_JEWEL");
        bWP.add("BEATING_HEART");
        bWP.add("SILENT_DEATH");
        bWP.add("CRYPT_DREADLORD_SWORD");
        bWP.add("PREMIUM_FLESH");
        bWP.add("CRYPT_BOW");
        bWP.add("REVIVE_STONE_ORB");
        bWP.add("TRAINING_WEIGHTS");
        bWP.add("DEFUSE_KIT");
        bWP.add("ARCHER_ULTIMATE_ABILITY");
        bWP.add("SKELETON_GRUNT_HELMET");
        bWP.add("SKELETON_GRUNT_CHESTPLATE");
        bWP.add("SKELETON_GRUNT_LEGGINGS");
        bWP.add("SKELETON_GRUNT_BOOTS");
        bWP.add("SKELETON_LORD_HELMET");
        bWP.add("SKELETON_LORD_CHESTPLATE");
        bWP.add("SKELETON_LORD_LEGGINGS");
        bWP.add("SKELETON_LORD_BOOTS");
        bWP.add("SKELETON_MASTER_HELMET");
        bWP.add("SKELETON_MASTER_CHESTPLATE");
        bWP.add("SKELETON_MASTER_LEGGINGS");
        bWP.add("SKELETON_MASTER_BOOTS");
        bWP.add("SKELETON_SOLDIER_HELMET");
        bWP.add("SKELETON_SOLDIER_CHESTPLATE");
        bWP.add("SKELETON_SOLDIER_LEGGINGS");
        bWP.add("SKELETON_SOLDIER_BOOTS");
        bWP.add("SKELETOR_HELMET");
        bWP.add("SKELETOR_CHESTPLATE");
        bWP.add("SKELETOR_LEGGINGS");
        bWP.add("SKELETOR_BOOTS");
        bWP.add("SNIPER_BOW");
        bWP.add("SNIPER_HELMET");
        bWP.add("BOUNCY_HELMET");
        bWP.add("BOUNCY_CHESTPLATE");
        bWP.add("BOUNCY_LEGGINGS");
        bWP.add("BOUNCY_BOOTS");
        bWP.add("EARTH_SHARD");
        bWP.add("SUPER_HEAVY_HELMET");
        bWP.add("SUPER_HEAVY_CHESTPLATE");
        bWP.add("SUPER_HEAVY_LEGGINGS");
        bWP.add("SUPER_HEAVY_BOOTS");
        bWP.add("HEAVY_HELMET");
        bWP.add("HEAVY_CHESTPLATE");
        bWP.add("HEAVY_LEGGINGS");
        bWP.add("HEAVY_BOOTS");
        bWP.add("CONJURING_SWORD");
        bWP.add("ZOMBIE_COMMANDER_WHIP");
        bWP.add("ZOMBIE_COMMANDER_HELMET");
        bWP.add("ZOMBIE_COMMANDER_CHESTPLATE");
        bWP.add("ZOMBIE_COMMANDER_LEGGINGS");
        bWP.add("ZOMBIE_COMMANDER_BOOTS");
        bWP.add("ROTTEN_HELMET");
        bWP.add("ROTTEN_CHESTPLATE");
        bWP.add("ROTTEN_LEGGINGS");
        bWP.add("ROTTEN_BOOTS");
        bWP.add("ZOMBIE_KNIGHT_SWORD");
        bWP.add("ZOMBIE_KNIGHT_HELMET");
        bWP.add("ZOMBIE_KNIGHT_CHESTPLATE");
        bWP.add("ZOMBIE_KNIGHT_LEGGINGS");
        bWP.add("ZOMBIE_KNIGHT_BOOTS");
        bWP.add("ZOMBIE_LORD_HELMET");
        bWP.add("ZOMBIE_LORD_CHESTPLATE");
        bWP.add("ZOMBIE_LORD_LEGGINGS");
        bWP.add("ZOMBIE_LORD_BOOTS");
        bWP.add("ZOMBIE_SOLDIER_CUTLASS");
        bWP.add("ZOMBIE_SOLDIER_HELMET");
        bWP.add("ZOMBIE_SOLDIER_CHESTPLATE");
        bWP.add("ZOMBIE_SOLDIER_LEGGINGS");
        bWP.add("ZOMBIE_SOLDIER_BOOTS");
        bWP.add("ENCHANTED_ICE");
        bWP.add("DIAMOND_ATOM");
        bWP.add("ENCHANTED_BONE");
        bWP.add("POTION");
        bWP.add("RUNE");
        bWP.add("TRIPWIRE_HOOK");
        bWP.add("ENCHANTED_ROTTEN_FLESH");
        bWP.add("MACHINE_GUN_BOW");
        bWP.add("MIMIC_FRAGMENT");
        bWP.add("DUNGEON_LORE_PAPER");
        bWP.add("BUTTON");
        bWP.add("SIGN");
    }
}

