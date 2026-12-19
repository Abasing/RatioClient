/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.abo;
import net.badlion.a.afD;
import net.badlion.a.afG;

public class afF
extends afD {
    private transient float bbS;

    public afF() {
        super(null);
    }

    public afF(afG afG2) {
        super(afG2);
    }

    @Override
    public void l(int n2, float f2) {
        for (int i2 = 0; i2 < n2; ++i2) {
            if (f2 < 0.0f) {
                this.bbS -= f2;
                continue;
            }
            this.bbS += f2;
        }
    }

    @Override
    public void axI() {
        this.bbS = 0.0f;
    }

    @Override
    public float axJ() {
        return this.bbS;
    }

    @Override
    public String a(abo.b b2, boolean bl2) {
        return b2.cL(this.bbS);
    }
}

