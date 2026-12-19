/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.Wr;
import net.badlion.a.db;
import net.badlion.a.tU;

public abstract class ug<T>
extends tU {
    protected T value;

    public ug(String string, T t2) {
        super(string, LC.b("Cancel", new Object[0]), LC.b("Save", new Object[0]));
        this.value = t2;
        this.setup();
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        db.minecraft.k((Wr)null);
    }

    @Override
    public void wL() {
        super.wL();
        this.save();
    }

    public abstract void save();
}

