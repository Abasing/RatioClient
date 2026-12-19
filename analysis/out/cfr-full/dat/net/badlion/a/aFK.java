/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.regex.Pattern;
import net.badlion.a.aCN;
import net.badlion.a.asu;

public class afk {
    private final asu enchant;
    private final String customEnchantName;
    private final aCN defaultColor;
    private final aCN maxColor;
    private final aCN hyperMaxColor;
    private final int maxLevel;
    private final int bba;
    private final boolean bbb;
    private final Pattern pattern;

    public afk(asu asu2, String string, aCN aCN2, aCN aCN3, aCN aCN4, int n2, int n3, boolean bl2) {
        this.enchant = asu2;
        this.customEnchantName = string;
        this.defaultColor = aCN2;
        this.maxColor = aCN3;
        this.hyperMaxColor = aCN4;
        this.maxLevel = n2;
        this.bba = n3;
        this.bbb = bl2;
        this.pattern = this.enchant != asu.CUSTOM ? this.enchant.getPattern() : Pattern.compile("(?:, |^)(?<enchantName>" + this.customEnchantName + ") ([0-9IVXLCDM]+(?:,|))");
    }

    public asu awZ() {
        return this.enchant;
    }

    public boolean eT(int n2) {
        return n2 >= this.bba && this.bbb;
    }

    public Pattern getPattern() {
        return this.pattern;
    }

    public aCN eU(int n2) {
        if (n2 >= this.bba) {
            return this.hyperMaxColor;
        }
        if (n2 >= this.maxLevel) {
            return this.maxColor;
        }
        return this.defaultColor;
    }

    public String getDisplayName() {
        if (this.enchant == asu.CUSTOM) {
            return this.customEnchantName;
        }
        return this.enchant.getDisplayName();
    }
}

