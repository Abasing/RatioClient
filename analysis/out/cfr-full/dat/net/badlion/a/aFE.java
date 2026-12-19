/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.abo;
import net.badlion.a.afD;
import net.badlion.a.afG;

public class afE
extends afD {
    private transient int total = 0;
    private transient int bbR = 0;

    public afE() {
        super(null);
    }

    public afE(afG afG2) {
        super(afG2);
    }

    @Override
    public void l(int n2, float f2) {
        this.total += n2;
        if (f2 > 0.0f) {
            this.bbR = (int)((float)this.bbR + f2);
        }
    }

    @Override
    public void axI() {
        this.bbR = 0;
        this.total = 0;
    }

    @Override
    public float axJ() {
        if (this.total == 0) {
            return 100.0f;
        }
        return (float)this.bbR / (float)this.total * 100.0f;
    }

    @Override
    public String a(abo.b b2, boolean bl2) {
        if (bl2) {
            return b2.cL(this.axJ());
        }
        return this.bbR + "/" + this.total;
    }

    @Override
    public boolean axK() {
        return true;
    }
}

