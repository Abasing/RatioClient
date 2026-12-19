/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.XG;
import net.badlion.clientcommon.mods.render.keystrokes.animations.f;

public class avJ
implements f {
    private final long mu = System.nanoTime();
    private final long duration;

    public avJ(double d2) {
        this.duration = (long)(d2 * 1.0E9);
    }

    @Override
    public float bjs() {
        float f2 = this.bjt();
        if (f2 > 1.0f) {
            f2 = 2.0f - f2;
        }
        return f2;
    }

    @Override
    public float bjt() {
        long l2 = System.nanoTime() - this.mu;
        double d2 = (double)l2 / (double)this.duration;
        return XG.v((float)(d2 *= 2.0), 0.0f, 2.0f);
    }

    @Override
    public void bju() {
    }

    @Override
    public void bjv() {
    }
}

