/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.asF;

public enum akz {
    ASPECT_OF_THE_DRAGONS("Aspect of The Dragons", asF.LEGENDARY),
    ENDER_DRAGON_PET("Ender Dragon Pet", asF.LEGENDARY),
    SUPERIOR("Superior", asF.LEGENDARY);

    private final String displayName;
    private final asF itemRarity;

    private akz(String string2, asF asF2) {
        this.displayName = string2;
        this.itemRarity = asF2;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public asF getItemRarity() {
        return this.itemRarity;
    }
}

