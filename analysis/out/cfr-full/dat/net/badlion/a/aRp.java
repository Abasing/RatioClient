/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 */
package net.badlion.a;

import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.Vk;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;

public class arp {
    private static final HashMap<String, Set<Integer>> bST;

    public static boolean c(Vk vk2) {
        String[] stringArray;
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (!ais2.isEnabled() || ais2.middleClickSkyblockGuis.isFalse()) {
            return false;
        }
        if (!asw.isOnSkyblock() || !vk2.abu()) {
            return false;
        }
        Vg vg2 = vk2.la();
        if (vg2.isEmpty() || db.minecraft.UP() == null || db.minecraft.UP().Zb() == null || !(db.minecraft.UP().Zb() instanceof UZ)) {
            return false;
        }
        UZ uZ2 = (UZ)db.minecraft.UP().Zb();
        String string = uZ2.ZQ();
        if (string != null && (stringArray = (string = WY.getTextWithoutFormattingCodes(string)).split(" ")).length > 0) {
            Set<Integer> set = bST.get("^" + stringArray[0]);
            if (set == null) {
                set = bST.get(stringArray[stringArray.length - 1] + "$");
            }
            if (set == null) {
                set = bST.get(string);
            }
            if (set != null) {
                return set.contains(vk2.kX());
            }
        }
        return (stringArray = asA.ad(vg2)) == null || stringArray.isEmpty();
    }

    static {
        int n2;
        bST = new HashMap();
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (n2 = 45; n2 <= 53; ++n2) {
            hashSet.add(n2);
        }
        bST.put("^Wardrobe", hashSet);
        bST.put("^Abiphone", hashSet);
        hashSet = new HashSet();
        bST.put("Change all to same color!", hashSet);
        bST.put("Sack$", hashSet);
        bST.put("Relay$", hashSet);
        hashSet = new HashSet();
        for (n2 = 0; n2 <= 8; ++n2) {
            hashSet.add(n2);
        }
        for (n2 = 18; n2 <= 26; ++n2) {
            hashSet.add(n2);
        }
        for (n2 = 45; n2 <= 53; ++n2) {
            hashSet.add(n2);
        }
        bST.put("^Storage", hashSet);
        hashSet = new HashSet();
        for (n2 = 0; n2 <= 53; ++n2) {
            if (n2 == 40 || n2 >= 10 && n2 <= 16 || n2 >= 19 && n2 <= 25) continue;
            hashSet.add(n2);
        }
        bST.put("Salvage Item", hashSet);
        hashSet = new HashSet();
        hashSet.add(0);
        hashSet.add(1);
        hashSet.add(2);
        hashSet.add(3);
        hashSet.add(4);
        hashSet.add(5);
        hashSet.add(6);
        hashSet.add(7);
        hashSet.add(8);
        hashSet.add(17);
        hashSet.add(26);
        hashSet.add(35);
        hashSet.add(44);
        hashSet.add(9);
        hashSet.add(10);
        hashSet.add(18);
        hashSet.add(19);
        hashSet.add(27);
        hashSet.add(28);
        hashSet.add(36);
        hashSet.add(37);
        hashSet.add(45);
        hashSet.add(47);
        hashSet.add(48);
        hashSet.add(49);
        hashSet.add(50);
        hashSet.add(51);
        bST.put("Auctions Browser", hashSet);
        bST.put("^Auctions:", hashSet);
        hashSet = new HashSet();
        for (n2 = 0; n2 <= 53; ++n2) {
            if (n2 == 22 || n2 == 15 || n2 == 16 || n2 == 24 || n2 == 25 || n2 == 33 || n2 == 34) continue;
            hashSet.add(n2);
        }
        bST.put("The Hex", hashSet);
        hashSet = new HashSet();
        for (n2 = 0; n2 <= 53; ++n2) {
            if (n2 == 19 || n2 == 28 || n2 == 48 || n2 == 50 || n2 == 51 || n2 >= 12 && n2 <= 17 || n2 >= 21 && n2 <= 25 || n2 >= 30 && n2 <= 35) continue;
            hashSet.add(n2);
        }
        bST.put("The Hex \u279c Enchant Item", hashSet);
        bST.put("Enchant Item", hashSet);
        bST.put("The Hex \u279c Books", hashSet);
        bST.put("The Hex \u279c Modifiers", hashSet);
        bST.put("The Hex \u279c Reforges", hashSet);
        bST.put("The Hex \u279c Item Upgrades", hashSet);
        hashSet = new HashSet();
        for (n2 = 0; n2 <= 53; ++n2) {
            if (n2 == 22 || n2 == 13 || n2 == 33 || n2 == 29 || n2 == 9 || n2 == 18 || n2 == 27) continue;
            hashSet.add(n2);
        }
        bST.put("Drill Anvil", hashSet);
        hashSet.add(9);
        hashSet.add(18);
        hashSet.add(27);
        bST.put("Anvil", hashSet);
        bST.put("Reforge Anvil", hashSet);
        bST.put("Attribute Fusion", hashSet);
        hashSet = new HashSet();
        for (n2 = 0; n2 <= 53; ++n2) {
            if (n2 >= 19 && n2 <= 22 || n2 >= 28 && n2 <= 31 || n2 == 15 || n2 == 16 || n2 == 24 || n2 == 25 || n2 == 33 || n2 == 34 || n2 == 42 || n2 == 43) continue;
            hashSet.add(n2);
        }
        bST.put("Stats Tuning", hashSet);
        hashSet = new HashSet();
        for (n2 = 0; n2 <= 53; ++n2) {
            if (n2 == 40 || n2 == 51 || n2 == 52 || n2 >= 10 && n2 <= 16 || n2 >= 19 && n2 <= 25) continue;
            hashSet.add(n2);
        }
        bST.put("Salvage Items", hashSet);
        hashSet = new HashSet();
        for (n2 = 0; n2 <= 44; ++n2) {
            if (n2 == 22 || n2 == 13) continue;
            hashSet.add(n2);
        }
        bST.put("Pet Sitter", hashSet);
        bST.put("Offer Pets", hashSet);
        bST.put("Reforge Item", hashSet);
        bST.put("Rune Removal", hashSet);
        hashSet = new HashSet();
        for (n2 = 0; n2 <= 44; ++n2) {
            if (n2 == 31 || n2 == 22 || n2 == 13) continue;
            hashSet.add(n2);
        }
        bST.put("Upgrade Item", hashSet);
        bST.put("Convert to Dungeon Item", hashSet);
        bST.put("^Pets", (Set<Integer>)ImmutableSet.of((Object)0, (Object)1, (Object)2, (Object)3, (Object)4, (Object)5, (Object[])new Integer[]{6, 7, 8, 9, 18, 27, 36, 17, 26, 35, 44}));
        hashSet = new HashSet();
        for (n2 = 0; n2 <= 53; ++n2) {
            if (n2 == 19 || n2 == 25 || n2 == 13 || n2 == 31) continue;
            hashSet.add(n2);
        }
        bST.put("Runic Pedestal", hashSet);
        hashSet = new HashSet();
        for (n2 = 0; n2 <= 53; ++n2) {
            if (n2 == 13 || n2 >= 28 && n2 <= 34) continue;
            hashSet.add(n2);
        }
        bST.put("Gemstone Grinder", hashSet);
        hashSet = new HashSet();
        for (n2 = 0; n2 <= 53; ++n2) {
            if (n2 == 52) continue;
            hashSet.add(n2);
        }
        bST.put("Tablist Widgets", hashSet);
        hashSet = new HashSet();
        for (n2 = 0; n2 <= 53; ++n2) {
            if (n2 == 52 || n2 == 4 || n2 >= 10 && n2 <= 16 || n2 >= 19 && n2 <= 25 || n2 >= 28 && n2 <= 34 || n2 >= 37 && n2 <= 43) continue;
            hashSet.add(n2);
        }
        bST.put("^Widgets", hashSet);
        hashSet = new HashSet();
        for (n2 = 0; n2 <= 53; ++n2) {
            if (n2 == 30 || n2 == 31 || n2 == 32) continue;
            hashSet.add(n2);
        }
        bST.put("Exp Sharing", hashSet);
    }
}

