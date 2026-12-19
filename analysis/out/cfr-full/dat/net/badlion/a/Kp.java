/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Kj;
import net.badlion.a.Kl;
import net.badlion.a.zu;

public class Kp
extends Kj {
    private final float aor;
    private float aok;

    public Kp(float f2) {
        this.aor = f2;
    }

    @Override
    public float Ky() {
        return this.aok;
    }

    @Override
    public void a(zu<?> zu2, Kj kj2, zu<?> zu3, Kj.a a2) {
        this.aok = this.aor * this.getScaleFactor();
        super.a(zu2, kj2, zu3, a2);
    }

    @Override
    public Kl Kz() {
        return Kl.STANDALONE;
    }

    @Override
    public String KA() {
        return (int)this.aor + "px";
    }

    public Kp KK() {
        Kp kp2 = new Kp(this.aor);
        if (this.initialized) {
            kp2.initialized = true;
            kp2.aok = this.aok;
        }
        return kp2;
    }

    public boolean equals(Object object) {
        if (!(object instanceof Kp)) {
            return false;
        }
        Kp kp2 = (Kp)object;
        return kp2.aor == this.aor;
    }

    @Override
    public /* synthetic */ Kj KC() {
        return this.KK();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KK();
    }
}

