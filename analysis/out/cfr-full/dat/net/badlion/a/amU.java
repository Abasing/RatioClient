/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import net.badlion.a.UX;
import net.badlion.a.UY;
import net.badlion.a.Vg;
import net.badlion.a.WY;

public enum amu {
    NONE(0, 0, 0, new UX[0]),
    ANY(0, 0, 0, UX.IRON_BARS),
    GOLD_EFF5(5, 6, 6, UX.STAINED_HARDENED_CLAY),
    GOLD_EFF6(6, 6, 7, UX.STONE, UX.STONEBRICK, UX.STONE_BRICK_STAIRS),
    GOLD_EFF7(7, 8, 8, UX.STONE_SLAB, UX.DOUBLE_STONE_SLAB, UX.STONE_SLAB2, UX.DOUBLE_STONE_SLAB2, UX.STONE_STAIRS, UX.COBBLESTONE, UX.MOSSY_COBBLESTONE, UX.COBBLESTONE_WALL, UX.CAULDRON),
    GOLD_EFF9(9, 9, 10, UX.HOPPER),
    DIA_EFF9(999, 9, 999, UX.GOLD_BLOCK, UX.LAPIS_BLOCK);

    private final int goldEff;
    private final int diaEff;
    private final int woodEff;
    private final Set<UX> breakableBlocks;

    private amu(int n3, int n4, int n5, UX ... uXArray) {
        this.goldEff = n3;
        this.diaEff = n4;
        this.woodEff = n5;
        this.breakableBlocks = new HashSet<UX>(Arrays.asList(uXArray));
    }

    public static amu from(UX uX2) {
        for (amu amu2 : amu.values()) {
            if (!amu2.breakableBlocks.contains((Object)uX2)) continue;
            return amu2;
        }
        return NONE;
    }

    public static amu from(Vg vg2) {
        if (vg2.isEmpty() || !vg2.kC().aah()) {
            return NONE;
        }
        String string = vg2.kC().aaw();
        if (string == null) {
            return ANY;
        }
        boolean bl2 = string.equals("GOLD");
        boolean bl3 = string.equals("DIAMOND") || string.equals("EMERALD");
        boolean bl4 = string.equals("WOOD");
        int n2 = vg2.b(UY.EFFICIENCY);
        amu amu2 = ANY;
        for (amu amu3 : amu.values()) {
            int n3 = 999;
            if (bl2) {
                n3 = amu3.goldEff;
            } else if (bl3) {
                n3 = amu3.diaEff;
            } else if (bl4) {
                n3 = amu3.woodEff;
            }
            if (n2 < n3) continue;
            amu2 = amu3;
        }
        return amu2;
    }

    public String getFullDisplayString() {
        if (this == NONE) {
            return (Object)((Object)WY.WHITE) + "None";
        }
        if (this == ANY) {
            return (Object)((Object)WY.GREEN) + "Any";
        }
        if (this == DIA_EFF9) {
            return (Object)((Object)WY.YELLOW) + "Diamond Eff 9";
        }
        return (Object)((Object)WY.YELLOW) + "Gold Eff " + this.goldEff + " " + (Object)((Object)WY.GRAY) + "OR" + (Object)((Object)WY.YELLOW) + " Diamond Eff " + this.diaEff + " " + (Object)((Object)WY.GRAY) + "OR" + (Object)((Object)WY.YELLOW) + " Wood Eff " + this.woodEff;
    }
}

