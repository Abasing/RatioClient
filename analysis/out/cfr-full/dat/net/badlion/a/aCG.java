/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBP;
import net.badlion.a.ace;

public abstract class acg {
    @aBP
    private boolean success;
    @aBP
    private String cause;

    public acg() {
    }

    public acg(boolean bl2) {
        this.success = bl2;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public String getCause() {
        return this.cause;
    }

    public abstract ace asD();
}

