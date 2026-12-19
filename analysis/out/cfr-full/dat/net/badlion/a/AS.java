/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  boq
 */
package net.badlion.a;

import net.badlion.a.Mt;
import net.badlion.a.UI;
import net.badlion.a.aOu;
import net.badlion.a.at;
import net.badlion.a.db;

public class as
extends Mt {
    public static final as eF = new as();
    private final a[] eG = new a[9];
    private int eH;

    @Override
    protected boolean da() {
        int n2;
        boolean bl2 = false;
        UI uI2 = db.minecraft.Vj();
        if (uI2 instanceof aOu) {
            aOu aOu2 = (aOu)uI2;
            wn wn2 = aOu2.bJf();
            n2 = wn2.bi.c;
            for (int i2 = 0; i2 < this.eG.length; ++i2) {
                a a2 = this.A(i2);
                zx zx2 = wn2.bi.a[i2];
                boq boq2 = null;
                if (zx2 != null) {
                    boq2 = ave.A().ag().a().a(zx2);
                }
                if (this.b(zx2, boq2)) {
                    bl2 = true;
                }
                if (!a2.i(zx2)) continue;
                a2.eI = zx2 != null ? zx2.k() : null;
                bl2 = true;
            }
        } else {
            n2 = -1;
        }
        boolean bl3 = n2 != this.eH;
        this.eH = n2;
        return bl2 |= bl3;
    }

    private a A(int n2) {
        a a2 = this.eG[n2];
        if (a2 == null) {
            this.eG[n2] = a2 = new a(null);
        }
        return a2;
    }

    private boolean b(zx zx2, boq boq2) {
        if (zx2 == null) {
            return false;
        }
        if (boq2 != null && boq2.e() != null && boq2.e().k() > 1) {
            return true;
        }
        if (zx2.t() || zx2.w()) {
            return true;
        }
        float f2 = (float)zx2.c - db.minecraft.UR().ake();
        return f2 > 0.0f;
    }

    private static class a {
        private zx eI;

        private a() {
        }

        public boolean i(zx zx2) {
            if (this.eI == null && zx2 == null) {
                return false;
            }
            return this.eI == null || !this.eI.a(zx2) || this.eI.b != zx2.b;
        }

        /* synthetic */ a(at at2) {
            this();
        }
    }
}

