/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Js;
import net.badlion.a.aBN;
import net.badlion.a.aCN;

@aBN
public class Jp
extends Js {
    public aCN enableColor = new aCN(false);
    public aCN disableColor = new aCN(false);

    public aCN JC() {
        return this.disableColor.isEnabled() ? this.disableColor : this.JI().om().getTextColor();
    }

    public aCN JD() {
        if (this.enableColor.isEnabled()) {
            return this.enableColor;
        }
        return this.JI().HF().getColor();
    }
}

