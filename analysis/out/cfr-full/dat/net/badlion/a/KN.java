/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Kj;
import net.badlion.a.Kl;
import net.badlion.a.zu;

public class Kn
extends Kj {
    private final Kj aon;
    private final Kj aoo;
    private float aop = 0.0f;

    public Kn(Kj kj2, Kj kj3) {
        this.aon = kj2;
        this.aoo = kj3;
    }

    @Override
    public void a(zu<?> zu2, Kj kj2, zu<?> zu3, Kj.a a2) {
        if (!this.aon.isInitialized()) {
            this.aon.a(zu2, kj2, zu3, a2);
        }
        if (!this.aoo.isInitialized()) {
            this.aoo.a(zu2, kj2, zu3, a2);
        }
    }

    @Override
    public boolean isInitialized() {
        return this.initialized && this.aon.isInitialized() && this.aoo.isInitialized();
    }

    @Override
    public void invalidate() {
        super.invalidate();
        this.aon.invalidate();
        this.aoo.invalidate();
    }

    @Override
    public float Ky() {
        return this.aop;
    }

    @Override
    public Kl Kz() {
        return Kl.CHILDREN;
    }

    @Override
    public String KA() {
        return (int)this.aop + "px computed, min: " + this.aon.KA() + " max: " + this.aoo.KA();
    }

    public void bp(float f2) {
        this.aop = f2;
        this.initialized = true;
    }

    public Kj KG() {
        return this.aon;
    }

    public Kj KH() {
        return this.aoo;
    }

    public Kn KI() {
        Kn kn2 = new Kn(this.aon.KC(), this.aoo.KC());
        if (this.initialized) {
            kn2.initialized = true;
            kn2.aop = this.aop;
        }
        return kn2;
    }

    public boolean equals(Object object) {
        if (!(object instanceof Kn)) {
            return false;
        }
        Kn kn2 = (Kn)object;
        return kn2.aon.equals(this.aon) && kn2.aoo.equals(this.aoo);
    }

    @Override
    public /* synthetic */ Kj KC() {
        return this.KI();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KI();
    }
}

