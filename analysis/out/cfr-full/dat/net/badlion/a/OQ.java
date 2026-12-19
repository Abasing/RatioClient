/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.NH;
import net.badlion.a.NJ;
import net.badlion.a.NN;
import net.badlion.a.PM;
import net.badlion.a.UP;
import net.badlion.a.aCU;

public class Oq
extends NN {
    private static final PM aDo = NJ.dk("skull_smoke");

    public Oq(UP uP2, aCU aCU2) {
        super(uP2, aCU2);
        this.aCo.set(1.0f, 1.0f, 1.0f, 1.0f);
        this.aCl = 20;
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        NH.a(aDo, this.aCn);
    }

    @Override
    public void tick() {
        super.tick();
        this.aCj.mul(0.995f);
        this.aCj.add(0.0f, -0.001f, 0.0f);
        this.aCj.y = Math.max(this.aCj.y, -0.02f);
        this.aCo.w *= 0.95f;
    }
}

