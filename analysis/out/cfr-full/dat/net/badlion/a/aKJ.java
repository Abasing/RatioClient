/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import net.badlion.a.Vg;
import net.badlion.a.WJ;
import net.badlion.a.akk;
import net.badlion.a.amR;
import net.badlion.a.db;

public enum akj {
    FREE(0, null),
    THREE(1, new int[]{1, 1, 1, 0, 0, 0, 0, 0, 0}),
    FIVE(2, new int[]{1, 1, 1, 1, 1, 0, 0, 0, 0}),
    SIX(3, new int[]{1, 1, 1, 1, 1, 1, 0, 0, 0});

    public static final WJ ICONS;
    public static final String CRAFTING_TABLE_DISPLAY_NAME = "Craft Item";
    public static final int CRAFTING_RESULT_INDEX = 24;
    public static final List<Integer> CRAFTING_GRID_SLOTS;
    private final int index;
    private final int[] pattern;

    private akj(int n3, int[] nArray) {
        this.index = n3;
        this.pattern = nArray;
    }

    public int getIndex() {
        return this.index;
    }

    public int[] getPattern() {
        return this.pattern;
    }

    public boolean isSlotInPattern(int n2) {
        return n2 >= 0 && n2 <= 8 && this.pattern[n2] == 1;
    }

    public akk checkAgainstGrid(Vg[] vgArray) {
        if (vgArray == null || vgArray.length < 9) {
            throw new IllegalArgumentException("grid cannot be null or smaller than 9.");
        }
        boolean bl2 = true;
        boolean bl3 = true;
        int n2 = 0;
        HashMap<String, amR> hashMap = new HashMap<String, amR>();
        for (int i2 = 0; i2 < this.pattern.length; ++i2) {
            Vg vg2 = vgArray[i2];
            boolean bl4 = !vg2.isEmpty();
            boolean bl5 = this.isSlotInPattern(i2);
            if (bl5 && !bl4) {
                bl2 = false;
                bl3 = false;
            } else if (!bl5 && bl4) {
                bl3 = false;
            }
            if (!bl5) continue;
            if (bl4) {
                if (!hashMap.containsKey(vg2.getDisplayName())) {
                    hashMap.put(vg2.getDisplayName(), new amR(vg2.getDisplayName(), null, 0));
                }
                amR amR2 = (amR)hashMap.get(vg2.getDisplayName());
                amR2.add(vg2.getMaxStackSize() - vg2.getStackSize());
                continue;
            }
            n2 += 64;
        }
        return new akk(bl2, bl3, n2, hashMap);
    }

    public static int slotToCraftingGridIndex(int n2) {
        return CRAFTING_GRID_SLOTS.indexOf(n2);
    }

    public static int craftingGridIndexToSlot(int n2) {
        if (n2 < 0 || n2 > 8) {
            throw new IndexOutOfBoundsException("Crafting Grid index must be between 0 and 8");
        }
        return CRAFTING_GRID_SLOTS.get(n2);
    }

    static {
        ICONS = db.jd.n("skyblockaddons", "craftingpatterns.png");
        CRAFTING_GRID_SLOTS = Arrays.asList(10, 11, 12, 19, 20, 21, 28, 29, 30);
    }
}

