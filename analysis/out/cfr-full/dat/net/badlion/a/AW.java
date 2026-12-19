/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.Aq;
import net.badlion.a.IR;
import net.badlion.a.Jg;
import net.badlion.a.Jo;
import net.badlion.a.Kc;
import net.badlion.a.aCN;
import net.badlion.a.aND;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.a.gM;
import net.badlion.a.gP;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.co;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class Aw
extends Aq<Aw> {
    private static final aCN Yq = new aCN(-10429344);
    private static final aCN Yr = new aCN(-2342848);
    protected final aND Ys;
    protected final aND Yt;
    private cx<MutableBoolean> Ln;
    private MutableBoolean Yi;
    private boolean Yl;
    private co<Boolean> Yu;

    public Aw(MutableBoolean mutableBoolean) {
        this(mutableBoolean, null);
    }

    public Aw(MutableBoolean mutableBoolean, cx<MutableBoolean> cx2) {
        this.Yi = mutableBoolean;
        this.Ln = cx2;
        this.Ys = new aND(this.Yi.booleanValue() ? 1.0f : 0.0f, 15.0f);
        this.Yt = new aND(0.0f, 10.0f);
        this.c(Kc.MOUSE_HOVER);
        this.c(Kc.TICK);
        this.bT("toggle-switch");
    }

    @Override
    public void onClick() {
        if (!(this.Yi instanceof az) || !((az)this.Yi).bBu()) {
            this.Yi.setValue(this.Yi.getValue() == false);
            if (this.Ln != null) {
                this.Ln.update(this.Yi);
            }
            this.Ys.g(Float.valueOf(this.Yi.booleanValue() ? 1.0f : 0.0f));
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.Yu != null) {
            boolean bl2 = this.Yu.get();
            if (this.Yi.booleanValue() != bl2) {
                this.Yi.setValue(bl2);
                this.Ys.g(Float.valueOf(bl2 ? 1.0f : 0.0f));
            }
        }
    }

    @Override
    public void a(IR iR2) {
        az az2;
        float f2 = (int)(this.height / 7.0f);
        float f3 = this.x;
        float f4 = this.y;
        boolean bl2 = false;
        boolean bl3 = this.Yi.booleanValue();
        aCN aCN2 = null;
        if (this.Yi instanceof az && (az2 = (az)this.Yi).bBu()) {
            bl2 = true;
            aCN2 = bl3 ? Yq : Yr;
        }
        this.Ys.update();
        this.Yt.update();
        float f5 = f3 + f2 + (float)Math.round((this.width - this.height) * this.Ys.bHo().floatValue());
        gM<?> gM2 = this.nv();
        Jo jo2 = gM2.ou();
        if (jo2.Jx() == a.ROUNDED) {
            aCN aCN3;
            aCN aCN4 = aCN3 = bl2 ? aCN2 : jo2.Ic().c(jo2.JA(), this.Ys.bHo().floatValue());
            if (jo2.Jc() == null) {
                gI.b(f3, f4, this.width, this.height, this.height / 2.0f, aCN3);
            } else {
                W.a(jo2.Ic().Ay());
                db.jl.a(jo2.Jc());
                gI.c(f3, f4, this.width, this.height, this.height / 2.0f);
            }
            if (jo2.Jy() == null) {
                gI.b(f5, f4 + f2, this.height - f2 * 2.0f, this.height - f2 * 2.0f, (this.height - f2 * 2.0f) / 2.0f, jo2.HQ());
                float f6 = this.Ys.bHo().floatValue();
                gI.a(f5, f4 + f2, this.height - f2 * 2.0f, this.height - f2 * 2.0f, aCN3.c(aCN.csq, 1.0f - f6), gP.wj);
                gI.a(f5, f4 + f2, this.height - f2 * 2.0f, this.height - f2 * 2.0f, aCN3.c(aCN.csq, f6), gP.wk);
            } else {
                W.a(jo2.HQ().Ay());
                db.jl.a(jo2.Jy());
                gI.c(f5, f4 + f2 * 2.0f, this.height - f2 * 2.0f, this.height - f2 * 2.0f, (this.height - f2 * 2.0f) / 2.0f);
            }
            aCN aCN5 = new aCN().K(jo2.Jz()).dL(0.0f);
            aCN aCN6 = new aCN().K(jo2.Jz());
            float f7 = 2.0f;
            Jg jg2 = new Jg(f7, aCN5.c(aCN6, this.Yt.bHo().floatValue()), this.height / 2.0f);
            gI.a(f3, f4, this.width, this.height, jg2);
        } else if (jo2.Jx() == a.SQUARE) {
            if (jo2.Jc() == null) {
                gI.a(f3 + f2, f4, this.width - f2 * 2.0f, this.height, bl2 ? aCN2 : (this.Yi.getValue() != false ? new aCN(-8484673) : new aCN(-9275779)), 1.0f);
            } else {
                W.a(jo2.Ic().Ay());
                db.jl.a(jo2.Jc());
                gI.a(f3 + f2, f4, 0.0f, 0.0f, this.width - f2 * 2.0f, this.height, 32.0f, 32.0f);
                gI.c(f3 + f2, f4, this.width - f2 * 2.0f, this.height, 1.0f, new aCN(-16777216));
            }
            if (jo2.Jy() == null) {
                gI.a(f5, f4, this.height - f2 * 2.0f, this.height, new aCN(-1), 1.0f);
            } else {
                W.a(jo2.HQ().Ay());
                db.jl.a(jo2.Jy());
                gI.a(f5, f4, 0.0f, 0.0f, this.height - f2 * 2.0f, this.height, this.height - f2 * 2.0f, this.height);
                gI.c(f5, f4, this.height - f2 * 2.0f, this.height, 1.0f, new aCN(-1));
            }
        }
    }

    @Override
    public boolean d(int n2, int n3, boolean bl2) {
        this.Yl = bl2 ? false : this.H(n2, n3);
        this.Yt.g(Float.valueOf(this.Yl ? 1.0f : 0.0f));
        return this.Yl;
    }

    @Override
    public void c(cx<MutableBoolean> cx2) {
        this.Ln = cx2;
    }

    public void L(MutableBoolean mutableBoolean) {
        this.Yi = mutableBoolean;
        this.Ys.g(Float.valueOf(this.Yi.booleanValue() ? 1.0f : 0.0f));
    }

    public MutableBoolean BZ() {
        return this.Yi;
    }

    public boolean tl() {
        return this.Yl;
    }

    public Aw g(co<Boolean> co2) {
        this.Yu = co2;
        return this;
    }

    public static enum a {
        ROUNDED,
        SQUARE;

    }
}

