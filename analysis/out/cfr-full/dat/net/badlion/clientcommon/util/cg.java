/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.co;

public class cg<T>
implements co<T> {
    private final T value;

    public cg(T t2) {
        this.value = t2;
    }

    @Override
    public T get() {
        return this.value;
    }
}

