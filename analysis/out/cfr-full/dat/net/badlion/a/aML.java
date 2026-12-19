/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.function.Function;
import net.badlion.a.LC;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.db;

public enum aml {
    CHEST(true, new aCN(-16711936), ais2 -> ais2.secretRoutesDisableSecret.isFalse(), LC.cW("Open")),
    SKULL(true, new aCN(-16711936), ais2 -> ais2.secretRoutesDisableSecret.isFalse(), LC.cW("Click")),
    LEVER(true, new aCN(-256), ais2 -> ais2.secretRoutesDisableLever.isFalse(), LC.cW("Flick")),
    MUSHROOM(true, new aCN(-256), ais2 -> ais2.secretRoutesDisableMisc.isFalse(), LC.cW("Click")),
    ITEM_DROP(true, new aCN(-16711936), ais2 -> ais2.secretRoutesDisableSecret.isFalse(), LC.cW("Item Drop")),
    BAT(false, new aCN(-16711936), ais2 -> ais2.secretRoutesDisableSecret.isFalse(), LC.cW("Bat")),
    TNT(false, new aCN(-65536), ais2 -> ais2.secretRoutesDisableSuperboom.isFalse(), LC.cW("Tnt")),
    ETHERWARP(false, new aCN(-16776961), ais2 -> ais2.secretRoutesDisableEtherwarp.isFalse(), LC.cW("Etherwarp")),
    BREAK_BLOCK(false, new aCN(-65281), ais2 -> ais2.secretRoutesDisableBlock.isFalse(), LC.cW("Break")),
    PEARL(false, new aCN(-16755456), ais2 -> ais2.secretRoutesDisablePearls.isFalse(), LC.cW("Pearl"));

    private final boolean seperatesSections;
    private final aCN color;
    private final aCN colorAlpha;
    private final Function<ais, Boolean> shouldRenderSetting;
    private final String text;

    private aml(boolean bl2, aCN aCN2, Function<ais, Boolean> function, String string2) {
        this.seperatesSections = bl2;
        this.color = aCN2;
        this.colorAlpha = aCN2.brk().dL(0.39215687f);
        this.shouldRenderSetting = function;
        this.text = string2;
    }

    public boolean isSectionSeporator() {
        return this.seperatesSections;
    }

    public aCN getColor() {
        return this.color;
    }

    public aCN getColorAlpha() {
        return this.colorAlpha;
    }

    public boolean shouldRender() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        return this.shouldRenderSetting.apply(ais2);
    }

    public String getText() {
        return LC.translate(this.text, new Object[0]);
    }
}

