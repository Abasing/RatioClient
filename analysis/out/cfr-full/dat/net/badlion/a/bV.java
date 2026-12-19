/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bff
 *  bhq
 *  bhx
 *  cj
 */
package net.badlion.a;

import net.badlion.a.awE;
import net.badlion.a.bI;
import net.badlion.a.ce;

public class bV
extends bht {
    public bV(adm adm2, bfr bfr2, cj cj2, int n2) {
        super(adm2, bfr2, cj2, n2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void b(float f2, float f3, float f4, bhn bhn2) {
        bhn2.f().lock();
        try {
            awE.gI(true);
            if (bhn2.a() == bhn.a.b) {
                cj cj2 = this.j();
                ce ce2 = (ce)this.d;
                if (cj2.n() < 0 || cj2.p() < 0 || cj2.n() >= ce2.eh().getWidth() || cj2.p() >= ce2.eh().getLength()) {
                    bhx bhx2 = new bhx();
                    bhx2.a(true);
                    bhq bhq2 = new bhq();
                    bhq2.a(bhx2);
                    bhn2.a(bhq2);
                    return;
                }
            }
        }
        finally {
            awE.gI(false);
            bhn2.f().unlock();
        }
        super.b(f2, f3, f4, bhn2);
    }

    @Override
    protected bff createRegionRenderCache(adm adm2, cj cj2, cj cj3, int n2) {
        return new bI(adm2, cj2, cj3, n2);
    }
}

