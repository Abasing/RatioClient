/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 */
package net.badlion.a;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.badlion.a.UX;

public class amt {
    private static final Set<UX> bxw = ImmutableSet.of((Object)((Object)UX.COPPER_BLOCK), (Object)((Object)UX.COPPER_ORE), (Object)((Object)UX.RAW_COPPER_BLOCK), (Object)((Object)UX.CUT_COPPER), (Object)((Object)UX.CUT_COPPER_SLAB), (Object)((Object)UX.CUT_COPPER_STAIRS), (Object[])new UX[]{UX.IRON_BLOCK, UX.IRON_ORE, UX.RAW_IRON_BLOCK, UX.LAPIS_BLOCK, UX.LAPIS_ORE, UX.LIGHTNING_ROD});
    private static final Set<UX> bxx = ImmutableSet.of((Object)((Object)UX.DIAMOND_ORE), (Object)((Object)UX.DIAMOND_BLOCK), (Object)((Object)UX.EMERALD_BLOCK), (Object)((Object)UX.EMERALD_ORE), (Object)((Object)UX.GOLD_BLOCK), (Object)((Object)UX.GOLD_ORE), (Object[])new UX[]{UX.RAW_GOLD_BLOCK, UX.REDSTONE_ORE});
    private static final Set<UX> bxy = ImmutableSet.of((Object)((Object)UX.ANCIENT_DEBRIS), (Object)((Object)UX.NETHERITE_BLOCK), (Object)((Object)UX.CRYING_OBSIDIAN), (Object)((Object)UX.OBSIDIAN), (Object)((Object)UX.RESPAWN_ANCHOR));

    public static int f(UX uX2) {
        if (bxy.contains((Object)uX2)) {
            return 3;
        }
        if (bxx.contains((Object)uX2)) {
            return 2;
        }
        if (bxw.contains((Object)uX2)) {
            return 1;
        }
        return 0;
    }
}

