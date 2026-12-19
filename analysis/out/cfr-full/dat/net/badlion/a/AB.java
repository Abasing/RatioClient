/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ns
 */
package net.badlion.a;

import net.badlion.a.Qg;

public class aB
extends avs {
    private final Qg<?> eT;
    private boolean eP;
    private float eU;

    public aB(Qg<?> qg2, int n2, int n3) {
        super(qg2.getId(), n2, n3, qg2.getWidth(), qg2.getHeight(), qg2.getText());
        this.eT = qg2;
        this.eU = qg2.TS();
    }

    @Override
    protected void b(ave ave2, int n2, int n3) {
        if (this.m) {
            if (this.eP) {
                this.E(n2);
            }
            ave2.P().a(avs.a);
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            this.b(this.h + (int)(this.eU * (float)(this.f - 8)), this.i, 0, 66, 4, 20);
            this.b(this.h + (int)(this.eU * (float)(this.f - 8)) + 4, this.i, 196, 66, 4, 20);
        }
    }

    @Override
    public boolean c(ave ave2, int n2, int n3) {
        if (super.c(ave2, n2, n3)) {
            this.E(n2);
            this.eP = true;
            return true;
        }
        return false;
    }

    @Override
    public void a(int n2, int n3) {
        if (this.eP) {
            this.eT.TR();
        }
        this.eP = false;
    }

    @Override
    protected int a(boolean bl2) {
        return 0;
    }

    private void E(int n2) {
        float f2 = this.eU;
        this.eU = ((float)((n2 -= 8) - this.h) + 4.0f) / ((float)this.f - 8.0f);
        this.eU = ns.a((float)this.eU, (float)0.0f, (float)1.0f);
        if (this.eU != f2) {
            this.eT.bT(this.eU);
            this.eT.TQ();
            this.j = this.eT.getText();
        }
        this.eU = this.eT.TS();
    }
}

