/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UX;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.amt;
import net.badlion.a.amv;
import net.badlion.a.amx;

public class amw {
    private final int bxz;
    private final int bxA;
    private final amv bxB;
    private final amx bxC;

    public amw() {
        this.bxz = 0;
        this.bxA = 0;
        this.bxB = null;
        this.bxC = null;
    }

    public amw(int n2, int n3, amv amv2, amx amx2) {
        this.bxz = n2;
        this.bxA = n3;
        this.bxB = amv2;
        this.bxC = amx2;
    }

    public boolean i(XX xX2, Yc yc2, Xk xk2) {
        float f2 = xX2.b(yc2, xk2);
        if (f2 < 0.0f) {
            return false;
        }
        if (f2 == 0.0f) {
            return true;
        }
        boolean bl2 = this.g(xX2);
        float f3 = this.fz(bl2);
        if (bl2) {
            f2 = (float)((double)f2 * 1.5);
        } else {
            f2 *= 5.0f;
            f3 = 1.0f;
        }
        float f4 = f2 / f3;
        return f4 < 2.0f;
    }

    public boolean h(XX xX2, Yc yc2, Xk xk2) {
        float f2 = xX2.b(yc2, xk2);
        if (f2 < 0.0f) {
            return false;
        }
        if (f2 == 0.0f) {
            return true;
        }
        boolean bl2 = this.g(xX2);
        boolean bl3 = this.fz(bl2) >= f2 * 30.0f;
        return bl3 && bl2;
    }

    private boolean g(XX xX2) {
        if (this.bxC == null) {
            return false;
        }
        boolean bl2 = this.bxC.isCorrectFor(xX2);
        UX uX2 = xX2.alW().alU().orElse(null);
        if (bl2 && this.bxC == amx.PICKAXE && uX2 != null) {
            bl2 = this.bxB.getMiningLevel() >= amt.f(uX2);
        }
        return bl2;
    }

    private float fz(boolean bl2) {
        float f2;
        float f3 = f2 = this.bxB == null ? 1.0f : (float)this.bxB.getMiningSpeedMulti();
        if (this.bxA > 0) {
            f2 += (float)(this.bxA * this.bxA + 1);
        }
        if (!bl2) {
            f2 = 1.0f;
        }
        if (this.bxz > 0) {
            f2 += (float)(this.bxz * 20);
        }
        return f2;
    }

    public String toString() {
        return "ToolSpecs{haste=" + this.bxz + ", efficiency=" + this.bxA + ", material=" + (Object)((Object)this.bxB) + ", tool=" + (Object)((Object)this.bxC) + '}';
    }
}

