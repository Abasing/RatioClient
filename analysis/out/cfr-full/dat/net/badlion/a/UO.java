/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.PX;
import net.badlion.a.PY;
import net.badlion.a.Qa;
import net.badlion.a.Up;
import net.badlion.a.Wr;

public class Uo {
    private static final long aKV = 700L;
    private final Wr aKW;
    private final PX eM;
    private int acd = 0;
    private int ace = 0;
    private long aKX = 0L;

    public Uo(Wr wr2, PX pX2) {
        this.aKW = wr2;
        this.eM = pX2;
    }

    public void aO(int n2, int n3) {
        PY pY2 = this.aP(n2, n3);
        if (pY2 == null) {
            return;
        }
        Up up2 = pY2.Tv();
        if (up2 == null) {
            return;
        }
        if (n2 != this.acd || n3 != this.ace) {
            this.acd = n2;
            this.ace = n3;
            this.aKX = System.currentTimeMillis();
            return;
        }
        if (System.currentTimeMillis() >= this.aKX + (pY2.Tw() ? 60L : 700L)) {
            up2.a(this.aKW, n2, n3);
        }
    }

    private PY aP(int n2, int n3) {
        for (PY pY2 : this.eM) {
            Qa qa2 = pY2.Tu();
            int n4 = pY2.getWidth();
            int n5 = pY2.getHeight();
            int n6 = qa2.aL(n4, this.aKW.getWidth());
            int n7 = qa2.aM(n5, this.aKW.getHeight());
            if (n2 < n6 || n3 < n7 || n2 > n6 + n4 || n3 > n7 + n5) continue;
            return pY2;
        }
        return null;
    }
}

