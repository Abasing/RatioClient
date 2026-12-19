/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBN;
import net.badlion.a.aCN;

@aBN
public class Jf {
    private aCN backgroundColor;
    private aCN textColor;

    public Jf(aCN aCN2, aCN aCN3) {
        this.backgroundColor = aCN2;
        this.textColor = aCN3;
    }

    public void p(aCN aCN2) {
        this.textColor = aCN2;
    }

    public void r(aCN aCN2) {
        this.backgroundColor = aCN2;
    }

    public aCN getTextColor() {
        return this.textColor;
    }

    public aCN Ic() {
        return this.backgroundColor;
    }
}

