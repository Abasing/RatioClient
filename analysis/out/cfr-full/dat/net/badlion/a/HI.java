/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.Ae;
import net.badlion.a.IR;
import net.badlion.a.Kc;
import net.badlion.a.WJ;
import net.badlion.a.WK;
import net.badlion.a.aCN;
import net.badlion.a.gI;
import net.badlion.a.gP;
import net.badlion.a.uT;
import net.badlion.clientcommon.util.ap;
import net.badlion.clientcommon.util.co;
import org.apache.commons.lang3.mutable.MutableInt;

public class HI
extends Ae<HI> {
    private final boolean ajE;
    private final int index;
    private final MutableInt ajF;
    private final WK ajv;
    private boolean Hx = false;

    public HI(co<WJ> co2, int n2, MutableInt mutableInt, WK wK2) {
        super(co2);
        this.ajE = n2 == -1;
        this.index = n2;
        this.ajF = mutableInt;
        this.ajv = wK2;
        this.a(Kc.MOUSE_HOVER, Kc.MOUSE_CLICK);
    }

    @Override
    public void a(IR iR2) {
        super.a(iR2);
        aCN aCN2 = iR2.HN();
        aCN aCN3 = new aCN();
        if (this.Hx) {
            gI.a(this.x, this.y, this.width, this.height, new aCN(Integer.MIN_VALUE));
            if (this.ajE) {
                gI.a(this.x, this.y, this.width, this.height, aCN2, gP.vh);
            } else {
                gI.a(this.x - this.width / 4.0f, this.y, this.width, this.height, this.ad(this.Bm(), this.Bn()) ? aCN2 : aCN3, gP.vg);
                if (this.index > 0) {
                    gI.a(this.x + this.width / 2.0f, this.y, this.width / 2.0f, this.height / 2.0f, this.ae(this.Bm(), this.Bn()) ? aCN2 : aCN3, gP.vi);
                }
                if (this.index < this.ajF.intValue() - 1) {
                    gI.a(this.x + this.width / 2.0f, this.y + this.height / 2.0f, this.width / 2.0f, this.height / 2.0f, this.af(this.Bm(), this.Bn()) ? aCN2 : aCN3, gP.vj);
                }
            }
        }
    }

    @Override
    public boolean d(int n2, int n3, boolean bl2) {
        if (bl2) {
            this.Hx = false;
            return false;
        }
        this.Hx = this.H(n2, n3);
        return this.Hx;
    }

    @Override
    public boolean m(int n2, int n3, int n4) {
        if (this.Hx && n4 == 0) {
            uT uT2 = (uT)this.Hv;
            if (this.ajE) {
                uT2.a(this.ajv, 0);
            } else if (this.ad(n2, n3)) {
                uT2.a(this.ajv, -1);
            } else if (this.index != 0 && this.ae(n2, n3)) {
                uT2.b(this.ajv, this.index - 1);
            } else if (this.index < this.ajF.intValue() - 1 && this.af(n2, n3)) {
                uT2.b(this.ajv, this.index + 1);
            }
            return true;
        }
        return false;
    }

    private boolean ad(int n2, int n3) {
        return ap.b(n2, n3, (double)this.x, this.y, (double)(this.width / 2.0f), this.height);
    }

    private boolean ae(int n2, int n3) {
        return ap.b(n2, n3, (double)(this.x + this.width / 2.0f), this.y, (double)(this.width / 2.0f), this.height / 2.0f);
    }

    private boolean af(int n2, int n3) {
        return ap.b(n2, n3, (double)(this.x + this.width / 2.0f), this.y + this.height / 2.0f, (double)(this.width / 2.0f), this.height / 2.0f);
    }
}

