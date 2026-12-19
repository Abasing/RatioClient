/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import net.badlion.a.Ve;

public enum amv {
    WOOD(2, 0, "WOOD"),
    STONE(4, 1, "STONE"),
    IRON(6, 2, "IRON"),
    GOLD(12, 0, "GOLD"),
    DIAMOND(8, 3, "DIAMOND", "EMERALD");

    private final int miningSpeedMulti;
    private final int miningLevel;
    private final List<String> toolMaterial;

    private amv(int n3, int n4, String ... stringArray) {
        this.miningSpeedMulti = n3;
        this.miningLevel = n4;
        this.toolMaterial = Arrays.asList(stringArray);
    }

    public static Optional<amv> of(Ve ve2) {
        String string = ve2.aaw();
        return Arrays.stream(amv.values()).filter(amv2 -> amv2.toolMaterial.contains(string)).findFirst();
    }

    public int getMiningSpeedMulti() {
        return this.miningSpeedMulti;
    }

    public int getMiningLevel() {
        return this.miningLevel;
    }
}

