/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.WJ;
import net.badlion.a.aBN;
import net.badlion.a.aCN;

@aBN
public class Jh {
    private aCN quadColor;
    private WJ quadTexture;
    private float quadTextureWidth;
    private float quadTextureHeight;

    public Jh() {
        this(new aCN(-1), null, 0.0f, 0.0f);
    }

    public Jh(aCN aCN2) {
        this(aCN2, null, 0.0f, 0.0f);
    }

    public Jh(WJ wJ2, float f2, float f3) {
        this(new aCN(-1), wJ2, f2, f3);
    }

    public Jh(aCN aCN2, WJ wJ2, float f2, float f3) {
        this.quadColor = aCN2;
        this.quadTexture = wJ2;
        this.quadTextureWidth = f2;
        this.quadTextureHeight = f3;
    }

    public WJ Iw() {
        return this.quadTexture;
    }

    public void i(WJ wJ2) {
        this.quadTexture = wJ2;
    }

    public float Ix() {
        return this.quadTextureHeight;
    }

    public void aX(float f2) {
        this.quadTextureHeight = f2;
    }

    public float Iy() {
        return this.quadTextureWidth;
    }

    public void aY(float f2) {
        this.quadTextureWidth = f2;
    }

    public aCN Iz() {
        return this.quadColor;
    }

    public void x(aCN aCN2) {
        this.quadColor = aCN2;
    }
}

