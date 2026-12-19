/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.IR;
import net.badlion.a.Kc;
import net.badlion.a.adL;
import net.badlion.a.gG;
import net.badlion.a.zu;

public class zo<T extends zo<?>>
extends Ah<T> {
    private At.a VK;
    private adL<Integer, Integer, zu<?>> VL;
    private zu<?> VM = null;
    private boolean Hx = false;
    private int hn = 0;
    private int ho = 0;

    public zo(String string) {
        super(string);
        this.a(Kc.MOUSE_HOVER, Kc.MOUSE_CLICK, Kc.CURSOR_TYPE);
    }

    public zo<T> b(At.a a2) {
        this.VK = a2;
        return this;
    }

    public zo<T> a(adL<Integer, Integer, zu<?>> adL2) {
        this.VL = adL2;
        return this;
    }

    @Override
    public void a(IR iR2) {
        super.a(iR2);
    }

    @Override
    public boolean m(int n2, int n3, int n4) {
        if (n4 == 0 && this.H(n2, n3)) {
            if (this.VK != null) {
                this.VK.onClick();
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean d(int n2, int n3, boolean bl2) {
        if (bl2) {
            this.Hx = false;
            this.sU();
            return false;
        }
        if (this.H(n2, n3)) {
            this.Hx = true;
            this.hn = n2;
            this.ho = n3;
        } else {
            this.Hx = false;
        }
        this.sU();
        return this.Hx;
    }

    @Override
    public gG.a B(int n2, int n3) {
        return this.H(n2, n3) ? gG.a.HAND : null;
    }

    private void sU() {
        if (this.VL == null) {
            return;
        }
        if (this.Hx) {
            if (this.VM == null) {
                this.VM = this.VL.apply(this.hn, this.ho);
                if (this.VM.getLayer() == 0) {
                    this.VM.aH(2);
                }
                this.y(this.VM);
                this.VM.k(this.Hv);
                this.Bl();
            }
            return;
        }
        if (this.VM != null) {
            this.VM.rE();
            this.x(this.VM);
            this.VM = null;
            this.Bl();
        }
    }
}

