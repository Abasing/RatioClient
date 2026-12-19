/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.XG;
import net.badlion.clientcommon.mods.render.keystrokes.animations.f;

public class avK
implements f {
    private final long duration;
    private final long mu;

    public avK(double d2) {
        this.duration = (long)(d2 * 1.0E9);
        this.mu = System.nanoTime();
    }

    @Override
    public float bjs() {
        return XG.v((float)((double)(System.nanoTime() - this.mu) / (double)this.duration), 0.0f, 1.0f);
    }

    @Override
    public float bjt() {
        return this.bjs();
    }

    @Override
    public void bju() {
    }

    @Override
    public void bjv() {
    }

    @Override
    public boolean isDone() {
        return this.bjs() == 1.0f;
    }
}

