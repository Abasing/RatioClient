/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ky;

public abstract class Kz
implements Ky {
    protected Ky apg;

    public Kz() {
    }

    public Kz(Ky ky2) {
        this.apg = ky2;
    }

    @Override
    public void clearCache() {
        if (this.apg == null) {
            return;
        }
        this.apg.clearCache();
    }

    @Override
    public float getWidth() {
        if (this.apg == null) {
            return 0.0f;
        }
        return this.apg.getWidth();
    }

    @Override
    public float getHeight() {
        if (this.apg == null) {
            return 0.0f;
        }
        return this.apg.getHeight();
    }

    @Override
    public void r(float f2, float f3, float f4, float f5) {
        if (this.apg == null) {
            return;
        }
        this.apg.r(f2, f3, f4, f5);
    }
}

