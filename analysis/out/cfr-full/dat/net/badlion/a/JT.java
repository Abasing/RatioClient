/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Js;
import net.badlion.a.aBN;
import net.badlion.a.aCN;

@aBN
public class Jt
extends Js {
    public aCN outlineColor = new aCN(false);
    public aCN textColor = new aCN(false);
    public aCN activeTextColor = new aCN(false);
    public aCN blockedTextColor = new aCN(false);
    public aCN buttonColor = new aCN(false);

    public aCN getTextColor() {
        return this.textColor.isEnabled() ? this.textColor : this.JI().om().getTextColor();
    }

    public aCN Jd() {
        return this.outlineColor.isEnabled() ? this.outlineColor : this.JI().HA().Iz();
    }

    public aCN JJ() {
        return this.activeTextColor.isEnabled() ? this.outlineColor : this.JI().HF().getColor();
    }

    public aCN JK() {
        return this.blockedTextColor.isEnabled() ? this.blockedTextColor : this.JI().HB().Iz();
    }

    public aCN Ib() {
        return this.buttonColor.isEnabled() ? this.buttonColor : this.JI().HE().getColor();
    }
}

