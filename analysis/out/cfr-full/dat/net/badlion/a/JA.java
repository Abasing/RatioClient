/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBN;
import net.badlion.a.aCN;

@aBN
public class Ja {
    private aCN color;
    private aCN hoverColor;
    private aCN textColor;
    public String backgroundTextureKey;

    public Ja(aCN aCN2, aCN aCN3, aCN aCN4) {
        this.color = aCN2;
        this.hoverColor = aCN3;
        this.textColor = aCN4;
    }

    public Ja(aCN aCN2, aCN aCN3, String string) {
        this.color = aCN2;
        this.hoverColor = aCN3;
        this.backgroundTextureKey = string;
    }

    public aCN getColor() {
        return this.color;
    }

    public aCN oh() {
        return this.hoverColor;
    }

    public aCN getTextColor() {
        return this.textColor;
    }

    public void n(aCN aCN2) {
        this.hoverColor = aCN2;
    }

    public void o(aCN aCN2) {
        this.color = aCN2;
    }

    public void p(aCN aCN2) {
        this.textColor = aCN2;
    }

    public static enum a {
        DEFAULT,
        CLASSIC;

    }
}

