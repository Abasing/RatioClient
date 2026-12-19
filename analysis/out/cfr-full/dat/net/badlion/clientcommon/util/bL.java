/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public final class bL
extends RuntimeException {
    public bL() {
        super(null, null, false, false);
    }

    public bL(String string) {
        super(string, null, false, false);
    }

    @Override
    public Throwable fillInStackTrace() {
        return this;
    }

    @Override
    public Throwable initCause(Throwable throwable) {
        return this;
    }
}

