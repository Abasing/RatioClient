/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.clientcommon.util.U;

public class aj
extends aCN {
    private transient aCN cEO;
    @aBP
    private boolean set = false;

    public aj(int n2) {
        super(n2);
    }

    public aj(int n2, boolean bl2) {
        super(n2);
        this.enabled = bl2;
    }

    public void P(aCN aCN2) {
        this.cEO = aCN2;
    }

    public aCN bBe() {
        return this.cEO;
    }

    public void bBf() {
        this.set = false;
    }

    @Override
    public aCN.a bqU() {
        return !this.set && this.cEO != null ? this.cEO.bqU() : super.bqU();
    }

    @Override
    public U Ay() {
        return !this.set && this.cEO != null ? this.cEO.Ay() : super.Ay();
    }

    @Override
    public int brc() {
        return !this.set && this.cEO != null ? this.cEO.brc() : super.brc();
    }

    @Override
    public void setColor(int n2) {
        super.setColor(n2);
        this.set = true;
    }

    @Override
    public void b(U u2) {
        super.b(u2);
        this.set = true;
    }

    @Override
    public void d(aCN.a a2) {
        super.d(a2);
        this.set = true;
    }

    @Override
    public boolean isEnabled() {
        return !this.set && this.cEO != null ? this.cEO.isEnabled() : super.isEnabled();
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        this.set = true;
    }

    public aj Q(aCN aCN2) {
        super.K(aCN2);
        this.set = true;
        return this;
    }

    @Override
    public /* synthetic */ aCN K(aCN aCN2) {
        return this.Q(aCN2);
    }
}

