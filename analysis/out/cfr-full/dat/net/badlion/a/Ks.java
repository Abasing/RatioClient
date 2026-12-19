/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.JX;
import net.badlion.a.Kj;
import net.badlion.a.Kw;
import net.badlion.a.gH;
import net.badlion.a.zu;

public class Ks
implements Kw {
    private final a acu;
    private final boolean aou;

    public Ks(a a2, boolean bl2) {
        this.acu = a2;
        this.aou = bl2;
        if (bl2 && (a2 == a.TOP || a2 == a.BOTTOM) || !bl2 && (a2 == a.LEFT || a2 == a.RIGHT)) {
            throw new IllegalArgumentException("Align type can't be " + (Object)((Object)a2) + " for " + (bl2 ? "X" : "Y") + " values");
        }
    }

    @Override
    public float a(gH<?> gH2, float f2, Kj.a a2) {
        zu<?> zu2;
        zu<?> zu3 = zu2 = gH2 instanceof zu ? ((zu)gH2).Bd() : null;
        float f3 = zu2 == null ? f2 : (this.aou ? zu2.getWidth() : zu2.getHeight());
        float f4 = this.aou ? gH2.getWidth() : gH2.getHeight();
        JX jX2 = gH2.nm();
        switch (this.acu) {
            case TOP: {
                return zu2 != null || jX2 == null ? 0.0f : jX2.Ke();
            }
            case LEFT: {
                return zu2 != null || jX2 == null ? 0.0f : jX2.Kh();
            }
            case RIGHT: {
                if (zu2 != null || jX2 == null) {
                    return f3 - f4;
                }
                return f3 - f4 - jX2.Kg();
            }
            case BOTTOM: {
                if (zu2 != null || jX2 == null) {
                    return f3 - f4;
                }
                return f3 - f4 - jX2.Kf();
            }
            case CENTER: {
                return (f3 - f4) / 2.0f;
            }
        }
        return 0.0f;
    }

    @Override
    public String KA() {
        return this.acu.name();
    }

    public static enum a {
        CENTER,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT;

    }
}

