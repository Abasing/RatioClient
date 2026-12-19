/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Jg;
import net.badlion.a.Js;
import net.badlion.a.aBN;
import net.badlion.a.aCN;

@aBN
public class Jr
extends Js {
    public aCN backgroundColor = new aCN(false);
    public aCN textColor = new aCN(false);
    public aCN placeHolderColor = new aCN(false);
    public aCN iconColor = new aCN(false);
    public Jg outlineColor = new Jg(false);

    public Jr() {
    }

    public Jr(aCN aCN2, aCN aCN3, aCN aCN4, aCN aCN5, Jg jg2) {
        this.backgroundColor = aCN2;
        this.textColor = aCN3;
        this.placeHolderColor = aCN4;
        this.iconColor = aCN5;
        this.outlineColor = jg2;
    }

    public aCN Ic() {
        return this.backgroundColor.isEnabled() ? this.backgroundColor : this.JI().HA().Iz();
    }

    public aCN getTextColor() {
        return this.textColor.isEnabled() ? this.textColor : this.JI().om().getTextColor();
    }

    public aCN getIconColor() {
        return this.iconColor.isEnabled() ? this.iconColor : this.JI().HH().getColor();
    }

    public aCN JG() {
        return this.placeHolderColor.isEnabled() ? this.placeHolderColor : this.JI().HC().getTextColor();
    }

    public Jg JH() {
        return this.outlineColor;
    }
}

