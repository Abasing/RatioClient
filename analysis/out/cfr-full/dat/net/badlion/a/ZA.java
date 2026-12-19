/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.joml.Vector2fc
 */
package net.badlion.a;

import net.badlion.a.yW;
import net.badlion.a.zu;
import org.joml.Vector2f;
import org.joml.Vector2fc;

public class za
extends yW {
    private final Vector2f Vb;
    private Vector2f Vc;

    public za(float f2, float f3, long l2) {
        this(f2, f3, l2, 0L);
    }

    public za(float f2, float f3, long l2, long l3) {
        super(l2, l3);
        this.Vb = new Vector2f(f2, f3);
    }

    @Override
    public boolean r(zu<?> zu2) {
        if (this.Vc == null) {
            this.Vc = new Vector2f(zu2.nt(), zu2.nu()).add((Vector2fc)this.Vb);
        }
        Vector2f vector2f = new Vector2f(zu2.nt(), zu2.nu());
        Vector2f vector2f2 = this.Vc.lerp((Vector2fc)vector2f, (float)Math.pow(this.Ar(), 0.3), new Vector2f());
        zu2.moveTo(vector2f2.x, vector2f2.y);
        return super.r(zu2);
    }

    @Override
    public void s(zu<?> zu2) {
        zu2.moveTo(zu2.nt(), zu2.nu());
        super.s(zu2);
    }
}

