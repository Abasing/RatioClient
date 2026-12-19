/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.IR;
import net.badlion.a.Kc;
import net.badlion.a.aCN;
import net.badlion.a.gI;
import net.badlion.a.zu;

public class Hy<T extends Hy<?>>
extends zu<T> {
    private static final aCN ajq = new aCN(-16725194);
    private static final aCN ajr = new aCN(-1);
    private float afS;
    private boolean Nd;

    public Hy() {
        this.c(Kc.RENDER);
    }

    @Override
    public void a(IR iR2) {
        if (this.Nd) {
            gI.b(this.x, this.y, this.width, this.height, 3.0f, ajr);
            gI.b(this.x, this.y, this.width * this.afS, this.height, 3.0f, ajq);
        }
        super.a(iR2);
    }

    public Hy<T> cv(boolean bl2) {
        this.Nd = bl2;
        return this;
    }

    public Hy<T> aK(float f2) {
        this.afS = f2;
        return this;
    }
}

