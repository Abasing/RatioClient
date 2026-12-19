/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.crosshair;

import java.util.Objects;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.clientcommon.mods.render.aq;

@aBP
public class PresetSnapshot {
    @aBP
    public final aq.b type;
    @aBP
    public final aq.a dotType;
    @aBP
    public final float width;
    @aBP
    public final float height;
    @aBP
    public final float gap;
    @aBP
    public final float thickness;
    @aBP
    public final float outlineThickness;
    @aBP
    public final float dotSize;
    @aBP
    public final float multiplier;
    @aBP
    public final boolean outline;
    @aBP
    public final boolean dot;
    @aBP
    public final boolean dotOutline;
    @aBP
    public final boolean guiModScale;
    @aBP
    public final aCN crosshairColor;
    @aBP
    public final aCN outlineColor;
    @aBP
    public final aCN dotColor;
    private transient aq.b oldType;
    private transient aq.a oldDotType;
    private transient float oldWidth;
    private transient float oldHeight;
    private transient float oldGap;
    private transient float oldThickness;
    private transient float oldOutlineThickness;
    private transient float oldDotSize;
    private transient float oldMultiplier;
    private transient boolean oldOutline;
    private transient boolean oldDot;
    private transient boolean oldDotOutline;
    private transient boolean oldGuiModScale;
    private transient aCN oldCrosshairColor;
    private transient aCN oldOutlineColor;
    private transient aCN oldDotColor;

    public PresetSnapshot(aq.b b2, aq.a a2, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean bl2, boolean bl3, boolean bl4, boolean bl5, aCN aCN2, aCN aCN3, aCN aCN4) {
        this.type = b2;
        this.dotType = a2;
        this.width = f2;
        this.height = f3;
        this.gap = f4;
        this.thickness = f5;
        this.outlineThickness = f6;
        this.dotSize = f7;
        this.multiplier = f8;
        this.outline = bl2;
        this.dot = bl3;
        this.dotOutline = bl4;
        this.guiModScale = bl5;
        this.crosshairColor = aCN2;
        this.outlineColor = aCN3;
        this.dotColor = aCN4;
    }

    public void apply(aq aq2) {
        this.oldType = aq2.selected;
        this.oldDotType = aq2.dotType;
        this.oldWidth = aq2.width;
        this.oldHeight = aq2.height;
        this.oldGap = aq2.gap;
        this.oldThickness = aq2.thickness;
        this.oldOutlineThickness = aq2.outlineThickness.floatValue();
        this.oldDotSize = aq2.dotSize.floatValue();
        this.oldMultiplier = aq2.multiplier.floatValue();
        this.oldOutline = aq2.outline.booleanValue();
        this.oldDot = aq2.dot.booleanValue();
        this.oldDotOutline = aq2.dotOutline.booleanValue();
        this.oldGuiModScale = aq2.useGuiModScale.booleanValue();
        this.oldCrosshairColor = aq2.crosshairColor;
        this.oldOutlineColor = aq2.outlineColor;
        this.oldDotColor = aq2.dotColor;
        aq2.selected = this.type;
        aq2.dotType = this.dotType;
        aq2.width = this.width;
        aq2.height = this.height;
        aq2.gap = this.gap;
        aq2.thickness = this.thickness;
        aq2.outlineThickness.setValue((double)this.outlineThickness);
        aq2.dotSize.setValue((double)this.dotSize);
        aq2.multiplier.setValue((double)this.multiplier);
        aq2.outline.setValue(this.outline);
        aq2.dot.setValue(this.dot);
        aq2.dotOutline.setValue(this.dotOutline);
        aq2.useGuiModScale.setValue(this.guiModScale);
        aq2.crosshairColor = this.crosshairColor;
        aq2.outlineColor = this.outlineColor;
        aq2.dotColor = this.dotColor;
    }

    public void restore(aq aq2) {
        aq2.selected = this.oldType;
        aq2.dotType = this.oldDotType;
        aq2.width = this.oldWidth;
        aq2.height = this.oldHeight;
        aq2.gap = this.oldGap;
        aq2.thickness = this.oldThickness;
        aq2.outlineThickness.setValue((double)this.oldOutlineThickness);
        aq2.dotSize.setValue((double)this.oldDotSize);
        aq2.multiplier.setValue((double)this.oldMultiplier);
        aq2.outline.setValue(this.oldOutline);
        aq2.dot.setValue(this.oldDot);
        aq2.dotOutline.setValue(this.oldDotOutline);
        aq2.useGuiModScale.setValue(this.oldGuiModScale);
        aq2.crosshairColor = this.oldCrosshairColor;
        aq2.outlineColor = this.oldOutlineColor;
        aq2.dotColor = this.oldDotColor;
    }

    public void tickColors() {
        this.crosshairColor.awq();
        this.outlineColor.awq();
        this.dotColor.awq();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        PresetSnapshot presetSnapshot = (PresetSnapshot)object;
        return Float.compare(presetSnapshot.width, this.width) == 0 && Float.compare(presetSnapshot.height, this.height) == 0 && Float.compare(presetSnapshot.gap, this.gap) == 0 && Float.compare(presetSnapshot.thickness, this.thickness) == 0 && Float.compare(presetSnapshot.outlineThickness, this.outlineThickness) == 0 && Float.compare(presetSnapshot.dotSize, this.dotSize) == 0 && Float.compare(presetSnapshot.multiplier, this.multiplier) == 0 && this.outline == presetSnapshot.outline && this.dot == presetSnapshot.dot && this.dotOutline == presetSnapshot.dotOutline && this.guiModScale == presetSnapshot.guiModScale && this.type == presetSnapshot.type && this.dotType == presetSnapshot.dotType && this.crosshairColor.equals(presetSnapshot.crosshairColor) && this.outlineColor.equals(presetSnapshot.outlineColor) && this.dotColor.equals(presetSnapshot.dotColor);
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.type, this.dotType, Float.valueOf(this.width), Float.valueOf(this.height), Float.valueOf(this.gap), Float.valueOf(this.thickness), Float.valueOf(this.outlineThickness), Float.valueOf(this.dotSize), Float.valueOf(this.multiplier), this.outline, this.dot, this.dotOutline, this.guiModScale, this.crosshairColor, this.outlineColor, this.dotColor});
    }
}

