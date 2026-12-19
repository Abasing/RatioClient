/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.aBP;

public class al<T> {
    private transient al<T> cEQ;
    @aBP
    private boolean set;
    @aBP
    private T value;

    public al(T t2) {
        this.value = t2;
        this.set = false;
    }

    public void a(al<T> al2) {
        this.cEQ = al2;
    }

    public T getValue() {
        return !this.set && this.cEQ != null ? this.cEQ.getValue() : this.value;
    }

    public void setValue(T t2) {
        this.value = t2;
        this.set = true;
    }
}

