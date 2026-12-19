/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import net.badlion.a.IR;
import net.badlion.a.Iq;
import net.badlion.a.Ix;
import net.badlion.a.Ji;
import net.badlion.a.Jl;
import net.badlion.a.aCN;
import net.badlion.a.gI;
import net.badlion.a.gM;
import net.badlion.a.gP;
import org.apache.commons.lang3.mutable.MutableDouble;

public class Iw
extends Iq<Iw> {
    private final float ale = 0.05f;
    private float alf;
    private long tL;

    public Iw(Iq.a a2) {
        super(a2);
        this.bT("transparent-slider");
    }

    public Iw(MutableDouble mutableDouble) {
        super(new Ix(mutableDouble));
        this.value = mutableDouble.getValue().floatValue();
        this.bT("transparent-slider");
    }

    @Override
    public void init() {
        super.init();
        this.alf = this.value;
    }

    @Override
    public void a(IR iR2) {
        super.a(iR2);
        this.Gy();
        gM<?> gM2 = this.nv();
        Jl jl2 = gM2.os();
        if (jl2 == null) {
            return;
        }
        float f2 = (this.alf - this.aeQ) / (this.aeR - this.aeQ);
        float f3 = this.height * 1.8f;
        float f4 = this.x + (this.width - f3) * f2;
        Ji ji2 = gM2.oe();
        switch (jl2.Jb()) {
            case ROUNDED: {
                gI.a(this.x, this.y, this.width, this.height, ji2, jl2.Ic());
                gI.a(f4, this.y, f3, this.height, ji2, jl2.HT());
                break;
            }
            case SQUARE: {
                float f5 = 2.0f;
                gI.a(this.x, this.y, this.width, this.height, jl2.Ic());
                gI.a(f4, this.y, f3, this.height, new aCN(-16777216));
                gI.a(f4 + f5, this.y + f5, f3 - f5 * 2.0f, this.height - f5 * 2.0f, jl2.HT());
            }
        }
        gI.a(f4, this.y, f3, this.height, gP.vn.nz());
        this.a(gM2.op(), ji2);
    }

    public void Gy() {
        long l2 = System.nanoTime();
        float f2 = (float)(l2 - this.tL) / 1000000.0f;
        this.tL = l2;
        float f3 = this.value - this.alf;
        float f4 = f3 * Math.min(1.0f, f2 * this.ale);
        this.alf += f4;
    }
}

