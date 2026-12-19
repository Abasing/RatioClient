/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Kj;
import net.badlion.a.Kl;
import net.badlion.a.zu;

public class Kg
extends Kj {
    private final float aiO;
    private float aok;
    private float aol = -1.0f;

    public Kg() {
        this(0.0f);
    }

    public Kg(float f2) {
        this.aiO = f2;
    }

    @Override
    public float Ky() {
        if (this.initialized && this.aok >= 0.0f) {
            return this.aol;
        }
        return this.aok;
    }

    public void bo(float f2) {
        if (f2 > 0.0f) {
            this.aol = f2;
            this.initialized = true;
        }
    }

    @Override
    public void a(zu<?> zu2, Kj kj2, zu<?> zu3, Kj.a a2) {
        this.aok = this.aiO * this.getScaleFactor();
    }

    @Override
    public Kl Kz() {
        return Kl.FLEX;
    }

    @Override
    public String KA() {
        if (this.initialized) {
            return "Auto (computed: " + this.Ky() + ")";
        }
        return "Auto: Not Initialized";
    }

    public Kg KB() {
        Kg kg2 = new Kg(this.aiO);
        if (this.initialized) {
            kg2.initialized = true;
            kg2.aok = this.aok;
        }
        return kg2;
    }

    public boolean equals(Object object) {
        if (!(object instanceof Kg)) {
            return false;
        }
        Kg kg2 = (Kg)object;
        return kg2.aiO == this.aiO;
    }

    @Override
    public /* synthetic */ Kj KC() {
        return this.KB();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KB();
    }
}

