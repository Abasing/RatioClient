/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.At;
import net.badlion.a.EI;
import net.badlion.a.EP;
import net.badlion.a.ET;
import net.badlion.a.Iq;
import net.badlion.a.Ir;
import net.badlion.a.Iv;
import org.apache.commons.lang3.mutable.MutableDouble;

public class It
extends Ir
implements Iv<It, Ir> {
    private EI<?> alb;
    private ET alc = EP.aff;
    private At.a ald;

    public It(Iq.a a2) {
        super(a2);
    }

    public It(MutableDouble mutableDouble) {
        super(mutableDouble);
    }

    @Override
    public void d(ET eT2) {
        this.alc = eT2;
    }

    @Override
    public ET Gu() {
        return this.alc;
    }

    @Override
    public EI<?> cA(boolean bl2) {
        this.alb = (EI)new EI(this.Gx(), this.Gu()).bT(bl2 ? "mod-option-slider-input-value-has-reset" : "mod-option-slider-input-value");
        return this.alb;
    }

    @Override
    public EI<?> Gv() {
        return this.alb;
    }

    public It n(At.a a2) {
        this.ald = a2;
        return this;
    }

    @Override
    public At.a Gw() {
        return this.ald;
    }

    @Override
    public void aS(float f2) {
        this.aQ(f2);
        this.alb.ck(String.valueOf(f2));
    }

    private String Gx() {
        if (this.VJ < 0.1f) {
            return String.format(Locale.ROOT, "%.2f", Float.valueOf(this.getValue()));
        }
        if (this.VJ < 1.0f) {
            return String.format(Locale.ROOT, "%.1f", Float.valueOf(this.getValue()));
        }
        return "" + (int)this.getValue();
    }

    @Override
    public /* synthetic */ Object o(At.a a2) {
        return this.n(a2);
    }
}

