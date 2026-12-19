/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.WJ;

public class Wp {
    private final WJ resourceLocation;
    private final float x;
    private final float y;
    private final float width;
    private final float height;
    private final float aAH;
    private final float aAI;

    public Wp(WJ wJ2, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.resourceLocation = wJ2;
        this.x = f2;
        this.y = f3;
        this.width = f4;
        this.height = f5;
        this.aAH = f6;
        this.aAI = f7;
    }

    public WJ afC() {
        return this.resourceLocation;
    }

    public float x() {
        return this.x;
    }

    public float y() {
        return this.y;
    }

    public float afD() {
        return this.width;
    }

    public float afE() {
        return this.height;
    }

    public float afF() {
        return this.aAH;
    }

    public float afG() {
        return this.aAI;
    }
}

