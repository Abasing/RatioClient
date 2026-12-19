/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ab;
import net.badlion.a.IR;
import net.badlion.a.aCN;
import net.badlion.a.gI;

public class Ip
extends Ab<Ip> {
    private static final aCN akT = new aCN(805288192);
    private final float afS;

    public Ip(float f2) {
        this.afS = f2;
    }

    @Override
    public void a(IR iR2) {
        super.a(iR2);
        float f2 = this.height * this.afS;
        gI.a(this.x, this.y + this.height - f2, this.width, f2, akT);
    }
}

