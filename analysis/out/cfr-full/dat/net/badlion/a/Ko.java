/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.JV;
import net.badlion.a.JX;
import net.badlion.a.JY;
import net.badlion.a.Kj;
import net.badlion.a.Kl;
import net.badlion.a.gM;
import net.badlion.a.zu;
import net.badlion.a.zw;

public class Ko
extends Kj {
    private final float aoq;
    private float aok;

    public Ko(float f2) {
        this.aoq = f2;
    }

    @Override
    public float Ky() {
        return this.aok;
    }

    @Override
    public void a(zu<?> zu2, Kj kj2, zu<?> zu3, Kj.a a2) {
        Cloneable cloneable;
        if (kj2 == null) {
            return;
        }
        float f2 = kj2.Ky();
        if (zu2 != null && !(zu3 instanceof zw)) {
            JX jX2;
            Cloneable cloneable2;
            cloneable = zu2.nv();
            if (zu2 instanceof zw) {
                cloneable = zu2.Bd().nv();
            }
            if (((gM)cloneable).nn() != null) {
                cloneable2 = ((gM)cloneable).nn();
                f2 = a2 == Kj.a.WIDTH ? (f2 -= ((JY)cloneable2).Kq() + ((JY)cloneable2).Kp()) : (f2 -= ((JY)cloneable2).Kn() + ((JY)cloneable2).Ko());
            }
            cloneable2 = ((gM)cloneable).nT();
            if (a2 == Kj.a.WIDTH && cloneable2 != null && ((JV)cloneable2).Bx() == zw.d.SCROLL && (jX2 = ((gM)cloneable).nV().nm()) != null) {
                f2 -= jX2.Kh() + jX2.Kg() + 9.0f;
            }
        }
        if (zu3 != null && !(zu3 instanceof zw) && zu3.nm() != null) {
            cloneable = zu3.nm();
            f2 = a2 == Kj.a.WIDTH ? (f2 -= ((JX)cloneable).Kh() + ((JX)cloneable).Kg()) : (f2 -= ((JX)cloneable).Ke() + ((JX)cloneable).Kf());
        }
        this.aok = f2 * this.aoq;
        if (this.aoq == 0.0f || this.aok > 0.0f) {
            super.a(zu2, kj2, zu3, a2);
        }
    }

    @Override
    public Kl Kz() {
        return Kl.PARENT;
    }

    @Override
    public String KA() {
        return (int)(this.aoq * 100.0f) + "% | " + (int)this.aok + "px";
    }

    public Ko KJ() {
        Ko ko2 = new Ko(this.aoq);
        if (this.initialized) {
            ko2.initialized = true;
            ko2.aok = this.aok;
        }
        return ko2;
    }

    public boolean equals(Object object) {
        if (!(object instanceof Ko)) {
            return false;
        }
        Ko ko2 = (Ko)object;
        return ko2.aoq == this.aoq;
    }

    @Override
    public /* synthetic */ Kj KC() {
        return this.KJ();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KJ();
    }
}

