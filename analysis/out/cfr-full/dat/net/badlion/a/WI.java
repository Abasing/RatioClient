/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.VZ;
import net.badlion.a.Wf;
import net.badlion.a.db;
import net.badlion.clientcommon.util.U;

public class Wi
implements VZ {
    private boolean aLI;
    private boolean lighting;
    private final Wf ja;

    public Wi(Wf wf2) {
        this.ja = wf2;
    }

    @Override
    public void m(int n2, boolean bl2) {
        this.aLI = bl2;
        if (bl2) {
            db.iW.dM(true);
            db.iW.aej();
            db.iW.aen();
            db.iW.aea();
            this.lighting = db.iW.adU();
            if (this.lighting) {
                db.iW.adW();
            }
        }
        this.ja.a(n2, Wf.a.POSITION_COLOR);
    }

    @Override
    public void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        this.a(f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f8, f9, f10, f11);
    }

    @Override
    public void a(float f2, float f3, float f4, float f5, float f6, float f7, U u2, U u3) {
        float[] fArray = u2.bAT();
        float[] fArray2 = u3.bAT();
        this.a(f2, f3, f4, f5, f6, f7, fArray[0], fArray[1], fArray[2], fArray[3], fArray2[0], fArray2[1], fArray2[2], fArray2[3]);
    }

    @Override
    public void RH() {
        this.ja.RH();
        if (this.aLI) {
            db.iW.adZ();
            db.iW.aem();
            db.iW.aei();
            db.iW.dM(false);
            if (this.lighting) {
                db.iW.adV();
            }
        }
    }

    private void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
        this.ja.A(f2, f3, f4).B(f8, f9, f10, f11).endVertex();
        this.ja.A(f5, f6, f7).B(f12, f13, f14, f15).endVertex();
    }

    @Override
    public void p(double d2) {
        db.iW.ci((float)d2);
    }
}

