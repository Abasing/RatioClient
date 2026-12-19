/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.Ys;
import net.badlion.a.Yv;

public abstract class aag
extends Ys {
    public aag() {
        super(LC.cW("AntiXray"), "", true, new Yv[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void setForceDisabled(boolean bl2) {
        super.setForceDisabled(bl2);
        this.set(!bl2);
    }

    protected abstract void set(boolean var1);
}

