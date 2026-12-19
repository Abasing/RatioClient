/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Kj;
import net.badlion.a.Kl;
import net.badlion.a.zu;

public class Kk
extends Kj {
    private float aok;

    @Override
    public void a(zu<?> zu2, Kj kj2, zu<?> zu3, Kj.a a2) {
        this.aok = zu3.getHeight();
        super.a(zu2, kj2, zu3, a2);
    }

    @Override
    public float Ky() {
        return this.aok;
    }

    @Override
    public Kl Kz() {
        return Kl.CHILDREN;
    }

    @Override
    public String KA() {
        return "Based on Height | " + this.aok + "px";
    }

    @Override
    public Kj KC() {
        Kk kk2 = new Kk();
        if (this.initialized) {
            kk2.initialized = true;
            kk2.aok = this.aok;
        }
        return kk2;
    }

    public boolean equals(Object object) {
        if (object instanceof Kk) {
            Kk kk2 = (Kk)object;
            return kk2.aok == this.aok;
        }
        return false;
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KC();
    }
}

