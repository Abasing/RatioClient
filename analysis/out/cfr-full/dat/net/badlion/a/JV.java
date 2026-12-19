/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Jg;
import net.badlion.a.Ji;
import net.badlion.a.Js;
import net.badlion.a.aBN;
import net.badlion.a.aCN;

@aBN
public class Jv
extends Js {
    private final aCN backgroundColor;
    private final Ji roundingData;
    private final Jg outlineData;

    public Jv(aCN aCN2, Ji ji2, Jg jg2) {
        this.backgroundColor = aCN2;
        this.roundingData = ji2;
        this.outlineData = jg2;
    }

    public aCN Ic() {
        return this.backgroundColor;
    }

    public Ji oe() {
        return this.roundingData;
    }

    public Jg op() {
        return this.outlineData;
    }
}

