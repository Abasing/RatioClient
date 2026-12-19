/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.zi;
import net.badlion.a.zu;

public class zl
implements zi {
    private final zu<?> VI;
    private final float radius;
    private final float VJ;

    public zl(zu<?> zu2) {
        this(zu2, 0.0f);
    }

    public zl(zu<?> zu2, float f2) {
        this(zu2, f2, 0.0f);
    }

    public zl(zu<?> zu2, float f2, float f3) {
        this.VI = zu2;
        this.radius = f2;
        this.VJ = f3;
    }

    @Override
    public float getX() {
        return this.VI.getX() - this.radius;
    }

    @Override
    public float getY() {
        return this.VI.getY() - this.radius;
    }

    @Override
    public float getWidth() {
        return this.VI.getWidth() + this.radius * 2.0f;
    }

    @Override
    public float getHeight() {
        return this.VI.getHeight() + this.radius * 2.0f;
    }

    @Override
    public float AG() {
        return this.VJ;
    }
}

