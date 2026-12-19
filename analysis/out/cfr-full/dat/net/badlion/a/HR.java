/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.text.DecimalFormat;
import net.badlion.a.Hp;
import net.badlion.a.IR;
import net.badlion.a.Iq;
import net.badlion.a.Ji;
import net.badlion.a.Jm;
import net.badlion.a.MO;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.clientcommon.util.co;
import org.apache.commons.lang3.mutable.MutableInt;

public class Hr
extends Hp<Hr> {
    private String prefix;
    private DecimalFormat ajj = new DecimalFormat("0.0");
    private final MutableInt ajk = new MutableInt(-1);
    private co<String> ajl;

    public Hr(String string, Iq.a a2) {
        super(a2, false);
        this.prefix = string;
    }

    @Override
    public void f(IR iR2) {
        Object object;
        float f2 = (this.value - this.aeQ) / (this.aeR - this.aeQ);
        if (!Double.isNaN(f2) && !Double.isInfinite(f2)) {
            object = this.nv().oe();
            gI.b(this.x, this.y, this.width * f2, this.height, ((Ji)object).IA() ? ((Ji)object).IB() : 0.0f, new aCN(0x60FFFFFF));
        }
        object = this.ajl == null ? this.prefix + ": " + this.ajj.format(this.value) : this.ajl.get();
        Jm jm2 = this.nv().om();
        float f3 = db.customFontManager.a(jm2.Jj(), jm2.Ji(), (String)object);
        db.customFontManager.a(this.Hv, this.Wf, this.ajk, jm2.Jj(), this.x + (this.width - f3) * 0.5f, this.y + this.height * 0.5f, jm2.Ji(), (String)object, MO.DESCENT, MO.ASCENT, 255, 255, 255, 255);
    }

    @Override
    public void C(float f2, float f3) {
    }

    public Hr cz(String string) {
        this.prefix = string;
        return this;
    }

    public Hr a(DecimalFormat decimalFormat) {
        this.ajj = decimalFormat;
        return this;
    }

    public Hr p(co<String> co2) {
        this.ajl = co2;
        return this;
    }
}

