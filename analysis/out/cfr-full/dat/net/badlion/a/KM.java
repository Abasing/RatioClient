/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Kj;
import net.badlion.a.Kl;
import net.badlion.a.zu;

public class Km
extends Kj {
    private float aok = Float.MAX_VALUE;
    private final float aom;

    public Km(float f2) {
        this.aom = f2;
    }

    public float KE() {
        return this.aom;
    }

    public void bo(float f2) {
        this.aok = f2;
        this.initialized = true;
    }

    @Override
    public void a(zu<?> zu2, Kj kj2, zu<?> zu3, Kj.a a2) {
    }

    @Override
    public float Ky() {
        return this.aok;
    }

    @Override
    public Kl Kz() {
        return Kl.SPECIAL;
    }

    @Override
    public String KA() {
        return this.aom + "msl";
    }

    public Km KF() {
        return new Km(this.aom);
    }

    public boolean equals(Object object) {
        if (!(object instanceof Km)) {
            return false;
        }
        Km km2 = (Km)object;
        return km2.aom == this.aom;
    }

    @Override
    public /* synthetic */ Kj KC() {
        return this.KF();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KF();
    }
}

