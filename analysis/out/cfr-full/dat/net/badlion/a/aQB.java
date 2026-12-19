/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Wr;
import net.badlion.a.db;

public abstract class aqb {
    protected int adj = 0;

    protected aqb() {
    }

    public abstract boolean p(Wr var1);

    public abstract void a(Wr var1, int var2, int var3, float var4);

    public void a(Wr wr2, int n2, int n3, int n4) {
    }

    public void b(Wr wr2, int n2, int n3, int n4) {
    }

    public void a(Wr wr2, int n2) {
    }

    public void a(Wr wr2, int n2, int n3, int n4, long l2) {
    }

    public void KO() {
        ++this.adj;
    }

    public void aVN() {
    }

    public void aVO() {
    }

    public void uY() {
    }

    public boolean a(Wr wr2, int n2, char c2, boolean bl2) {
        return false;
    }

    public boolean C(Class<?> clazz) {
        return true;
    }

    public boolean aVP() {
        return true;
    }

    public boolean aVQ() {
        return true;
    }

    public boolean aVR() {
        return false;
    }

    protected void aVS() {
        if (!db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().isEnabled() || db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().beW()) {
            db.iY.f(0, 0, db.minecraft.UJ(), db.minecraft.UK(), -804253680);
        }
    }
}

