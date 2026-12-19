/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.load;

import java.util.HashSet;
import java.util.Set;
import net.badlion.a.aCW;
import net.badlion.a.aNM;
import net.badlion.a.db;
import net.badlion.clientcommon.type.cosmetics.load.d;
import net.badlion.clientcommon.type.cosmetics.load.e;

public abstract class c
implements d {
    protected final Set<aCW> cuT = new HashSet<aCW>();
    protected final Set<String> cuU = new HashSet<String>();

    @Override
    public void d(aCW aCW2) {
        this.cuT.remove(aCW2);
    }

    @Override
    public boolean a(e e2) {
        return db.jl.md(e2.getAsString());
    }

    @Override
    public e b(aNM aNM2) {
        return new e(aNM2.buI(), aNM2.bru(), aNM2.bHI());
    }

    @Override
    public e b(aNM aNM2, int n2) {
        return new e(aNM2.buI(), aNM2.bru(), aNM2.bHI(), n2);
    }

    @Override
    public e b(aNM aNM2, String string) {
        return new e(aNM2.buI(), aNM2.bru(), aNM2.bHI(), string);
    }

    @Override
    public e a(aNM aNM2, int n2, String string) {
        return new e(aNM2.buI(), aNM2.bru(), aNM2.bHI(), n2, string);
    }
}

