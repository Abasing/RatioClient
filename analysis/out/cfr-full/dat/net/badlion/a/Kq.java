/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Kj;
import net.badlion.a.Kl;
import net.badlion.a.zu;

public class Kq
extends Kj {
    private final boolean aos;
    private final float aot;
    private float aok;

    public Kq(boolean bl2, float f2) {
        this.aos = bl2;
        this.aot = f2;
    }

    @Override
    public void a(zu<?> zu2, Kj kj2, zu<?> zu3, Kj.a a2) {
        kj2 = this.aos ? zu3.Bg() : zu3.Bh();
        if (kj2 == null || !kj2.isInitialized()) {
            return;
        }
        float f2 = kj2.Ky();
        this.aok = f2 * this.aot;
        if (this.aok > 0.0f) {
            super.a(zu2, kj2, zu3, a2);
        }
    }

    @Override
    public float Ky() {
        return this.aok;
    }

    @Override
    public Kl Kz() {
        return Kl.PARENT;
    }

    public boolean isHorizontal() {
        return this.aos;
    }

    @Override
    public String KA() {
        return (int)(this.aot * 100.0f) + "% Ratio | Horizontal " + this.aos + " | " + (int)this.aok + "px";
    }

    public Kq KL() {
        Kq kq2 = new Kq(this.aos, this.aot);
        if (this.initialized) {
            kq2.initialized = true;
            kq2.aok = this.aok;
        }
        return kq2;
    }

    public boolean equals(Object object) {
        if (!(object instanceof Kq)) {
            return false;
        }
        Kq kq2 = (Kq)object;
        return kq2.aos == this.aos && kq2.aot == this.aot;
    }

    @Override
    public /* synthetic */ Kj KC() {
        return this.KL();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KL();
    }
}

